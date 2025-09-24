package starter.task.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.actions.Upload;
import net.serenitybdd.screenplay.targets.Target;
import starter.ui.Registration.RegisterForm;

import java.net.URISyntaxException;

public class registerUser implements Task {

    private final String nombre;
    private final String apellido ;
    private final String edad;
    private final String country;
    private final String sexo;
    private final String email;
    private final String dia;
    private final String logo;

    public  registerUser (String nombre, String apellido, String edad, String country,  String sexo,String email, String dia, String logo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.country = country;
        this.email = email;
        this.sexo = sexo;
        this.dia = dia;
        this.logo = logo;

    }



    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            actor.attemptsTo(

                    Enter.theValue(nombre).into(RegisterForm.NAME),
                    Enter.theValue(apellido).into(RegisterForm.LASTNAME),
                    Enter.theValue(edad).into(RegisterForm.AGE),
                    SelectFromOptions.byVisibleText(country).from(RegisterForm.COUNTRY),
                    Click.on(RegisterForm.SELECTSEXO),
                    Enter.theValue(email).into(RegisterForm.EMAIL),
                    Click.on(RegisterForm.DAY),
                    Upload.theClasspathResource(logo).to(RegisterForm.PICTURE),
                    Click.on(RegisterForm.SAVE_BUTTON)

            );
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }


    }
}
