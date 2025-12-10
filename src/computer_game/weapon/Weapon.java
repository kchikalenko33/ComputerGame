package computer_game.weapon;

public interface Weapon {
    double MIN_VALUE = 1;
    double MAX_VALUE = 5;

    double getPower();
    int getDistance();
}
