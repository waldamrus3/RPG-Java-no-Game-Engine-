package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

import entity.Entity;
import entity.Player;
import tile.TileManager;
import tileinteractive.InteractiveTile;

public class GamePanel extends JPanel implements Runnable {

    // screen settings

    final int originalTileSize = 16; // 16x16 tile
    final int scale = 3;

    public final int tileSize = originalTileSize * scale; // 48x48 tile
    public final int maxScreenCol = 20;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol; // if maxScreenCol = 16 --> 768 pixels | if maxScreenCol =
                                                            // 20 -- >960 pixels
    public final int screenHeight = tileSize * maxScreenRow; // if maxScreenRow = 12 --> 576 pixels | if maxScreenRow =
                                                             // 20 -- >960 pixels

    // world settings
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;

    public final int maxMap = 25;
    //MAPA INICIAL
    public int currentMap = 1;

    public final int worldWidth = tileSize * maxWorldCol;
    public final int worldHeight = tileSize * maxWorldRow;



    // FOR FULLSCREEN
    int screenWidth2 = screenWidth;
    int screenHeight2 = screenHeight;
    BufferedImage tempScreen;
    Graphics2D g2;
    public boolean fullScreenOn = false;

    // FPS

    int FPS = 60;

    // SYSTEM
    TileManager tileM = new TileManager(this);
    public KeyHandler keyH = new KeyHandler(this);
    Config config = new Config(this);
    Thread gameThread;
    public CollisionChecker cChecker = new CollisionChecker(this);
    public AssetSetter aSetter = new AssetSetter(this);

    public UI ui = new UI(this);

    public EventHandler eHandler = new EventHandler(this);

    // ENTITY AND OBJECT
    public Player player = new Player(this, keyH);

    // Cantidad Objetos en el mapa
    public Entity obj[][] = new Entity[maxMap][40];

    // Cantidad de NPC
    public Entity npc[][] = new Entity[maxMap][20];
    // Cantidad de MONSTRUOS
    public Entity monster[][] = new Entity[maxMap][20];
    // Cantidad de TILES INTERACTIVAS
    public InteractiveTile iTile[][] = new InteractiveTile[maxMap][50];

    public ArrayList<Entity> projectileList = new ArrayList<>();

    // PARTICULAS
    public ArrayList<Entity> particleList = new ArrayList<>();

    ArrayList<Entity> entityList = new ArrayList<>();

    // GAME STATE
    public int gameState;
    public final int titleState = 0;
    public final int playState = 1;
    public final int pauseState = 2;
    public final int dialogueState = 3;
    public final int characterState = 4;
    public final int optionsState = 5;
    public final int gameOverState = 6;

