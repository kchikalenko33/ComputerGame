package computer_game.armor;

public abstract class BaseArmor implements Armor {
    protected int durability; // хп брони

    protected BaseArmor(int durability) {
        if (durability < MIN_VALUE || durability > MAX_VALUE) {
            throw new IllegalArgumentException("Броня не создана: Прочность должна быть в диапазоне" +
                    " от 5 до 50 включительно.");
        }
        this.durability = durability;
    }

    @Override
    public boolean isBroken() {
        return durability <= 0;
    }

    @Override
    public int destroyBy(int damage) {
        int damageTaken = (durability - damage) >= 0 ? damage : durability;
        durability -= damage;
        if (durability <= 0) durability = 0;
        return damageTaken;
    }

    @Override
    public int getDurability() {
        return durability;
    }

    @Override
    public String toString() {
        return getPosition() + ": "
                + getClass().getSimpleName()
                + " Прочность (хп): " + durability
                + " isBroken: " + isBroken();
    }
}
