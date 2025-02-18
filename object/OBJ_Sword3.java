package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Sword3 extends Entity{

    public OBJ_Sword3(GamePanel gp) {
        super(gp);
        
        type = type_sword;
        name = "Espada de Diamante";
        down1 = setup("/objects/diamondsword", gp.tileSize, gp.tileSize);
        attackValue = 4;
        attackArea.width = 36;
        attackArea.height = 36;
        description = "[Espada de Diamante] \nTiene un grabado en el mango\n que dice: 'Enderpearl'.";
    }

}