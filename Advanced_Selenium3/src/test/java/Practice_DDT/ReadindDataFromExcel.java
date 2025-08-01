package Practice_DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadindDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		//FileInputStream fis = new FileInputStream("./DataExcel/Data.xlsx");
		FileInputStream fis = new FileInputStream("./src/test/resources/ReadDataFromUSer/Data.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh1=wb.getSheet("login");
		Row row1=sh1.getRow(1);
		//String cell2=row1.getCell(3).toString();
		Double cell2=row1.getCell(3).getNumericCellValue();
		System.out.println(cell2);
		wb.close();
		
		
		
		
	}

}
