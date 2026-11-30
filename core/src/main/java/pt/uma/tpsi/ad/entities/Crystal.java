package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** TODO: design and implement a collectible crystal. */
public class Crystal {
    private final SpriteBatch batch;
    private Texture texture;

    public Crystal(SpriteBatch batch) { this.batch = batch; }

    public void create() {
        texture = new Texture(Gdx.files.internal("crystal.png"));
    }

    public void update(float delta) {
        // O cristal fica parado à espera de ser recolhido.
    }

    public void render() {
        batch.draw(texture, 800, 100, 80, 80);
    }

    public void dispose() { texture.dispose(); }
}
