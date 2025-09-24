package starter.ui.Registration;

import net.serenitybdd.screenplay.targets.Target;

public class RegisterForm {

    public static Target NAME = Target.the("name").locatedBy("//input[@id='name']");
    public static Target LASTNAME = Target.the("last name").locatedBy("//input[@id='last-name']");
    public static Target AGE = Target.the("age").locatedBy("//input[@id='age']");
    public static Target COUNTRY = Target.the("country").locatedBy("//select[@id='country']");
    public static Target  SELECTSEXO = Target.the("input sexo").locatedBy("//input[@id='sex-f']");
    public static Target EMAIL = Target.the("email").locatedBy("//input[@id='email']");
    public static Target DAY = Target.the("day").locatedBy("//input[@id='tuesday']");
    public static Target PICTURE = Target.the("picture").locatedBy("//input[@id='picture']");
    public static Target SAVE_BUTTON = Target.the("save button").locatedBy("//button[@id='save-btn']");

}


//Enter.theValue(nombre).into("//input[@id='name']"),
//                    Enter.theValue(apellido).into("//input[@id='last-name']"),
//                    Enter.theValue(edad).into("//input[@id='age']"),
//                    SelectFromOptions.byVisibleText(country).from("//select[@id='country']"),
//                    Click.on("//input[@id='sex-f']"),
//                    Enter.theValue(email).into("//input[@id='email']"),
//                    Click.on("//input[@id='tuesday']"),
//                    Upload.theClasspathResource(logo).to(Target.the("picture").locatedBy("//input[@id='picture']")),
//        Click.on("//button[@id='save-btn']")