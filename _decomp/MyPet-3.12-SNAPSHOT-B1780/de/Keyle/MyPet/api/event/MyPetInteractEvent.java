// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MyPetInteractEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    boolean isCancelled;
    private final StoredMyPet myPet;
    
    public MyPetInteractEvent(final MyPet myPet, final ItemStack item) {
        this.isCancelled = false;
        this.myPet = myPet;
    }
    
    public StoredMyPet getMyPet() {
        return this.myPet;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.isCancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return MyPetInteractEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetInteractEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
