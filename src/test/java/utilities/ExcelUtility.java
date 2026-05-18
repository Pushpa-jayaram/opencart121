package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtility {

    String path = System.getProperty("user.dir") + "/testData/LoginData.xlsx";

    public ExcelUtility(String path) {
        this.path = path;
    }

    public FileInputStream fi;
    public FileOutputStream fo;
    public XSSFWorkbook workbook;
    public XSSFSheet sheet;
    public XSSFRow row;
    public XSSFCell cell;

    // ✅ Row count
    public int getRowCount(String sheetname) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetname);

        int rows = sheet.getLastRowNum();

        workbook.close();
        fi.close();

        return rows;
    }

    // ✅ Cell count
    public int getCellCount(String sheetname, int rownum) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetname);

        row = sheet.getRow(rownum);
        int cellcount = (row != null) ? row.getLastCellNum() : 0;

        workbook.close();
        fi.close();

        return cellcount;
    }

    // ✅ Get cell value
    public String getCellValue(String sheetname, int rownum, int cellnum) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetname);

        row = sheet.getRow(rownum);
        if (row == null) {
            workbook.close();
            fi.close();
            return "";
        }

        cell = row.getCell(cellnum);
        if (cell == null) {
            workbook.close();
            fi.close();
            return "";
        }

        DataFormatter formatter = new DataFormatter();
        String data = formatter.formatCellValue(cell);

        workbook.close();
        fi.close();

        return data;
    }

    // ✅ Set cell data
    public void setCellData(String sheetname, int rownum, int cellnum, String data) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetname);

        row = sheet.getRow(rownum);
        if (row == null) {
            row = sheet.createRow(rownum);   // ✅ FIX
        }

        cell = row.getCell(cellnum);
        if (cell == null) {
            cell = row.createCell(cellnum); // ✅ FIX
        }

        cell.setCellValue(data);

        fo = new FileOutputStream(path);
        workbook.write(fo);

        workbook.close();
        fi.close();
        fo.close();
    }
}