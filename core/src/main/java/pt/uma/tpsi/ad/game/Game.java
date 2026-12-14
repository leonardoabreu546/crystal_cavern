package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.entities.Creature;
import pt.uma.tpsi.ad.entities.Crystal;
import pt.uma.tpsi.ad.entities.FallingItem;
import pt.uma.tpsi.ad.entities.Hud;
import pt.uma.tpsi.ad.entities.ItemManager;
import pt.uma.tpsi.ad.entities.Platform;
import pt.uma.tpsi.ad.entities.Player;
import pt.uma.tpsi.ad.entities.Rock;

import java.util.ArrayList;
import java.util.List;

public class Game extends ApplicationAdapter {
    private SpriteBatch batch;
    private BackgroundManagement backgroundManagement;
    private BitmapFont font;
    private Hud hud;
    private Player player;
    private Platform platform;
    private final List<Platform> platforms = new ArrayList<>();
    private ItemManager itemManager;
    private boolean gameOver = false;
    private boolean victory = false;

    @Override
    public void create() {
        Gdx.graphics.setWindowedMode(1280, 720);
        batch = new SpriteBatch();
        backgroundManagement = new BackgroundManagement(batch);
        font = new BitmapFont(Gdx.files.internal("gamefont.fnt"),
            Gdx.files.internal("gamefont.png"), false);
        hud = new Hud(font);
        player = new Player(batch);
        player.create(batch);
        platform = new Platform(batch, 800, 150);
        platform.create();
        platforms.add(platform);
        player.setPlatforms(platforms);
        itemManager = new ItemManager(batch);
        itemManager.create();
    }

    private void resetGame() {
        itemManager.dispose();
        platform.dispose();
        player.dispose();
        gameOver = false;
        victory = false;
        player = new Player(batch);
        player.create(batch);
        platforms.clear();
        platform = new Platform(batch, 800, 150);
        platform.create();
        platforms.add(platform);
        player.setPlatforms(platforms);
        itemManager = new ItemManager(batch);
        itemManager.create();
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        if (!gameOver) {
            player.update(delta);
            itemManager.update(delta);

            for (FallingItem item : itemManager.getItems()) {
                if (item instanceof Crystal && player.collidedWith(item)) {
                    itemManager.removeItem(item);
                    player.addCrystal();
                    break;
                }
            }

            for (FallingItem item : itemManager.getItems()) {
                if (item instanceof Rock && player.collidedWith(item)) {
                    itemManager.removeItem(item);
                    player.loseLife();
                    break;
                }
            }

            for (FallingItem item : itemManager.getItems()) {
                if (item instanceof Creature && player.collidedWith(item)) {
                    itemManager.removeItem(item);
                    player.loseLife();
                    break;
                }
            }

            if (player.getTool() != null && player.getTool().isActive()) {
                for (FallingItem item : itemManager.getItems()) {
                    if ((item instanceof Creature || item instanceof Rock) && player.getTool().collidedWith(item)) {
                        itemManager.removeItem(item);
                        if (item instanceof Creature) {
                            player.addScore(20);
                        } else {
                            player.addScore(5);
                        }
                        player.getTool().deactivate();
                        break;
                    }
                }
            }

            if (player.getCrystalsCollected() >= 10) {
                gameOver = true;
                victory = true;
            }

            if (player.getLifes() <= 0) {
                gameOver = true;
                victory = false;
            }
        } else {
            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.R)) {
                resetGame();
            }
        }

        batch.begin();
        backgroundManagement.render(batch);

        if (gameOver) {
            String msg = victory ? "VITORIA! 10 cristais recolhidos!" : "DERROTA! Vidas esgotadas.";
            String restart = "Pressione R para jogar novamente";
            font.draw(batch, msg, 400, 400);
            font.draw(batch, restart, 400, 370);
        } else {
            hud.render(batch, player);
            platform.render();
            player.render();
            itemManager.render();
        }
        batch.end();
    }

    @Override
    public void dispose() {
        backgroundManagement.dispose();
        itemManager.dispose();
        platform.dispose();
        font.dispose();
        batch.dispose();
    }
}
