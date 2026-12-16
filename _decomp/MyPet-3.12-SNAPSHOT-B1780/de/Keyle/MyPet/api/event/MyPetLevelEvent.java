// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class MyPetLevelEvent extends Event
{
    private static final HandlerList handlers;
    private final MyPet myPet;
    private final int level;
    private final boolean beQuiet;
    
    public MyPetLevelEvent(final MyPet myPet, final int Level) {
        this.myPet = myPet;
        this.level = Level;
        this.beQuiet = true;
    }
    
    public MyPetLevelEvent(final MyPet myPet, final int level, final boolean beQuiet) {
        this.myPet = myPet;
        this.level = level;
        this.beQuiet = beQuiet;
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public Player getPlayer() {
        return this.myPet.getOwner().getPlayer();
    }
    
    public boolean isQuiet() {
        return this.beQuiet;
    }
    
    public MyPet getPet() {
        return this.myPet;
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public HandlerList getHandlers() {
        return MyPetLevelEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetLevelEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
