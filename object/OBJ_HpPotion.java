package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_HpPotion extends Entity {

    GamePanel gp;

    public OBJ_HpPotion(GamePanel gp) {
        super(gp);

        this.gp = gp;

        type = type_consumable;
        name = "Poción de vida";
        value = 5;
        down1 = setup("/objects/hppotion", gp.tileSize, gp.tileSize);
        description = "[Poción de vida]\n Cura 5 HP.";

    }

    public void use(Entity entity) {

        gp.gameState = gp.dialogueState;
        gp.ui.currentDialogue = "Has usado una " + name +"\n 5 HP recuperados.";

        entity.life += value;

    }

}
