// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney;

public class Profiler
{
    private final String title;
    private final long startTime;
    
    public Profiler(final String title) {
        this.title = title;
        this.startTime = System.currentTimeMillis();
    }
    
    public String getResult() {
        final long endTime = System.currentTimeMillis();
        return this.title + ": " + (endTime - this.startTime) + " ms";
    }
}
