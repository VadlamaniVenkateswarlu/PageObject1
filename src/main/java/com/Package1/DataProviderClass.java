package com.Package1;

import org.testng.annotations.DataProvider;

public class DataProviderClass {

    @DataProvider(name = "LoginData")
    public Object[][] getLoginData() {

        // Full Excel file path with extension
        String excelPath = "C:\\Users\\venka\\Documents\\workspace-spring-tool-suite-4-4.26.0.RELEASE\\.metadata\\PageObjectMavan1\\testData\\LoginTestPresent.xlsx";

        // Create ExcelReader instance
        ExcelReader excel = new ExcelReader(excelPath);

        // Get total rows and columns in sheet "Login"
        int rows = excel.getRowCount("Login");
        int cols = excel.getColumnCount("Login");

        // Initialize Object array (rows-1 because first row is header)
        Object[][] data = new Object[rows - 1][cols];

        // Loop through each row and column, skipping header row
        for (int i = 1; i < rows; i++) {   // i=1 to skip header
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = excel.getCellData("Login", i, j);
            }
        }

        return data;
    }
}
