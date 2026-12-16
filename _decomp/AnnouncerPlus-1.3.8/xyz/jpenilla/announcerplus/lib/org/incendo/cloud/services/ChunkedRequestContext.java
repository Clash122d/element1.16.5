// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services;

import java.util.Collections;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.List;

public abstract class ChunkedRequestContext<Context, Result>
{
    private final Object lock;
    private final List<Context> requests;
    private final Map<Context, Result> results;
    
    protected ChunkedRequestContext(final Collection<Context> requests) {
        this.lock = new Object();
        this.requests = new ArrayList<Context>((Collection<? extends Context>)requests);
        this.results = new HashMap<Context, Result>(requests.size());
    }
    
    public final Map<Context, Result> availableResults() {
        synchronized (this.lock) {
            return Collections.unmodifiableMap((Map<? extends Context, ? extends Result>)this.results);
        }
    }
    
    public final List<Context> remaining() {
        synchronized (this.lock) {
            return Collections.unmodifiableList((List<? extends Context>)this.requests);
        }
    }
    
    public final void storeResult(final Context context, final Result result) {
        synchronized (this.lock) {
            this.results.put(context, result);
            this.requests.remove(context);
        }
    }
    
    public final boolean isCompleted() {
        synchronized (this.lock) {
            return this.requests.isEmpty();
        }
    }
}
