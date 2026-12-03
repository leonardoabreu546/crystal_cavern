package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import pt.uma.tpsi.ad.game.Animator;

public abstract class AnimatedSprite {
    protected Animator animator;
    protected float x, y;
    protected Rectangle boundingBox;
    protected boolean collided;
    protected SpriteBatch batch;

    public AnimatedSprite() {
        this.boundingBox = new Rectangle();
        this.collided = false;
    }

    public void create(SpriteBatch batch){
        this.batch = batch;
    }

    public abstract void update(float delta);

    public abstract void render();

    public boolean collidedWith(AnimatedSprite other) {
        collided = this.boundingBox.overlaps(other.boundingBox);
        return collided;
    }

    public void updateBoundingBox() {
        if (animator != null) {
            boundingBox.set(x, y, animator.getWidth(), animator.getHeight());
        }
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public void setX(float x) { this.x = x; }
    public void setY(float y) { this.y = y; }
    public Rectangle getBoundingBox() { return boundingBox; }
    public boolean isCollided() { return collided; }
    public void setCollided(boolean collided) { this.collided = collided; }

    public void dispose() {
        if (animator != null) {
            animator.dispose();
        }
    }
}
