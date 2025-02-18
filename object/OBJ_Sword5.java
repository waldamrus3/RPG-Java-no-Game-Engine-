package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Sword5 extends Entity{

    public OBJ_Sword5(GamePanel gp) {
        super(gp);
        
        type = type_sword;
        name = "Espada Demoníaca";
        down1 = setup("/objects/demonsword", gp.tileSize, gp.tileSize);
        attackValue = 10;
        attackArea.width = 36;
        attackArea.height = 36;
        description = "[Espada Demoníaca] \nTa fuelte mamawebo.";
    }

}