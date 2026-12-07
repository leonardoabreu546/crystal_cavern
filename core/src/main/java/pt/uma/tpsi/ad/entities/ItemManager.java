package pt.uma.tpsi.ad.entities;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;

public class ItemManager {
    private static final int SCREEN_WIDTH = 1280;
    private static final int SCREEN_HEIGHT = 720;

    private final List<FallingItem> items = new ArrayList<>();
    private final SpriteBatch batch;
    private final Timer timer = new Timer("item-spawner");
    private final AtomicInteger pendingItems = new AtomicInteger();

    private final Comparator<FallingItem> byScore =
        Comparator.comparingInt(FallingItem::getScoreValue);

    public ItemManager(SpriteBatch batch) {
        this.batch = batch;
    }

    public void create() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                pendingItems.incrementAndGet();
            }
        }, 2000, 2000);
    }

    private FallingItem createRandomItem() {
        switch (MathUtils.random(2)) {
            case 0:  return new Crystal(SCREEN_WIDTH, SCREEN_HEIGHT);
            case 1:  return new Rock(SCREEN_WIDTH, SCREEN_HEIGHT);
            default: return new Creature(SCREEN_WIDTH, SCREEN_HEIGHT);
        }
    }

    public void update(float delta) {
        int toSpawn = pendingItems.getAndSet(0);
        for (int i = 0; i < toSpawn; i++) {
            FallingItem item = createRandomItem();
            item.create(batch);
            items.add(item);
        }
        if (toSpawn > 0) {
            items.sort(byScore);
        }

        Iterator<FallingItem> iterator = items.iterator();
        while (iterator.hasNext()) {
            FallingItem item = iterator.next();
            item.update(delta);
            if (item.isOffScreen()) {
                item.dispose();
                iterator.remove();
            }
        }
    }

    public void render() {
        for (FallingItem item : items) {
            item.render();
        }
    }

    public List<FallingItem> getItems() {
        return items;
    }

    public void removeItem(FallingItem item) {
        item.dispose();
        items.remove(item);
    }

    public void dispose() {
        timer.cancel();
        for (FallingItem item : items) {
            item.dispose();
        }
        items.clear();
    }
}
