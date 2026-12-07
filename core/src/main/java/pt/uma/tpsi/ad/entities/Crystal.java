package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

public class Crystal extends FallingItem {
    public Crystal(int screenWidth, int screenHeight) {
        super(screenWidth, screenHeight);
    }

    @Override
    public void create(SpriteBatch batch) {
        animator = new Animator(batch, "crystal.png", 4, 1);
        animator.create();
        // Recortar BoundingBox
        setInsets(15f, 15f, 10f, 10f);
        updateBoundingBox();
    }

    @Override
    public void render() {
        animator.render((int) x, (int) y);
    }

    @Override
    public int getScoreValue() {
        return 10;
    }

    @Override
    public int getDamageValue() {
        return 0;
    }
}
