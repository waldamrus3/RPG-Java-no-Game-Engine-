package main;

public class EventHandler {

    GamePanel gp;
    EventRect eventRect[][][];

    int previousEventX, previousEventY;
    boolean canTouchEvent = true;

    public EventHandler(GamePanel gp) {

        this.gp = gp;

        eventRect = new EventRect[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];

        int map = 0;
        int col = 0;
        int row = 0;
        while (map < gp.maxMap && col < gp.maxWorldCol && row < gp.maxWorldRow) {

            eventRect[map][col][row] = new EventRect();
            eventRect[map][col][row].x = 23;
            eventRect[map][col][row].y = 23;
            eventRect[map][col][row].width = 2;
            eventRect[map][col][row].height = 2;
            eventRect[map][col][row].eventRectDefaultX = eventRect[map][col][row].x;
            eventRect[map][col][row].eventRectDefaultY = eventRect[map][col][row].y;

            col++;

            if (col == gp.maxWorldCol) {

                col = 0;
                row++;

                if(row == gp.maxWorldRow) {

                    row = 0;
                    map++;

                }

            }

        }
    }

    public void checkEvent() {

        // CHECK IF THE PLAYER PJ IS MORE THAT 1 TILE AWAY FROM THE LAST EVENT

        int xDistance = Math.abs(gp.player.worldX - previousEventX);
        int yDistance = Math.abs(gp.player.worldY - previousEventY);
        int distance = Math.max(xDistance, yDistance);

        if (distance > gp.tileSize) {

            canTouchEvent = true;

        }
        if (canTouchEvent == true) {

           // if (hit(18, 7, "right") == true) { damagePit(18,7,gp.dialogueState); }

            if (hit(1, 16,7,"up") == true) { healingPool(16,7,gp.dialogueState);}

          else if(hit(0, 21, 25, "any") == true) { teleport(1, 27, 22); }

          else if(hit(1, 27, 21, "any") == true) { teleport(0, 21, 25); }

          else if(hit(1, 38, 21, "any") == true) { teleport(2, 22, 21);}

          else if(hit(2, 22, 21, "any") == true) { teleport(1, 38, 21);}

        }

      

     


    }

    public boolean hit(int map, int col, int row, String reqDirection) {

        boolean hit = false;

        if(map == gp.currentMap) {

            gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
            gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;
            eventRect[map][col][row].x = col * gp.tileSize + eventRect[map][col][row].x;
            eventRect[map][col][row].y = row * gp.tileSize + eventRect[map][col][row].y;
    
            if (gp.player.solidArea.intersects(eventRect[map][col][row]) && eventRect[map][col][row].eventDone == false) {
    
                if (gp.player.direction.contentEquals(reqDirection) || reqDirection.contentEquals("any")) {
                    hit = true;
    
                    previousEventX = gp.player.worldX;
                    previousEventY = gp.player.worldY;
                }
    
            }
    
            gp.player.solidArea.x = gp.player.solidAreaDefaultX;
            gp.player.solidArea.y = gp.player.solidAreaDefaultY;
            eventRect[map][col][row].x = eventRect[map][col][row].eventRectDefaultX;
            eventRect[map][col][row].y = eventRect[map][col][row].eventRectDefaultY;

        }

        return hit;

    }

    public void damagePit(int col, int row, int gameState) {

        gp.gameState = gameState;
        gp.ui.currentDialogue = "You fall into a pit!";
        gp.player.life -= 1;

        // Una vez ocurra el evento no podrá volver a ocurrir, aunque se intente activar voluntariamente
        eventRect[gp.currentMap][col][row].eventDone = true;

        //Necesitas alejarte 1 TILE del evento para volver a poder triggerearlo (activarlo)
        canTouchEvent = false;

    }

    public void healingPool(int col, int row, int gameState) {

        System.out.println("healing");

        if (gp.keyH.enterPressed == true) {

            gp.gameState = gameState;
            gp.player.attackCancel = true;
            gp.ui.currentDialogue = "You drink from a healing pool!\nHealth recovered.";
            gp.player.life = gp.player.maxLife;
            gp.player.arrows = gp.player.maxArrows;
            gp.aSetter.setMonster();
        }
    }

    public void noSwim(int gameState) {

        gp.gameState = gameState;
        gp.ui.currentDialogue = "'Prohibido nadar.'";

    }

    public void controles(int gameState) {

        gp.gameState = gameState;
        gp.ui.currentDialogue = "'Usa 'W' 'A' 'S' 'D' para moverte.\n'O' para cerrar ventanas.\n'Esc' para pausar.'";

    }

    public void teleport(int map, int col, int row) {

        gp.currentMap = map;
        gp.player.worldX = gp.tileSize * col;
        gp.player.worldY = gp.tileSize * row;

        previousEventX = gp.player.worldX;
        previousEventY = gp.player.worldY;
        canTouchEvent = false;

    }

}
