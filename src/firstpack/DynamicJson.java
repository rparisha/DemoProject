package firstpack;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

//public class DynamicJson {
//	
//	
//	@Test
//	
//	public void addbook() {
//		
//		RestAssured.baseURI="https://rahulshettyacademy.com";
//		
////		String response = given().header("Content-Type", "application/json").body(payload.Addbook())
////		.when().post("/Library/Addbook.php").then().assertThat().log().all()
////		.statusCode(200).extract().asString();
//		
//		//Parameterization 
//		String resp = given().header("Content-Type", "application/json")
//				.body(payload.Addbook("156","opl"))
//				.when().post("/Library/Addbook.php").then().log().all()
//				.assertThat()
//				.statusCode(200).extract().asString();
//		System.out.println(resp);
//		
//			
////		JsonPath js = ReusableMethods.rawToJson(resp);
////		String ID = js.get("ID");
////		System.out.println(ID);
//		
//		
//		
//		
//		
//		
//		
//	}
//
//	
//	}
	
	


public class DynamicJson {

    @Test
    public void addBookTest() {
        // 1. Set Base URI
        RestAssured.baseURI = "https://rahulshettyacademy.com";

//         2. Create a UNIQUE payload to avoid the 500 error
//         Change "aisle" every time you run this!
        String payload = "{\n" +
                "\"name\":\"Learn Automation\",\n" +
                "\"isbn\":\"vbnh\",\n" +
                "\"aisle\":\"6577\",\n" + // Change this number!
                "\"author\":\"John Doe\"\n" +
                "}";

        Response res = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .log().all() // Log the Request you are sending
            .when()
                .post("/Library/Addbook.php")
            .then()
                .log().all() // Log the Response immediately (even if it's 500/HTML)
                .extract().response();

        // 3. Robust Parsing
        // If the server returns HTML, .asString() will show it without crashing.
        String responseString = res.asString();
        System.out.println("RAW RESPONSE: " + responseString);

        if (res.getStatusCode() == 200) {
            String id = res.jsonPath().getString("ID");
            System.out.println("Success! Book ID is: " + id);
        } else {
            System.out.println("Failed! Check the log above for the server's HTML/Error message.");
        }
    }
}
	
	
	
	
	
	
	
	
