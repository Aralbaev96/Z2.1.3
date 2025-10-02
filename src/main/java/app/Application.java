package app;

import app.config.AppConfig;
import app.model.AnimalsCage;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        AnimalsCage cage = context.getBean(AnimalsCage.class);

        cage.sound();
        cage.showElapsedTime();

        context.close();
    }
}
