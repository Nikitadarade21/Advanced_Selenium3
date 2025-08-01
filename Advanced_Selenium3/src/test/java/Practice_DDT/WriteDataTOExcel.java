package Practice_DDT;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataTOExcel {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/ReadDataFromUSer/Data.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh1=wb.getSheet("login");
		Row Row1_Data=sh1.getRow(1);
		Cell cell_create=Row1_Data.createCell(4);
		cell_create.setCellType(CellType.STRING);
		cell_create.setCellValue("Pass");
		FileOutputStream fos = new FileOutputStream("./src/test/resources/ReadDataFromUSer/Data.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("Value get added");

	}

}
