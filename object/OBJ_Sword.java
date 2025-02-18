package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Sword extends Entity{

    public OBJ_Sword(GamePanel gp) {
        super(gp);
        
        type = type_sword;
        name = "Espada vieja";
        down1 = setup("/objects/sword", gp.tileSize, gp.tileSize);
        attackValue = 1;
        attackArea.width = 36;
        attackArea.height = 36;
        description = "[Espada vieja] \nUna vieja espada que\nparece que se vaya a romper";
        
    }

}
