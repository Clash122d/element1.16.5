// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.tick;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public abstract class Ticked implements ITicked
{
    private final String id;
    private final AtomicLong interval;
    
    protected Ticked(final long interval) {
        this(UUID.randomUUID().toString(), interval);
    }
    
    protected Ticked(final String id, final long interval) {
        this.id = id;
        this.interval = new AtomicLong(interval);
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public long getInterval() {
        return this.interval.get();
    }
}
