package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Sword2 extends Entity{

    public OBJ_Sword2(GamePanel gp) {
        super(gp);
        
        type = type_sword;
        name = "Espada de slime II";
        down1 = setup("/objects/slimesword1", gp.tileSize, gp.tileSize);
        attackValue = 3;
        attackArea.width = 36;
        attackArea.height = 36;
        description = "[Espada de Slime II] \nEs igual pero hace más\ndaño que la I.";
        
    }

}
