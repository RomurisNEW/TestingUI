package selenidePobedaAero;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class HowerMenuSelenide {

    SelenideElement headerPreparation = $("[href=\"/information#flight\"]");
    SelenideElement usefulInformation = $("[href=\"/information#useful\"]");
    SelenideElement infoCompany = $("[href=\"/information#company\"]");

    public void infoHoverIsVisible(){
        headerPreparation.shouldBe(Condition.visible);
        usefulInformation.shouldBe(Condition.visible);
        infoCompany.shouldBe(Condition.visible);
    }


//    WebDriver driver;
//
//    public HowerMenu(WebDriver driver) {
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//    }
//
//    @FindBy(css = "[href=\"/information#flight\"]")
//    WebElement headerPreparation;
//
//    @FindBy(css = "[href=\"/information#useful\"]")
//    WebElement usefulInformation;
//
//    @FindBy(css = "[href=\"/information#company\"]")
//    WebElement infoCompany;
//
//    public boolean infoHoverIsDisplayed(){
//        return headerPreparation.isDisplayed()
//                && usefulInformation.isDisplayed()
//                && infoCompany.isDisplayed();
//    }
}
