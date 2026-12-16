// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.tick;

import java.util.Iterator;
import eu.decentsoftware.holograms.api.utils.Log;
import eu.decentsoftware.holograms.api.utils.DExecutor;
import eu.decentsoftware.holograms.api.utils.scheduler.S;
import eu.decentsoftware.holograms.api.utils.collection.DList;
import java.util.concurrent.atomic.AtomicLong;

public class Ticker
{
    private final int taskId;
    private final AtomicLong ticks;
    private final DList<ITicked> tickedObjects;
    private final DList<ITicked> newTickedObjects;
    private final DList<String> removeTickedObjects;
    private volatile boolean performingTick;
    
    public Ticker() {
        this.ticks = new AtomicLong(0L);
        this.tickedObjects = new DList<ITicked>(1024);
        this.newTickedObjects = new DList<ITicked>(64);
        this.removeTickedObjects = new DList<String>(64);
        this.performingTick = false;
        this.taskId = S.asyncTask(() -> {
            if (!this.performingTick) {
                this.tick();
            }
        }, 1L, 5L).getTaskId();
    }
    
    public void destroy() {
        S.stopTask(this.taskId);
        this.tickedObjects.clear();
        this.newTickedObjects.clear();
        this.removeTickedObjects.clear();
    }
    
    public void register(final ITicked ticked) {
        synchronized (this.newTickedObjects) {
            if (this.tickedObjects.contains(ticked)) {
                return;
            }
            if (!this.newTickedObjects.contains(ticked)) {
                this.newTickedObjects.add(ticked);
            }
        }
    }
    
    public void unregister(final String id) {
        synchronized (this.removeTickedObjects) {
            if (!this.removeTickedObjects.contains(id)) {
                this.removeTickedObjects.add(id);
            }
        }
    }
    
    private void tick() {
        this.performingTick = true;
        final DExecutor e = DExecutor.create(this.tickedObjects.size());
        synchronized (this.tickedObjects) {
            for (final ITicked ticked : this.tickedObjects) {
                if (ticked.shouldTick(this.ticks.get())) {
                    e.queue(() -> {
                        try {
                            ticked.tick();
                        }
                        catch (final Exception ex) {
                            Log.warn("Failed to tick object: %s", ex, ticked.getId());
                        }
                        return;
                    });
                }
            }
        }
        synchronized (this.removeTickedObjects) {
            while (this.removeTickedObjects.hasElements()) {
                final String id = this.removeTickedObjects.popRandom();
                for (int i = 0; i < this.tickedObjects.size(); ++i) {
                    if (this.tickedObjects.get(i).getId().equals(id)) {
                        this.tickedObjects.remove(i);
                        break;
                    }
                }
            }
        }
        synchronized (this.newTickedObjects) {
            while (this.newTickedObjects.hasElements()) {
                this.tickedObjects.add(this.newTickedObjects.pop());
            }
        }
        this.performingTick = false;
        this.ticks.incrementAndGet();
    }
}
