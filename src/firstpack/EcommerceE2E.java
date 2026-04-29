package firstpack;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import Pojo.LoginRequest;
import Pojo.LoginResponse;
import Pojo.OrderDetails;
import Pojo.Orders;

public class EcommerceE2E {
	
	public static void main(String[] args) {
		
		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON)
				.build();
		
		LoginRequest loginrequest = new LoginRequest();
		loginrequest.setUserEmail("ranjithparsha@gmail.com");
	    loginrequest.setUserPassword("Myrspassword@2026");
	    
	    
	    RequestSpecification reqlogin = given().spec(req).body(loginrequest);
	    			      
	    LoginResponse loginresponse = reqlogin.log().all().when().post("/api/ecom/auth/login")
	    	    .then().log().all().extract().response().as(LoginResponse.class);
	    
	    String token = loginresponse.getToken();
	    String userId = loginresponse.getUserId();
	    System.out.println(loginresponse.getMessage());
	    
	    //Add Product
	    
	    RequestSpecification addproductbasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization", token)
	    		.build();
	    
	    RequestSpecification addprodreq =  given().spec(addproductbasereq).param("productName", "qwerty").param("productAddedBy" , userId)
	    .param("productCategory", "Pro-fashion").param("productSubCategory", "T-shirts")
	    .param("productPrice", "4500").param("productDescription", "Zudio")
	    .param("productFor", "Men").multiPart("productImage", new File("C://Users//rparisha//OneDrive - DXC Production//Desktop//img.jpg"));
	    
	   String addprodresponse  = addprodreq.when().post("/api/ecom/product/add-product").then().log().all().extract().response().asString();
	   JsonPath js = new JsonPath(addprodresponse);
	   System.out.println(js);
	   String productId = js.get("productId").toString();
	   
	   
	 //Create order
	   
	   RequestSpecification createorderbasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization", token)
	    		.setContentType(ContentType.JSON).build();
	  
	   
	   OrderDetails orderdetails = new OrderDetails();
	   orderdetails.setCountry("India");
	   orderdetails.setProductOrderedId(productId);
	   
	  List<OrderDetails> orderDetaillist = new ArrayList<OrderDetails>();
	  
	   
	   Orders orders = new Orders();
	   orders.setOrders(orderDetaillist);
	   
	   
	  RequestSpecification createorderreq =  given().spec(createorderbasereq).body(orders);
	  
	  String createorderresponse = createorderreq.when().post("/api/ecom/order/create-order").then()
	  .log().all().extract().response().asString();
	  
	  JsonPath js2 = new JsonPath(createorderresponse);
	  String message = js2.get("message");
	  System.out.println(message);
	  String productOrderId = js2.get("productOrderId[0]");
	  System.out.println(productOrderId);
	  
	  
	  //Delete Order
	  
	  RequestSpecification deleteorderbasereq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization", token)
	    		.setContentType(ContentType.JSON).build();
	  
	  String deletereq = given().spec(deleteorderbasereq).pathParam("productId",productId).when()
			  .delete("/api/ecom/product/delete-product/{productId}").then().log().all()
			  .extract().response().asString();
	  
	  JsonPath js3 = new JsonPath(deletereq);
	  String resmessage = js3.get("message");
	  System.out.println(resmessage);
	  
	
	  
	 
	  
	   
		
		
		
		
		
	}

}
