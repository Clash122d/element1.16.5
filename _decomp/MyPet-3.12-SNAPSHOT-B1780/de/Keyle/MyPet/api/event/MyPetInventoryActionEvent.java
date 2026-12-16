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

public class MyPetInventoryActionEvent extends Event implements Cancellable
{
    protected static final HandlerList handlers;
    protected final MyPet myPet;
    protected boolean isCancelled;
    protected Action action;
    
    public MyPetInventoryActionEvent(final MyPet myPet, final Action action) {
        this.isCancelled = false;
        this.myPet = myPet;
        this.action = action;
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public Player getPlayer() {
        return this.myPet.getOwner().getPlayer();
    }
    
    public MyPet getPet() {
        return this.myPet;
    }
    
    public Action getAction() {
        return this.action;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean flag) {
        this.isCancelled = flag;
    }
    
    public HandlerList getHandlers() {
        return MyPetInventoryActionEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetInventoryActionEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum Action
    {
        Open, 
        Pickup, 
        Use;
    }
}
