package pobedaAero;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class MainPage {
    WebDriver driver;

    By logo = By.cssSelector("[alt=\"«Авиакомпания «Победа», Группа «Аэрофлот»\"]");

    By infoMenu = By.xpath("//a[text()=\"Информация\"]");


    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public String checkActualTitle() {
        return driver.getTitle();
    }

    public boolean logoIsDisplayed() {
        return driver.findElement(logo).isDisplayed();
    }

    public void hoverInfoMenu() {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(infoMenu)).perform();
    }
}
