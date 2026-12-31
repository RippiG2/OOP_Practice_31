public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.bark();

        Car car = new Car();
        car.start();

        Player player = new Player("Arman");
        Team team = new Team(player);
        team.showPlayer();
    }
}
