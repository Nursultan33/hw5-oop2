package kz.kaznu.nursultan.Animal;

public class Dog extends Animal {

    public Dog(String name, float velocityOfRun, float velocityOfSwim, float stamina) {
        this.name = name;
        this.velocityOfRun = velocityOfRun;
        this.velocityOfSwim = velocityOfSwim;
        this.stamina = stamina;
    }

    @Override
    public void swim(float distance) {
        if (stamina > 2 && (stamina -= distance * 2) > 0) {
            this.stamina -= distance * 2;
            System.out.println(name + " проплыл " + distance + " метров и потратил " + distance * 2 + " единиц выносливости");
        }
        System.out.println(name + " проплыл за -1 секунду, а также устал");
        stamina = 0;
    }

}
