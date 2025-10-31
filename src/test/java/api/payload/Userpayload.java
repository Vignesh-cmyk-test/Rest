package api.payload;
import static io.restassured.RestAssured.*;           // for given(), when(), then()
import static io.restassured.matcher.RestAssuredMatchers.*; 
import static org.hamcrest.Matchers.*;                // for assertions like equalTo()

import io.restassured.RestAssured;
import io.restassured.http.ContentType;               // RestAssured's own ContentType (not Apache one)
import io.restassured.response.Response;   

public class Userpayload {
	
	/*
	 * [
  {
    "id": 0,
    "username": "string",
    "firstName": "string",
    "lastName": "string",
    "email": "string",
    "password": "string",
    "phone": "string",
    "userStatus": 0
  }
]
	 */
	
	int id;
	String username;
	String firstName;
	String lastName;
	String email;
	String password;
	String phone;
	boolean userStatus;
	
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public boolean isUserStatus() {
		return userStatus;
	}

	public void setUserStatus(boolean userStatus) {
		this.userStatus = userStatus;
	}


}
