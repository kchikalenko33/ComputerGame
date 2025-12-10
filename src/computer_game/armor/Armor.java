package computer_game.armor;

public interface Armor {
    // запас прочности
    int MIN_VALUE = 5;
    int MAX_VALUE = 50;

    boolean isBroken();

    int destroyBy(int damage);

    int getPosition();

    int getDurability();
}
