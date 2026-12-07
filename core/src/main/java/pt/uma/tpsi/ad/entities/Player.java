package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

public class Player extends AnimatedSprite {
    private final SpriteBatch batch;
    private static final float SPEED = 300f;
    private static final float GRAVITY = -1500f;
    private static final float JUMP_SPEED = 600f;
    private static final int MAX_LIFES = 3;
    private static final float SCREEN_WIDTH = 1280f;

    private float velocityY = 0f;
    private boolean onGround = false;
    private int lifes = MAX_LIFES;
    private int crystalsCollected = 0;
    private int score = 0;
    private boolean facingRight = true;
    private Tool tool;

    public Player(SpriteBatch batch) {
        this.batch = batch;
        this.x = 100;
        this.y = 10;
    }

    @Override
    public void create(SpriteBatch batch) {
        animator = new Animator(batch, "player.png", 4, 1);
        animator.create();
        // Recortar BoundingBox
        setInsets(30f, 30f, 28f, 18f);
        updateBoundingBox();
        tool = new Tool();
        tool.create(batch);
    }

    @Override
    public void update(float delta) {
        // movimento horizontal
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            x += SPEED * delta;
            facingRight = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            x -= SPEED * delta;
            facingRight = false;
        }

        // limites do ecrã
        float minX = 0;
        float maxX = SCREEN_WIDTH - animator.getWidth();
        if (x < minX) x = minX;
        if (x > maxX) x = maxX;

        // gravidade e salto
        velocityY += GRAVITY * delta;
        y += velocityY * delta;

        // colisão com chão (y=10)
        if (y <= 10) {
            y = 10;
            velocityY = 0;
            onGround = true;
        } else {
            onGround = false;
        }

        // salto (seta cima)
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP) && onGround) {
            velocityY = JUMP_SPEED;
            onGround = false;
        }

        // lançar ferramenta (espaço)
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && tool != null && !tool.isActive()) {
            // bounds visuais do player (área real do sprite)
            float visualX = x + insetLeft;
            float visualY = y + insetBottom;
            float visualW = animator.getWidth() - insetLeft - insetRight;
            float visualH = animator.getHeight() - insetTop - insetBottom;
            tool.launch(visualX, visualY, visualW, visualH, facingRight);
        }

        // atualizar ferramenta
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

    public int getLifes() { return lifes; }
    public int getCrystalsCollected() { return crystalsCollected; }
    public int getScore() { return score; }
    public boolean isFacingRight() { return facingRight; }
    public float getCenterX() { return x + animator.getWidth() / 2f; }
    public float getCenterY() { return y + animator.getHeight() / 2f; }

    public void loseLife() { lifes--; }
    public void addCrystal() { crystalsCollected++; score += 10; }
    public void addScore(int points) { score += points; }

    public Tool getTool() { return tool; }
}
