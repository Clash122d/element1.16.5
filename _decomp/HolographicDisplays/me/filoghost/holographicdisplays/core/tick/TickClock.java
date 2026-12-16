// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tick;

public class TickClock
{
    private long currentTick;
    
    public void incrementTick() {
        ++this.currentTick;
    }
    
    public long getCurrentTick() {
        return this.currentTick;
    }
}
