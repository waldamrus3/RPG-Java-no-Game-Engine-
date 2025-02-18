package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Key extends Entity{

    
public OBJ_Key(GamePanel gp) {

    super(gp);

    type = type_key;
    name = "¡Llave dorada";

    down1 = setup("/objects/goldkey", gp.tileSize, gp.tileSize);
    description = "[Llave dorada] \n¿Qué abrirá?";


}

}
