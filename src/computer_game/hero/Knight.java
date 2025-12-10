package computer_game.hero;

import computer_game.item.Food;
import computer_game.item.HealthPotion;
import computer_game.item.Item;
import computer_game.weapon.Sword;
import computer_game.weapon.Weapon;

public class Knight extends Hero {
    public static final int MAX_STRENGTH = 100;
    private int strength;
    private int forcePower = 1;

    public Knight(String userName, int health, int strength) {
        super(userName, health);
        if (strength < 1 || strength > MAX_STRENGTH) {
            throw new IllegalArgumentException("Ошибка: запас сил должен быть в диапазоне от 1 до 100 включительно.");
        }

        this.strength = strength;
    }

    @Override
    public boolean change(Weapon weapon) {
        if (weapon instanceof Sword) {
            this.weapon = weapon;
            return true;
        } else return false;
    }

    @Override
    public boolean putInto(Item item, int cell) {
        if (cell - 1 < 0 || cell - 1 >= items.length || item == null) {
            return false;
        } else if (item instanceof Food || item instanceof HealthPotion) {
            items[cell - 1] = item;
            return true;
        } else return false;
    }

    @Override
    public boolean useItem(int cell) {
        if (cell - 1 < 0 || cell - 1 >= items.length) return false;

        if (items[cell - 1] == null || items[cell - 1].isUsed()) return false;

        if (items[cell] instanceof Food) {
            int value = items[cell - 1].use();

            if (value <= 0) return false;

            strength += value;

            if (strength > MAX_STRENGTH) strength = MAX_STRENGTH;

            return true;
        }

        if (items[cell - 1] instanceof HealthPotion) {
            int value = items[cell - 1].use();

            if (value <= 0) return false;

            health += value;

            if (health > MAX_HEALTH) health = MAX_HEALTH;

            return true;
        }

        return false;
    }

    @Override
    public boolean action(Player player, int distance) {
        if (distance != 1 || isDied() || strength < forcePower || weapon == null) {
            return false;
        }

        int hit = (int) (forcePower * weapon.getPower());
        strength -= forcePower;

        player.damage(hit);
        return true;
    }
}
