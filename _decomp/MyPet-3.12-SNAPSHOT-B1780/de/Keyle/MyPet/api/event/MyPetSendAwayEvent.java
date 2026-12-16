// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MyPetSendAwayEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    boolean isCancelled;
    private final StoredMyPet myPet;
    
    public MyPetSendAwayEvent(final MyPet myPet) {
        this.isCancelled = false;
        this.myPet = myPet;
    }
    
    public StoredMyPet getMyPet() {
        return this.myPet;
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public Player getPlayer() {
        return this.myPet.getOwner().getPlayer();
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.isCancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return MyPetSendAwayEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetSendAwayEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
