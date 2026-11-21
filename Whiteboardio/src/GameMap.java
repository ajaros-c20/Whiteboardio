import java.awt.*;

public class GameMap {

    private int width;
    private int height;
    private int[][] grid;

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int[][] getGrid() {
        return grid;
    }

    public void setGrid(int[][] grid) {
        this.grid = grid;
    }

    public GameMap(int width, int height, int[][] grid) {
        this.width = width;
        this.height = height;
        this.grid = grid;
    }

    public boolean isWithinMap(int x, int y){

    }

    public int getTileOwner(int x, int y){

    }

    public void setTileOwner(int x, int y, int playerID){

    }

    public Point getRandEmptyTile(){

    }


}
