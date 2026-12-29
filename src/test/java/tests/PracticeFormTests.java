package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class PracticeFormTests extends TestBase {

    @Test
    void successfulFillFormTest () {

        open("/automation-practice-form");
        $("[id=userForm] [id=firstName]").setValue("Aleksey");
        $("[id=userForm] [id=lastName]").setValue("Ivanov");
        $("[id=userForm] [id=userEmail]").setValue("Sobaka@mail.com");
        $("[id=userForm] [name=gender]").selectRadio("Male");
        $("[id=userForm] [id=userNumber]").setValue("9999999999");

        $("[id=userForm] [id=dateOfBirthInput]").click();
        $("[class=react-datepicker__month-select]").selectOption("March");
        $("[class=react-datepicker__year-select]").selectOption("1990");
        $("[class='react-datepicker__day react-datepicker__day--020']").click();

        $("[id=userForm] [id=subjectsInput]").click();
        $("[id=userForm] [id=subjectsInput]").setValue("English").pressEnter();
        $("[id=userForm] [id=hobbies-checkbox-1]").setSelected(true);
        $("[id=userForm] [id=hobbies-checkbox-2]").setSelected(false);
        $("[id=userForm] [id=hobbies-checkbox-3]").setSelected(true);
        $("[id=userForm] [id=uploadPicture]").uploadFromClasspath("sampleFile.jpeg");
        $("[id=userForm] [id=currentAddress]").setValue("Firefox and Opera best friends");
        $("[id=userForm] [id=react-select-3-input]").setValue("Haryana").pressEnter();
        $("[id=userForm] [id=react-select-4-input]").setValue("Karnal").pressEnter();
        $("[id=submit]").click();

        $("[class=modal-body]").shouldHave(text("Aleksey"));
        $("[class=modal-body]").shouldHave(text("Ivanov"));
        $("[class=modal-body]").shouldHave(text("Sobaka@mail.com"));
        $("[class=modal-body]").shouldHave(text("9999999999"));
        $("[class=modal-body]").shouldHave(text("March"));
        $("[class=modal-body]").shouldHave(text("1990"));
        $("[class=modal-body]").shouldHave(text("20"));
        $("[class=modal-body]").shouldHave(text("English"));
        $("[class=modal-body]").shouldHave(text("Sports"));
        $("[class=modal-body]").shouldHave(text("Music"));
        $("[class=modal-body]").shouldHave(text("sampleFile.jpeg"));
        $("[class=modal-body]").shouldHave(text("Firefox and Opera best friends"));
        $("[class=modal-body]").shouldHave(text("Haryana"));
        $("[class=modal-body]").shouldHave(text("Karnal"));

    }

}
