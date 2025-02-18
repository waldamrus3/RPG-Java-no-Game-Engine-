package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Sword1 extends Entity{

    public OBJ_Sword1(GamePanel gp) {
        super(gp);
        
        type = type_sword;
        name = "Espada de slime";
        down1 = setup("/objects/slimesword", gp.tileSize, gp.tileSize);
        attackValue = 2;
        attackArea.width = 36;
        attackArea.height = 36;
        description = "[Espada de Slime] \nEstá cubierta de slime\ny es muy resbaladiza.";
    }

}