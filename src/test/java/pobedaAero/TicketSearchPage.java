package pobedaAero;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TicketSearchPage {
    WebDriver driver;

    public TicketSearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "[id=\":Rlama5durm:\"]")
    WebElement fromFlyField;

    @FindBy(css = "[id=\":Rlqma5durm:\"]")
    WebElement toFlyField;

    @FindBy(css = "[id=\":Rlcma5durm:\"]")
    WebElement inputDeparting;

    @FindBy(css = "[id=\":Rtcma5durm:\"]")
    WebElement inputReturning;

    @FindBy(xpath = "//button/span[text()=\"Поиск\"]")
    WebElement buttonSearch;

    @FindBy(css = "div[data-failed=\"true\"] input[placeholder=\"Туда\"]")
    WebElement inputDataFieldError;


    public boolean fieldSelectionIsDisplayed() {
        return fromFlyField.isDisplayed()
                && toFlyField.isDisplayed()
                && inputDeparting.isDisplayed()
                && inputReturning.isDisplayed();
    }

    public void enterFromFly(String city){
        fromFlyField.click();
        fromFlyField.sendKeys(city);
        fromFlyField.sendKeys(Keys.ENTER);
    }

    public void enterToFly(String city){
        toFlyField.click();
        toFlyField.sendKeys(city);
        toFlyField.sendKeys(Keys.ENTER);
    }

    public void clickButtonSearch(){
        buttonSearch.click();
    }

    public boolean inputDepartingIsErrorDisplayed(){
        return inputDataFieldError.isDisplayed();
    }
}
