package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Platform {
    private final SpriteBatch batch;
    private Texture texture;
    private final int x;
    private final int y;


    public Platform(SpriteBatch batch,int x,int y) {
        this.batch = batch;
        this.x=x;
        this.y=y;
    }

    public void create() {
        texture = new Texture(Gdx.files.internal("platform.png"));
    }

    public void update(float delta) {
        // A plataforma fica parado à espera de ser recolhido.
    }

    public void render() {
        batch.draw(texture, x, y, 80, 80);
    }

    public void dispose() {
        texture.dispose();
    }
}
