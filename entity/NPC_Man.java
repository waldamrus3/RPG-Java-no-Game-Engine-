package entity;

import main.GamePanel;
import java.util.Random;

public class NPC_Man extends Entity {

    public NPC_Man(GamePanel gp) {

        super(gp);

        direction = "down";
        speed = 1;

        getImage();
        setDialogue();
    }

    public void getImage() {

        up1 = setup("/npc/npcup1", gp.tileSize, gp.tileSize);
        up2 = setup("/npc/npcup2", gp.tileSize, gp.tileSize);
        down1 = setup("/npc/npcdown1", gp.tileSize, gp.tileSize);
        down2 = setup("/npc/npcdown2", gp.tileSize, gp.tileSize);
        left1 = setup("/npc/npcleft1", gp.tileSize, gp.tileSize);
        left2 = setup("/npc/npcleft2", gp.tileSize, gp.tileSize);
        right1 = setup("/npc/npcright1", gp.tileSize, gp.tileSize);
        right2 = setup("/npc/npcright2", gp.tileSize, gp.tileSize);

    }

    public void setDialogue() {

        dialogues[0] = "Saludos Brndn.";
        dialogues[1] = "Así que también has venido a la \nisla a buscar aventuras.";
        dialogues[2] = "No eres el primero, ni serás el \núltimo, pero te deseo suerte.";
        dialogues[3] = "Créeme, la vas a necesitar...";
        dialogues[4] = "ENDERPEARLLL";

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
