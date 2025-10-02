package app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class AnimalsCage {

    private final Animal animal;
    private final Timer timer;

    @Autowired
    public AnimalsCage(@Qualifier("dogBean") Animal animal, Timer timer) {
        this.animal = animal;
        this.timer = timer;
    }

    public void sound() {
        animal.say();
    }

    public void showElapsedTime() {
        System.out.println("Time: " + timer.getTime());
    }

    public Timer getTimer() {
        return timer;
    }
}