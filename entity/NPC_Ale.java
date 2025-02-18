package entity;

import main.GamePanel;
import java.util.Random;

public class NPC_Ale extends Entity {

    public NPC_Ale(GamePanel gp) {

        super(gp);

        direction = "down";
        speed = 1;

        getImage();
        setDialogue();
    }

    public void getImage() {

        up1 = setup("/npc/aleup1", gp.tileSize, gp.tileSize);
        up2 = setup("/npc/aleup2", gp.tileSize, gp.tileSize);
        down1 = setup("/npc/aledown1", gp.tileSize, gp.tileSize);
        down2 = setup("/npc/aledown2", gp.tileSize, gp.tileSize);
        left1 = setup("/npc/aleleft1", gp.tileSize, gp.tileSize);
        left2 = setup("/npc/aleleft2", gp.tileSize, gp.tileSize);
        right1 = setup("/npc/aleright1", gp.tileSize, gp.tileSize);
        right2 = setup("/npc/aleright2", gp.tileSize, gp.tileSize);

    }

    public void setDialogue() {

        dialogues[0] = "Meow";
        dialogues[1] = "Echo de menos a mi novio\nmeow meow meow.";
        dialogues[2] = "No puedo hablar con otros hombres\nasí que largo de aquí.";
        dialogues[3] = "Que te pires, gay.";
        dialogues[4] = "Amo a mi novioooo \njjjjjjjjjj.";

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

    public void speak() {

        // Do this character specific stuff

        super.speak();

    }

}
