package computer_game.hero;

import computer_game.item.Item;

public interface Inventory {
    int ITEMS_COUNT = 5;

    boolean putInto(Item item, int cell);

    boolean useItem(int cell);
}
