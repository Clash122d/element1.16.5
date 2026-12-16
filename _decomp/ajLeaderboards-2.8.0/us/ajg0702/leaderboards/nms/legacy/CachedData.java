// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.nms.legacy;

public class CachedData<T>
{
    private final T data;
    private final long time;
    
    public CachedData(final T data) {
        this(data, System.currentTimeMillis());
    }
    
    public CachedData(final T data, final long time) {
        this.data = data;
        this.time = time;
    }
    
    public T getData() {
        return this.data;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public long getTimeSince() {
        return System.currentTimeMillis() - this.getTime();
    }
}
