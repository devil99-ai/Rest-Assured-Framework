package test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Endpoints.UserEndpoint;
import io.restassured.response.Response;
import payload.User;
import utilities.DataProviders;

public class DDTests {
	public Logger logger=LogManager.getLogger(this.getClass());// for logs
	@Test(priority = 1,dataProvider = "Data",dataProviderClass = DataProviders.class)
	public void TestPostuser(String userID,String Username,String Firstname,String Lastname,String Email,String Password,String Phone) {
		logger.info("******* Creating user *********");
		User userpayload= new User();
		userpayload.setId(Integer.parseInt(userID));
		userpayload.setUsername(Username);
		userpayload.setFirstName(Firstname);
		userpayload.setLastName(Lastname);
		userpayload.setEmail(Email);
		userpayload.setPassword(Password);
		userpayload.setPhone(Phone);
		
		Response response = UserEndpoint.createUser(userpayload);
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		logger.info("******* Created user *********");
	}
	@Test(priority = 2,dataProvider = "usernames",dataProviderClass = DataProviders.class)
	public void TestDeleteuser(String Username) {
		logger.info("******* Deleting user *********");
		Response response = UserEndpoint.deleteUser(Username);
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		logger.info("******* Deleted user *********");
	}
}
