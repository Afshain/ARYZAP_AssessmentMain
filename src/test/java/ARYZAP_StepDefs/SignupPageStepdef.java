package ARYZAP_StepDefs;

import ARYZAP_Pages.SignupPageClass;
import Utilities.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Utilities.BaseClass.driver;

public class SignupPageStepdef {

    @Given("the user is on the ARYZAP homepage clicks the Create an Account button")
    public void theUserIsOnTheARYZAPHomepageClicksTheCreateAnAccountButton() throws InterruptedException {
        Thread.sleep(10000);
        SignupPageClass.ClickOnCreateAccount();
    }

    @When("the user enters a unique email address on the Sign Up page")
    public void theUserEntersAUniqueEmailAddressOnTheSignUpPage() throws InterruptedException {
        String RandomEmail = RandomStringUtils.randomAlphabetic(5);
        String username = RandomEmail + "@gmail.com";
        SignupPageClass.EnterEmail(username);
    }

    @And("the user enters a valid password into the password field")
    public void theUserEntersAValidPasswordIntoThePasswordField() throws InterruptedException {
        SignupPageClass.EnterSetPassword("SecureP@ss123");
        Thread.sleep(5000);
    }

    @And("the user selects the age and gender")
    public void theUserSelectsTheAgeAndGender() {
        SignupPageClass.selectGndrandage();
    }

    @And("the user selects the genere")
    public void theUserSelectsTheGenere() throws InterruptedException {
        SignupPageClass.selectgenere();
        boolean isSignupSuccessful = SignupPageClass.isSignupSuccessful();
        Assert.assertTrue("Signup was not successful", isSignupSuccessful);
    }

    @Then("Play a video from the currnet page")
    public void playAVideoFromTheCurrnetPage() throws InterruptedException {
        SignupPageClass.playvideo();
        boolean isVideoPlaying = SignupPageClass.isVideoPlaying();
        Assert.assertTrue("Video is not playing", isVideoPlaying);
    }
}
