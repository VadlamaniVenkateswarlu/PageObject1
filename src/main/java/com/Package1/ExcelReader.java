package com.Package1;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    private Workbook workbook;

    public ExcelReader(String filePath) {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            workbook = new XSSFWorkbook(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Excel file not found at: " + filePath);
        }
    }

    // Get total rows (ignoring completely empty rows at the end)
    public int getRowCount(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);
        return sheet.getPhysicalNumberOfRows();
    }

    // Get total columns based on header row
    public int getColumnCount(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);
        Row row = sheet.getRow(0);
        if (row == null) throw new RuntimeException("Header row is missing in sheet: " + sheetName);
        return row.getPhysicalNumberOfCells();
    }

    // Get cell value as String
    public String getCellData(String sheetName, int rowNum, int colNum) {
        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowNum);
        if (row == null) return "";  // skip empty row
        Cell cell = row.getCell(colNum);
        if (cell == null) return "";
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }

    // Get sheet data for TestNG DataProvider
    public Object[][] getSheetData(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

        int rows = getRowCount(sheetName);
        int cols = getColumnCount(sheetName);
        Object[][] data = new Object[rows - 1][cols]; // skip header row

        for (int i = 1; i < rows; i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue; // skip empty rows
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = getCellData(sheetName, i, j);
            }
        }
        return data;
    }
}
