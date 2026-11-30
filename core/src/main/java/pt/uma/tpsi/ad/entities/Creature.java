package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

/** TODO: design and implement a cave creature. */
public class Creature {
    private final SpriteBatch batch;
    private Animator animator;
    private final int x;
    private final int y;

    public Creature(SpriteBatch batch) {
        this.batch=batch;
        this.x=100;
        this.y=300;
    }

    public void create() {
        // TODO: initialize the player.
        animator=new Animator(batch,"creature.png",4,1);
        animator.create();
    }

    public void update(float delta) {
        // TODO: read input and update the player.
    }

    public void render() {
        // TODO: draw the player.
        animator.render(x,y);
    }
}

