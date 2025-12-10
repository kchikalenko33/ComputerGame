package computer_game.armor;

public class Boots extends BaseArmor{
    public static final int BOOTS_POSITION = 1;

    public Boots(int durability) {
        super(durability);
    }

    @Override
    public int getPosition() {
        return BOOTS_POSITION;
    }
}
