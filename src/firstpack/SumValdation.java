package firstpack;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.payload;
import io.restassured.path.json.JsonPath;

public class SumValdation {

	
	@Test
	public void SumOfCourse() 
	{
		
		//System.out.println("Verify if Sum of all Course prices matches with Purchase Amount");
		JsonPath js = new JsonPath(payload.CoursePrice());
		int count = js.getInt("courses.size()");
		int sum=0;
		
		for (int i=0;i<count;i++)
		{
			
			int Price = js.get("courses["+i+"].price");
			int Copies = js.get("courses["+i+"].copies");
			
			int TotalAmount = Price*Copies;
			System.out.println(TotalAmount);
			sum=sum+TotalAmount;											
	    }
		
		System.out.println(sum);
		int sumamount = js.getInt("dashboard.purchaseAmount");
		Assert.assertEquals(sum, sumamount);
		
		
	}
	
	
}
