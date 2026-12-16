// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Time;

import org.bukkit.World;

public enum timeState
{
    day(0, 12000, 600), 
    sunset(12000, 13800, 90), 
    night(13800, 22200, 420), 
    sunrise(22200, 24000, 90);
    
    private int from;
    private int until;
    private int defaultDuration;
    
    private timeState(final int from, final int until, final int defaultDuration) {
        this.from = from;
        this.until = until;
        this.defaultDuration = defaultDuration;
    }
    
    public int getFrom() {
        return this.from;
    }
    
    public int getUntil() {
        return this.until;
    }
    
    public static timeState getTimeState(final World world) {
        return getTimeState((int)world.getTime());
    }
    
    public static timeState getTimeState(final int ticks) {
        for (final timeState one : values()) {
            if (one.getFrom() <= ticks && one.getUntil() >= ticks) {
                return one;
            }
        }
        return timeState.day;
    }
    
    public int getDefaultDuration() {
        return this.defaultDuration;
    }
}
