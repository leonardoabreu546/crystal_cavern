package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** TODO: design and implement a falling rock. */
public class Rock {
    private final SpriteBatch batch;
    private Texture texture;
    private float x = 500;
    private float y = 100;

    public Rock(SpriteBatch batch) { this.batch = batch; }

    public void create() {
        texture = new Texture(Gdx.files.internal("rock.png"));
    }

    public void update(float delta) {
        y -= 100 * delta;
        if (y < 0) y = 650;
    }

    public void render() {
        batch.draw(texture, x, y, 80, 80);
    }

    public void dispose() { texture.dispose(); }
}
