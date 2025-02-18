package object;

import entity.Entity;
import entity.Projectile;
import main.GamePanel;

public class OBJ_FireBall extends Projectile{

    GamePanel gp;

    public OBJ_FireBall(GamePanel gp) {
        super(gp);
        this.gp = gp;

        name = "Flechas";
        speed = 9;
        maxLife = 80;
        life = maxLife;

        attack = 3;
        useCost = 1;
        alive = false;
        getImage();
    }

    public void getImage() {

        up1 = setup("/projectile/arrowup1", gp.tileSize, gp.tileSize);
        up2 = setup("/projectile/arrowup2", gp.tileSize, gp.tileSize);
        left1 = setup("/projectile/arrowleft1", gp.tileSize, gp.tileSize);
        left2 = setup("/projectile/arrowleft2", gp.tileSize, gp.tileSize);
        right1 = setup("/projectile/arrowright1", gp.tileSize, gp.tileSize);
        right2 = setup("/projectile/arrowright2", gp.tileSize, gp.tileSize);
        down1 = setup("/projectile/arrowdown1", gp.tileSize, gp.tileSize);
        down2 = setup("/projectile/arrowdown2", gp.tileSize, gp.tileSize);

    }

    public boolean haveResource(Entity user) {

        boolean haveResource = false;

        if(user.arrows >= useCost) {

            haveResource = true;

        }

        return haveResource;

    }

    public void subtractResource(Entity user) {

        user.arrows -= useCost;

    }

}
