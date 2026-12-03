package pt.uma.tpsi.ad.entities;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;


/**
 * TODO: choose how to manage and create game items.
 */
public class ItemManager {
    private final List<FallingItem> items = new ArrayList<>();
    private final SpriteBatch batch;
    private final Timer timer = new Timer("rock-spawner");
    private final AtomicInteger pendingRocks = new AtomicInteger();

    public ItemManager(SpriteBatch batch) {
        this.batch = batch;
    }

    public void create() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                pendingRocks.incrementAndGet();
            }
        }, 2000, 2000);
    }

    private void addItem(FallingItem item) {
        item.create(batch);
        items.add(item);
    }

    public void update(float delta) {
            int numberOfRocks = pendingRocks.getAndSet(0);

        for (int i = 0; i < numberOfRocks; i++) {
            Rock rock = new Rock(1280, 720);
            rock.create(batch);
            items.add(rock);
        }

        Iterator<FallingItem> iterator = items.iterator();
        while (iterator.hasNext()) {
            FallingItem fallingItem = iterator.next();
            fallingItem.update(delta);

            if (fallingItem.isOffScreen()) {
                fallingItem.dispose();
                iterator.remove();
            }
        }
    }

    public void render() {
        for (FallingItem item : items) {
            item.render();
        }
    }

    public void dispose() {
        timer.cancel();

        for (FallingItem fallingItem : items) {
            fallingItem.dispose();
        }
        items.clear();
    }
}
