// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class MyPetActivatedEvent extends Event
{
    private static final HandlerList handlers;
    private final MyPet myPet;
    
    public MyPetActivatedEvent(final MyPet mypet) {
        this.myPet = mypet;
    }
    
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public Player getPlayer() {
        return this.myPet.getOwner().getPlayer();
    }
    
    public HandlerList getHandlers() {
        return MyPetActivatedEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetActivatedEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
