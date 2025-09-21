package starter.stepdefinitions;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;

public class registrarStepDefinition {

    @Given("{actor} esta en la pagina de inicio de sesion")
    public void Pagina_Inicio_Sesion(Actor actor) {
        actor.attemptsTo(
                Open.url("http://127.0.0.1:5500/register.html")

        );
    }

}
