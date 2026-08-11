package tests;

import org.openqa.selenium.By;

public class OpenCartLocators {

    public static By desktops = By.linkText("Desktops");

    public static By mac = By.partialLinkText("Mac");

    public static By heading = By.cssSelector("h2");

    public static By sortDropdown = By.id("input-sort");

    public static By addToCart =
            By.cssSelector("button[onclick*='cart.add']");

    public static By cartTotal = By.id("cart-total");

    public static By searchBox = By.name("search");

    public static By searchButton =
            By.cssSelector("#search button");

    public static By descriptionCheckbox =
            By.name("description");
}