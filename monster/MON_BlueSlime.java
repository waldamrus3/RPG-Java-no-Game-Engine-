package monster;

import java.util.Random;

import entity.Entity;
import main.GamePanel;

public class MON_BlueSlime extends Entity{

    GamePanel gp;

    public MON_BlueSlime(GamePanel gp) {

        super(gp);
       
        this.gp = gp;
        
        type = type_monster;
        name = "Slime azul";
        speed = 1;
        maxLife = 6;
        life = maxLife;
        attack = 3;
        defense = 0;
        exp = 4;

        solidArea.x = 3;
        solidArea.y = 18;
        solidArea.width = 42;
        solidArea.height = 30;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();

    }

    public void getImage() {

        up1 = setup("/monster/blueslimeup1", gp.tileSize, gp.tileSize);
        up2 = setup("/monster/blueslimeup2", gp.tileSize, gp.tileSize);
        down1 = setup("/monster/blueslimedown1", gp.tileSize, gp.tileSize);
        down2 = setup("/monster/blueslimedown2", gp.tileSize, gp.tileSize);
        left1 = setup("/monster/blueslimeleft1", gp.tileSize, gp.tileSize);
        left2 = setup("/monster/blueslimeleft2", gp.tileSize, gp.tileSize);
        right1 = setup("/monster/blueslimeright1", gp.tileSize, gp.tileSize);
        right2 = setup("/monster/blueslimeright2", gp.tileSize, gp.tileSize);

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
