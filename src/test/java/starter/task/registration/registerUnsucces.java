package starter.task.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;
import starter.ui.Registration.unSuccessPage;

public class registerUnsucces implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Ensure.that(unSuccessPage.LABEL_ERROR).isDisplayed(),
                Ensure.that(unSuccessPage.LABEL_MESSAGE_ERROR).text().contains("Por favor diligencie todos los campos")

        );



    }
}
//  Ensure.that(net.serenitybdd.screenplay.targets.Target.the("alert message")
//                                .locatedBy("//div[@role='alert']")).isDisplayed(),
//                Ensure.that(net.serenitybdd.screenplay.targets.Target.the("alert message")
//                                .locatedBy("//div[@role='alert']")).text().contains("Por favor diligencie todos los campos")
