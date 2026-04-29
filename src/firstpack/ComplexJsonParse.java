package firstpack;

import files.payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
		
		
		JsonPath js = new JsonPath(payload.CoursePrice());
	
		int count = js.getInt("courses.size()");
		System.out.println(count);
		
		int PurchaseAmount = js.getInt("dashboard.purchaseAmount");
		System.out.println(PurchaseAmount);
		
		String Title = js.getString("courses[0].title");
		System.out.println(Title);
		
	
		for (int i=0;i<count;i++) {
			
			String CourseTitle = js.get("courses["+i+"].title");
			System.out.println(CourseTitle);
			String Price = js.get("courses["+i+"].price").toString();
			System.out.println(Price);
			
			
		}

		System.out.println("Print no of copies sold by RPA Course");
		for (int i=0;i<count;i++)
		{
			
			String CourseTitle = js.get("courses["+i+"].title");
			if(CourseTitle.equalsIgnoreCase("RPA"))
			{
				String Copies = js.get("courses["+i+"].copies").toString();
				System.out.println(Copies);
				break;
			}
			
		}
		
		
	}
}
