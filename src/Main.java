import srpfacadelab.GameFacade;
import srpfacadelab.IGameEngine;
import srpfacadelab.Item;
import srpfacadelab.RpgPlayer;
import srpfacadelab.SimpleGameEngine;

public class Main {
    public static void main(String[] args) {
        IGameEngine engine = new SimpleGameEngine();
        GameFacade game = new GameFacade(engine);

        RpgPlayer p1 = game.createPlayer();

        p1.setMaxHealth(1000);
        p1.setHealth(500);

        // rare + unique triggers blue_swirly
        Item excalibur = new Item(1, "Excalibur", 0, 10, 50, true, true);
        game.pickUpItem(p1, excalibur);

        // under half capacity => 25% less incoming damage
        game.takeDamage(p1, 100);

        System.out.println("Health: " + game.health(p1));
        System.out.println("Armour: " + game.armour(p1));
        System.out.println("Weight: " + game.totalWeight(p1));
    }
}
