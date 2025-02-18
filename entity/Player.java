package entity;

//import java.awt.Font;
import java.awt.AlphaComposite;
//import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
// import java.io.IOException;
// import javax.imageio.ImageIO;
// import main.UtilityTool;
//import java.awt.BasicStroke;
import java.util.ArrayList;
import main.GamePanel;
import main.KeyHandler;
import object.OBJ_FireBall;
//import object.OBJ_Key;
import object.OBJ_Shield;
import object.OBJ_Sword;

public class Player extends Entity {

    KeyHandler keyH;

    public final int screenX;
    public final int screenY;
    public boolean attackCancel = false;
    public ArrayList<Entity> inventory = new ArrayList<>();
    public final int maxInventorySize = 20;

    public Player(GamePanel gp, KeyHandler keyH) {

        super(gp);

        this.keyH = keyH;

        screenX = gp.screenWidth / 2 - (gp.tileSize / 2);
        screenY = gp.screenHeight / 2 - (gp.tileSize / 2);

        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidAreaDefaultX = solidArea.x = 16;
        solidAreaDefaultY = solidArea.y = 16;
        solidArea.width = 16;
        solidArea.height = 32;

        // tambien se puede haciendo directamente

        // solidArea = new Rectangle(0, 0, 48, 48);
        // o incluso
        // solidArea = new Rectangle(0, 0, gp.tileSize, gp.tileSize);

        setDefaultValues();
        getPlayerImage();
        getPlayerAttackImage();
        setItems();
    }

    public void setDefaultValues() {

        worldX = gp.tileSize * 26;
        worldY = gp.tileSize * 18;
        speed = 4;
        direction = "down";

        // PLAYER STATUS
        level = 1;
        maxLife = 6;
        life = maxLife;
        maxArrows = 0;
        arrows = 0;
        strength = 1; // the more strength he has , the more damage he does
        dexterity = 1; // the more dexterity he has , the less damage he takes
        exp = 0;
        nextLevelExp = 5;
        money = 0;
         currentWeapon = new OBJ_Sword(gp);
         currentShield = new OBJ_Shield(gp);


        // FLECHAS, NO FIREBALL
        projectile = new OBJ_FireBall(gp);
        attack = getAttack(); // the total attack value is decided by strength and weapon
        defense = getDefense(); // the total defense value is decided by dexterity and shield

    }

    public void setDefaultPositions() {

        // worldX = gp.tileSize * 26;
        // worldY = gp.tileSize * 18;

        //CASA INICIAL
        worldX = gp.tileSize * 20;
        worldY = gp.tileSize * 23;
        direction = "down";

    }

    public void restoreLifeAndAmmo() {

        life = maxLife;
        arrows = 0;
        invincible = false;

        if(money >=50) {
            money = money - 50;

        }else if(money < 50) {

            money = 0;

        }
       

    }

    public void setItems() {

        inventory.clear();
        inventory.add(currentWeapon);
        inventory.add(currentShield);

    }

    public int getAttack() {

        attackArea = currentWeapon.attackArea;
        return attack = strength * currentWeapon.attackValue;

    }

    public int getDefense() {

        return defense = dexterity * currentShield.defenseValue;

    }

    public void getPlayerImage() {

        up1 = setup("/player/up1", gp.tileSize, gp.tileSize);
        up2 = setup("/player/up2", gp.tileSize, gp.tileSize);
        down1 = setup("/player/down1", gp.tileSize, gp.tileSize);
        down2 = setup("/player/down2", gp.tileSize, gp.tileSize);
        left1 = setup("/player/left1", gp.tileSize, gp.tileSize);
        left2 = setup("/player/left2", gp.tileSize, gp.tileSize);
        right1 = setup("/player/right1", gp.tileSize, gp.tileSize);
        right2 = setup("/player/right2", gp.tileSize, gp.tileSize);

    }

