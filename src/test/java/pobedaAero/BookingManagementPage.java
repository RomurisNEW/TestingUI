package pobedaAero;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookingManagementPage {
    WebDriver driver;

    public BookingManagementPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "[href=\"/services/booking-management\"]")
    WebElement bookingMenu;

    @FindBy(css = "[placeholder=\"Фамилия клиента\"]")
    WebElement lastNameClient;

    @FindBy(css = "[placeholder=\"Номер бронирования или билета\"]")
    WebElement numberBooking;

    @FindBy(xpath = "//button/span[text()=\"Поиск\"]")
    WebElement buttonSearch;

    @FindBy(xpath = "//p/label/wrap")
    WebElement checkBoxAccept;

    @FindBy(css = ".btn_formSearch")
    WebElement buttonOrderSearch;

    @FindBy(css = "[ng-if=\"vm.errorMessage\"][class=\"message_error\"]")
    WebElement messageError;



    public void openBookingPage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", bookingMenu);
        bookingMenu.click();
    }

    public boolean checkFieldsBooking() {
        return lastNameClient.isDisplayed()
                && numberBooking.isDisplayed()
                && buttonSearch.isDisplayed();
    }

    public void setFieldsBookingAndSearch(String lastName, String numberTicket) {
        lastNameClient.click();
        lastNameClient.sendKeys(lastName);
        numberBooking.click();
        numberBooking.sendKeys(numberTicket);
        buttonSearch.click();
    }

    public void switchToNewTab(){
        for (String tab : driver.getWindowHandles()){
            driver.switchTo().window(tab);
        }
    }

    public void searchOrder() {
        checkBoxAccept.click();
        buttonOrderSearch.click();
    }

    public boolean checkMessagerWithError(){
        return messageError.isDisplayed();
    }

}
