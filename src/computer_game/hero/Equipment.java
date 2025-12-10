package computer_game.hero;

import computer_game.armor.Armor;
import computer_game.weapon.Weapon;

public interface Equipment {
    int CLOTHES_COUNT = 3;

    boolean change(Weapon weapon);

    void dress(Armor armor);
}