    public void getPlayerAttackImage() {

        if (currentWeapon.type == type_sword && currentWeapon.name == "Espada vieja") {

            attackUp1 = setup("/player/attkup1", gp.tileSize, gp.tileSize * 2);
            attackUp2 = setup("/player/attkup2", gp.tileSize, gp.tileSize * 2);
            attackDown1 = setup("/player/attkdown1", gp.tileSize, gp.tileSize * 2);
            attackDown2 = setup("/player/attkdown2", gp.tileSize, gp.tileSize * 2);
            attackLeft1 = setup("/player/attkleft1", gp.tileSize * 2, gp.tileSize);
            attackLeft2 = setup("/player/attkleft2", gp.tileSize * 2, gp.tileSize);
            attackRight1 = setup("/player/attkright1", gp.tileSize * 2, gp.tileSize);
            attackRight2 = setup("/player/attkright2", gp.tileSize * 2, gp.tileSize);

        }if(currentWeapon.type == type_sword && currentWeapon.name == "Espada de slime"){

            attackUp1 = setup("/player/attkup1", gp.tileSize, gp.tileSize * 2);
            attackUp2 = setup("/player/attkupslime", gp.tileSize, gp.tileSize * 2);
            attackDown1 = setup("/player/attkdown1", gp.tileSize, gp.tileSize * 2);
            attackDown2 = setup("/player/attdownslime", gp.tileSize, gp.tileSize * 2);
            attackLeft1 = setup("/player/attkleft1", gp.tileSize * 2, gp.tileSize);
            attackLeft2 = setup("/player/attkleftslime", gp.tileSize * 2, gp.tileSize);
            attackRight1 = setup("/player/attkright1", gp.tileSize * 2, gp.tileSize);
            attackRight2 = setup("/player/attkrightslime", gp.tileSize * 2, gp.tileSize);

        }if(currentWeapon.type == type_sword && currentWeapon.name == "Espada de slime II"){

            attackUp1 = setup("/player/attkup1", gp.tileSize, gp.tileSize * 2);
            attackUp2 = setup("/player/attkupslime", gp.tileSize, gp.tileSize * 2);
            attackDown1 = setup("/player/attkdown1", gp.tileSize, gp.tileSize * 2);
            attackDown2 = setup("/player/attdownslime", gp.tileSize, gp.tileSize * 2);
            attackLeft1 = setup("/player/attkleft1", gp.tileSize * 2, gp.tileSize);
            attackLeft2 = setup("/player/attkleftslime", gp.tileSize * 2, gp.tileSize);
            attackRight1 = setup("/player/attkright1", gp.tileSize * 2, gp.tileSize);
            attackRight2 = setup("/player/attkrightslime", gp.tileSize * 2, gp.tileSize);

        }if(currentWeapon.type == type_sword && currentWeapon.name == "Espada de Diamante"){

            attackUp1 = setup("/player/attkup1", gp.tileSize, gp.tileSize * 2);
            attackUp2 = setup("/player/attkupdiamond2", gp.tileSize, gp.tileSize * 2);
            attackDown1 = setup("/player/attkdown1", gp.tileSize, gp.tileSize * 2);
            attackDown2 = setup("/player/attkdowndiamond2", gp.tileSize, gp.tileSize * 2);
            attackLeft1 = setup("/player/attkleft1", gp.tileSize * 2, gp.tileSize);
            attackLeft2 = setup("/player/attkleftdiamond2", gp.tileSize * 2, gp.tileSize);
            attackRight1 = setup("/player/attkright1", gp.tileSize * 2, gp.tileSize);
            attackRight2 = setup("/player/attkrightdiamond2", gp.tileSize * 2, gp.tileSize);

        }if(currentWeapon.type == type_sword && currentWeapon.name == "Espada de Fuego"){

            attackUp1 = setup("/player/attkup1", gp.tileSize, gp.tileSize * 2);
            attackUp2 = setup("/player/attkupflame2", gp.tileSize, gp.tileSize * 2);
            attackDown1 = setup("/player/attkdown1", gp.tileSize, gp.tileSize * 2);
            attackDown2 = setup("/player/attkdownflame2", gp.tileSize, gp.tileSize * 2);
            attackLeft1 = setup("/player/attkleft1", gp.tileSize * 2, gp.tileSize);
            attackLeft2 = setup("/player/attkleftflame2", gp.tileSize * 2, gp.tileSize);
            attackRight1 = setup("/player/attkright1", gp.tileSize * 2, gp.tileSize);
            attackRight2 = setup("/player/attkrightflame2", gp.tileSize * 2, gp.tileSize);

        }if(currentWeapon.type == type_sword && currentWeapon.name == "Espada Demoníaca"){

            attackUp1 = setup("/player/attkup1", gp.tileSize, gp.tileSize * 2);
            attackUp2 = setup("/player/attkupdemon2", gp.tileSize, gp.tileSize * 2);
            attackDown1 = setup("/player/attkdown1", gp.tileSize, gp.tileSize * 2);
            attackDown2 = setup("/player/attkdowndemon2", gp.tileSize, gp.tileSize * 2);
            attackLeft1 = setup("/player/attkleft1", gp.tileSize * 2, gp.tileSize);
            attackLeft2 = setup("/player/attkleftdemon2", gp.tileSize * 2, gp.tileSize);
            attackRight1 = setup("/player/attkright1", gp.tileSize * 2, gp.tileSize);
            attackRight2 = setup("/player/attkrightdemon2", gp.tileSize * 2, gp.tileSize);

        } else if(currentWeapon.type == type_axe && currentWeapon.name == "Hacha"){

            attackUp1 = setup("/player/attkup1", gp.tileSize, gp.tileSize * 2);
            attackUp2 = setup("/player/axe_up", gp.tileSize, gp.tileSize * 2);
            attackDown1 = setup("/player/attkdown1", gp.tileSize, gp.tileSize * 2);
            attackDown2 = setup("/player/axe_down", gp.tileSize, gp.tileSize * 2);
            attackLeft1 = setup("/player/attkleft1", gp.tileSize * 2, gp.tileSize);
            attackLeft2 = setup("/player/axe_left", gp.tileSize * 2, gp.tileSize);
            attackRight1 = setup("/player/attkright1", gp.tileSize * 2, gp.tileSize);
            attackRight2 = setup("/player/axe_right", gp.tileSize * 2, gp.tileSize);

        }

    }

