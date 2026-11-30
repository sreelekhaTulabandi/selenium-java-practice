package groups;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

/** Demonstrates tagging tests so suites can select smoke or regression coverage. */
public class TestGroupExamples extends BaseTest {
    @Test(groups = {"smoke"})
    public void homePageHasExpectedHeading() {
        getDriver().get("https://the-internet.herokuapp.com/");
        Assert.assertEquals(getDriver().findElement(By.tagName("h1")).getText(), "Welcome to the-internet");
    }

    @Test(groups = {"regression"})
    public void loginPageExposesExpectedFormFields() {
        getDriver().get("https://the-internet.herokuapp.com/login");
        Assert.assertTrue(getDriver().findElement(By.id("username")).isDisplayed());
        Assert.assertTrue(getDriver().findElement(By.id("password")).isDisplayed());
    }
}
