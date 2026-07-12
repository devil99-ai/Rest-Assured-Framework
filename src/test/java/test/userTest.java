package test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import Endpoints.UserEndpoint;
import Endpoints.UserEndpoint2;
import io.restassured.response.Response;
import payload.User;

public class userTest {
	Faker faker;
	User userPayload; 
	public Logger logger;// for logs
	@BeforeClass
	public void setupData() {
		faker= new Faker();
		userPayload=new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		//logs
		logger=LogManager.getLogger(this.getClass());
		
		
		
	}
	@Test(priority = 1)
	public void testPostUser() {
		logger.info("******* Creating user *********");
		Response response= UserEndpoint2.createUser(userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200,"POST request executed successfully");
		logger.info("******* User created ********");
	}
	@Test(priority = 2)
	public void testGetUser() {
		logger.info("******* Reading user info ********");
		String username=this.userPayload.getUsername();
		System.out.println(username);
		Response response= UserEndpoint2.readUser(username);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200,"Get request executed successfully");
		logger.info("******* received user info ********");
		
	}
	@Test(priority = 3)
	public void testUpdateUser() {
		logger.info("****** updating user info ********");
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setLastName(faker.name().lastName());

		logger.info("****** updated user info ********");
		Response response = UserEndpoint2.updateUser(this.userPayload.getUsername(), userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200,"Update request executed successfully");
		System.out.println("testing get user again");
		Response res = UserEndpoint2.readUser(this.userPayload.getUsername());
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200,"Update request executed successfully");

		logger.info("******validated updated user info ********");
		
		
		
	}
	@Test(priority = 4)
	public void testDeleteUserByName() {

		logger.info("****** deleting user ********");
		Response response = UserEndpoint2.deleteUser(this.userPayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200,"Update request executed successfully");

		logger.info("****** user deleted ********");
		
		
	}

}
