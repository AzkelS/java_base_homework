package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class TextBoxTests extends TestBase {

    @Test
    void successfulFillFormTest () {

        open("/text-box");
        $("[id=userName]").setValue("Aleksey");
        $("[id=userEmail]").setValue("aleksey@mail.com");
        $("[id=currentAddress]").setValue("first street 1");
        $("[id=permanentAddress]").setValue("second street 2");
        $("[id=submit]").click();

        $("[id=output] [id=name]").shouldHave(text("Aleksey"));
        $("[id=output] [id=email]").shouldHave(text("aleksey@mail.com"));
        $("[id=output] [id=currentAddress]").shouldHave(text("first street 1"));
        $("[id=output] [id=permanentAddress]").shouldHave(text("second street 2"));

    }

    // Заполнение только поля Full Name
    @Test
    void successfulUserNameFormTest () {

        open("/text-box");
        $("[id=userName]").setValue("Aleksey");
        $("[id=submit]").click();

        $("[id=output] [id=name]").shouldHave(text("Aleksey"));
    }

    // Негативный сценарий на поле Email (проверяю на наличие field-error)
    @Test
    void invalidEmailFormTest () {

        open("/text-box");
        $("[id=userEmail]").setValue("aleksey");
        $("[id=submit]").click();

        $("[class='mr-sm-2 field-error form-control']").shouldBe(visible);
    }

}
