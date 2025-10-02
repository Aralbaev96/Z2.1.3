package app.model;

import org.springframework.stereotype.Component;

@Component("catBean")
public class Cat extends Animal {
    @Override
    public void say() {
        System.out.println("Meow!");
    }
}