package starter.ui.Registration;

import net.serenitybdd.screenplay.targets.Target;

public class SummeryPage {

    public static Target LABEL_NAME = Target.the("lABEL NAME")
            .locatedBy("//strong[contains(text(), 'Nombre')]/parent::p");
    public static Target LABEL_LASTNAME = Target.the("lABEL LASTNAME")
            .locatedBy("//strong[contains(text(), 'Apellido')]/parent::p");
    public static Target LABEL_AGE = Target.the("lABEL AGE")
            .locatedBy("//strong[contains(text(),'Edad:')]/parent::p");
    public static Target LABEL_COUNTRY = Target.the("lABEL COUNTRY")
            .locatedBy("//strong[contains(text(),'País')]/parent::p");
    public static Target LABEL_SEXO = Target.the("lABEL SEXO")
            .locatedBy("//strong[contains(text(),'Sexo')]/parent::p");
    public static Target LABEL_EMAIL = Target.the("lABEL EMAIL")
            .locatedBy("//strong[contains(text(),'Correo electrónico')]/parent::p");
    public static Target LABEL_DIA = Target.the("lABEL DIA")
            .locatedBy("//strong[contains(text(),'Días en los que trabaja')]/parent::p");
// Switch.toWindowTitled("Summary"),
//         Ensure.that(Target.the("name element")
//         .locatedBy("//strong[contains(text(), 'Nombre')]/parent::p")).isDisplayed(),
//                Ensure.that(Target.the("name element")
//                        .locatedBy("//strong[contains(text(), 'Nombre')]/parent::p")).text()
//                        .containsIgnoringCase(nombre),
//                Ensure.that(Target.the("last name element")
//                        .locatedBy("//strong[contains(text(), 'Apellido')]/parent::p")).text()
//                        .containsIgnoringCase(apellido),
//                Ensure.that(Target.the("age element")
//                        .locatedBy("//strong[contains(text(),'Edad:')]/parent::p")).text()
//                        .containsIgnoringCase(edad),
//                Ensure.that(Target.the("country element")
//                        .locatedBy("//strong[contains(text(),'País')]/parent::p")).text()
//                        .containsIgnoringCase(country),
//                Ensure.that(Target.the("Sexo")
//                        .locatedBy("//strong[contains(text(),'Sexo')]/parent::p"))
//            .text().containsIgnoringCase(sexo),
//                Ensure.that(Target.the("email element")
//                        .locatedBy("//strong[contains(text(),'Correo electrónico')]/parent::p"))
//            .text().containsIgnoringCase(email),
//                Ensure.that(Target.the("Dia")
//                        .locatedBy("//strong[contains(text(),'Días en los que trabaja')]/parent::p")).text()
//                        .containsIgnoringCase(dia)

}
