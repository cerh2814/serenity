package starter.ui.Registration;


import net.serenitybdd.screenplay.targets.Target;

public class unSuccessPage {
    public static Target LABEL_ERROR = Target.the("lABEL ERROR")
            .locatedBy("//div[@role='alert']");
    public static Target LABEL_MESSAGE_ERROR = Target.the("lABEL MESSAGE ERROR")
            .locatedBy("//div[@role='alert']").containingText("Por favor diligencie todos los campos");
}


//  Ensure.that(net.serenitybdd.screenplay.targets.Target.the("alert message")
//                                .locatedBy("//div[@role='alert']")).isDisplayed(),
//                Ensure.that(net.serenitybdd.screenplay.targets.Target.the("alert message")
//                                .locatedBy("//div[@role='alert']")).text().contains("Por favor diligencie todos los campos")
