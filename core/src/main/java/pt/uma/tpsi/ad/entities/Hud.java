package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Hud {
    private final BitmapFont font;

    public Hud(BitmapFont font) {
        this.font = font;
    }

    public void render(SpriteBatch batch, Player player) {
        font.draw(batch, "Vidas: " + player.getLifes(), 24, 690);
        font.draw(batch, "Pontos: " + player.getScore(), 24, 660);
        font.draw(batch, "Cristais: " + player.getCrystalsCollected(), 24, 630);
    }
}
