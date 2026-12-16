// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.data;

import java.util.concurrent.atomic.AtomicInteger;

public final class NetworkSpeed
{
    public volatile long speedTimestamp;
    public volatile int speedConsume;
    public volatile Long speedID;
    public volatile long pingTimestamp;
    public volatile Long pingID;
    public volatile int lastPing;
    private volatile int[] writeArray;
    private volatile int[] consumeArray;
    private final AtomicInteger writeTotal;
    private final AtomicInteger consumeTotal;
    
    public NetworkSpeed() {
        this.speedTimestamp = 0L;
        this.speedConsume = 0;
        this.speedID = null;
        this.pingTimestamp = 0L;
        this.pingID = null;
        this.lastPing = 0;
        this.writeArray = new int[50];
        this.consumeArray = new int[50];
        this.writeTotal = new AtomicInteger(0);
        this.consumeTotal = new AtomicInteger(0);
    }
    
    public void add(final int ping, final int length) {
        synchronized (this.writeTotal) {
            this.writeTotal.addAndGet(length);
            this.consumeTotal.addAndGet(ping);
            final int[] writeArray = this.writeArray;
            final int n = 0;
            writeArray[n] += length;
            final int[] consumeArray = this.consumeArray;
            final int n2 = 0;
            consumeArray[n2] += ping;
        }
    }
    
    public int avg() {
        synchronized (this.writeTotal) {
            final int writeGet = this.writeTotal.get();
            final int consumeGet = Math.max(1, this.consumeTotal.get());
            if (writeGet == 0) {
                return 0;
            }
            return writeGet / consumeGet;
        }
    }
    
    public void next() {
        synchronized (this.writeTotal) {
            this.writeTotal.addAndGet(-this.writeArray[this.writeArray.length - 1]);
            this.consumeTotal.addAndGet(-this.consumeArray[this.consumeArray.length - 1]);
            final int[] writeArrayClone = new int[this.writeArray.length];
            final int[] consumeArrayClone = new int[this.consumeArray.length];
            System.arraycopy(this.writeArray, 0, writeArrayClone, 1, this.writeArray.length - 1);
            System.arraycopy(this.consumeArray, 0, consumeArrayClone, 1, this.consumeArray.length - 1);
            this.writeArray = writeArrayClone;
            this.consumeArray = consumeArrayClone;
        }
    }
}
