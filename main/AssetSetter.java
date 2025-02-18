package main;

import entity.NPC_Ale;
import entity.NPC_Man;
import monster.MON_BlueSlime;
import monster.MON_GreenSkeleton;
import monster.MON_GreenSlime;
import monster.MON_RedSkeleton;
import monster.MON_RedSlime;
import object.OBJ_Ammo;
import object.OBJ_Axe;
import object.OBJ_CoinGold;
import object.OBJ_Heart;
//import object.OBJ_Axe;
//import object.OBJ_Door;
import object.OBJ_HpPotion;
import object.OBJ_Key;
import object.OBJ_KeyBronze;
import object.OBJ_KeySilver;
import object.OBJ_Shield2;
import object.OBJ_Sword1;
import object.OBJ_Sword2;
import object.OBJ_Sword3;
import object.OBJ_Sword4;
import object.OBJ_Sword5;
import tileinteractive.IT_DryTree;

// import object.OBJ_Boots;
// import object.OBJ_Chest;
// import object.OBJ_Door;
// import object.OBJ_Key;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp) {

        this.gp = gp;

    }

    public void setObject() {

        int mapNum = 1;
        int i = 0;
        
        gp.obj[mapNum][i] = new OBJ_Shield2(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 35;
        gp.obj[mapNum][i].worldY = gp.tileSize * 10;
        i++;
        gp.obj[mapNum][i] = new OBJ_HpPotion(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 20;
        gp.obj[mapNum][i].worldY = gp.tileSize * 19;
        i++;
        gp.obj[2][i] = new OBJ_Key(gp);
        gp.obj[2][i].worldX = gp.tileSize * 24;
        gp.obj[2][i].worldY = gp.tileSize * 18;
        i++;
        gp.obj[mapNum][i] = new OBJ_Sword1(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 31;
        gp.obj[mapNum][i].worldY = gp.tileSize * 23;
        i++;
        gp.obj[mapNum][i] = new OBJ_KeySilver(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 31;
        gp.obj[mapNum][i].worldY = gp.tileSize * 24;
        i++;
        gp.obj[mapNum][i] = new OBJ_KeyBronze(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 31;
        gp.obj[mapNum][i].worldY = gp.tileSize * 25;
        i++;
        gp.obj[mapNum][i] = new OBJ_Sword2(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 33;
        gp.obj[mapNum][i].worldY = gp.tileSize * 23;
        i++;
        gp.obj[mapNum][i] = new OBJ_Sword3(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 35;
        gp.obj[mapNum][i].worldY = gp.tileSize * 23;
        i++;
        gp.obj[mapNum][i] = new OBJ_Sword4(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 37;
        gp.obj[mapNum][i].worldY = gp.tileSize * 23;
        i++;
        gp.obj[mapNum][i] = new OBJ_Sword5(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 39;
        gp.obj[mapNum][i].worldY = gp.tileSize * 23;
        i++;
        gp.obj[mapNum][i] = new OBJ_Axe(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 41;
        gp.obj[mapNum][i].worldY = gp.tileSize * 23;
        i++;
        gp.obj[mapNum][i] = new OBJ_CoinGold(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 31;
        gp.obj[mapNum][i].worldY = gp.tileSize * 25;
        i++;
        gp.obj[mapNum][i] = new OBJ_Heart(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 44;
        gp.obj[mapNum][i].worldY = gp.tileSize * 25;
        i++;
        gp.obj[mapNum][i] = new OBJ_Ammo(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 43;
        gp.obj[mapNum][i].worldY = gp.tileSize * 25;
        i++;

        // gp.obj[i] = new OBJ_Axe(gp);
        // gp.obj[i].worldX = gp.tileSize * 18;
        // gp.obj[i].worldY = gp.tileSize * 7;
        // i++;
    }

    public void setNPC() {

        int mapNum = 0;
        int i = 0;

        gp.npc[2][i] = new NPC_Man(gp);
        gp.npc[2][i].worldX = gp.tileSize * 22;
        gp.npc[2][i].worldY = gp.tileSize * 19;
        i++;

        gp.npc[mapNum][i] = new NPC_Ale(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 20;
        gp.npc[mapNum][i].worldY = gp.tileSize * 16;
        i++;

    }

    public void setMonster() {

        int mapNum = 1;
        int i = 0;

        gp.monster[mapNum][i] = new MON_GreenSlime(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 23;
        gp.monster[mapNum][i].worldY = gp.tileSize * 21;
        i++;
        gp.monster[mapNum][i] = new MON_GreenSlime(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 19;
        gp.monster[mapNum][i].worldY = gp.tileSize * 9;
        i++;
        gp.monster[mapNum][i] = new MON_GreenSlime(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 18;
        gp.monster[mapNum][i].worldY = gp.tileSize * 8;
        i++;
        gp.monster[mapNum][i] = new MON_BlueSlime(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 17;
        gp.monster[mapNum][i].worldY = gp.tileSize * 8;
        i++;
        gp.monster[mapNum][i] = new MON_RedSlime(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 16;
        gp.monster[mapNum][i].worldY = gp.tileSize * 8;
        i++;
        gp.monster[mapNum][i] = new MON_GreenSkeleton(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 27;
        gp.monster[mapNum][i].worldY = gp.tileSize * 8;
        i++;
        gp.monster[mapNum][i] = new MON_RedSkeleton(gp);
        gp.monster[mapNum][i].worldX = gp.tileSize * 28;
        gp.monster[mapNum][i].worldY = gp.tileSize * 8;
        i++;
    }

    public void setInteractiveTile() {

        int mapNum = 1;
        int i = 0;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 40, 10);
        i++;
    }

}
