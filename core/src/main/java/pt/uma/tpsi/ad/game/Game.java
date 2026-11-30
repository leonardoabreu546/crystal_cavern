package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.entities.Creature;
import pt.uma.tpsi.ad.entities.Player;
import pt.uma.tpsi.ad.entities.Rock;
import pt.uma.tpsi.ad.entities.Crystal;
import pt.uma.tpsi.ad.entities.Platform;


public class Game extends ApplicationAdapter {
    private SpriteBatch batch;
    private BackgroundManagement backgroundManagement;
    private BitmapFont font;
    private Player player;
    private Creature creature;
    private Rock rock;
    private Crystal crystal;
    private Platform platform;

    @Override
    public void create() {
        Gdx.graphics.setWindowedMode(1280, 720);
        batch = new SpriteBatch();
        backgroundManagement = new BackgroundManagement(batch);
        font = new BitmapFont(Gdx.files.internal("gamefont.fnt"),
            Gdx.files.internal("gamefont.png"), false);
        player = new Player(batch);
        player.create();
        creature = new Creature(1280, 720);
        creature.create(batch);
        rock = new Rock(1280, 720);
        rock.create(batch);
        crystal = new Crystal(1280, 720);
        crystal.create(batch);
        platform = new Platform(batch, 800, 100);
        platform.create();
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        player.update(delta);
        creature.update(delta);
        rock.update(delta);
        crystal.update(delta);
        batch.begin();
        backgroundManagement.render(batch);
        font.draw(batch, "Crystal Cavern - ponto de partida", 24, 690);
        player.render();
        creature.render();
        rock.render();
        crystal.render();
        platform.render();
        batch.end();

    }

    @Override
    public void dispose() {
        backgroundManagement.dispose();
        rock.dispose();
        crystal.dispose();
        platform.dispose();
        font.dispose();
        batch.dispose();
    }
}
