// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Item;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MyPetPickupItemEvent extends Event implements Cancellable
{
    protected static final HandlerList handlers;
    protected final MyPet myPet;
    private final Item item;
    protected boolean isCancelled;
    
    public MyPetPickupItemEvent(final MyPet myPet, final Item item) {
        this.isCancelled = false;
        this.myPet = myPet;
        this.item = item;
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
    
    public Item getItem() {
        return this.item;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean flag) {
        this.isCancelled = flag;
    }
    
    public HandlerList getHandlers() {
        return MyPetPickupItemEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetPickupItemEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
