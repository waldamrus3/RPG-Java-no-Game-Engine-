package monster;

import java.util.Random;

import entity.Entity;
import main.GamePanel;
import object.OBJ_Pium;

public class MON_GreenSkeleton extends Entity{

    GamePanel gp;

    public MON_GreenSkeleton(GamePanel gp) {

        super(gp);
       
        this.gp = gp;
        
        type = type_monster;
        name = "Antiguo Hechicero";
        speed = 1;
        maxLife = 8;
        life = maxLife;
        attack = 2;
        defense = 0;
        exp = 2;

        // PROYECTILES
        projectile = new OBJ_Pium(gp);

        solidArea.x = 3;
        solidArea.y = 18;
        solidArea.width = 42;
        solidArea.height = 30;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();

    }

    public void getImage() {

        up1 = setup("/monster/greenskeletonup1", gp.tileSize, gp.tileSize);
        up2 = setup("/monster/greenskeletonup2", gp.tileSize, gp.tileSize);
        down1 = setup("/monster/greenskeletondown1", gp.tileSize, gp.tileSize);
        down2 = setup("/monster/greenskeletondown2", gp.tileSize, gp.tileSize);
        left1 = setup("/monster/greenskeletonleft1", gp.tileSize, gp.tileSize);
        left2 = setup("/monster/greenskeletonleft2", gp.tileSize, gp.tileSize);
        right1 = setup("/monster/greenskeletonright1", gp.tileSize, gp.tileSize);
        right2 = setup("/monster/greenskeletonright2", gp.tileSize, gp.tileSize);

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

        int i = new Random().nextInt(100)+1;
        if(i > 99 && projectile.alive == false && shotAvailableCounter == 30) {

            projectile.set(worldX, worldY, direction, true, this);
            gp.projectileList.add(projectile);
            shotAvailableCounter = 0;

        }
        
    }
    
    public void damageReaction() {

        actionLockCounter = 0;
        direction = gp.player.direction;

    }    

}
