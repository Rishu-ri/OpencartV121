package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	
	public static FileInputStream file1;
	public static FileOutputStream fo;
	public static XSSFWorkbook wb ;
	public static XSSFSheet sheet;
	public static XSSFRow row;
	public static XSSFCell cell;
	public static CellStyle style;
	 String path;
	
	
	public ExcelUtils(String path) {
		this.path = path;
	}
	
	
	// 1. Get Row Count
	public int getRowCount( String sheetName) throws IOException {
		
		try {
		file1= new FileInputStream(path);
		wb = new XSSFWorkbook(file1);
		XSSFSheet sheet = wb.getSheet(sheetName);
		if(sheet==null) {
		      System.out.println("Sheet Does not Exist");
		      return 0;
			}
		
		int value = sheet.getLastRowNum();
		return value;
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			 if (wb != null) {
		            wb.close();
		        }
		        if (file1 != null) {
		            file1.close();
		}
		        }
		return 0;	    
		
	}
	
	// 2. Get Cell Count 
	
     public  int getCellCount(String sheetName,int rowNo) throws IOException {
		
		try {
		file1= new FileInputStream(path);
		wb = new XSSFWorkbook(file1);
		XSSFSheet sheet = wb.getSheet(sheetName);
		if(sheet==null) {
		      System.out.println("Sheet Does not Exist");
		      return 0;
			}
		row = sheet.getRow(rowNo);
		short value = row.getLastCellNum();
		 
		return value;
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			 if (wb != null) {
		            wb.close();
		        }
		        if (file1 != null) {
		            file1.close();
		}
		        }
		return 0;	    
		
	}
	
    // 3.Get Cell Data  
     
     public  String getCellData( String sheetName,int rowNo,int cellNo) throws IOException {
 		
 		try {
 		file1= new FileInputStream(path);
 		wb = new XSSFWorkbook(file1);
 		XSSFSheet sheet = wb.getSheet(sheetName);
 		if(sheet==null) {
 		      return "Sheet Does not Exist";
 			}
     
 		row = sheet.getRow(rowNo);
 		if(row == null) {
 			 return "Row Does not Exist";
 		}
 		 cell = row.getCell(cellNo);
 		 if(cell == null) {
 			 return "Cell Does not Exist"; 
 		 }
 		String value = cell.toString();
 		 DataFormatter formatter = new DataFormatter();
         return formatter.formatCellValue(cell);
 		
 		}
 		catch(Exception e) {
 			System.out.println(e.getMessage());
 		}
 		finally {
 			 if (wb != null) {
 		            wb.close();
 		        }
 		        if (file1 != null) {
 		            file1.close();
 		}
 		        }
		return "Data Not Found";
		
 			    
 		
 	}
	
     
 // 4.Set Cell Data  
     
     public  String setCellData( String sheetName,int rowNo,int cellNo,String Data) throws IOException {
 		
    
    		    try {
    		        File xlfile = new File(path);

    		        if (!xlfile.exists()) {
    		            wb = new XSSFWorkbook();
    		            fo = new FileOutputStream(path);
    		            wb.write(fo);
    		            fo.close();
    		        }

    		        file1 = new FileInputStream(path);
    		        wb = new XSSFWorkbook(file1);

    		        // Sheet handling
    		        if (wb.getSheetIndex(sheetName) == -1) {
    		            sheet = wb.createSheet(sheetName);
    		        } else {
    		            sheet = wb.getSheet(sheetName);
    		        }

    		        // Row handling
    		        row = sheet.getRow(rowNo);
    		        if (row == null) {
    		            row = sheet.createRow(rowNo);
    		        }

    		        // Cell handling
    		        cell = row.getCell(cellNo);
    		        if (cell == null) {
    		            cell = row.createCell(cellNo);
    		        }

    		        if (Data == null) {
    		            return "Kindly Provide Data";
    		        }

    		        cell.setCellValue(Data);

    		        fo = new FileOutputStream(path);
    		        wb.write(fo);

    		        return "Success";

    		    } catch (Exception e) {
    		        e.printStackTrace();
    		        return "Failed: " + e.getMessage();
    		    } finally {
    		        if (fo != null) fo.close();
    		        if (file1 != null) file1.close();
    		        if (wb != null) wb.close();
    		    }
    		}
 	
     // 5 .Fill Green Colour 
     
     public  String fillGreenColour( String sheetName,int rowNo,int cellNo) throws IOException {
  		
  		try {
  		file1= new FileInputStream(path);
  		wb = new XSSFWorkbook(file1);
  		XSSFSheet sheet = wb.getSheet(sheetName);
  		if(sheet==null) {
  		      return "Sheet Does not Exist";
  			}
      
  		row = sheet.getRow(rowNo);
  		if(row == null) {
  			 row = sheet.createRow(rowNo);
  		}
  		 cell = row.getCell(cellNo);
  		 if(cell == null) {
  			  cell = row.createCell(cellNo);
  		 }
  		
  		 // code to fill green colour
  		style= wb.createCellStyle();
  		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
  		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
  		cell.setCellStyle(style);
  		 fo = new FileOutputStream(path);
  		 wb.write(fo);
  		 fo.close();
  		 
  		}
  		catch(Exception e) {
  			System.out.println(e.getMessage());
  		}
  		finally {
  			 if (wb != null) {
  		            wb.close();
  		        }
  		        if (file1 != null) {
  		            file1.close();
  		}
  		        }
 		return "Succes";
 		
  			    
  		
  	}
      
