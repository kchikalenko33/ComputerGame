package computer_game.hero;

import computer_game.item.HealthPotion;
import computer_game.item.Item;
import computer_game.weapon.Bow;
import computer_game.weapon.Weapon;

public class Archer extends Hero {
    public static final int MAX_ARROWS = 100;
    private int arrowsCount;
    private int arrowPower = 1;

    public Archer(String userName, int health, int arrowsCount) {
        super(userName, health);
        if (arrowsCount < 1 || arrowsCount > MAX_ARROWS) {
            throw new IllegalArgumentException("Ошибка: количество стрел д.б в диапазоне от 1 до 100 включительно.");
        }
        this.arrowsCount = arrowsCount;
    }

    @Override
    public boolean change(Weapon weapon) {
        if (weapon instanceof Archer) {
            this.weapon = weapon;
            return true;
        } else return false;
    }

    @Override
    public boolean putInto(Item item, int cell) {
        if (cell - 1 < 0 || cell > items.length || item == null) {
            return false;
        } else if (item instanceof Archer || item instanceof HealthPotion) {
            items[cell - 1] = item;
            return true;
        } else return false;
    }

    @Override
    public boolean useItem(int cell) {
        if (cell - 1 < 0 || cell - 1 >= items.length) return false;

        if (items[cell - 1] == null || items[cell - 1].isUsed()) return false;

        if (items[cell - 1] instanceof HealthPotion) {
            int value = items[cell - 1].use();

            if (value <= 0) return false;

            health += value;

            if (health > MAX_HEALTH) health = MAX_HEALTH;

            return true;
        }

        if (items[cell - 1] instanceof Archer) {
            int value = items[cell - 1].use();

            if (value <= 0) return false;

            arrowsCount += 1;

            return true;
        }
        return false;
    }

    @Override
    public boolean action(Player player, int distance) {
        if (isDied() || arrowsCount < 1) return false;

        int hit;

        if (weapon == null) {
            if (distance != 1) return false;
            hit = arrowPower;
        } else {
            if (distance < 1 || distance > Bow.BOW_DISTANCE) return false;
            hit = (int) (arrowPower * weapon.getPower());
        }

        arrowsCount--;
        player.damage(hit);

        return true;
    }
}
