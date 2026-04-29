package firstpack;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import java.io.File;

public class BugTest {

	public static void main(String[] args) {
				
		RestAssured.baseURI="https://ranjithparsha.atlassian.net/";
		
		Response response = given().log().all()
		.header("Content-Type", "application/json")
		.header("Authorization","Basic cmFuaml0aHBhcnNoYUBnbWFpbC5jb206QVRBVFQzeEZmR0YwbEFjVWFCU0NlZEh5Zlh4UEVfTXZoeXI2VlpYZDdZdHpuRGJSNmNfQmFoVEJ4LXNjeW1pUC1RZ0pGSWJOeUZPMHYtVGluOXRoV25FSVcxZWttaE5ldmlmVldESy0wbnNSUnpIZlR0YkJ1blRtYndieFY2MHluTUZJRTM5d3dCeFJldk1GOFR2c25fVk44NW1RbGlrQkF4VGZxR1d5bHRmOFpzWnM0R18wN1d3PTQ2NzUxNzQw")
		.body("{\r\n"
				+ "    \"fields\": {\r\n"
				+ "       \"project\":\r\n"
				+ "       {\r\n"
				+ "          \"key\": \"SCRUM\"\r\n"
				+ "       },\r\n"
				+ "       \"summary\": \"Newly created buttons are not working\",\r\n"
				+ "       \"issuetype\": {\r\n"
				+ "          \"name\": \"Bug\"\r\n"
				+ "       }\r\n"
				+ "   }\r\n"
				+ "}")
		.when()
		.post("/rest/api/2/issue/")
		.then().log().all()
		.assertThat().statusCode(201)
		.extract().response();
		
		if (response.getStatusCode()== 201) 
		{
		    String id = response.jsonPath().getString("id");
		    System.out.println("Success ID: " +id);
		} 
		else 
		{
		    System.out.println("Failed with status " +response.getStatusCode());
		    System.out.println("Actual response: " +response.toString());
		}
		
		//Attachments
		String id = response.jsonPath().getString("id");
		given().log().all()
		.pathParam("key", id)
		.header("Authorization","Basic cmFuaml0aHBhcnNoYUBnbWFpbC5jb206QVRBVFQzeEZmR0YwbEFjVWFCU0NlZEh5Zlh4UEVfTXZoeXI2VlpYZDdZdHpuRGJSNmNfQmFoVEJ4LXNjeW1pUC1RZ0pGSWJOeUZPMHYtVGluOXRoV25FSVcxZWttaE5ldmlmVldESy0wbnNSUnpIZlR0YkJ1blRtYndieFY2MHluTUZJRTM5d3dCeFJldk1GOFR2c25fVk44NW1RbGlrQkF4VGZxR1d5bHRmOFpzWnM0R18wN1d3PTQ2NzUxNzQw")
		.header("X-Atlassian-Token", "no-check")
		.multiPart("file",new File("C:/Users/rparisha/OneDrive - DXC Production/Pictures/Screenshots/Screenshot (1).png"))
		.when()
		.post("/rest/api/3/issue/{key}/attachments")
		.then().log().all()
		.assertThat().statusCode(200).extract().response();
		
		

	}
	
}


