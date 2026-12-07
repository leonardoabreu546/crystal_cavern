package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

public class Creature extends FallingItem {
    public Creature(int screenWidth, int screenHeight) {
        super(screenWidth, screenHeight);
    }

    @Override
    public void create(SpriteBatch batch) {
        animator = new Animator(batch, "creature.png", 4, 1);
        animator.create();
        // Recortar BoundingBox
        setInsets(10f, 8f, 50f, 50f);
        updateBoundingBox();
    }

    @Override
    public void render() {
        animator.render((int) x, (int) y);
    }

    @Override
    public int getScoreValue() { return 20; }

    @Override
    public int getDamageValue() { return 1; }
}
