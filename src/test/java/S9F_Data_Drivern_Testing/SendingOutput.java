package S9F_Data_Drivern_Testing;


	import java.io.*;


	import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

	import org.apache.poi.xssf.usermodel.*;


	public class SendingOutput {

		public static void main(String[] args) throws IOException, InvalidFormatException {

			OutputStream file1=new FileOutputStream(System.getProperty("user.dir")+"\\src\\test\\java\\S9F_Data_Drivern_Testing\\testdata\\ReadingFromExcel.xlsx");

			XSSFWorkbook workbook = new XSSFWorkbook();		

			XSSFSheet sheet = workbook.createSheet("demo1");
			
			XSSFRow row1 = sheet.createRow(0);

			row1.createCell(0).setCellValue("Java");

			row1.createCell(1).setCellValue(300);

			row1.createCell(2).setCellValue("Asia");

			XSSFRow row2 = sheet.createRow(1);

			row2.createCell(0).setCellValue("c#");

			row2.createCell(1).setCellValue(400);

			row2.createCell(2).setCellValue("America");
		

			XSSFRow row3 = sheet.createRow(2);

			row3.createCell(0).setCellValue("Pyton");

			row3.createCell(1).setCellValue(100);

			row3.createCell(2).setCellValue("Africa");

					workbook.write(file1);

			workbook.close();

			file1.close();

			System.out.println("file has been created---");

			File file=new File(System.getProperty("user.dir")+"\\src\\test\\java\\S9F_Data_Drivern_Testing\\testdata\\ReadingFromExcel.xlsx");

			XSSFWorkbook workbook1 = new XSSFWorkbook(file);

			XSSFSheet sheet1 = workbook.getSheet("demo1");

			

			int totalRows = sheet1.getLastRowNum();

			

			int totalCols = sheet1.getRow(0).getLastCellNum();

			

			System.out.println("Total no. of rows are: "+totalRows);

			System.out.println("Total no. of cols are: "+totalCols);

			

			for(int r=0; r<=totalRows; r++) {

				XSSFRow currentRow = sheet1.getRow(r);

				for(int c=0; c<totalCols; c++) {

					XSSFCell cell = currentRow.getCell(c);

					cell.toString();

					System.out.print(cell+"\t");

				}

				System.out.println();

			}

		}

	}
