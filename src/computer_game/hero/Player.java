package computer_game.hero;

public interface Player {
    String getUserName();

    int damage(int powerForce);

    boolean action(Player player, int distance);
}
