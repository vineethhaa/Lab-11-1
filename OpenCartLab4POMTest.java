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

public class OpenCartLab4POMTest {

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
    public void labDemo4ValidationFlow() {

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
                "Mac heading verification failed"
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

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        OpenCartLocators.searchBox
                )
        ).clear();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        OpenCartLocators.searchBox
                )
        ).sendKeys("Mobile");

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        OpenCartLocators.searchButton
                )
        ).click();

        wait.until(
                ExpectedConditions.urlContains("search")
        );

        String searchValue = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        OpenCartLocators.searchBox
                )
        ).getAttribute("value");

        Assertions.assertEquals(
                "Mobile",
                searchValue,
                "Search value is not Mobile"
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        OpenCartLocators.searchBox
                )
        ).clear();

        String clearedValue = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        OpenCartLocators.searchBox
                )
        ).getAttribute("value");

        Assertions.assertEquals(
                "",
                clearedValue,
                "Search box was not cleared"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        OpenCartLocators.descriptionCheckbox
                )
        ).click();

        boolean selected = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        OpenCartLocators.descriptionCheckbox
                )
        ).isSelected();

        Assertions.assertTrue(
                selected,
                "Description checkbox was not selected"
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        OpenCartLocators.searchBox
                )
        ).sendKeys("Monitors");

        String monitorsValue = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        OpenCartLocators.searchBox
                )
        ).getAttribute("value");

        Assertions.assertEquals(
                "Monitors",
                monitorsValue,
                "Search value was not changed to Monitors"
        );
    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}