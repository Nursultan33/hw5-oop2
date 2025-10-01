package kz.kaznu.nursultan.Animal;

public class Cat extends Animal {

    public Cat(String name, float velocityOfRun, float velocityOfSwim, float stamina) {
        this.name = name;
        this.velocityOfRun = velocityOfRun;
        this.velocityOfSwim = velocityOfSwim;
        this.stamina = stamina;
    }

    @Override
    public void swim(float distance) {
        System.out.println(name + " не умеет плавать");
    }

}