    public GamePanel() {

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);

    }

    public void setupGame() {

        aSetter.setObject();
        aSetter.setNPC();
        aSetter.setMonster();
        aSetter.setInteractiveTile();

        gameState = titleState;

        tempScreen = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
        g2 = (Graphics2D) tempScreen.getGraphics();

        if (fullScreenOn == true) {

            setFullScreen();
        }

    }

    public void retry() {

        player.setDefaultPositions();
        player.restoreLifeAndAmmo();
        aSetter.setNPC();
        aSetter.setMonster();

    }

    public void restart() {

        player.setDefaultValues();
        // player.setDefaultPositions();
        // player.restoreLifeAndAmmo();
        player.setItems();
        aSetter.setObject();
        aSetter.setNPC();
        aSetter.setMonster();
        aSetter.setInteractiveTile();

    }

    public void setFullScreen() {

        // GET LOCAL SCREEN DEVICE
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        gd.setFullScreenWindow(App.window);

        // GET FULL SCREEN WIDTH AND HEIGHT

        screenWidth2 = App.window.getWidth();
        screenHeight2 = App.window.getHeight();

    }

    public void startGameThread() {

        gameThread = new Thread(this);
        gameThread.start();

    }

    public void run() {

        double drawInterval = 1000000000 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while (gameThread != null) {

            currentTime = System.nanoTime();

            delta = delta + (currentTime - lastTime) / drawInterval;
            timer = timer + (currentTime - lastTime);
            lastTime = currentTime;

            if (delta >= 1) {

                update();
                // repaint(); este metodo es para el draw en el JPanel, pero para fullscreen
                // usamos el g2 en el TempScreen, el metodo de abajo vaya.
                drawToTempScreen();
                drawToScreen();
                delta--;
                drawCount++;

            }

            if (timer >= 1000000000) {

                System.out.println("FPS: " + drawCount);
                drawCount = 0;
                timer = 0;

            }

        }

    }

    public void update() {

        if (gameState == playState) {

            // PLAYER
            player.update();

            // NPC
            for (int i = 0; i < npc[1].length; i++) {
                if (npc[currentMap][i] != null) {

                    npc[currentMap][i].update();
                }
            }

            for (int i = 0; i < monster[1].length; i++) {

                if (monster[currentMap][i] != null) {
                    if (monster[currentMap][i].alive == true && monster[currentMap][i].dying == false) {

                        monster[currentMap][i].update();
                    }
                    if (monster[currentMap][i].alive == false) {

                        monster[currentMap][i].checkDrop();

                        monster[currentMap][i] = null;
                    }

                }

            }
            // PROJECTILE
            for (int i = 0; i < projectileList.size(); i++) {

                if (projectileList.get(i) != null) {
                    if (projectileList.get(i).alive == true) {

                        projectileList.get(i).update();
                    }
                    if (projectileList.get(i).alive == false) {

                        projectileList.remove(i);
                    }

                }

            }

            // PARTICLE
            for (int i = 0; i < particleList.size(); i++) {

                if (particleList.get(i) != null) {
                    if (particleList.get(i).alive == true) {

                        particleList.get(i).update();
                    }
                    if (particleList.get(i).alive == false) {

                        particleList.remove(i);
                    }

                }

            }

            // TILES INTERACTIVAS / DESTRUCTIBLES

            for (int i = 0; i < iTile[1].length; i++) {

                if (iTile[currentMap][i] != null) {

                    iTile[currentMap][i].update();

                }

            }

        }
        if (gameState == pauseState) {

            // nothing

        }

    }

    public void drawToTempScreen() {

        // DEBUG
        long drawStart = 0;
        if (keyH.showDebugText == true) {

            drawStart = System.nanoTime();

        }

        // TITLE SCREEN
        if (gameState == titleState) {

            ui.draw(g2);

        }
        // OTHERS
        else {

            // TILE
            tileM.draw(g2);

            // INTERACTIVE TILE
            for (int i = 0; i < iTile[1].length; i++) {

                if (iTile[currentMap][i] != null) {

                    iTile[currentMap][i].draw(g2);

                }

            }

            // ADD ENTITYS TO THE LIST
            entityList.add(player);
            for (int i = 0; i < npc[1].length; i++) {

                if (npc[currentMap][i] != null) {

                    entityList.add(npc[currentMap][i]);

                }

            }

            for (int i = 0; i < obj[1].length; i++) {

                if (obj[currentMap][i] != null) {

                    entityList.add(obj[currentMap][i]);

                }

            }

            for (int i = 0; i < monster[1].length; i++) {

                if (monster[currentMap][i] != null) {

                    entityList.add(monster[currentMap][i]);

                }

            }

            for (int i = 0; i < projectileList.size(); i++) {

                if (projectileList.get(i) != null) {

                    entityList.add(projectileList.get(i));

                }

            }

            // PARTICLE
            for (int i = 0; i < particleList.size(); i++) {

                if (particleList.get(i) != null) {

                    entityList.add(particleList.get(i));

                }

            }

            // SORT
            Collections.sort(entityList, new Comparator<Entity>() {

                @Override
                public int compare(Entity e1, Entity e2) {

                    int result = Integer.compare(e1.worldY, e2.worldY);

                    return result;
                }

            });

            // DRAW ENTITYS
            for (int i = 0; i < entityList.size(); i++) {

                entityList.get(i).draw(g2);

            }
            // EMPTY ENTITY LIST
            entityList.clear();

            // UI

            ui.draw(g2);

        }

        // DEBUG
        if (keyH.showDebugText == true) {

            long drawEnd = System.nanoTime();
            long passed = drawEnd - drawStart;

            g2.setFont((new Font("Arial", Font.PLAIN, 20)));
            g2.setColor(Color.white);
            int x = 10;
            int y = 400;
            int lineHeight = 20;

            g2.drawString("WorldX" + player.worldX, x, y);
            y += lineHeight;
            g2.drawString("WorldY" + player.worldY, x, y);
            y += lineHeight;
            g2.drawString("Col" + (player.worldX + player.solidArea.x) / tileSize, x, y);
            y += lineHeight;
            g2.drawString("Row" + (player.worldY + player.solidArea.y) / tileSize, x, y);
            y += lineHeight;

            g2.drawString("Draw time: " + passed, x, y);
            System.out.println("Draw time: " + passed);

        }

    }

    public void drawToScreen() {

        Graphics g = getGraphics();
        g.drawImage(tempScreen, 0, 0, screenWidth2, screenHeight2, null);
        g.dispose();

    }

    // public void paintComponent(Graphics g) {

    // super.paintComponent(g);

    // Graphics2D g2 = (Graphics2D) g;

    // // DEBUG
    // long drawStart = 0;
    // if (keyH.showDebugText == true) {

    // drawStart = System.nanoTime();

    // }

    // // TITLE SCREEN
    // if (gameState == titleState) {

    // ui.draw(g2);

    // }
    // // OTHERS
    // else {

    // // TILE
    // tileM.draw(g2);

    // // INTERACTIVE TILE
    // for(int i = 0; i < iTile.length; i++) {

    // if(iTile[i] != null) {

    // iTile[i].draw(g2);

    // }

    // }

    // // ADD ENTITYS TO THE LIST
    // entityList.add(player);
    // for (int i = 0; i < npc.length; i++) {

    // if (npc[i] != null) {

    // entityList.add(npc[i]);

    // }

    // }

    // for (int i = 0; i < obj.length; i++) {

    // if (obj[i] != null) {

    // entityList.add(obj[i]);

    // }

    // }

    // for (int i = 0; i < monster.length; i++) {

    // if (monster[i] != null) {

    // entityList.add(monster[i]);

    // }

    // }

    // for (int i = 0; i < projectileList.size(); i++) {

    // if (projectileList.get(i) != null) {

    // entityList.add(projectileList.get(i));

    // }

    // }

    // // PARTICLE
    // for (int i = 0; i < particleList.size(); i++) {

    // if (particleList.get(i) != null) {

    // entityList.add(particleList.get(i));

    // }

    // }

    // // SORT
    // Collections.sort(entityList, new Comparator<Entity>() {

    // @Override
    // public int compare(Entity e1, Entity e2) {

    // int result = Integer.compare(e1.worldY, e2.worldY);

    // return result;
    // }

    // });

    // // DRAW ENTITYS
    // for (int i = 0; i < entityList.size(); i++) {

    // entityList.get(i).draw(g2);

    // }
    // // EMPTY ENTITY LIST
    // entityList.clear();

    // // UI

    // ui.draw(g2);

    // }

    // // DEBUG
    // if (keyH.showDebugText == true) {

    // long drawEnd = System.nanoTime();
    // long passed = drawEnd - drawStart;

    // g2.setFont((new Font("Arial", Font.PLAIN,20)));
    // g2.setColor(Color.white);
    // int x = 10;
    // int y = 400;
    // int lineHeight = 20;

    // g2.drawString("WorldX" + player.worldX, x, y); y += lineHeight;
    // g2.drawString("WorldY" + player.worldY, x, y); y += lineHeight;
    // g2.drawString("Col" + (player.worldX + player.solidArea.x)/tileSize, x, y); y
    // += lineHeight;
    // g2.drawString("Row" + (player.worldY + player.solidArea.y)/tileSize, x, y); y
    // += lineHeight;

    // g2.drawString("Draw time: " + passed, x, y);
    // System.out.println("Draw time: " + passed);

    // }

    // g2.dispose();

    // }
}
