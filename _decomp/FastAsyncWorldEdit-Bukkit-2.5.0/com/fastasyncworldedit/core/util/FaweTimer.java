// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.util.Arrays;

public class FaweTimer implements Runnable
{
    private final double[] history;
    private int historyIndex;
    private long lastPoll;
    private long tickStart;
    private final long tickInterval = 5L;
    private long tick;
    private long tickMod;
    private long lastGetTPSTick;
    private double lastGetTPSValue;
    private long skip;
    private long skipTick;
    
    public FaweTimer() {
        this.history = new double[] { 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0, 20.0 };
        this.lastPoll = System.currentTimeMillis();
        this.tickStart = System.currentTimeMillis();
        this.lastGetTPSValue = 20.0;
        this.skip = 0L;
        this.skipTick = 0L;
    }
    
    @Override
    public void run() {
        this.tickStart = System.currentTimeMillis();
        ++this.tick;
        final long tickMod = this.tickMod + 1L;
        this.tickMod = tickMod;
        if (tickMod == 5L) {
            this.tickMod = 0L;
            long timeSpent = this.tickStart - this.lastPoll;
            if (timeSpent == 0L) {
                timeSpent = 1L;
            }
            final double millisPer20Interval = 5000.0;
            final double tps = millisPer20Interval / timeSpent;
            this.history[this.historyIndex++] = tps;
            if (this.historyIndex >= this.history.length) {
                this.historyIndex = 0;
            }
            this.lastPoll = this.tickStart;
        }
    }
    
    public double getTPS() {
        if (this.tick < this.lastGetTPSTick + 5L) {
            return this.lastGetTPSValue;
        }
        final double total = Arrays.stream(this.history).sum();
        this.lastGetTPSValue = total / this.history.length;
        this.lastGetTPSTick = this.tick;
        return this.lastGetTPSValue;
    }
    
    public long getTick() {
        return this.tick;
    }
    
    public long getTickMillis() {
        return System.currentTimeMillis() - this.tickStart;
    }
    
    public long getTickStart() {
        return this.tickStart;
    }
    
    public boolean isAbove(final double tps) {
        if (tps <= 0.0) {
            return true;
        }
        if (this.skip <= 0L) {
            if (this.getTickMillis() > 100L || this.getTPS() < tps) {
                this.skip = 10L;
                this.skipTick = this.tick;
            }
            return true;
        }
        if (this.skipTick != this.tick) {
            --this.skip;
            this.skipTick = this.tick;
            return true;
        }
        return false;
    }
    
    private boolean runIfAbove(final Runnable run, final double tps) {
        if (this.isAbove(tps)) {
            run.run();
            return true;
        }
        return false;
    }
}
