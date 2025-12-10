package computer_game.item;

public abstract class BaseItem implements Item {
    protected int count;

    protected BaseItem(int count) {
        if (count < MIN_VALUE || count > MAX_VALUE) {
            throw new IllegalArgumentException ("Предмет не создался: Количество предметов должно быть " +
                    "в диапазоне от 1 до 10 включительно");
        }
        this.count = count;
    }

    @Override
    public boolean isUsed() {
        return count == 0;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ","
                + " Количество: " + count
                + " isUsed: " + isUsed();
    }
}
