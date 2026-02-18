package srpfacadelab;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Tracks carried items + capacity-related helpers.
 * No VFX, no gameplay rules beyond "can carry" style checks.
 */
public final class Inventory {
    private final List<Item> items = new ArrayList<>();
    private int capacity;

    public Inventory(int capacity) {
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<Item> viewItems() {
        return Collections.unmodifiableList(items);
    }

    public void add(Item item) {
        items.add(item);
    }

    public boolean containsId(int id) {
        for (Item it : items) {
            if (it.getId() == id) return true;
        }
        return false;
    }

    public int totalWeight() {
        int sum = 0;
        for (Item it : items) sum += it.getWeight();
        return sum;
    }

    public boolean canCarry(Item item) {
        return totalWeight() + item.getWeight() <= capacity;
    }

    public boolean underHalfCapacity() {
        return totalWeight() < (capacity / 2);
    }
}
