package srpfacadelab;

import java.util.List;

/**
 * Handles "use item" behaviors (currently just Stink Bomb).
 */
public final class ItemUseService {

    public void use(RpgPlayer player, Item item, IGameEngine engine) {
        if (player == null || item == null || engine == null) return;

        if (!"Stink Bomb".equals(item.getName())) return;

        List<IEnemy> enemies = engine.getEnemiesNear(player);
        if (enemies == null) return;

        for (IEnemy e : enemies) {
            e.takeDamage(100);
        }
    }
}
