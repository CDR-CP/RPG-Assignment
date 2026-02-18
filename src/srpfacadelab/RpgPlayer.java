package srpfacadelab;

/**
 * Player state container.
 * Rules live in services and are reached through GameFacade.
 */
public final class RpgPlayer {
    public static final int DEFAULT_CAPACITY = 1000;

    private final Inventory inventory;
    private final PlayerStats stats;

    public RpgPlayer() {
        this.inventory = new Inventory(DEFAULT_CAPACITY);
        this.stats = new PlayerStats(0, 0);
    }

    // Expose subsystems for services/facade (kept tight + explicit)
    public Inventory inventory() {
        return inventory;
    }

    public PlayerStats stats() {
        return stats;
    }

    // Keep minimal compatibility helpers (optional)
    public void setMaxHealth(int maxHealth) {
        stats.setMaxHealth(maxHealth);
    }

    public void setHealth(int health) {
        stats.setHealth(health);
    }

    public void setCarryingCapacity(int capacity) {
        inventory.setCapacity(capacity);
    }
}
