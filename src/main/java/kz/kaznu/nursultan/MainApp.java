package kz.kaznu.nursultan;

import kz.kaznu.nursultan.Animal.Animal;
import kz.kaznu.nursultan.Animal.Cat;
import kz.kaznu.nursultan.Animal.Dog;
import kz.kaznu.nursultan.Animal.Horse;

public class MainApp {
    public static void main(String[] args) {

        Animal cat = new Cat("Mysya", 15, 10, 5);
        Animal dog = new Dog("Taimas", 30, 20, 15);
        Animal horse = new Horse("Vihr", 50, 15, 40);

        cat.info();
        dog.info();
        horse.info();

        cat.run(10);
        dog.run(100);
        horse.run(20);

        cat.info();
        dog.info();
        horse.info();

        cat.swim(10);
        dog.swim(20);
        horse.swim(40);

        cat.info();
        dog.info();
        horse.info();


    }

}
