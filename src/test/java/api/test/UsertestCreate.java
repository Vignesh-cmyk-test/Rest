package api.test;
import static io.restassured.RestAssured.*;           // for given(), when(), then()
import static io.restassured.matcher.RestAssuredMatchers.*; 
import static org.hamcrest.Matchers.*;                // for assertions like equalTo()

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payload.Userpayload;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;               // RestAssured's own ContentType (not Apache one)
import io.restassured.response.Response;  

public class UsertestCreate {
	
	static Faker faker;
	static Userpayload payload;
	
	@BeforeTest
	public static void setupdata () {
		
		faker = new Faker();
        payload = new Userpayload();
        
		payload.setId(faker.idNumber().hashCode());
		payload.setUsername(faker.name().username());
		payload.setFirstName(faker.name().firstName());
		payload.setLastName(faker.name().lastName());
		payload.setEmail(faker.internet().safeEmailAddress());
		payload.setPassword(faker.internet().password());
		payload.setPhone(faker.phoneNumber().cellPhone());
		payload.setUserStatus(faker.equals(0));

	}
	
	@Test
	public static void postuser(ITestContext context) {
		
		Response response = UserEndpoints.createUser(payload);
		JSONObject data = new JSONObject(response.asString());
		
		
		for(int i=0; i<data.getJSONArray("-d").length();i++) {
			
			String username = data.getJSONArray("-d").getJSONObject(i).get("username").toString();
			System.out.println(username);
			
			 // ✅ Store username in TestNG context
	        context.setAttribute("username", username);
			
		}
		
	}
	

  }
