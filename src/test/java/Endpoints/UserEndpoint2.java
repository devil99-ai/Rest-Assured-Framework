package Endpoints;
import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payload.User;

//This is user enpointclass created for CRUD operations for USER API

public class UserEndpoint2 {
	
	public static ResourceBundle getURL(){
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}
	
	public static Response createUser(User payload){
		String url=	getURL().getString("post_url");
		Response response=given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.when().log().all().body(payload)
		.post(url);
		
		return response;
	}
	
	public static Response readUser(String username){
		String url=	getURL().getString("get_url");
		Response response=given().pathParam("username", username)
		.when().log().all()
		.get(url);
		
		return response;
	}
	public static Response updateUser(String username,User payload){
		String url=	getURL().getString("update_url");
		Response response=given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON).pathParam("username", username)
		.when().body(payload)
		.put(url);
		
		return response;
	}
	
	public static Response deleteUser(String username){
		String url=	getURL().getString("delete_url");
		System.out.println(url);
		Response response=given().pathParam("username", username)
		.when()
		.delete(url);
		
		return response;
	}
	
	
	

}
