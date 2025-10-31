package api.endpoints;

import static io.restassured.RestAssured.*;           // for given(), when(), then()
import static io.restassured.matcher.RestAssuredMatchers.*; 
import static org.hamcrest.Matchers.*;                // for assertions like equalTo()

import io.restassured.RestAssured;
import io.restassured.http.ContentType;               // RestAssured's own ContentType (not Apache one)
import io.restassured.response.Response;              // for storing API responses

import api.payload.Userpayload;   

public class UserEndpoints {
		
		// ✅ Create user (POST)
	    public static Response createUser(Userpayload payload) {

	        Response response = given()
	                .contentType(ContentType.JSON)
	                .accept(ContentType.JSON)
	                .body(payload)
	        .when()
	                .post(Routes.postURL);

	        return response;
	    }
		
	/*	Response response = given()
		                     .contentType(ContentType.JSON)
		                     .accept(ContentType.JSON)
		                     .body(payload)
		 
	                     	when()
		                    .post(Routes.postURL);
		
		return response;
	
	}*/
	
	public static Response getuser() {
		
	
		Response response = // given()			                       
			             	when()
				             .get(Routes.getURL);
				  
		return response;
		
	
	 }

 }
