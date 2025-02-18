package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_CoinGold extends Entity{

    GamePanel gp;

    public OBJ_CoinGold(GamePanel gp) {
        super(gp);
       this.gp = gp;

       type = type_pickup_only;
       name = "Moneda de Oro";
       value = 5;
       down1 = setup("/objects/coin1", gp.tileSize, gp.tileSize);
    }

    public void use(Entity entity) {

        gp.ui.addMessage(value+" de oro obtenidos.");
        gp.player.money += value;

    }

}
