import java.io.Serializable;

public class GameSettings implements Serializable {

    private String gamemode;
    private int numberOfRounds;
    private int roundDuration;
    private static MapSize mapSize;

    enum MapSize{
        TINY(20,20),
        SMALL(30,30),
        MEDIUM(50,50),
        LARGE(60,60),
        HUGE(80,80);

        private final int width;
        private final int height;

        MapSize(int width, int height){
            this.width = width;
            this.height = height;

        }

        public int getWidth(){
            return width;

        }

        public int getHeight(){
            return height;
        }
    }



    public GameSettings(String gamemode, int numberOfRounds, int roundDuration, MapSize mapSize) {
        this.gamemode = gamemode;
        this.numberOfRounds = numberOfRounds;
        this.roundDuration = roundDuration;
        this.mapSize = mapSize;
    }

    public String getGamemode() {
        return gamemode;
    }

    public void setGamemode(String gamemode) {
        this.gamemode = gamemode;
    }

    public int getNumberOfRounds() {
        return numberOfRounds;
    }

    public void setNumberOfRounds(int numberOfRounds) {
        this.numberOfRounds = numberOfRounds;
    }

    public int getRoundDuration() {
        return roundDuration;
    }

    public void setRoundDuration(int roundDuration) {
        this.roundDuration = roundDuration;
    }

    public MapSize getMapSize() {
        return mapSize;
    }

    public void setMapSize(MapSize mapSize) {
        this.mapSize = mapSize;
    }

    public static int getMapWidth(){
        if (mapSize != null){
            return mapSize.getWidth();
        } else{
            return MapSize.MEDIUM.getWidth();
        }
    }

    public static int getMapHeight(){
        if (mapSize != null){
            return mapSize.getHeight();
        } else{
            return MapSize.MEDIUM.getHeight();
        }
    }
}
