package starter.task.registration;

import io.cucumber.java.af.En;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import starter.ui.Registration.SummeryPage;

public class CheckNewAccount implements Task {
    private final String nombre;
    private final String apellido;
    private final String edad;
    private final String country;
    private final String sexo;
    private final String email;
    private final String dia;

    public CheckNewAccount(String nombre,String apellido,String edad, String country,String sexo, String email,String dia) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.country = country;
        this.sexo = sexo;
        this.email = email;
        this.dia = dia;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(

    Switch.toWindowTitled("Summary"),
         Ensure.that(SummeryPage.LABEL_NAME).isDisplayed(),
                Ensure.that(SummeryPage.LABEL_NAME).text()
                        .containsIgnoringCase(nombre),
         Ensure.that(SummeryPage.LABEL_LASTNAME).isDisplayed(),
                Ensure.that(SummeryPage.LABEL_LASTNAME).text()
                        .containsIgnoringCase(apellido),
         Ensure.that(SummeryPage.LABEL_AGE).isDisplayed(),
                Ensure.that(SummeryPage.LABEL_AGE).text()
                        .containsIgnoringCase(edad),
         Ensure.that(SummeryPage.LABEL_COUNTRY).isDisplayed(),
                Ensure.that(SummeryPage.LABEL_COUNTRY).text()
                        .containsIgnoringCase(country),
         Ensure.that(SummeryPage.LABEL_SEXO).isDisplayed(),
                Ensure.that(SummeryPage.LABEL_SEXO).text()
                        .containsIgnoringCase(sexo),
         Ensure.that(SummeryPage.LABEL_EMAIL).isDisplayed(),
               Ensure.that(SummeryPage.LABEL_EMAIL).text()
                       .containsIgnoringCase(email),
         Ensure.that(SummeryPage.LABEL_DIA).isDisplayed(),
                Ensure.that(SummeryPage.LABEL_DIA).text()
                        .containsIgnoringCase(dia)

//                Ensure.that(Target.the("Dia")
//                        .locatedBy("//strong[contains(text(),'Días en los que trabaja')]/parent::p")).text()
//                        .containsIgnoringCase(dia)
        );
    }

}
