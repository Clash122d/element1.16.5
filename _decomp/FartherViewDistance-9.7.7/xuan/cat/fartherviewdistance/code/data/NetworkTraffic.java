// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.data;

public final class NetworkTraffic
{
    private volatile int value;
    
    public NetworkTraffic() {
        this.value = 0;
    }
    
    public synchronized void use(final int length) {
        this.value += length;
    }
    
    public synchronized int get() {
        return this.value;
    }
    
    public synchronized boolean exceed(final int length) {
        return this.value >= length;
    }
    
    public void next() {
        this.value = 0;
    }
}
