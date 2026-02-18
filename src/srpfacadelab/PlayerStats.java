package srpfacadelab;

/**
 * Owns player numeric stats (health/maxHealth/armour).
 * Rules that depend on inventory should live elsewhere, except armour recompute helper.
 */
public final class PlayerStats {
    private int health;
    private int maxHealth;
    private int armour;

    public PlayerStats(int health, int maxHealth) {
        this.maxHealth = Math.max(0, maxHealth);
        this.health = clamp(health, 0, this.maxHealth);
        this.armour = 0;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getArmour() {
        return armour;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = Math.max(0, maxHealth);
        this.health = clamp(this.health, 0, this.maxHealth);
    }

    public void setHealth(int health) {
        this.health = clamp(health, 0, this.maxHealth);
    }

    public void heal(int amount) {
        if (amount <= 0) return;
        health = clamp(health + amount, 0, maxHealth);
    }

    public void applyDamage(int amount) {
        if (amount <= 0) return;
        health -= amount;
    }

    public void recomputeArmour(Inventory inventory) {
        int sum = 0;
        for (Item it : inventory.viewItems()) sum += it.getArmour();
        armour = sum;
    }

    private static int clamp(int v, int lo, int hi) {
        if (v < lo) return lo;
        if (v > hi) return hi;
        return v;
    }
}
