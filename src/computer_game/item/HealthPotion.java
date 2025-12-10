package computer_game.item;

public class HealthPotion extends Potions {
    public HealthPotion (int count){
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
