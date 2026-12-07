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
    // insets para ajustar bounding box ao visual real
    protected float insetLeft = 0, insetRight = 0, insetTop = 0, insetBottom = 0;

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
            float w = animator.getWidth();
            float h = animator.getHeight();
            boundingBox.set(
                x + insetLeft,
                y + insetBottom,
                w - insetLeft - insetRight,
                h - insetTop - insetBottom
            );
        }
    }

    protected void setInsets(float left, float right, float top, float bottom) {
        this.insetLeft = left;
        this.insetRight = right;
        this.insetTop = top;
        this.insetBottom = bottom;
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
