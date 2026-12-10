package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.entities.Creature;
import pt.uma.tpsi.ad.entities.Crystal;
import pt.uma.tpsi.ad.entities.FallingItem;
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

            // Colisão Player <-> Crystal
            for (FallingItem item : itemManager.getItems()) {
                if (item instanceof Crystal && player.collidedWith(item)) {
                    itemManager.removeItem(item);
                    player.addCrystal();
                    break;
                }
            }

            // Colisão Player <-> Rock (perde vida)
            for (FallingItem item : itemManager.getItems()) {
                if (item instanceof Rock && player.collidedWith(item)) {
                    itemManager.removeItem(item);
                    player.loseLife();
                    break;
                }
            }

            // Colisão Player <-> Creature (perde vida)
            for (FallingItem item : itemManager.getItems()) {
                if (item instanceof Creature && player.collidedWith(item)) {
                    itemManager.removeItem(item);
                    player.loseLife();
                    break;
                }
            }

            // Colisão Tool <-> Creature ou Rock (tool acerta)
            if (player.getTool() != null && player.getTool().isActive()) {
                for (FallingItem item : itemManager.getItems()) {
                    if ((item instanceof Creature || item instanceof Rock) && player.getTool().collidedWith(item)) {
                        itemManager.removeItem(item);
                        if (item instanceof Creature) {
                            player.addScore(20); // +20 pontos por acertar criatura
                        } else {
                            player.addScore(5);  // +5 pontos por destruir pedra
                        }
                        player.getTool().deactivate();
                        break;
                    }
                }
            }

            // Verificar vitória (10 cristais)
            if (player.getCrystalsCollected() >= 10) {
                gameOver = true;
                victory = true;
            }

            // Verificar derrota (vida = 0)
            if (player.getLifes() <= 0) {
                gameOver = true;
                victory = false;
            }
        } else {
            // Reiniciar com tecla R
            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.R)) {
                resetGame();
            }
        }

        batch.begin();
        backgroundManagement.render(batch);
        
        if (gameOver) {
            // Mensagem de vitória/derrota centrada
            String msg = victory ? "VITORIA! 10 cristais recolhidos!" : "DERROTA! Vidas esgotadas.";
            String restart = "Pressione R para jogar novamente";
            font.draw(batch, msg, 400, 400);
            font.draw(batch, restart, 400, 370);
        } else {
            // HUD
            font.draw(batch, "Vidas: " + player.getLifes(), 24, 690);
            font.draw(batch, "Pontos: " + player.getScore(), 24, 660);
            font.draw(batch, "Cristais: " + player.getCrystalsCollected(), 24, 630);
            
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