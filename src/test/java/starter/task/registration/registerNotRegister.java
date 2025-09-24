package starter.task.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.actions.Upload;
import starter.ui.Registration.RegisterForm;

public class registerNotRegister implements Task {
    private final String nombre;
    private final String apellido ;
    private final String edad;
    private final String button;

    public registerNotRegister (String nombre, String apellido, String edad,String button){
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.button = button;

    }
        @Override
        public <T extends Actor> void performAs(T actor) {

                actor.attemptsTo(

                        Enter.theValue(nombre).into(RegisterForm.NAME),
                        Enter.theValue(apellido).into(RegisterForm.LASTNAME),
                        Enter.theValue(edad).into(RegisterForm.AGE),
                        Click.on(RegisterForm.SAVE_BUTTON)

                );

    }
}
