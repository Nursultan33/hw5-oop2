package kz.kaznu.nursultan.Animal;

public abstract class Animal {
    String name;
    float velocityOfRun;
    float velocityOfSwim;
    float stamina;

    public void run(float distance) {
        if (stamina > 0 && (stamina -= distance) > 0) {
            stamina -= distance;
            System.out.println(name + " потратил " + distance + " единиц выносливости и пробежал за " + distance / velocityOfRun + " секунд");
        } else if(stamina <= 0) {
            System.out.println(name + " пробежал за -1 секунду, а также потратил всю выносливость и устал");
            stamina = 0;
        }
    }

    public abstract void swim(float distance);

    public void info() {
        System.out.println("Имя: " + name + ", скорость бега: " + velocityOfRun + " м/с " + ", скорость плавания: " + velocityOfSwim + " м/с " + ", единиц выносливости: " + stamina);
    }


}