// 5 .Fill Red Colour 
     
     public  String fillRedColour( String sheetName,int rowNo,int cellNo) throws IOException {
  		
  		try {
  		file1= new FileInputStream(path);
  		wb = new XSSFWorkbook(file1);
  		XSSFSheet sheet = wb.getSheet(sheetName);
  		if(sheet==null) {
  		      return "Sheet Does not Exist";
  			}
      
  		row = sheet.getRow(rowNo);
  		if(row == null) {
  			 row = sheet.createRow(rowNo);
  		}
  		 cell = row.getCell(cellNo);
  		 if(cell == null) {
  			  cell = row.createCell(cellNo);
  		 }
  		
  		 // code to fill green colour
  		style= wb.createCellStyle();
  		style.setFillForegroundColor(IndexedColors.RED.getIndex());
  		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
  		cell.setCellStyle(style);
  		 fo = new FileOutputStream(path);
  		 wb.write(fo);
  		 fo.close();
  		 
  		}
  		catch(Exception e) {
  			System.out.println(e.getMessage());
  		}
  		finally {
  			 if (wb != null) {
  		            wb.close();
  		        }
  		        if (file1 != null) {
  		            file1.close();
  		}
  		        }
 		return "Succes";
 		
  			    
  		
  	}
	
	
	
	public static void main(String[] args) throws IOException {
		
		//Utility file for Data Driven Testing 
		
		// 1.Get Row Count
//		String filePath = System.getProperty("user.dir")+"//TestData//dynamicData6.xlsx";
//        System.out.println(getRowCount(filePath,"Rishabh"));
//		System.out.println("Succesfully Done");
		
		// 2.Get Cell Count
		
//		String filePath = System.getProperty("user.dir")+"//TestData//dynamicData6.xlsx";
//        System.out.println(getCellCount(filePath,"Rishabh",4));
// 		System.out.println("Succesfully Done");
//		
		

        // 3.Get Cell Data
//		
//        String filePath = System.getProperty("user.dir")+"//TestData//dynamicData6.xlsx";
//         System.out.println(getCellData(filePath,"Rishabh",3,2));
// 		 System.out.println("Succesfully Done");
//		
		
		// 4.Set cell Data
//		String filePath = System.getProperty("user.dir")+"//TestData//dynamicData6.xlsx";
//		System.out.println(setCellData(filePath,"Rishabh",7,1,"Dopamine Booster"));
//		System.out.println(  setCellData(filePath,"Rishabh",7,2,"Rishabh Singh"));
//		System.out.println("Succesfully Done");
//		
		
		// 5.Fill Green Colour
//		String filePath = System.getProperty("user.dir")+"//TestData//dynamicData6.xlsx";
//        System.out.println(fillGreenColour(filePath,"Rishabh", 7, 3));
//		System.out.println("Succesfully Done");
//		
//		
//		// 6.Fill Red Colour
//		String filePath1 = System.getProperty("user.dir")+"//TestData//dynamicData6.xlsx";
//		System.out.println(fillRedColour(filePath1,"Rishabh", 7, 4));
//		System.out.println("Succesfully Done");
//						
	}

}
