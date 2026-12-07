package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Platform extends AnimatedSprite {
    private final SpriteBatch batch;
    private Texture texture;

    public Platform(SpriteBatch batch, float x, float y) {
        this.batch = batch;
        this.x = x;
        this.y = y;
    }

    public void create() {
        texture = new Texture(Gdx.files.internal("platform.png"));
        boundingBox.set(x, y, texture.getWidth(), texture.getHeight());
    }

    @Override
    public void create(SpriteBatch batch) {
        create();
    }

    @Override
    public void update(float delta) {
    }

    @Override
    public void render() {
        batch.draw(texture, x, y);
    }

    public float getTop() {
        return y + texture.getHeight();
    }

    @Override
    public void dispose() {
        texture.dispose();
    }
}
