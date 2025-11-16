package ARYZAP_Pages;

import Utilities.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Utilities.BaseClass.driver;

public class SignupPageClass{

    private static WebDriver driver = BaseClass.driver;

    public static By login_account_btn = By.xpath("//span[@class='font-size-14 btn newbtn fw-500 text-white']");
    public static By create_account_btn = By.xpath("(//a[@class='text-white fw-bold mt-5'])[1]");
    public static By enter_emial = By.xpath("//input[@id='formEmail']");
    public static By enter_emial_btn = By.xpath("//button[normalize-space()='Get Started' or normalize-space()='Continue']");
    public static By enter_set_password = By.xpath("(//input[@id='formEmail'])[1]");
    public static By enter_cnfm_password = By.xpath("(//input[@id='formEmail'])[2]");
    public static By check_tc = By.xpath("//input[@id='termsCheckbox']");
    public static By enter_nxt_btn = By.xpath("//button[normalize-space()='Next']");
    public static By select_gender = By.xpath("//button[normalize-space()='Male']");
    public static By select_age_grp = By.xpath("//button[normalize-space()='24-34']");
    public static By select_genere1 = By.xpath("//button[normalize-space()='Comedy']");
    public static By select_genere2 = By.xpath("//button[normalize-space()='Drama']");
    public static By select_genere3 = By.xpath("//button[normalize-space()='TV Shows']");
    public static By play_vdo = By.xpath("//img[@alt='Meri Zindagi Hai Tu']");
    public static By play_dramas = By.xpath("//a[contains(text(),'Dramas')]");
    public static By play_dramas_btn = By.xpath("//a[contains(@class, 'btn') and span[text()='Play Now']]");

    public static void ClickOnCreateAccount() throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(login_account_btn).click();
        driver.findElement(create_account_btn).click();
    }

    public static void EnterEmail(String useremail) throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(enter_emial).clear();
        driver.findElement(enter_emial).sendKeys(useremail);
        driver.findElement(enter_emial_btn).click();
        Thread.sleep(5000);
    }

    public static void EnterSetPassword(String password){
        driver.findElement(enter_set_password).clear();
        driver.findElement(enter_set_password).sendKeys(password);
        driver.findElement(enter_cnfm_password).clear();
        driver.findElement(enter_cnfm_password).sendKeys(password);
        driver.findElement(check_tc).click();
        driver.findElement(enter_nxt_btn).click();
    }

    public static void selectGndrandage(){
        driver.findElement(select_gender).click();
        driver.findElement(select_age_grp).click();
        driver.findElement(enter_nxt_btn).click();
    }

    public static void selectgenere() throws InterruptedException {
        driver.findElement(select_genere1).click();
        driver.findElement(select_genere2).click();
        driver.findElement(select_genere3).click();
        driver.findElement(enter_nxt_btn).click();
        Thread.sleep(10000);
    }

    public static void playvideo() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            wait.until(ExpectedConditions.elementToBeClickable(play_dramas)).click();
        } catch (Exception e) {
            System.out.println("Standard click failed for Dramas link. Attempting JS click.");
            WebElement dramasLink = driver.findElement(play_dramas);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", dramasLink);
        }

        wait.until(ExpectedConditions.elementToBeClickable(play_vdo)).click();

        try {
            wait.until(ExpectedConditions.elementToBeClickable(play_dramas_btn)).click();
        } catch (Exception e) {
            System.out.println("Standard click failed for Play button. Attempting JS click.");
            WebElement playButton = driver.findElement(play_dramas_btn);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", playButton);
        }

        System.out.println("Video play sequence initiated successfully.");
        Thread.sleep(10000);
    }

    public static boolean isSignupSuccessful() {
        try {
            driver.findElement(play_dramas);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isVideoPlaying() {
        try {
            String currentUrl = driver.getCurrentUrl();
            return currentUrl.contains("/video/v1/");
        } catch (Exception e) {
            return false;
        }
    }
}
