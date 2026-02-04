package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	//DataProvider 1
	
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException
	{
		String path=".\\testData\\Opencart_loginData.xlsx";	//taking xl file from testData
		
		ExcelUtility xlutil=new ExcelUtility(path); 	//create an object for xlutility
				
		int totalrows=xlutil.getRowCount("sheet1");
		int totalcols=xlutil.getCellCount("sheet1", 1);
		
		String logindata [][] =new String[totalrows][totalcols]; 	//create for two dimension array which can store 
		
		for(int i=1; i<=totalrows; i++)	//1	//read data from xl storing in two dimensional array
		{
			for(int j=0;j<totalcols;j++) 	//0	//i is rows, j is cols
			{
				logindata[i-1][j]=xlutil.getCellData("sheet1", i, j);	//1,0
			}
		}
		return logindata;	//returning two dimensional array
	}
	
	
	//DataProvider 2
	
	
	//DataProvider 3
	
	
	//DataProvider 4
}
