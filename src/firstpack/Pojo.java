package firstpack;

import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import Pojo.Api;
import Pojo.GetCourses;
import Pojo.WebAutomation;

public class Pojo {
	
		public static void main(String[] args) {
			
			String [] CourseList = {"Selenium Web Driver","Cypress","Protractor"};
			
			String response =given().log().all()
			.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
			.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
			.formParam("grant_type", "client_credentials")
			.formParam("scope", "trust")
			.when()
			.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
			.asString();
			
			JsonPath js = new JsonPath(response);
			
			String accessToken= js.get("access_token");
			System.out.println(accessToken);
			

			GetCourses gc = given().log().all()
					.queryParam("access_token", accessToken)
					.when()
					.get("http://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourses.class);
					
					System.out.println(gc);
					
					System.out.println(gc.getInstructor());
					System.out.println(gc.getLinkedIn());
					System.out.println(gc.getCourses().getApi().get(1).getCourseTitle());
					
					System.out.println("Courses Object: " + gc.getCourses());
					// If the above is not null, check the list specifically:
					System.out.println("Web List: " + gc.getCourses().getWebAutomation().get(1).getCourseTitle()); 
					
					
					//System.out.println(gc.getCourses().getWebautomation().get(0).getPrice());
					
					
					List<Api> ApiCourses = gc.getCourses().getApi();
					for(int i=0; i<ApiCourses.size(); i++)
					{
						if(ApiCourses.get(i).getCourseTitle() != null && ApiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing"));
						{
							System.out.println(ApiCourses.get(i).getPrice());
						
						}
					}
					
					//Get the course names of WebAutomation
					
					ArrayList<String> a = new ArrayList<String> (); 
					
					List<WebAutomation> w = gc.getCourses().getWebAutomation();
					for(int i=0;i<w.size();i++ )
					{
						a.add(w.get(i).getCourseTitle());
						
					}
					System.out.println(w);
					List<String> expectedArray = Arrays.asList(CourseList);
					
					Assert.assertTrue(a.equals(expectedArray));
					
					
					
					
					
					
					
							
		
		}

	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


