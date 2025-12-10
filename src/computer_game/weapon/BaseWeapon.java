package computer_game.weapon;

public abstract class BaseWeapon implements Weapon{
    protected double power;

    protected BaseWeapon(double power) {
        if (power < MIN_VALUE || power > MAX_VALUE) {
            throw new IllegalArgumentException ("Оружие не создалось: Сила должна быть в диапазоне " +
                    "от 1 до 5 включительно.");
        }

        this.power = power;
    }
    @Override
    public double getPower() {
        return power;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + " Сила удара: " + power
                + " Дальность удара:" + getDistance();
    }
}
