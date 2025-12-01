package authTest;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class BearerTokenTest {
@Test
public void sampletest()
//get btoken from ninja >settings which is provide by developer
{given().auth().oauth2("eBg6Vs9YsyvTb3Ep6RRUDX9iva0YuKKQfv0EThOoxuBlV9AQ7EGG9Npamb0NdZ2KYb2nYDze19xoQFt8xVGz8GhpK56fijVryDMM5kg2vwcVqNN7j63sKi8kuVsDyAKCOQyfXEiJIztNCJRK2OlqZKuoneeqFYqEvq4_vQlZjwmSJcOltcb4q_DqYrijHJ4L3bMxlXPGODmvaKyKs2_8Zr_ZJT17CGSkVqnE2pYv3SGfuEWe3laweaA")
.log().all()
.when()
.get("http://49.249.28.218:8091/projects")
.then().log().all();

	
	}
}
