package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {

        String path = System.getProperty("user.dir") + "/testData/LoginData.xlsx";

        ExcelUtility ex = new ExcelUtility(path);

        String sheetName = "Sheet1";

        int totalrows = ex.getRowCount(sheetName);
        int totalcols = ex.getCellCount(sheetName, 1);

        String[][] logindata = new String[totalrows][totalcols];

        for (int i = 1; i <= totalrows; i++) {  // skip header

            for (int j = 0; j < totalcols; j++) {

                String value = ex.getCellValue(sheetName, i, j);

                logindata[i - 1][j] = (value != null) ? value : "";
            }
        }

        return logindata;
    }
}