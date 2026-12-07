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
        setInsets(25f, 25f, 55f, 55f);
        updateBoundingBox();
    }

    public void launch(float visualX, float visualY, float visualW, float visualH, boolean facingRight) {
        // visualX/visualY = canto inferior-esquerdo da área visual do player
        // visualW/visualH = largura/altura da área visual do player
        float toolW = animator.getWidth();
        float toolH = animator.getHeight();

        if (facingRight) {
            // sai da mão direita: borda visual direita do player
            this.x = visualX + visualW-25;
        } else {
            // sai da mão esquerda: borda visual esquerda do player - largura do tool
            this.x = visualX - toolW-25;
        }
        // centro vertical alinhado com centro visual do player
        this.y = visualY + visualH / 2f - toolH / 2f;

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
