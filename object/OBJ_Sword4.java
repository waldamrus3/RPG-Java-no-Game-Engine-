package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Sword4 extends Entity{

    public OBJ_Sword4(GamePanel gp) {
        super(gp);
        
        type = type_sword;
        name = "Espada de Fuego";
        down1 = setup("/objects/flamesword", gp.tileSize, gp.tileSize);
        attackValue = 6;
        attackArea.width = 36;
        attackArea.height = 36;
        description = "[Espada de Fuego] \nDeberías usarla con guantes,\nquema mucho.";
    }

}