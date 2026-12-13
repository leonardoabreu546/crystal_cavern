package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

import java.util.ArrayList;
import java.util.List;

public class Player extends AnimatedSprite {
    private final SpriteBatch batch;
    private static final float SPEED = 300f;
    private static final float GRAVITY = -1100f;
    private static final float JUMP_SPEED = 715f;
    private static final int MAX_LIFES = 3;
    private static final float SCREEN_WIDTH = 1280f;

    private float velocityY = 0f;
    private boolean onGround = false;
    private int lifes = MAX_LIFES;
    private int crystalsCollected = 0;
    private int score = 0;
    private boolean facingRight = true;
    private Tool tool;
    private List<Platform> platforms = new ArrayList<>();

    public Player(SpriteBatch batch) {
        this.batch = batch;
        this.x = 100;
        this.y = 10;
    }

    @Override
    public void create(SpriteBatch batch) {
        super.create(batch);
        animator = new Animator(batch, "player.png", 4, 1);
        animator.create();
        setInsets(30f, 30f, 28f, 18f);
        updateBoundingBox();
        tool = new Tool();
        tool.create(batch);
    }

    @Override
    public void update(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            x += SPEED * delta;
            facingRight = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            x -= SPEED * delta;
            facingRight = false;
        }

        float minX = 0;
        float maxX = SCREEN_WIDTH - animator.getWidth();
        if (x < minX) x = minX;
        if (x > maxX) x = maxX;

        float dt = Math.min(delta, 1f / 30f);
        float prevFeetY = y + insetBottom;
        velocityY += GRAVITY * dt;
        y += velocityY * dt;
        onGround = false;

        if (velocityY <= 0) {
            float left = x + insetLeft;
            float right = x + animator.getWidth() - insetRight;
            float feetY = y + insetBottom;
            final float EPS = 0.5f;

            for (Platform p : platforms) {
                boolean overX = right > p.getX() && left < p.getX() + p.getBoundingBox().width;
                if (overX && prevFeetY >= p.getTop() - EPS && feetY <= p.getTop()) {
                    y = p.getTop() - insetBottom;
                    velocityY = 0;
                    onGround = true;
                    break;
                }
            }

            if (!onGround && y <= 10) {
                y = 10;
                velocityY = 0;
                onGround = true;
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.UP) && onGround) {
            velocityY = JUMP_SPEED;
            onGround = false;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && tool != null && !tool.isActive()) {
            float visualX = x + insetLeft;
            float visualY = y + insetBottom;
            float visualW = animator.getWidth() - insetLeft - insetRight;
            float visualH = animator.getHeight() - insetTop - insetBottom;
            tool.launch(visualX, visualY, visualW, visualH, facingRight);
        }

        if (tool != null) {
            tool.update(delta);
        }

        updateBoundingBox();
        animator.setFlip(!facingRight);
    }

    @Override
    public void render() {
        animator.render((int) x, (int) y);
        if (tool != null) {
            tool.render();
        }
    }

    public int getLifes() {
        return lifes;
    }

    public int getCrystalsCollected() {
        return crystalsCollected;
    }

    public int getScore() {
        return score;
    }

    public boolean isFacingRight() {
        return facingRight;
    }

    public float getCenterX() {
        return x + animator.getWidth() / 2f;
    }

    public float getCenterY() {
        return y + animator.getHeight() / 2f;
    }

    public void loseLife() {
        lifes--;
    }

    public void addCrystal() {
        crystalsCollected++;
        score += 10;
    }

    public void addScore(int points) {
        score += points;
    }

    public Tool getTool() {
        return tool;
    }

    public void setPlatforms(List<Platform> platforms) {
        this.platforms = platforms;
    }
}
