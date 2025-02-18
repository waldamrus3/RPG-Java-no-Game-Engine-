package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Shield extends Entity{

    public OBJ_Shield(GamePanel gp) {
        super(gp);
       
        type = type_shield;
        name = "Shield";
        down1 = setup("/objects/woodshield", gp.tileSize, gp.tileSize);
        defenseValue = 1;
        description  = "[Escudo de madera] \nUn escudo de madera que\nresiste ataques pequeños.";
    }

}
