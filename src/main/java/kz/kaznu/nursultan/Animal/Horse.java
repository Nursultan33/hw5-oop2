package kz.kaznu.nursultan.Animal;

public class Horse extends Animal {

    public Horse(String name, float velocityOfRun, float velocityOfSwim, float stamina) {
        this.name = name;
        this.velocityOfRun = velocityOfRun;
        this.velocityOfSwim = velocityOfSwim;
        this.stamina = stamina;
    }

    @Override
    public void swim(float distance) {
        if (stamina > 3 && (stamina -= distance * 4) > 0) {
            this.stamina -= distance * 4;
            System.out.println(name + " проплыл " + distance + "метров и потратил " + distance * 4 + " единиц выносливости");
        }
        System.out.println(name + " проплыл за -1 секунду, а также устал ");
        stamina = 0;
    }

}
