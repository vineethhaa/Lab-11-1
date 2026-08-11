package tests;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenCartLab3POMTest {

    WebDriver driver;
    WebDriverWait wait;

    String url = "https://tutorialsninja.com/demo/";

    @BeforeEach
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

        driver.get(url);
    }

    @Test
    public void labDemo3BasicFlow() {

        Assertions.assertFalse(
                driver.getTitle().isEmpty(),
                "Page title should not be empty"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        OpenCartLocators.desktops
                )
        ).click();

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        OpenCartLocators.mac
                )
        ).click();

        String heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        OpenCartLocators.heading
                )
        ).getText();

        Assertions.assertEquals(
                "Mac",
                heading,
                "Mac heading is not displayed"
        );

        Select sort = new Select(
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                OpenCartLocators.sortDropdown
                        )
                )
        );

        sort.selectByVisibleText("Name (A - Z)");

        Assertions.assertEquals(
                "Name (A - Z)",
                sort.getFirstSelectedOption().getText(),
                "Sorting was not changed"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        OpenCartLocators.addToCart
                )
        ).click();

        String cart = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        OpenCartLocators.cartTotal
                )
        ).getText();

        Assertions.assertTrue(
                cart.contains("item(s)"),
                "Product was not added to cart"
        );
    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}