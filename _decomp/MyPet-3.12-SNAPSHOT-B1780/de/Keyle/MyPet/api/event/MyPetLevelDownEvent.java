// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.HandlerList;

public class MyPetLevelDownEvent extends MyPetLevelEvent
{
    private static final HandlerList handlers;
    private final int fromLevel;
    
    public MyPetLevelDownEvent(final MyPet myPet, final int level, final int fromLevel, final boolean beQuiet) {
        super(myPet, level, beQuiet);
        this.fromLevel = fromLevel;
    }
    
    public int fromLevel() {
        return this.fromLevel;
    }
    
    @Override
    public HandlerList getHandlers() {
        return MyPetLevelDownEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetLevelDownEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
