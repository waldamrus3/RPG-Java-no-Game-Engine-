package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_KeySilver extends Entity{

    
public OBJ_KeySilver(GamePanel gp) {

    super(gp);

    type = type_key;
    name = "¡Llave de plata!";

    down1 = setup("/objects/silverkey", gp.tileSize, gp.tileSize);
    description = "[Llave de plata] \n¿Qué abrirá?";


}

}