    public void update() {

        if (attacking == true) {

            attacking();

        } else if

        (keyH.upPressed == true || keyH.downPressed == true ||
                keyH.leftPressed == true || keyH.rightPressed == true || keyH.enterPressed == true) {

            if (keyH.upPressed == true) {
                direction = "up";

            } else if (keyH.downPressed == true) {
                direction = "down";

            } else if (keyH.leftPressed == true) {
                direction = "left";

            } else if (keyH.rightPressed == true) {
                direction = "right";

            }

            // check the tile collision

            collisionOn = false;
            gp.cChecker.checkTile(this);

            // check object collision

            int objIndex = gp.cChecker.checkObject(this, true);
            pickUpObject(objIndex);

            // Check NPC collision
            int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
            interactNPC(npcIndex);

            // CHECK MONSTER COLLISION
            int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
            contactMonster(monsterIndex);

            // CHECK INTERACTIVE TILE COLLISION
            int iTileIndex = gp.cChecker.checkEntity(this, gp.iTile);

            // check event
            gp.eHandler.checkEvent();

            // if collision is false player can move

            if (collisionOn == false && keyH.enterPressed == false) {
                switch (direction) {
                    case "up":
                        worldY = worldY - speed;
                        break;
                    case "down":
                        worldY = worldY + speed;
                        break;
                    case "left":
                        worldX = worldX - speed;
                        break;
                    case "right":
                        worldX = worldX + speed;
                        break;
                }

            }

            if (keyH.enterPressed == true && attackCancel == false) {

                attacking = true;
                sprinteCounter = 0;

            }

            attackCancel = false;

            gp.keyH.enterPressed = false;

            sprinteCounter++;
            if (sprinteCounter > 12) {

                if (spriteNum == 1) {

                    spriteNum = 2;

                } else if (spriteNum == 2) {

                    spriteNum = 1;
                }
                sprinteCounter = 0;

            }

        }

        if(gp.keyH.shotKeyPressed == true && projectile.alive == false && shotAvailableCounter == 30 && projectile.haveResource(this) == true) {

            //SET DEFAULT COORDINATES, DIRECTION AND USER
            projectile.set(worldX, worldY, direction, true, this);

            // SUBTRACT THE COST
            projectile.subtractResource(this);

            // ADD IT TO THE ARRAYLIST
            gp.projectileList.add(projectile);

            shotAvailableCounter = 0;

        }

        // This needs to be outside of key statement
        if (invincible == true) {

            invincibleCounter++;
            if (invincibleCounter > 60) {

                invincible = false;
                invincibleCounter = 0;
            }

        }
        if(shotAvailableCounter < 30) {

            shotAvailableCounter++;

        }
        if(life > maxLife) {

            life = maxLife;
    
        }
        if(arrows > maxArrows) {

            arrows = maxArrows;
    
        }

        if(life <= 0){
            gp.gameState = gp.gameOverState;

        }

    }

