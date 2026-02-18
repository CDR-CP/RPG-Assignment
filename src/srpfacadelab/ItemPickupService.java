package srpfacadelab;

/**
 * Pickup/consume rules.
 * - capacity + uniqueness enforcement
 * - healing items consume immediately
 * - triggers pickup-related effects
 */
public final class ItemPickupService {

    public boolean pickUp(RpgPlayer player, Item item, IGameEngine engine) {
        if (player == null || item == null || engine == null) return false;

        Inventory inv = player.inventory();
        PlayerStats stats = player.stats();

        if (!inv.canCarry(item)) return false;
        if (item.isUnique() && inv.containsId(item.getId())) return false;

        // Healing items are consumed, not stored
        if (item.getHeal() > 0) {
            stats.heal(item.getHeal());
            if (item.getHeal() > 500) engine.playSpecialEffect("green_swirly");
            return true;
        }

        // Feature: rare + unique gets extra-awesome effect
        if (item.isRare() && item.isUnique()) {
            engine.playSpecialEffect("blue_swirly");
        } else if (item.isRare()) {
            engine.playSpecialEffect("cool_swirly_particles");
        }

        inv.add(item);
        stats.recomputeArmour(inv);
        return true;
    }
}
