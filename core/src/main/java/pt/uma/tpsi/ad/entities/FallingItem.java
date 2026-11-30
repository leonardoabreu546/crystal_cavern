package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;

public abstract class FallingItem extends AnimatedSprite {
    protected float speed;
    protected int screenWidth;
    protected int screenHeight;

    public FallingItem(int screenWidth, int screenHeight) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        resetPosition();
    }

    public void resetPosition() {
        this.x = MathUtils.random(0, screenWidth - 80);
        this.y = screenHeight;
        this.speed = MathUtils.random(100f, 300f);
        this.collided = false;
    }

    @Override
    public void update(float delta) {
        y -= speed * delta;
        updateBoundingBox();
    }

    public boolean isOffScreen() {
        return y < -boundingBox.height;
    }

    public abstract int getScoreValue();

    public abstract int getDamageValue();
}
