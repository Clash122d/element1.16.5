// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.object;

import com.trafalcraft.antiRedstoneClock.Main;
import org.bukkit.Location;

public class RedstoneClock
{
    private final long endTime;
    private int numberOfClock;
    private final Location loc;
    private int value;
    private boolean detected;
    
    public RedstoneClock(final Location loc) {
        this.endTime = System.currentTimeMillis() / 1000L + Main.getInstance().getConfig().getInt("Delay");
        this.numberOfClock = 0;
        this.loc = loc;
        this.detected = false;
    }
    
    public void addOneToClock() {
        ++this.numberOfClock;
    }
    
    public int getNumberOfClock() {
        return this.numberOfClock;
    }
    
    public Location getLocation() {
        return this.loc;
    }
    
    public void updateStatus(final int value) {
        this.value = value;
    }
    
    public int getLastStatus() {
        return this.value;
    }
    
    public boolean isTimedOut() {
        return System.currentTimeMillis() / 1000L >= this.endTime;
    }
    
    public void setDetected(final boolean detected) {
        this.detected = detected;
    }
    
    public boolean getDetected() {
        return this.detected;
    }
}
