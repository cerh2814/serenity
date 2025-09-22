package starter.stepdefinitions;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.questions.SelectOptions;
import net.serenitybdd.screenplay.targets.Target;

import java.net.URISyntaxException;

public class registrarStepDefinition {

    @Given("{actor} esta en la pagina de inicio de sesion")
    public void Pagina_Inicio_Sesion(Actor actor) throws URISyntaxException {
        actor.attemptsTo(
                Open.url("http://127.0.0.1:5500/register.html"),
                Enter.theValue("carlos").into("//input[@id='name']"),
                Enter.theValue("12345").into("//input[@id='last-name']"),
                Enter.theValue("11").into("//input[@id='age']"),
                SelectFromOptions.byVisibleText("Peru").from("//select[@id='country']"),
                Click.on("//input[@id='sex-f']"),
                Enter.theValue("uno@yopmail.com").into("//input[@id='email']"),
                Click.on("//input[@id='tuesday']"),
               Upload.theClasspathResource("image/logo5.jpg").to(Target.the("picture").locatedBy("//input[@id='picture']")),
                Click.on("//button[@id='save-btn']")

                );
    }

}
