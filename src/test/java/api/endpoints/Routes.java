package api.endpoints;
import static io.restassured.RestAssured.*;           // for given(), when(), then()
import static io.restassured.matcher.RestAssuredMatchers.*; 
import static org.hamcrest.Matchers.*;                // for assertions like equalTo()

import io.restassured.RestAssured;
import io.restassured.http.ContentType;               // RestAssured's own ContentType (not Apache one)
import io.restassured.response.Response;   
/*
 * Pet store endpoints
 * 
 * Create/Post - https://petstore.swagger.io/v2/user/createWithList
 * Get request - https://petstore.swagger.io/v2/user/{Username}
 * put Request - https://petstore.swagger.io/v2/user/{Username}
 * Del Request - https://petstore.swagger.io/v2/user/{Username}
 * 
 */
//Git made changes

public class Routes {
	
	public static String baseURL = "https://petstore.swagger.io/v2/user";
	public static String postURL = baseURL+"/createWithList";
	public static String getURL =  baseURL+"/{Username}";
	public static String putURL =  baseURL+"/{Username}";
	public static String delURL =  baseURL+"/{Username}";

} 
