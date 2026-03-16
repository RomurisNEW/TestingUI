package selenidePobedaAero;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class MainPageSelenide {

    SelenideElement logo = $("[alt=\"«Авиакомпания «Победа», Группа «Аэрофлот»\"]");

    SelenideElement infoMenu = $x("//a[text()=\"Информация\"]");

    public MainPageSelenide checkActualTitle (String expectedTitle){
        title().equals(expectedTitle);
        return this;
    }

    public MainPageSelenide logoIsVisible(){
        logo.shouldBe(Condition.visible);
        return this;
    }

    public MainPageSelenide hoverInfoMenu(){
        infoMenu.hover();
        return this;
    }
}
