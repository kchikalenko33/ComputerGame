package computer_game.hero;

import computer_game.armor.Armor;
import computer_game.item.Item;
import computer_game.weapon.Weapon;

public abstract class Hero implements Equipment, Healthy, Inventory, Player {
    protected String userName;
    protected int health;
    protected Weapon weapon;
    protected Armor[] clothes;
    protected Item[] items;

    protected Hero(String userName, int health) {
        if (userName.isBlank()) {
            throw new IllegalArgumentException("Ошибка: имя не может быть пустым.");
        }

        if (health < 0 || health > MAX_HEALTH) {
            throw new IllegalArgumentException("Ошибка здоровье персонажа должно быть " +
                    "в диапазоне от 1 до 100 включительно");
        }

        this.userName = userName;
        this.health = health;
        this.weapon = null;
        this.clothes = new Armor[CLOTHES_COUNT];
        this.items = new Item[ITEMS_COUNT];
    }

    protected void loseHealth(int damage) {
        health -= damage;

        if (health < 0) health = 0;
    }

    @Override
    public String getUserName() {
        return userName;
    }

    @Override
    public int damage(int powerForce) {

        for (int i = 0; i < clothes.length; i++) {
            if (clothes[i] == null) continue;

            if (powerForce <= 0) {
                powerForce = 0;
                break;
            }
            Armor temp = clothes[i];
            int damageAbsorb = temp.destroyBy(powerForce);
            powerForce -= damageAbsorb;
        }

        loseHealth(powerForce);
        return powerForce;
    }

    @Override
    public boolean isDied() {
        return health <= 0;
    }

    @Override
    public void recoverHealth(int health) {
        this.health += health;
        if (health > MAX_HEALTH) this.health = MAX_HEALTH;
    }

    @Override
    public void dress (Armor armor) {
        if (clothes[armor.getPosition() - 1] == null) {
            clothes[armor.getPosition() - 1] = armor;
        } else {
            Armor currentArmor = clothes[armor.getPosition() - 1];
            if (currentArmor.getDurability() < armor.getDurability()) {
                clothes[armor.getPosition() - 1] = armor;
            }
        }
    }

    @Override
    public String toString() {
        String weaponStr = (weapon == null) ? "нет" : weapon.toString();
        StringBuilder inv = new StringBuilder();

        for (int i = 0; i < items.length; i++) {
            if (i != 0) inv.append("; ");

            inv.append(items[i] == null ? "пустая ячейка" : items[i].toString());
        }


        return getClass().getSimpleName() + " " + getUserName()
                + ", Здоровье: " + health
                + ", Оружие: " + weaponStr
                + ", Инвентарь: " + inv;
    }

}

