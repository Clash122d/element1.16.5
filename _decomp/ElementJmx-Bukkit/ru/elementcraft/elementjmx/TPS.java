// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementjmx;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import lombok.Generated;
import java.util.logging.Logger;

public class TPS implements TPSMBean
{
    @Generated
    private static final Logger log;
    private final double normal = 20.0;
    private double maxTps;
    private final int delayNormal = 50;
    private int delayMaxDelay;
    private long lastTime;
    
    public TPS() {
        this.maxTps = 20.0;
        this.delayMaxDelay = 50;
        this.lastTime = System.currentTimeMillis();
        Bukkit.getScheduler().runTaskTimer((Plugin)Main.getInstance(), () -> {
            try {
                final double tps = this.getTPS0();
                final double maxLength = Math.abs(20.0 - this.maxTps);
                if (Math.abs(20.0 - tps) > maxLength) {
                    this.maxTps = tps;
                }
            }
            catch (final Exception e) {
                TPS.log.severe("\u041e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u0440\u0430\u0431\u043e\u0442\u0435 \u043c\u0435\u0442\u0440\u0438\u043a\u0438 getTPS " + String.valueOf(this));
                e.printStackTrace();
            }
            final long now = System.currentTimeMillis();
            try {
                final int timeLeft = (int)(now - this.lastTime);
                final int maxLength2 = Math.abs(50 - this.delayMaxDelay);
                if (Math.abs(50 - timeLeft) > maxLength2) {
                    this.delayMaxDelay = timeLeft;
                }
            }
            catch (final Exception e2) {
                TPS.log.severe("\u041e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u0440\u0430\u0431\u043e\u0442\u0435 \u043c\u0435\u0442\u0440\u0438\u043a\u0438 getWorstDelay " + String.valueOf(this));
                e2.printStackTrace();
            }
            finally {
                this.lastTime = now;
            }
        }, 1L, 1L);
    }
    
    @Override
    public double getTPS() {
        final double result = this.maxTps;
        this.maxTps = 20.0;
        return result;
    }
    
    private double getTPS0() {
        return Bukkit.getTPS()[0];
    }
    
    @Override
    public int getWorstDelay() {
        final int result = this.delayMaxDelay;
        this.delayMaxDelay = 50;
        return result;
    }
    
    static {
        log = Logger.getLogger(TPS.class.getName());
    }
}
