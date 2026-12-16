// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpklogger.utils;

import lombok.Generated;
import org.bukkit.scheduler.BukkitRunnable;

public class TpsChecker extends BukkitRunnable
{
    private long mills;
    private final double[] tpsArr;
    private int index;
    private double tps;
    
    public void run() {
        if (this.mills > 0L) {
            double diff = System.currentTimeMillis() - this.mills - 1000.0;
            if (diff < 0.0) {
                diff = Math.abs(diff);
            }
            double tps;
            if (diff == 0.0) {
                tps = 20.0;
            }
            else {
                tps = 20.0 - diff / 50.0;
            }
            if (tps < 0.0) {
                tps = 0.0;
            }
            this.tpsArr[this.index++] = tps;
            if (this.index >= this.tpsArr.length) {
                this.index = 0;
            }
        }
        this.mills = System.currentTimeMillis();
        double tpsSum = 0.0;
        for (final double d : this.tpsArr) {
            tpsSum += d;
        }
        this.tps = Math.round(tpsSum / 10.0 * 100.0) / 100.0;
    }
    
    @Generated
    public long getMills() {
        return this.mills;
    }
    
    @Generated
    public double[] getTpsArr() {
        return this.tpsArr;
    }
    
    @Generated
    public int getIndex() {
        return this.index;
    }
    
    @Generated
    public double getTps() {
        return this.tps;
    }
    
    @Generated
    public TpsChecker() {
        this.mills = 0L;
        this.tpsArr = new double[10];
        this.index = 0;
        this.tps = 0.0;
    }
}
