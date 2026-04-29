package oAuth2.O;


import static io.restassured.RestAssured.*;

import io.restassured.path.json.JsonPath;

public class Oauth2 {

	public static void main(String[] args) {
		
		//Get the code from the URL after providing email and Password		
		String url = "https://rahulshettyacademy.com/getCourse.php?code=4%2F0AfrIepBr_weiTl_d1ZmPLaJ7NLgoMWmF2vz2aCJBt7rpo1k_ofFJXLBI8GAcLzRIclPaJA&scope=email+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email+openid&authuser=0&prompt=none";
		
		String partialcode=url.split("code=")[1];
		String code = partialcode.split("&scope=")[0];
		System.out.println(code);
		
		//Get the access token by providing the code from the above step
		String response =given().urlEncodingEnabled(false)
		.queryParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.queryParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.queryParam("redirect_uri", "https://rahulshettyacademy.com/getCourse.php")
		.queryParam("grant_type", "authorization_code")
		.queryParam("code", code)
		.when().log().all()
		.post("https://www.googleapis.com/oauth2/v4/token")
		.then()
		.toString();
		String res = response.toString();
		System.out.println(res);
		
		JsonPath js = new JsonPath(response);
		String access_token =js.get("access_token");
		System.out.println(access_token);
		
		//Hit the actual request by providing the access token		
		String response2 =given()	
		.queryParam("access_token", access_token)
		.when()
		.get("https://rahulshettyacademy.com/getCourse.php").asString();
		System.out.println(response2);
		
		

	}

}
