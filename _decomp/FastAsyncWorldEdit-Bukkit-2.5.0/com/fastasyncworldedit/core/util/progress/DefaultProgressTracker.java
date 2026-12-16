// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.progress;

import com.fastasyncworldedit.core.util.StringMan;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.util.TaskManager;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.entity.Player;
import java.util.function.BiConsumer;

public class DefaultProgressTracker implements BiConsumer<ProgressType, Integer>
{
    private final Player player;
    private final long start;
    private int delay;
    private int interval;
    private int totalQueue;
    private int amountQueue;
    private int amountDispatch;
    private final int lastSize = 0;
    private boolean done;
    private long lastTick;
    
    public DefaultProgressTracker(final Player player) {
        final Settings.QUEUE queue = Settings.settings().QUEUE;
        this.delay = Settings.QUEUE.PROGRESS.DELAY;
        final Settings.QUEUE queue2 = Settings.settings().QUEUE;
        this.interval = Settings.QUEUE.PROGRESS.INTERVAL;
        this.totalQueue = 0;
        this.amountQueue = 0;
        this.amountDispatch = 0;
        this.done = false;
        this.lastTick = 0L;
        this.start = System.currentTimeMillis();
        this.player = player;
    }
    
    public void setInterval(final int interval) {
        this.interval = interval;
    }
    
    public void setDelay(final int delay) {
        this.delay = delay;
    }
    
    public int getInterval() {
        return this.interval;
    }
    
    public int getDelay() {
        return this.delay;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public void accept(final ProgressType type, final Integer amount) {
        switch (type) {
            case DISPATCH: {
                ++this.amountDispatch;
                this.amountQueue = amount;
                break;
            }
            case QUEUE: {
                ++this.totalQueue;
                this.amountQueue = amount;
                break;
            }
            case DONE: {
                if (this.totalQueue > 64 && !this.done) {
                    this.done = true;
                    this.done();
                }
                return;
            }
        }
        final long now = System.currentTimeMillis();
        if (now - this.start > this.delay) {
            final long currentTick = now / 50L;
            if (currentTick > this.lastTick + this.interval) {
                this.lastTick = currentTick;
                this.send();
            }
        }
    }
    
    private void done() {
        TaskManager.taskManager().task(this::doneTask);
    }
    
    private void send() {
        TaskManager.taskManager().task(this::sendTask);
    }
    
    public void doneTask() {
        this.sendTile(TextComponent.empty(), Caption.of("fawe.progress.progress.finished", new Object[0]));
    }
    
    public void sendTask() {
        final String queue = StringMan.padRight(String.valueOf(this.totalQueue), 3);
        final String dispatch = StringMan.padLeft(String.valueOf(this.amountDispatch), 3);
        final int total = (this.amountDispatch != 0) ? this.amountDispatch : this.amountQueue;
        final int speed = (total != 0) ? ((int)(total / Math.max((System.currentTimeMillis() - this.start) / 1000.0, 1.0))) : 0;
        final String speedStr = StringMan.padRight(String.valueOf(speed), 3);
        final String percent = StringMan.padRight(String.valueOf((this.amountDispatch != 0) ? (this.amountDispatch * 100 / this.totalQueue) : 0), 3);
        final int remaining = (speed != 0) ? (this.amountQueue / speed) : -1;
        this.sendTile(TextComponent.empty(), Caption.of("fawe.progress.progress.message", queue, dispatch, percent, StringMan.padLeft("" + speed, 3), StringMan.padLeft("" + remaining, 3)));
    }
    
    public void sendTile(final Component title, final Component sub) {
        this.player.sendTitle(title, sub);
    }
    
    public enum ProgressType
    {
        DISPATCH, 
        QUEUE, 
        DONE;
    }
}
