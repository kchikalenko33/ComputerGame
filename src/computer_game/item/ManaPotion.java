package computer_game.item;

public class ManaPotion extends Potions{

    public ManaPotion (int count) {
        super(count);
    }

    @Override
    public int use() {
        if (count == 0) {
            return 0;
        }
        int result = count;
        count = 0;
        return result;
    }
}
