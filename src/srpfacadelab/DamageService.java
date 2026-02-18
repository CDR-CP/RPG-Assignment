package srpfacadelab;

/**
 * Damage rules.
 * - weight-based reduction (under half capacity => 25% less damage)
 * - armour mitigation + parry effect
 */
public final class DamageService {

    public void takeDamage(RpgPlayer player, int incomingDamage, IGameEngine engine) {
        if (player == null || engine == null) return;
        if (incomingDamage < 0) incomingDamage = 0;

        Inventory inv = player.inventory();
        PlayerStats stats = player.stats();

        // Feature: lighter players take less damage
        if (inv.underHalfCapacity()) {
            incomingDamage = (int) (incomingDamage * 0.75);
        }

        int armour = stats.getArmour();
        if (incomingDamage < armour) {
            engine.playSpecialEffect("parry");
        }

        int dealt = incomingDamage - armour;
        if (dealt < 0) dealt = 0;

        stats.applyDamage(dealt);
        engine.playSpecialEffect("lots_of_gore");
    }
}
