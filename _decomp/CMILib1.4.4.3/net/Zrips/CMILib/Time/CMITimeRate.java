// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Time;

public class CMITimeRate
{
    private int everyTicks;
    private int addAmount;
    private timeState state;
    private boolean turnCycleOff;
    
    public CMITimeRate(final timeState state, final int everyTicks, final int addAmount) {
        this.everyTicks = 1;
        this.addAmount = 1;
        this.state = timeState.day;
        this.turnCycleOff = false;
        this.state = state;
        this.everyTicks = everyTicks;
        this.addAmount = addAmount;
    }
    
    public int getAddAmount() {
        return this.addAmount;
    }
    
    public void setAddAmount(final int addAmount) {
        this.addAmount = addAmount;
    }
    
    public int getEveryTicks() {
        return this.everyTicks;
    }
    
    public void setEveryTicks(final int everyTicks) {
        this.everyTicks = everyTicks;
    }
    
    public timeState getState() {
        return this.state;
    }
    
    public void setState(final timeState state) {
        this.state = state;
    }
    
    public boolean isTurnCycleOff() {
        return this.turnCycleOff;
    }
    
    public void setTurnCycleOff(final boolean turnCycleOff) {
        this.turnCycleOff = turnCycleOff;
    }
}
