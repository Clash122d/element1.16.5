// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.tick;

public abstract class SimpleTickReporter extends AbstractTickReporter
{
    private boolean closed;
    private long start;
    
    public SimpleTickReporter() {
        this.closed = false;
        this.start = 0L;
    }
    
    protected void onStart() {
        if (this.closed) {
            return;
        }
        this.start = System.nanoTime();
    }
    
    protected void onEnd() {
        if (this.closed || this.start == 0L) {
            return;
        }
        final double duration = (System.nanoTime() - this.start) / 1000000.0;
        this.onTick(duration);
    }
    
    @Override
    public void close() {
        this.closed = true;
    }
}
