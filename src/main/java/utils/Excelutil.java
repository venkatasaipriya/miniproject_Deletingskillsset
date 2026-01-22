
package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Excelutil {

    private static final String[] HEADERS = {
            "Timestamp", "TestName", "Status", "Browser", "ScreenshotPath", "Message"
    };

    public static synchronized void writeResult(ConfigReader config,
                                                String testName, String status, String browser,
                                                String screenshotPath, String message) {
        try {
            String reportsDir = config.get("reportsDir");
            String excelFile = config.get("excelFile");

            Path reportsPath = Path.of(reportsDir);
            Files.createDirectories(reportsPath);

            Path excelPath = Path.of(excelFile);
            Workbook workbook;
            Sheet sheet;

            if (Files.exists(excelPath)) {
                try (FileInputStream fis = new FileInputStream(excelPath.toFile())) {
                    workbook = new XSSFWorkbook(fis);
                }
                sheet = workbook.getSheet("Results");
                if (sheet == null) {
                    sheet = workbook.createSheet("Results");
                    createHeaderRow(sheet);
                }
            } else {
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet("Results");
                createHeaderRow(sheet);
            }

            int lastRowNum = sheet.getLastRowNum();
            Row row = sheet.createRow(lastRowNum == 0 && sheet.getRow(0) == null ? 0 : lastRowNum + 1);

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            row.createCell(0).setCellValue(timestamp);
            row.createCell(1).setCellValue(testName);
            row.createCell(2).setCellValue(status);
            row.createCell(3).setCellValue(browser);
            row.createCell(4).setCellValue(screenshotPath == null ? "" : screenshotPath);
            row.createCell(5).setCellValue(message == null ? "" : message);

            try (FileOutputStream fos = new FileOutputStream(excelPath.toFile())) {
                workbook.write(fos);
            }
            workbook.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void createHeaderRow(Sheet sheet) {
        Row header = sheet.createRow(0);
        for (int i = 0; i < HEADERS.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(HEADERS[i]);
            sheet.autoSizeColumn(i);
        }
    }
}
