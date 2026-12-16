// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import org.bukkit.plugin.Plugin;
import java.util.ArrayDeque;
import java.util.Queue;
import org.bukkit.Bukkit;
import java.math.RoundingMode;
import java.math.BigDecimal;
import com.froobworld.saml.Saml;

public class TpsSupplier
{
    private Saml saml;
    private final long tpsSampleSize;
    private final double tpsWeightingFactor;
    private final long tpsSmoothingSampleSize;
    private boolean useNmsTps;
    private final long standardDeviationSampleRate;
    private final long standardDeviationSampleSize;
    private int tpsTaskId;
    private int standardDeviationTaskId;
    private double lastTps;
    private double lastTpsStandardDeviation;
    private boolean startStandardDeviationCalc;
    
    public TpsSupplier(final Saml saml) {
        this.saml = saml;
        this.lastTps = 20.0;
        this.tpsSampleSize = saml.getSamlConfig().getLong("tps-sample-size");
        this.tpsSmoothingSampleSize = saml.getSamlConfig().getLong("tps-smoothing-sample-size");
        this.tpsWeightingFactor = saml.getSamlConfig().getDouble("tps-weighting-factor");
        this.useNmsTps = saml.getSamlConfig().getBoolean("use-nms-tps");
        this.standardDeviationSampleRate = saml.getSamlConfig().getLong("tps-deviation-sample-rate");
        this.standardDeviationSampleSize = saml.getSamlConfig().getLong("tps-deviation-sample-size");
        if (!this.useNmsTps) {
            new CalculateTpsTask();
        }
        else if (NmsUtils.getTPS() == null) {
            Saml.logger().warning("Could not access NMS for TPS. We'll be using our own TPS calculator instead.");
            this.useNmsTps = false;
            new CalculateTpsTask();
        }
        new CalculateStandardDeviationTask();
    }
    
    public double getTps() {
        return Math.min(new BigDecimal(this.useNmsTps ? NmsUtils.getTPS() : this.lastTps).setScale(2, RoundingMode.HALF_UP).doubleValue(), 20.0);
    }
    
    public double getTpsStandardDeviation() {
        return new BigDecimal(this.lastTpsStandardDeviation).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
    
    public void cancelTasks() {
        Bukkit.getScheduler().cancelTask(this.tpsTaskId);
        Bukkit.getScheduler().cancelTask(this.standardDeviationTaskId);
    }
    
    private class CalculateTpsTask implements Runnable
    {
        private Queue<Long> deltas;
        private Queue<Double> rawTpsValues;
        private double totalTps;
        private long lastTimeStamp;
        private double totalWeightedDelta;
        private double totalWeightedTicks;
        private double weightingFactorFinalPower;
        
        private CalculateTpsTask() {
            this.deltas = new ArrayDeque<Long>((int)TpsSupplier.this.tpsSampleSize);
            this.rawTpsValues = new ArrayDeque<Double>((int)TpsSupplier.this.tpsSmoothingSampleSize);
            this.totalWeightedTicks = ((TpsSupplier.this.tpsWeightingFactor == 1.0) ? ((double)TpsSupplier.this.tpsSampleSize) : new BigDecimal(1).subtract(new BigDecimal(TpsSupplier.this.tpsWeightingFactor).pow((int)(TpsSupplier.this.tpsSampleSize - 1L))).divide(new BigDecimal(1).subtract(new BigDecimal(TpsSupplier.this.tpsWeightingFactor)), 4).doubleValue());
            this.weightingFactorFinalPower = new BigDecimal(TpsSupplier.this.tpsWeightingFactor).pow((int)(TpsSupplier.this.tpsSampleSize - 1L)).doubleValue();
            TpsSupplier.this.tpsTaskId = Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)TpsSupplier.this.saml, (Runnable)this, 0L, 1L);
        }
        
        @Override
        public void run() {
            if (this.lastTimeStamp == 0L) {
                this.lastTimeStamp = System.currentTimeMillis();
                return;
            }
            if (this.deltas.size() != 0 && this.deltas.size() >= TpsSupplier.this.tpsSampleSize) {
                this.totalWeightedDelta -= this.weightingFactorFinalPower * this.deltas.remove();
            }
            final long nextDelta = System.currentTimeMillis() - this.lastTimeStamp;
            this.deltas.add(nextDelta);
            this.totalWeightedDelta *= TpsSupplier.this.tpsWeightingFactor;
            this.totalWeightedDelta += nextDelta;
            final double nextTps = this.totalWeightedTicks / this.totalWeightedDelta * 1000.0;
            this.lastTimeStamp = System.currentTimeMillis();
            if (this.deltas.size() < TpsSupplier.this.tpsSampleSize) {
                return;
            }
            TpsSupplier.this.startStandardDeviationCalc = true;
            if (this.rawTpsValues.size() != 0 && this.rawTpsValues.size() > TpsSupplier.this.tpsSmoothingSampleSize) {
                this.totalTps -= this.rawTpsValues.remove();
            }
            this.rawTpsValues.add(nextTps);
            this.totalTps += nextTps;
            TpsSupplier.this.lastTps = this.totalTps / this.rawTpsValues.size();
        }
    }
    
    private class CalculateStandardDeviationTask implements Runnable
    {
        private Queue<Double> tpsSamples;
        private double total;
        private double squareTotal;
        
        private CalculateStandardDeviationTask() {
            this.tpsSamples = new ArrayDeque<Double>((int)TpsSupplier.this.standardDeviationSampleSize);
            TpsSupplier.this.standardDeviationTaskId = Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)TpsSupplier.this.saml, (Runnable)this, 0L, TpsSupplier.this.standardDeviationSampleRate);
        }
        
        @Override
        public void run() {
            if (!TpsSupplier.this.startStandardDeviationCalc) {
                return;
            }
            if (this.tpsSamples.size() != 0 && this.tpsSamples.size() >= TpsSupplier.this.standardDeviationSampleSize) {
                final double oldest = this.tpsSamples.remove();
                this.total -= oldest;
                this.squareTotal -= Math.pow(oldest, 2.0);
            }
            final double nextTps = TpsSupplier.this.lastTps;
            this.tpsSamples.add(nextTps);
            this.total += nextTps;
            this.squareTotal += Math.pow(nextTps, 2.0);
            if (this.tpsSamples.size() > 1) {
                TpsSupplier.this.lastTpsStandardDeviation = Math.sqrt(Math.abs((this.squareTotal - Math.pow(this.total, 2.0) / this.tpsSamples.size()) / (this.tpsSamples.size() - 1)));
            }
            else {
                TpsSupplier.this.lastTpsStandardDeviation = 0.0;
            }
        }
    }
}
