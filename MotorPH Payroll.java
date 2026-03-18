import java.io.*;
import java.time.*;
import java.util.*;
import java.time.format.DateTimeFormatter;
import javax.swing.JFileChooser; 
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * @author Sophia
 */
public class PayrollMotorPH {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n==================================");
                System.out.println("        MOTORPH PAYROLL SYSTEM");
                System.out.println("==================================");
                System.out.print("Username (or 'exit' to quit): ");
                String user = sc.nextLine();
                
                if (user.equalsIgnoreCase("exit")) break;
                
                System.out.print("Password: ");
                String pass = sc.nextLine();
                
                if (("employee".equals(user) || "payroll_staff".equals(user)) && "12345".equals(pass)) {
                    System.out.println("\nLogin Successful!");
                    
                    boolean sessionActive = true;
                    while (sessionActive) {
                        System.out.println("\n--- MENU ---");
                        System.out.println("1. Process Employee Payroll");
                        System.out.println("2. Logout");
                        System.out.print("Select: ");
                        String choice = sc.nextLine();
                        
                        if (choice.equals("1")) {
                            handlePayroll(sc);
                        } else if (choice.equals("2")) {
                            System.out.println("Logging out...");
                            sessionActive = false;
                        } else {
                            System.out.println("Invalid Option.");
                        }
                    }
                } else {
                    System.out.println("Access Denied.");
                }
            }
            System.out.println("System Closed.");
        }
    }

    private static void handlePayroll(Scanner sc) {
        // Note: Ensure this path includes the file extension (e.g., .xlsx)
        String employeeData = "C:/Users/Rose Joy Pagatpatan/DownloadsDownloadsDownloadsMotorPH_MS2_PiaCharmell_Employee Data.xlsx";
        
        // Wrapped in try-catch to resolve compilation errors
        try (FileInputStream fis = new FileInputStream(new File(employeeData));
             Workbook workbook = new XSSFWorkbook(fis)) {
                
            Sheet empSheet = workbook.getSheetAt(0);
            Sheet attSheet = workbook.getSheetAt(1);
            DataFormatter df = new DataFormatter();

            System.out.print("Enter Employee ID: ");
            String targetId = sc.nextLine();

            boolean found = false;
            for (Row row : empSheet) {
                if (row.getRowNum() == 0) continue; 
                
                Cell idCell = row.getCell(0);
                if (idCell != null && df.formatCellValue(idCell).equals(targetId)) {
                    String fullName = df.formatCellValue(row.getCell(2)) + " " + df.formatCellValue(row.getCell(1));
                    
                    double hourlyRate = 0;
                    Cell rateCell = row.getCell(18); // Column S
                    if (rateCell != null && rateCell.getCellType() == CellType.NUMERIC) {
                        hourlyRate = rateCell.getNumericCellValue();
                    }

                    calculateAndDisplay(Integer.parseInt(targetId), fullName, hourlyRate, attSheet);
                    found = true;
                    break;
                }
            }
            if (!found) System.out.println("Employee ID not found.");

        } catch (FileNotFoundException e) {
            System.err.println("Error: The Excel file was not found at the specified path.");
        } catch (IOException e) {
            System.err.println("Error: An error occurred while reading the Excel file.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    private static void calculateAndDisplay(int id, String name, double rate, Sheet attendance) {
        System.out.println("\n--- RESULTS FOR: " + name + " ---");

        for (int m = 1; m <= 12; m++) {
            double monthlyHours = 0;

            for (Row row : attendance) {
                if (row.getRowNum() == 0) continue;
                try {
                    // Check if cell is numeric before getting value to avoid exceptions
                    if (row.getCell(0).getCellType() != CellType.NUMERIC) continue;
                    if ((int)row.getCell(0).getNumericCellValue() != id) continue;

                    Date dateVal = row.getCell(3).getDateCellValue();
                    LocalDate date = dateVal.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                    if (date.getMonthValue() != m) continue;

                    LocalTime in = row.getCell(4).getDateCellValue().toInstant().atZone(ZoneId.systemDefault()).toLocalTime();
                    LocalTime out = row.getCell(5).getDateCellValue().toInstant().atZone(ZoneId.systemDefault()).toLocalTime();
                    
                    double duration = Duration.between(in, out).toMinutes() / 60.0;
                    monthlyHours += Math.max(0, duration - 1); 
                } catch (Exception e) { /* Skip malformed attendance rows */ }
            }

            if (monthlyHours > 0) {
                double gross = monthlyHours * rate;
                
                double sss = (gross < 3250) ? 135 : (gross >= 24750) ? 1125 : 157.5 + (Math.floor((gross - 3250) / 500) * 22.5);
                double ph = Math.max(10000, Math.min(60000, gross)) * 0.03 / 2;
                double pi = (gross > 1500) ? Math.min(100, gross * 0.02) : gross * 0.01;
                
                double taxable = gross - (sss + ph + pi);
                double tax = (taxable <= 20832) ? 0 : (taxable < 33333) ? (taxable - 20833) * 0.2 : 2500; 

                System.out.printf("Month: %-10s | Net: %.2f (Gross: %.2f)\n", Month.of(m), (gross - sss - ph - pi - tax), gross);
            }
        }
    }
}
