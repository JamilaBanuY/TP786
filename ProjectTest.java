package com.ninza.hrm.projectTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.api.baseClass.BaseApiClass;
import com.ninza.hrm.api.baseClass.BaseClass;
import com.ninza.hrm.api.generic.utility.DataBaseUtility;
import com.ninza.hrm.constants.endpoints.IEndPoints;
import com.ninza.hrm.objectrepoUtility.ProjectPage;

import static io.restassured.RestAssured.*;

public class ProjectTest extends BaseClass{
	public static String ProId;
	public static String pro="S"+jlib.getRandonNumber();
@Test
public void createProject() throws Throwable
{
 
	ProjectPage p=new ProjectPage(driver);
	p.addProject(pro, "ABC", 0);
	
	Thread.sleep(4000);
	ProId = driver.findElement(By.xpath("//td[text()='"+pro+"']/preceding-sibling::td")).getText();
}
}
 class Project extends BaseApiClass
 {
	@Test
	public void getProject()
	{
		given()
		.spec(specObj)
		.pathParam("projectId", ProjectTest.ProId)
		.when()
		.get(IEndPoints.Get_Proj)
		.then()
		.log().all();
	}
 }
 class Pro
 {
	 @Test
	 public void validateDataInDB() throws Throwable
	 {
		 DataBaseUtility dlib=new DataBaseUtility();
		 dlib.getDbConnection();
			boolean flag = dlib.executeQueryVerifyAndGetData("select * from project", 4, ProjectTest.pro);
			Assert.assertTrue(flag, "project in db not verified");
			dlib.closeDbConnection();
	 }
 }