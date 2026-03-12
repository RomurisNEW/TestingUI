package pobedaAero;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HowerMenu {
    WebDriver driver;

    public HowerMenu(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "[href=\"/information#flight\"]")
    WebElement headerPreparation;

    @FindBy(css = "[href=\"/information#useful\"]")
    WebElement usefulInformation;

    @FindBy(css = "[href=\"/information#company\"]")
    WebElement infoCompany;

    public boolean infoHoverIsDisplayed(){
        return headerPreparation.isDisplayed()
                && usefulInformation.isDisplayed()
                && infoCompany.isDisplayed();
    }
}
