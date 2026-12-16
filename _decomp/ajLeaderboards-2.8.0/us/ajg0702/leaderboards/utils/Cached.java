// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.utils;

import java.util.concurrent.Future;

public class Cached<T>
{
    private long lastGet;
    private T thing;
    
    public Cached(final T thing) {
        this(System.currentTimeMillis(), thing);
    }
    
    public Cached(final long lastGet, final T thing) {
        this.lastGet = lastGet;
        this.thing = thing;
    }
    
    public long getLastGet() {
        return this.lastGet;
    }
    
    public T getThing() {
        return this.thing;
    }
    
    public void setLastGet(final long lastGet) {
        this.lastGet = lastGet;
    }
    
    public void setThing(final T thing) {
        this.thing = thing;
    }
    
    public static Cached<Future<Long>> none() {
        return new Cached<Future<Long>>(-1L, null);
    }
}
