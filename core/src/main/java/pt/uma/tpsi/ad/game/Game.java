package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.entities.ItemManager;
import pt.uma.tpsi.ad.entities.Platform;
import pt.uma.tpsi.ad.entities.Player;


public class Game extends ApplicationAdapter {
    private SpriteBatch batch;
    private BackgroundManagement backgroundManagement;
    private BitmapFont font;
    private Player player;
    private Platform platform;
    private ItemManager itemManager;

    @Override
    public void create() {
        Gdx.graphics.setWindowedMode(1280, 720);
        batch = new SpriteBatch();
        backgroundManagement = new BackgroundManagement(batch);
        font = new BitmapFont(Gdx.files.internal("gamefont.fnt"),
            Gdx.files.internal("gamefont.png"), false);
        player = new Player(batch);
        player.create(batch);
        platform = new Platform(batch, 800, 100);
        platform.create();
        itemManager = new ItemManager(batch);
        itemManager.create();
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        player.update(delta);
        itemManager.update(delta);
        batch.begin();
        backgroundManagement.render(batch);
        font.draw(batch, "Crystal Cavern - ponto de partida", 24, 690);
        player.render();
        itemManager.render();
        platform.render();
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
