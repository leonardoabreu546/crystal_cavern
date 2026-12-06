package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

public class Tool extends AnimatedSprite {
    private static final float SPEED = 1000f;
    private float velocityY;
    private boolean active = false;

    public Tool() {
        super();
    }

    @Override
    public void create(SpriteBatch batch) {
        animator = new Animator(batch, "tool.png", 4, 1);
        animator.create();
        updateBoundingBox();
    }

    public void launch(float playerX, float playerY, float playerWidth, float playerHeight, boolean facingRight) {
        // sai da mão: lado do player, centro vertical alinhado
        this.x = facingRight ? playerX + playerWidth : playerX - boundingBox.width;
        this.y = playerY + playerHeight / 2f - boundingBox.height / 2f;
        this.velocityY = SPEED;
        this.active = true;
        this.collided = false;
        updateBoundingBox();
    }

    @Override
    public void update(float delta) {
        if (!active) return;
        
        y += velocityY * delta;
        updateBoundingBox();

        // remover se sair do ecrã (topo)
        if (y > 720) {
            active = false;
        }
    }

    @Override
    public void render() {
        if (active) {
            animator.render((int) x, (int) y);
        }
    }

    public boolean isActive() { return active; }
    public void deactivate() { active = false; }
}