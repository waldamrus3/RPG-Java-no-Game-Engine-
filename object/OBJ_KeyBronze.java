package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_KeyBronze extends Entity{

    
public OBJ_KeyBronze(GamePanel gp) {

    super(gp);

    type = type_key;
    name = "¡Llave de bronce!";

    down1 = setup("/objects/key", gp.tileSize, gp.tileSize);
    description = "[Llave de bronce] \n¿Qué abrirá?";


}

}
