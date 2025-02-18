package tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;

import main.GamePanel;
import main.UtilityTool;

public class TileManager {

    GamePanel gp;
    public Tile[] tile;
    public int mapTileNum[][][];

    public TileManager(GamePanel gp) {

        this.gp = gp;

        tile = new Tile[70];
        mapTileNum = new int[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];
        

        getTileImage();
        loadMap("/resources/maps/casainicio.txt", 0);
        loadMap("/resources/maps/worldmap1.txt", 1);
        loadMap("/resources/maps/casaNPC1.txt", 2);
        
    }

    public void getTileImage() {

            setup(10, "waterdown", true);
            setup(22, "grass", false);
            setup(20, "grass3", false);
            
            
            setup(21, "water", true);
            setup(25, "tree10", true);
            setup(23, "sands", false);
            setup(29, "piedras", false);
            setup(26, "sandswater", false);
            setup(27, "stonewall", false);
            setup(28, "stonewalltopedge", false);
            setup(11, "verticaldirtleft", false);    
            setup(12, "verticaldirtright", false);

            setup(13, "midfrontwall", true);
            setup(14, "leftfrontwall", true);
            setup(15, "rightfrontwall", true);
            setup(16, "downfrontwall", true);
            setup(17, "topleftcornerwall", true);
            setup(18, "toprightcornerwall", true);
            setup(19, "verticalwall", true);
            setup(30, "leftdoorwall", true);
            setup(31, "rightdoorwall", true);
            setup(32, "floor", false);
            setup(33, "taburetee", true);
            setup(34, "table1", true);
            setup(35, "table2", true);

            setup(36, "closet1", true);
            setup(37, "closet2", true);
            setup(38, "closet3", true);
            setup(39, "closet4", true);
            
            setup(40, "fence1", true);

            setup(41, "dirtcornerdownleft", false);
            setup(42, "dirtcornerdownright", false);
            setup(43, "horizontaldirtup", false);
            setup(44, "horizontaldirtrightdown", false);
            setup(45, "dirtcornerdownleft", false);
            setup(46, "dirtcornerdownright", false);
            setup(47, "dirtinnerconer1", false);
            setup(48, "dirtinnerconer2", false);
            setup(49, "dirtinnerconer3", false);
            setup(50, "dirtinnerconer4", false);
            setup(51, "dirtcornertopright", false);
            setup(52, "dirtcornertopleft", false);

            setup(53, "black", true);
            setup(54, "tatami", false);

       
    }

    public void setup(int index, String imageName, boolean collision) {

        UtilityTool uTool = new UtilityTool();

        try {

            tile[index] = new Tile();
            tile[index].image = ImageIO.read(getClass().getResourceAsStream("/resources/tiles/" + imageName + ".png"));
            tile[index].image = uTool.scaleImage(tile[index].image, gp.tileSize, gp.tileSize);
            tile[index].collision = collision;
            
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void loadMap(String filePath, int map) {

        try {

            InputStream is = getClass().getResourceAsStream(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col = 0;
            int row = 0;

            while (col < gp.maxWorldCol && row < gp.maxWorldRow) {

                String line = br.readLine();

                while (col < gp.maxWorldCol) {

                    String numbers[] = line.split(" ");

                    int num = Integer.parseInt(numbers[col]);

                    mapTileNum[map][col][row] = num;
                    col++;

                }
                if (col == gp.maxWorldCol) {

                    col = 0;
                    row++;

                }

            }
            br.close();

        } catch (Exception e) {

        }

    }

    public void draw(Graphics2D g2) {

        // g2.drawImage(tile[0].image, 0, 0, gp.tileSize, gp.tileSize, null);

        // g2.drawImage(tile[1].image, 48, 0, gp.tileSize, gp.tileSize, null);

        // g2.drawImage(tile[2].image, 96, 0, gp.tileSize, gp.tileSize, null);

        // g2.drawImage(tile[3].image, 144, 0, gp.tileSize, gp.tileSize, null);

        int worldCol = 0;
        int worldRow = 0;

        while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {

            int tileNum = mapTileNum[gp.currentMap][worldCol][worldRow];

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;

            if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
                worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
                worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
                worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

                g2.drawImage(tile[tileNum].image, screenX, screenY, null);

            }

            worldCol++;

            if (worldCol == gp.maxWorldCol) {

                worldCol = 0;
                worldRow++;

            }

        }

    }

}
