package firstpack;

import org.testng.annotations.Test;
import files.payload;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class DataProvider {
	
	@Test (dataProvider = "BooksData")
	public void addbook(String isbn, String aisle) {
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
			
		String resp = given().header("Content-Type", "application/json")
				.body(payload.Addbook(isbn,aisle))
				.when().post("/Library/Addbook.php").then().log().all()
				.assertThat()
				.statusCode(200).extract().asString();
		System.out.println(resp);	
	}
	
	@org.testng.annotations.DataProvider(name="BooksData")
	public Object[][] getData()
	{
		return new Object[][]  {{"gyug","78678"},{"ted","4354"},{"uyr","98654"}};
				
	}
		
	
}
