package api.test;

import org.json.JSONObject;
import org.testng.ITestContext;

import api.endpoints.UserEndpoints;
import io.restassured.response.Response;

public class Usertestget {
	
	public static void getuser(ITestContext Context) {
		
		String username = (String)Context.getAttribute("username");
		
		Response response = UserEndpoints.getuser();
		
		JSONObject jso = new JSONObject(response.asString());
		
		String usernam = jso.getJSONObject(username).get("username").toString();
		
		if(usernam.equals(username)) {
			System.out.println("Get response is successful");
		}else {
			System.out.println("Name varies");
		}
	   }

    }
