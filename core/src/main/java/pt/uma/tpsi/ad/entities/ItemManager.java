package pt.uma.tpsi.ad.entities;

import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** TODO: choose how to manage and create game items. */
public class ItemManager {
    private final List<FallingItem> items= new ArrayList<>();
    private final SpriteBatch batch;

    public ItemManager(SpriteBatch batch) {
        this.batch = batch;
    }

    public void create() {
        addItem(new Crystal(1280, 720));
        addItem(new Rock(1280, 720));
        addItem(new Creature(1280, 720));
    }

    private void addItem(FallingItem item) {
        item.create(batch);
        items.add(item);
    }

    public void update(float delta) {
        for (FallingItem item : items) {
            item.update(delta);
        }
    }

    public void render() {
        for (FallingItem item : items) {
            item.render();
        }
    }

    public void dispose() {
        for (FallingItem item : items) {
            item.dispose();
        }
        items.clear();
    }
}
