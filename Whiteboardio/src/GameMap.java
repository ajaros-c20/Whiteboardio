import java.awt.*;
import java.util.Random;

public class GameMap {

    private static int width;
    private static int height;
    private static int[][] grid;

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        GameMap.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        GameMap.height = height;
    }

    public int[][] getGrid() {
        return grid;
    }

    public void setGrid(int[][] grid) {
        GameMap.grid = grid;
    }

    public GameMap(int width, int height, int[][] grid) {
        GameMap.width = width;
        GameMap.height = height;
        GameMap.grid = grid;
    }

    public static boolean isWithinMap(int x, int y){
        return (x < width && x >= 0)  && (y < height && y >= 0);

    }

    public static int getTileOwner(int x, int y){
        if (!isWithinMap(x,y)){
            return -1;
        } else{
            return grid[y][x];
        }
    }

    public static void setTileOwner(int x, int y, int playerID){
        if (isWithinMap(x,y)){
            grid[y][x] = playerID;
        }

    }

    public Point getRandEmptyTile(){
        Random rand = new Random();
        for (int tryInstance = 0; tryInstance < height * width; tryInstance ++ ){
            int randomX = rand.nextInt(width);
            int randomY = rand.nextInt(height);
            if (isWithinMap(randomX, randomY) && grid[randomY][randomX] == 0){
                return new Point(randomX, randomY);
            }

        }

        return null;
    }


}
