package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Shield2 extends Entity{

    public OBJ_Shield2(GamePanel gp) {
        super(gp);
       
        type = type_shield;
        name = "Shield II";
        down1 = setup("/objects/shield2", gp.tileSize, gp.tileSize);
        defenseValue = 1;
        description  = "[Escudo de madera II] \nUn escudo de madera que\nresiste ataques medios.";
    }

}
