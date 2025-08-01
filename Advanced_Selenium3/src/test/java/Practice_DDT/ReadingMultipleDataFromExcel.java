package Practice_DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingMultipleDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		String data="";
		boolean flag=true;
		String expectedcontion="tc_100";
		
		FileInputStream fis = new FileInputStream("./src/test/resources/ReadDataFromUSer/Data.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh1=wb.getSheet("login");
		//Row row1=sh1.getRow(1);
		//int lastRowData=sh1.getLastRowNum();
		
		int rowcount=sh1.getPhysicalNumberOfRows();
		int cell_count=sh1.getRow(0).getPhysicalNumberOfCells();
		
	for (int i = 0; i <= rowcount; i++)
	{
		for (int j = 0; j < cell_count; j++) {
			try{
//				if (data.equals(expectedcontion)) {
//					flag=true;
//				}
			 data=sh1.getRow(i).getCell(j).toString();
			} catch (Exception e) {}
			System.out.print(data +"\t");
			
		}
		System.out.println();	
	}
//	if(flag==true)
//	{
//		System.out.print(data +"\t");
//	}
//	else {
//		System.out.println("data is not available");
	//}
		wb.close();
		

	}

}
