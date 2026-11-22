import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class GamePanel extends JPanel {

    public static final int WINDOW_WIDTH = 800;
    public static final int WINDOW_HEIGHT = 800;

    private final Game game;
    private final int localPlayerID;
    private final Timer tickTimer;

    public GamePanel(Game game, int localPlayerID) {
        this.game = game;
        this.localPlayerID = localPlayerID;

        setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
        setBackground(Color.DARK_GRAY);
        setFocusable(true);

        setupControls();

        // ~30Hz tick rate (33ms per tick)
        this.tickTimer = new Timer(33, e -> {
            if (game != null && game.isGameRunning()) {
                game.updateGame();
            }
            repaint();
        });
        this.tickTimer.start();
    }

    private Player getLocalPlayer() {
        if (game == null || game.getPlayer() == null) {
            return null;
        }
        for (Player p : game.getPlayer()) {
            if (p.getPlayerID() == localPlayerID) {
                return p;
            }
        }
        return game.getPlayer().isEmpty() ? null : game.getPlayer().get(0);
    }

    private int getTileWidth() {
        GameMap map = game != null ? game.getGameMap() : null;
        return (map != null && map.getWidth() > 0) ? WINDOW_WIDTH / map.getWidth() : 20;
    }

    private int getTileHeight() {
        GameMap map = game != null ? game.getGameMap() : null;
        return (map != null && map.getHeight() > 0) ? WINDOW_HEIGHT / map.getHeight() : 20;
    }

    private void setupControls() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                Player local = getLocalPlayer();
                if (local == null) {
                    return;
                }
                switch (Character.toUpperCase(e.getKeyChar())) {
                    case 'W' -> local.changeDir(Player.Direction.NORTH);
                    case 'S' -> local.changeDir(Player.Direction.SOUTH);
                    case 'A' -> local.changeDir(Player.Direction.WEST);
                    case 'D' -> local.changeDir(Player.Direction.EAST);
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (game == null || game.getGameMap() == null || game.getPlayer() == null) {
            return;
        }

        GameMap map = game.getGameMap();
        int tw = getTileWidth();
        int th = getTileHeight();


        for (Player p : game.getPlayer()) {
            if (!p.isAlive() || p.getColour() == null) {
                continue;
            }
            g.setColor(p.getColour().darker());
            for (int y = 0; y < map.getHeight(); y++) {
                for (int x = 0; x < map.getWidth(); x++) {
                    if (GameMap.getTileOwner(x, y) == p.getPlayerID()) {
                        g.fillRect(x * tw, y * th, tw, th);
                    }
                }
            }
        }


        for (Player p : game.getPlayer()) {
            if (p.getColour() == null) {
                continue;
            }
            g.setColor(p.getColour().brighter());
            for (Point t : p.getTrail()) {
                g.fillRect(t.x * tw, t.y * th, tw, th);
            }

            if (p.isAlive()) {
                g.setColor(p.getColour());
                g.fillRect(p.getX() * tw, p.getY() * th, tw, th);
            }
        }


        Player local = getLocalPlayer();
        if (local != null) {
            g.setColor(Color.WHITE);
            g.drawString(
                    "Round: " + game.getCurrentRound() + " core: " + local.getScore(),10, 20);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameSettings settings = new GameSettings("FFA", 5, 120, GameSettings.MapSize.SMALL);
            ArrayList<Player> players = new ArrayList<>();
            players.add(new Player(
                    1, "TestPlayer", Color.RED, 0, 0,
                    Player.Direction.EAST, true, 0,
                    new ArrayList<>(), new ArrayList<>(), new ArrayList<>(),
                    new ArrayList<>(), new ArrayList<>()
            ));

            Game game = new Game(players, null, new ArrayList<>(), settings, 0, false);
            game.startGame();

            JFrame frame = new JFrame("Whiteboard IO");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);

            GamePanel panel = new GamePanel(game, 1);
            frame.add(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            panel.requestFocusInWindow();
        });
    }
}