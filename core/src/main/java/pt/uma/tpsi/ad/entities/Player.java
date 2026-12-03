package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

/** TODO: design and implement the player. */
public class Player extends AnimatedSprite{
    private final SpriteBatch batch;
    private Animator animator;
    private float x;
    private final int y;
    private static final float SPEED = 300f;
    private static final gravity =-1500f;
    private static final int max_lifes=3;
    private static final jump_speed=600f;
    private static final float SCREEN_WIDTH = 1280f;

    public Player(SpriteBatch batch) {
        this.batch=batch;
        this.x=100;
        this.y=10;
    }

    public void create() {
        // TODO: initialize the player.
        animator=new Animator(batch,"player.png",4,1);
        animator.create();
    }

    public void update(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            x += SPEED * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            x -= SPEED * delta;
        }
        // limites do ecrã
        float minX = 0;
        float maxX = 1280 - animator.getWidth();
        if (x < minX) x = minX;
        if (x > maxX) x = maxX;
    }

    public void render() {
        // TODO: draw the player.
        animator.render((int) x,y);
    }
}
