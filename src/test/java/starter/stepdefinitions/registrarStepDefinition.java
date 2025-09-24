package starter.stepdefinitions;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import starter.task.registration.CheckNewAccount;
import starter.task.registration.registerNotRegister;
import starter.task.registration.registerUnsucces;
import starter.task.registration.registerUser;
import starter.ui.Registration.RegisterPage;
import starter.ui.Registration.SummeryPage;

import java.net.URISyntaxException;

public class registrarStepDefinition {
    String nombre = " carlos";
    String apellido = " mesa";
    String edad = "11";
    String country = "Peru";
    String email= "uno@yopmail.com";
    String sexo = "F";
    String dia = "Martes";
    String logo = "image/logo5.jpg";
    String button="//button[@id='save-btn']";

    @Given("{actor} esta en la pagina de inicio de sesion")
    public void PaginaInicioSesion(Actor actor) throws URISyntaxException {

        actor.attemptsTo(
                Open.browserOn(new RegisterPage())

                );
    }
    @When("{actor} send the requires not all information to sign up")
    public void RequiresNotAllInformationSignUp(Actor actor) {
        actor.attemptsTo(
                new registerNotRegister(nombre, apellido, edad,button)
//                new registerNotRegister(nombre, apellido, edad)
//                Enter.theValue(nombre).into("//input[@id='name']"),
//                Enter.theValue(apellido).into("//input[@id='last-name']"),
//                Enter.theValue(edad).into("//input[@id='age']"),
//                Click.on("//button[@id='save-btn']")
        );


    }
    @When("{actor} send the requires information to sign up")
    public void SendRequiresInformationSignUp(Actor actor) throws URISyntaxException {
        actor.attemptsTo(
                new registerUser(nombre, apellido, edad, country, sexo, email, dia, logo)
//                Enter.theValue(nombre).into("//input[@id='name']"),
//                Enter.theValue(apellido).into("//input[@id='last-name']"),
//                Enter.theValue(edad).into("//input[@id='age']"),
//                SelectFromOptions.byVisibleText(country).from("//select[@id='country']"),
//                Click.on("//input[@id='sex-f']"),
//                Enter.theValue(email).into("//input[@id='email']"),
//                Click.on("//input[@id='tuesday']"),
//                Upload.theClasspathResource(logo).to(Target.the("picture").locatedBy("//input[@id='picture']")),
//                Click.on("//button[@id='save-btn']")


        );


    }
    @Then("{actor} should be able to log in unsuccessfully")
    public void should_be_able_to_log_in_unsuccessfully(Actor actor) {
        actor.attemptsTo(
                new registerUnsucces()
//                Ensure.that(Target.the("alert message")
//                                .locatedBy("//div[@role='alert']")).isDisplayed(),
//                Ensure.that(Target.the("alert message")
//                                .locatedBy("//div[@role='alert']")).text().contains("Por favor diligencie todos los campos")
        );
    }

    @Then("{actor} should be able to log in successfully")
    public void ShouldbeAbleLogSuccessfully(Actor actor) {
        actor.attemptsTo(
                Switch.toWindowTitled("Summary"),
                 new CheckNewAccount(nombre, apellido, edad, country, sexo, email, dia)

//                Ensure.that(Target.the("name element")
//                                .locatedBy("//strong[contains(text(), 'Nombre')]/parent::p")).isDisplayed(),
//                Ensure.that(Target.the("name element")
//                                .locatedBy("//strong[contains(text(), 'Nombre')]/parent::p")).text()
//                        .containsIgnoringCase(nombre),
//                Ensure.that(Target.the("last name element")
//                                .locatedBy("//strong[contains(text(), 'Apellido')]/parent::p")).text()
//                        .containsIgnoringCase(apellido),
//                Ensure.that(Target.the("age element")
//                                .locatedBy("//strong[contains(text(),'Edad:')]/parent::p")).text()
//                        .containsIgnoringCase(edad),
//                Ensure.that(Target.the("country element")
//                                .locatedBy("//strong[contains(text(),'País')]/parent::p")).text()
//                        .containsIgnoringCase(country),
//                Ensure.that(Target.the("Sexo")
//                                .locatedBy("//strong[contains(text(),'Sexo')]/parent::p"))
//                        .text().containsIgnoringCase(sexo),
//                Ensure.that(Target.the("email element")
//                                .locatedBy("//strong[contains(text(),'Correo electrónico')]/parent::p"))
//                        .text().containsIgnoringCase(email),
//                Ensure.that(Target.the("Dia")
//                                .locatedBy("//strong[contains(text(),'Días en los que trabaja')]/parent::p")).text()
//                        .containsIgnoringCase(dia)


        );

    }


}

