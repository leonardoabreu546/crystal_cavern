package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Animator {


    private int FRAME_COLS, FRAME_ROWS;
    private Animation<TextureRegion> walkAnimation;
    private Texture walkSheet;
    private SpriteBatch spriteBatch;
    private String path;
    private int width, height;
    private boolean flip;
    float stateTime;

    public Animator(SpriteBatch batch, String path, int columns, int rows) {
        this.spriteBatch = batch;
        this.FRAME_COLS = columns;
        this.FRAME_ROWS = rows;
        this.path = path;
        this.flip = false;
    }

    public Animator() {

    }

    public void setFlip(boolean flip) {
        this.flip = flip;
    }

    public void create() {
        walkSheet = new Texture(Gdx.files.internal(path));
        this.width = walkSheet.getWidth() / FRAME_COLS;
        this.height = walkSheet.getHeight() / FRAME_ROWS;

        TextureRegion[][] tmp = TextureRegion.split(walkSheet,
            walkSheet.getWidth() / FRAME_COLS,
            walkSheet.getHeight() / FRAME_ROWS);
        TextureRegion[] walkFrames = new TextureRegion[FRAME_COLS * FRAME_ROWS];
        int index = 0;
        for (int i = 0; i < FRAME_ROWS; i++) {
            for (int j = 0; j < FRAME_COLS; j++) {
                walkFrames[index++] = tmp[i][j];
            }
        }
        walkAnimation = new Animation<TextureRegion>(0.095f, walkFrames);
        stateTime = 0f;
    }


    public void render(int posX, int posY) {
        stateTime += Gdx.graphics.getDeltaTime(); // Accumulate elapsed animation time
        // Get current frame of animation for the current stateTime
        TextureRegion currentFrame = walkAnimation.getKeyFrame(stateTime, true);
        //spriteBatch.draw(currentFrame, posX, posY); // Draw current frame at (50, 50)
        spriteBatch.draw(currentFrame, flip ? posX + width : posX, posY, flip ? -width : width, height);
    }


    public void dispose() { // SpriteBatches and Textures must always be disposed
        walkSheet.dispose();
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

}
