package computer_game.app;

import computer_game.hero.Barbarian;
import computer_game.item.Food;
import computer_game.item.HealthPotion;

public class Main {
    public static void main(String[] args) {
        Barbarian barbarian = new Barbarian("Варвар", 100, 100);
        Food meat = new Food(10);
        HealthPotion health = new HealthPotion(5);

        barbarian.putInto(meat, 1);

        System.out.println(barbarian);
    }
}