    public void attacking() {

        sprinteCounter++;

        if (sprinteCounter <= 5) {
            spriteNum = 1;
        }
        if (sprinteCounter > 5 && sprinteCounter <= 25) {
            spriteNum = 2;

            // save the current worldX, worldY, and solidArea
            int currentWorldX = worldX;
            int currentWorldY = worldY;
            int solidAreaWidth = solidArea.width;
            int solidAreaHeight = solidArea.height;

            // adjust players worldX/Y for the attackArea
            switch (direction) {
                case "up":
                    worldY = worldY - attackArea.height;
                    break;

                case "down":
                    worldY = worldY + gp.tileSize / 2;

                    break;
                case "left":
                    worldX = worldX - attackArea.width;
                    break;
                case "right":
                    worldX = worldX + gp.tileSize / 2;
                    break;
            }
            // attackArea becomes solidArea
            solidArea.width = attackArea.width;
            solidArea.height = attackArea.height;

            // Check collision with the updated worldX, worldY, and solidArea
            int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
            damageMonster(monsterIndex, attack);

            int iTileIndex = gp.cChecker.checkEntity(this, gp.iTile);
            damageInteractiveTile(iTileIndex);

            // After checking collision, restore the original data
            worldX = currentWorldX;
            worldY = currentWorldY;
            solidArea.width = solidAreaWidth;
            solidArea.height = solidAreaHeight;

        }
        if (sprinteCounter > 25) {
            spriteNum = 1;
            sprinteCounter = 0;
            attacking = false;
        }

    }

    public void pickUpObject(int i) {

        if (i != 999) {

            // PICKUP ONLY ITEMS
            if(gp.obj[gp.currentMap][i].type == type_pickup_only){

                gp.obj[gp.currentMap][i].use(this);
                gp.obj[gp.currentMap][i] = null;

            }

            else {

                // INVENTORY ITEMS
                String text;

                if (inventory.size() != maxInventorySize) {
    
                    inventory.add(gp.obj[gp.currentMap][i]);
    
                    text = "Has obtenido " + gp.obj[gp.currentMap][i].name + "!";
    
                } else {
    
                    text = "Tu inventario está lleno";
    
                }
                gp.ui.addMessage(text);
                gp.obj[gp.currentMap][i] = null;

            }


        }

    }

    public void interactNPC(int i) {

        if (gp.keyH.enterPressed == true) {

            if (i != 999) {
                attackCancel = true;
                gp.gameState = gp.dialogueState;
                gp.npc[gp.currentMap][i].speak();

            }

        }

    }

    public void contactMonster(int i) {

        if (i != 999) {

            if (invincible == false && gp.monster[gp.currentMap][i].dying == false) {

                int damage = gp.monster[gp.currentMap][i].attack - defense;
                if (damage < 0) {

                    damage = 0;

                }

                life -= damage;
                invincible = true;
            }

        }

    }

    public void damageMonster(int i, int attack) {

        if (i != 999) {

            if (gp.monster[gp.currentMap][i].invincible == false) {

                int damage = attack - gp.monster[gp.currentMap][i].defense;
                if (damage < 0) {

                    damage = 0;

                }

                gp.monster[gp.currentMap][i].life -= damage;
                gp.ui.addMessage(damage + " de daño!");

                gp.monster[gp.currentMap][i].invincible = true;
                gp.monster[gp.currentMap][i].damageReaction();

                if (gp.monster[gp.currentMap][i].life <= 0) {
                    gp.monster[gp.currentMap][i].dying = true;
                    gp.ui.addMessage("¡Mataste a " + gp.monster[gp.currentMap][i].name + "!");
                    exp += gp.monster[gp.currentMap][i].exp;
                    gp.ui.addMessage("¡" + gp.monster[gp.currentMap][i].exp + " de experiencia obtenidos!");
                    checkLevelUp();

                }

            }

        }

    }

    public void damageInteractiveTile(int i) {

        if(i != 999 && gp.iTile[gp.currentMap][i].destructible == true && gp.iTile[gp.currentMap][i].isCorrectItem(this) == true && gp.iTile[gp.currentMap][i].invincible == false) {
          
            gp.iTile[gp.currentMap][i].life--;
            gp.iTile[gp.currentMap][i].invincible = true;

            //generate particle
            generateParticle(gp.iTile[gp.currentMap][i], gp.iTile[gp.currentMap][i]);

            if(gp.iTile[gp.currentMap][i].life == 0) {

                gp.iTile[gp.currentMap][i] = gp.iTile[gp.currentMap][i].getDestroyedForm();

            }

        }

    }

