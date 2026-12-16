// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.data;

public final class CumulativeReport
{
    private volatile int[] loadFast;
    private volatile int[] loadSlow;
    private volatile int[] consume;
    
    public CumulativeReport() {
        this.loadFast = new int[300];
        this.loadSlow = new int[300];
        this.consume = new int[300];
    }
    
    public void next() {
        try {
            final int[] loadFastClone = new int[300];
            final int[] loadSlowClone = new int[300];
            final int[] consumeClone = new int[300];
            System.arraycopy(this.loadFast, 0, loadFastClone, 1, this.loadFast.length - 1);
            System.arraycopy(this.loadSlow, 0, loadSlowClone, 1, this.loadSlow.length - 1);
            System.arraycopy(this.consume, 0, consumeClone, 1, this.consume.length - 1);
            this.loadFast = loadFastClone;
            this.loadSlow = loadSlowClone;
            this.consume = consumeClone;
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void increaseLoadFast() {
        final int[] loadFast = this.loadFast;
        final int n = 0;
        ++loadFast[n];
    }
    
    public void increaseLoadSlow() {
        final int[] loadSlow = this.loadSlow;
        final int n = 0;
        ++loadSlow[n];
    }
    
    public void addConsume(final int value) {
        final int[] consume = this.consume;
        final int n = 0;
        consume[n] += value;
    }
    
    public int reportLoadFast5s() {
        int total = 0;
        for (int i = 0; i < 5; ++i) {
            total += this.loadFast[i];
        }
        return total;
    }
    
    public int reportLoadFast1m() {
        int total = 0;
        for (int i = 0; i < 60; ++i) {
            total += this.loadFast[i];
        }
        return total;
    }
    
    public int reportLoadFast5m() {
        int total = 0;
        for (int i = 0; i < 300; ++i) {
            total += this.loadFast[i];
        }
        return total;
    }
    
    public int reportLoadSlow5s() {
        int total = 0;
        for (int i = 0; i < 5; ++i) {
            total += this.loadSlow[i];
        }
        return total;
    }
    
    public int reportLoadSlow1m() {
        int total = 0;
        for (int i = 0; i < 60; ++i) {
            total += this.loadSlow[i];
        }
        return total;
    }
    
    public int reportLoadSlow5m() {
        int total = 0;
        for (int i = 0; i < 300; ++i) {
            total += this.loadSlow[i];
        }
        return total;
    }
    
    public long reportConsume5s() {
        long total = 0L;
        for (int i = 0; i < 5; ++i) {
            total += this.consume[i];
        }
        return total;
    }
    
    public long reportConsume1m() {
        long total = 0L;
        for (int i = 0; i < 60; ++i) {
            total += this.consume[i];
        }
        return total;
    }
    
    public long reportConsume5m() {
        long total = 0L;
        for (int i = 0; i < 300; ++i) {
            total += this.consume[i];
        }
        return total;
    }
}
