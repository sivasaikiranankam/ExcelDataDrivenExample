package com.automation.utils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.InputStream;
public class ExcelReader {
  private static final String FILE="/testdata/LoginData.xlsx";
  private ExcelReader(){}
  // Excel row numbers shown to the user are 1-based; row 1 contains headings.
  public static LoginTestData getLoginData(int excelRowNumber){
    if(excelRowNumber<2) throw new IllegalArgumentException("Data starts at Excel row 2.");
    try(InputStream in=ExcelReader.class.getResourceAsStream(FILE)){
      if(in==null) throw new IllegalStateException("Missing workbook: "+FILE);
      try(Workbook book=new XSSFWorkbook(in)){
        Sheet sheet=book.getSheet("LoginData");
        if(sheet==null) throw new IllegalStateException("Sheet LoginData not found.");
        Row row=sheet.getRow(excelRowNumber-1);
        if(row==null) throw new IllegalArgumentException("Excel row "+excelRowNumber+" is empty.");
        DataFormatter fmt=new DataFormatter();
        String user=fmt.formatCellValue(row.getCell(0)).trim();
        String pass=fmt.formatCellValue(row.getCell(1)).trim();
        String expected=fmt.formatCellValue(row.getCell(2)).trim();
        if(user.isBlank()||pass.isBlank()||expected.isBlank()) throw new IllegalArgumentException("Missing data in Excel row "+excelRowNumber);
        return new LoginTestData(user,pass,expected);
      }
    }catch(Exception e){throw new RuntimeException("Unable to read Excel row "+excelRowNumber,e);}
  }
}
