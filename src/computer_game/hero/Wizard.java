package computer_game.hero;

import computer_game.item.HealthPotion;
import computer_game.item.Item;
import computer_game.item.ManaPotion;
import computer_game.item.Potions;
import computer_game.weapon.Staff;
import computer_game.weapon.Weapon;

public class Wizard extends Hero{
    public static final int MAX_MANA = 100;
    private int mana;
    private int spellPower = 1;

    public Wizard(String userName, int health, int mana) {
        super(userName, health);
        if (mana < 0 || mana > MAX_MANA) {
            throw new IllegalArgumentException("Ошибка: Мана должна быть в диапазоне от 1 до 100 включительно.");
        }
        this.mana = mana;
    }

    @Override
    public boolean change(Weapon weapon) {
        if (weapon instanceof Staff) {
            this.weapon = weapon;
            return true;
        } else return false;
    }

    @Override
    public boolean putInto(Item item, int cell) {
        if (cell - 1 < 0 || cell > items.length || item == null) {
            return false;
        } else if (item instanceof Potions) {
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

        if (items[cell - 1] instanceof ManaPotion) {
            int value = items[cell - 1].use();

            if (value <= 0) return false;

            mana += mana;

            if (mana > MAX_MANA) mana = MAX_MANA;

            return true;
        }

        return false;
    }

    @Override
    public boolean action(Player player, int distance) {
        if (distance > 3 || distance < 1 || isDied() || mana < MAX_MANA || weapon == null) {
            return false;
        }

        int hit = (int) (spellPower * distance * weapon.getPower());
        mana -= spellPower;
        return true;
    }
}
