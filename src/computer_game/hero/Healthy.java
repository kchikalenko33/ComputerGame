package computer_game.hero;

public interface Healthy {
    int MAX_HEALTH = 100;

    boolean isDied();

    void recoverHealth(int health);
}
