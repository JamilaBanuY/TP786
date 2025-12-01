package com.ninza.hrm.projectTest;

import static io.restassured.RestAssured.given;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.api.POJOutility.ProjectPojo;
import com.ninza.hrm.api.baseClass.BaseApiClass;
import com.ninza.hrm.api.baseClass.BaseClass;
import com.ninza.hrm.api.generic.utility.DataBaseUtility;
import com.ninza.hrm.constants.endpoints.IEndPoints;
import com.ninza.hrm.objectrepoUtility.HomePage;

import io.restassured.response.Response;

public class Project1Test extends BaseApiClass {
	public static String proName;

	@Test
	public void addProject() {
		proName = "Coconut" + jlib.getRandonNumber();
		ProjectPojo pObj = new ProjectPojo("ABC", proName, "Created", 0);
		Response resp = given().spec(specObj).body(pObj).when().post(IEndPoints.Add_Proj);

		resp.then().assertThat().statusCode(201).spec(respObj).log().all();
	}
}

class ProTest {
	@Test
	public void getProject() throws Throwable {
		DataBaseUtility dlib = new DataBaseUtility();
		dlib.getDbConnection();
		boolean flag = dlib.executeQueryVerifyAndGetData("select * from project", 4, Project1Test.proName);
		Assert.assertTrue(flag, "project in db not verified");
	}
}

class ProValidateTest extends BaseClass {
	@Test
	public void validateProject() {
		HomePage hp = new HomePage(driver);
		hp.getProBtn().click();
		String ProName = driver.findElement(By.xpath("//td[text()='" + Project1Test.proName + "']")).getText();
		Assert.assertEquals(ProName, Project1Test.proName);
	}

}
