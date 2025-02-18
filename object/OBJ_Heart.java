package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Heart extends Entity{

    GamePanel gp;

public OBJ_Heart(GamePanel gp) {

    super(gp);
    this.gp = gp;
    
    type = type_pickup_only;
    name = "Heart";
    value = 2;
    down1 = setup("/objects/fullheart", gp.tileSize, gp.tileSize);
    image = setup("/objects/fullheart", gp.tileSize, gp.tileSize);
    image2 = setup("/objects/halfheart", gp.tileSize, gp.tileSize);
    image3 = setup("/objects/emptyheart", gp.tileSize, gp.tileSize);

}

public void use(Entity entity) {

    gp.ui.addMessage("+ "+ value + " HP");
    entity.life += value;

}

}
