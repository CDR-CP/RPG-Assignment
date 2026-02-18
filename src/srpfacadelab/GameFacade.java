package srpfacadelab;

/**
 * Single entry point for client code.
 * Facade delegates to the right subsystem.
 */
public final class GameFacade {
    private final IGameEngine engine;

    private final ItemPickupService pickupSvc = new ItemPickupService();
    private final DamageService damageSvc = new DamageService();
    private final ItemUseService useSvc = new ItemUseService();

    public GameFacade(IGameEngine engine) {
        this.engine = engine;
    }

    public RpgPlayer createPlayer() {
        RpgPlayer p = new RpgPlayer();

        // Starter engine keeps an internal player list.
        if (engine instanceof SimpleGameEngine) {
            ((SimpleGameEngine) engine).addPlayer(p);
        }
        return p;
    }

    public boolean pickUpItem(RpgPlayer player, Item item) {
        return pickupSvc.pickUp(player, item, engine);
    }

    public void takeDamage(RpgPlayer player, int damage) {
        damageSvc.takeDamage(player, damage, engine);
    }

    public void useItem(RpgPlayer player, Item item) {
        useSvc.use(player, item, engine);
    }

    // Convenience accessors (nice for Main/tests)
    public int health(RpgPlayer player) {
        return player.stats().getHealth();
    }

    public int armour(RpgPlayer player) {
        return player.stats().getArmour();
    }

    public int totalWeight(RpgPlayer player) {
        return player.inventory().totalWeight();
    }
}
