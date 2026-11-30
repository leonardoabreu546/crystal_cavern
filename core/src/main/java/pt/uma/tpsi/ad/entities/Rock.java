package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

public class Rock extends FallingItem {
<<<<<<< Updated upstream
=======

>>>>>>> Stashed changes
    public Rock(int screenWidth, int screenHeight) {
        super(screenWidth, screenHeight);
    }

    @Override
    public void create(SpriteBatch batch) {
        animator = new Animator(batch, "rock.png", 4, 1);
        animator.create();
        updateBoundingBox();
    }

    @Override
    public void render() {
        animator.render((int) x, (int) y);
    }

    @Override
<<<<<<< Updated upstream
    public int getScoreValue() { return 0; }

    @Override
    public int getDamageValue() { return 1; }
}
=======
    public int getScoreValue() {
        return 0;
    }

    @Override
    public int getDamageValue() {
        return 1;
    }
}
>>>>>>> Stashed changes
