package firstpack;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class PayloadFile {

	public static void main(String[] args) throws IOException {
		
								
				RestAssured.baseURI="https://rahulshettyacademy.com";
				
				String response = given().log().all()
				.queryParam("key", "qaclick123")
				.header("Content-Type", "application/json")
				.body(new String(Files.readAllBytes(Paths.get("C:\\Users\\rparisha\\OneDrive - DXC Production\\Desktop\\RestAssured\\Payload.txt"))))
				.when().post("/maps/api/place/add/json")
				.then().log().all().
				assertThat().statusCode(200).body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();	
				
				System.out.println(response);
				
				JsonPath js = new JsonPath(response);
				
				String placeID = js.getString("place_id");
				System.out.println(placeID);

	}
	
	public static String GenerateStringFromResource(String path) throws IOException {
		
	    return new String(Files.readAllBytes(Paths.get("C:\\Users\\rparisha\\OneDrive - DXC Production\\Desktop\\RestAssured\\Payload.txt")));



	}

}
