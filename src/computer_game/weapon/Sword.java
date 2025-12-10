package computer_game.weapon;

public class Sword extends BaseWeapon{
    public static final int SWORD_DISTANCE = 2;

    public Sword(double power) {
        super(power);
    }

    @Override
    public int getDistance() {
        return SWORD_DISTANCE;
    }
}
