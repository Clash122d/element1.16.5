// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MyPetExhaustionEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    protected final MyPet myPet;
    protected boolean cancelled;
    
    public MyPetExhaustionEvent(final MyPet myPet) {
        this.myPet = myPet;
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
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean b) {
        this.cancelled = b;
    }
    
    public HandlerList getHandlers() {
        return MyPetExhaustionEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetExhaustionEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