    public void checkLevelUp() {

        if (exp >= nextLevelExp) {

            level++;
            nextLevelExp = nextLevelExp * 2;
            maxLife += 2;
            maxArrows +=1;
            strength++;
            dexterity++;
            attack = getAttack();
            defense = getDefense();
            

            gp.gameState = gp.dialogueState;
            gp.ui.currentDialogue = "¡Has subido al nivel " + level + "!\n Tus estadísticas han aumentado.";

        }

    }

    public void selectItem() {

        int itemIndex = gp.ui.getItemIndexOnSlot();

        if (itemIndex < inventory.size()) {

            Entity selectedItem = inventory.get(itemIndex);

            if (selectedItem.type == type_sword || selectedItem.type == type_axe) {

                currentWeapon = selectedItem;
                attack = getAttack();
                getPlayerAttackImage();
            }
            if (selectedItem.type == type_shield) {
                currentShield = selectedItem;
                defense = getDefense();
            }
            if (selectedItem.type == type_consumable) {

                selectedItem.use(this);
                inventory.remove(itemIndex);

            }
        }

    }

    public void draw(Graphics2D g2) {

        BufferedImage image = null;
        int tempScreenX = screenX;
        int tempScreenY = screenY;

        switch (direction) {

            case "up":
                if (attacking == false) {

                    if (spriteNum == 1) {
                        image = up1;
                    }

                    if (spriteNum == 2) {
                        image = up2;
                    }

                }
                if (attacking == true) {
                    tempScreenY = screenY - gp.tileSize;
                    if (spriteNum == 1) {
                        image = attackUp1;
                    }

                    if (spriteNum == 2) {
                        image = attackUp2;
                    }

                }

                break;

            case "down":

                if (attacking == false) {

                    if (spriteNum == 1) {

                        image = down1;

                    }
                    if (spriteNum == 2) {

                        image = down2;

                    }

                }
                if (attacking == true) {

                    if (spriteNum == 1) {
                        image = attackDown1;
                    }

                    if (spriteNum == 2) {
                        image = attackDown2;
                    }

                }

                break;

            case "left":

                if (attacking == false) {

                    if (spriteNum == 1) {

                        image = left1;

                    }
                    if (spriteNum == 2) {

                        image = left2;

                    }

                }
                if (attacking == true) {
                    tempScreenX = screenX - gp.tileSize;
                    if (spriteNum == 1) {
                        image = attackLeft1;
                    }

                    if (spriteNum == 2) {
                        image = attackLeft2;
                    }

                }

                break;

            case "right":

                if (attacking == false) {

                    if (spriteNum == 1) {

                        image = right1;

                    }
                    if (spriteNum == 2) {

                        image = right2;
                    }

                }
                if (attacking == true) {

                    if (spriteNum == 1) {
                        image = attackRight1;
                    }

                    if (spriteNum == 2) {
                        image = attackRight2;
                    }

                }

                break;

        }

        if (invincible == true) {

            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));

        }

        g2.drawImage(image, tempScreenX, tempScreenY, null);

        // RESET ALPHA
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));

        // DIBUJAR HITBOX PJ
        // g2.setColor(Color.red);
        // g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width,
        // solidArea.height);

        // DEBUG INVINCIBLE TIME
        // g2.setFont(new Font("Arial", Font.PLAIN, 26));
        // g2.setColor(Color.white);
        // g2.drawString("Invincible: "+invincibleCounter, 10, 400);

        // DEBUG
        // AttackArea
        // tempScreenX = screenX + solidArea.x;
        // tempScreenY = screenY + solidArea.y;
        // switch(direction) {
        // case "up": tempScreenY = screenY - attackArea.height; break;
        // case "down": tempScreenY = screenY + gp.tileSize; tempScreenX = screenX -
        // (attackArea.width/6); break;
        // case "left": tempScreenX = screenX - attackArea.width; break;
        // case "right": tempScreenX = screenX + gp.tileSize; break;
        // }
        // g2.setColor(Color.red);
        // g2.setStroke(new BasicStroke(1));
        // g2.drawRect(tempScreenX, tempScreenY, attackArea.width, attackArea.height);
    }

}
