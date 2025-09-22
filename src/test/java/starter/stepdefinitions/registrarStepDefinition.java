package starter.stepdefinitions;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.questions.SelectOptions;

public class registrarStepDefinition {

    @Given("{actor} esta en la pagina de inicio de sesion")
    public void Pagina_Inicio_Sesion(Actor actor) {
        actor.attemptsTo(
                Open.url("http://127.0.0.1:5500/register.html"),
                Enter.theValue("carlos").into("//input[@id='name']"),
                Enter.theValue("12345").into("//input[@id='last-name']"),
                Enter.theValue("11").into("//input[@id='age']"),
                SelectFromOptions.byVisibleText("Peru").from("//select[@id='country']"),
                Click.on("//input[@id='sex-f']"),
                Enter.theValue("uno@yopmail.com").into("//input[@id='email']"),
                Click.on("//input[@id='tuesday']"),
                Click.on("//button[@id='save-btn']")

                );
    }

}
