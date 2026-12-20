package Validations;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import org.testng.Assert;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static  io.restassured.RestAssured.*;

public class script {
	@Test
	public void GetData() {
		Response resp= given().contentType(ContentType.JSON).
		when().get("https://ifsc.razorpay.com/HDFc0000001");
		resp.then().log().all();

        // 1. Status code validation
        resp.then().statusCode(200);

        // 2. Response time validation
        resp.then().time(lessThan(3000L));

        // 3. Content type validation
        resp.then().contentType("application/json");

      

        // 5. Equal validation
        resp.then().body("BANK",equalTo("HDFC Bank"));

        // 6. Contains validation
        resp.then().body("ADDRESS",
                containsString("MUMBAI"));

       

        // 8. Null validation
        resp.then().body("SWIFT", notNullValue());

        // 9. Boolean validation
        resp.then().body("NEFT", equalTo(true));

      

        // 11. Field existence validation
        resp.then().body("$", hasKey("ADDRESS"));

      

        // 14. Response body not empty
        Assert.assertFalse(resp.getBody().asString().isEmpty());

      
	}

}
