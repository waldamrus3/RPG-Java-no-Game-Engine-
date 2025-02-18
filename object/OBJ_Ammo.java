package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Ammo extends Entity{

    GamePanel gp;

    public OBJ_Ammo(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_pickup_only;
        value = 1;
        down1 = setup("/objects/arrowammo", gp.tileSize, gp.tileSize);
        name = "Flechas";
        image = setup("/objects/arrowammo", gp.tileSize, gp.tileSize);
        image2 = setup("/objects/arrowammo2", gp.tileSize, gp.tileSize);

       
    }

    public void use(Entity entity) {

        gp.ui.addMessage("+ "+ value + " Flechas");
        entity.arrows += value;
    
    }

}
