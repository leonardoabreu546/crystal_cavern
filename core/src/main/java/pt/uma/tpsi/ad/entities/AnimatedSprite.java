package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import pt.uma.tpsi.ad.game.Animator;

public abstract class AnimatedSprite {
    protected Animator animator;
    protected float x, y;
    protected Rectangle boundingBox;
    protected SpriteBatch batch;
    protected boolean collided;
    // insets para ajustar bounding box ao visual real (remove padding transparente)
    protected float insetLeft = 0, insetRight = 0, insetTop = 0, insetBottom = 0;

    public AnimatedSprite() {
        this.boundingBox = new Rectangle();
    }

    public void create(SpriteBatch batch) {
        this.batch = batch;
    }

    public abstract void update(float delta);

    public abstract void render();

    // Teste de colisão — devolve true se as hitboxes se sobrepõem
    public boolean collidedWith(AnimatedSprite other) {
        return this.boundingBox.overlaps(other.boundingBox);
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

    // Getters
    public float getX() { return x; }
    public float getY() { return y; }
    public Rectangle getBoundingBox() {
        return new Rectangle(boundingBox);  // cópia segura — evita aliasing
    }

    // Setters com validação básica
    public void setX(float x) { this.x = x; }
    public void setY(float y) { this.y = y; }

    public void setInsets(float left, float right, float top, float bottom) {
        this.insetLeft = left;
        this.insetRight = right;
        this.insetTop = top;
        this.insetBottom = bottom;
    }
    
    public void dispose() {
        if (animator != null) {
            animator.dispose();
        }
    }
}
