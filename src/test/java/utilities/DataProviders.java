package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	@DataProvider(name = "LoginData")
	public String[][] getLoginData() throws IOException {

		String path = ".//testData//Opencart_Logindata.xlsx"; // Taking XL file from testdata
		
	    ExcelUtils excel = new ExcelUtils(path); // Creating an object for XLUtility

	    int rowCount = excel.getRowCount("Sheet1");
	    int colCount = excel.getCellCount("Sheet1", 1);

	    String data[][] = new String[rowCount-1][colCount]; // Created for two dimension array which can store 

	    for (int i = 1; i < rowCount; i++) { // row 0 = header skip
	        for (int j = 0; j < colCount; j++) {
	            data[i - 1][j] = excel.getCellData("Sheet1", i, j);
	        }
	    }

	    return data;
	}
	
	

}
