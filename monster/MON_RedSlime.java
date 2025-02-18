package monster;

import java.util.Random;

import entity.Entity;
import main.GamePanel;

public class MON_RedSlime extends Entity{

    GamePanel gp;

    public MON_RedSlime(GamePanel gp) {

        super(gp);
       
        this.gp = gp;
        
        type = type_monster;
        name = "Slime rojo";
        speed = 1;
        maxLife = 10;
        life = maxLife;
        attack = 4;
        defense = 0;
        exp = 8;

        solidArea.x = 3;
        solidArea.y = 18;
        solidArea.width = 42;
        solidArea.height = 30;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();

    }

    public void getImage() {

        up1 = setup("/monster/redslimeup1", gp.tileSize, gp.tileSize);
        up2 = setup("/monster/redslimeup2", gp.tileSize, gp.tileSize);
        down1 = setup("/monster/redslimedown1", gp.tileSize, gp.tileSize);
        down2 = setup("/monster/redslimedown2", gp.tileSize, gp.tileSize);
        left1 = setup("/monster/redslimeleft1", gp.tileSize, gp.tileSize);
        left2 = setup("/monster/redslimeleft2", gp.tileSize, gp.tileSize);
        right1 = setup("/monster/redslimeright1", gp.tileSize, gp.tileSize);
        right2 = setup("/monster/redslimeright2", gp.tileSize, gp.tileSize);

    }

    public void setAction() {

                actionLockCounter++;

        if (actionLockCounter == 120) {

            Random random = new Random();
            int i = random.nextInt(100) + 1; // pick up a number from 1 to 100

            if (i <= 25) {

                direction = "up";

            }
            if (i > 25 && i <= 50) {

                direction = "down";

            }
            if (i > 50 && i <= 75) {

                direction = "left";

            }
            if (i > 75 && i <= 100) {

                direction = "right";

            }
            actionLockCounter = 0;
        }
        
    }
    
    public void damageReaction() {

        actionLockCounter = 0;
        direction = gp.player.direction;

    }    

}
