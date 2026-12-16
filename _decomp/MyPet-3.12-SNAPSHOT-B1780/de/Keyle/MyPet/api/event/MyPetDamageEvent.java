// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Entity;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MyPetDamageEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    protected final MyPet myPet;
    protected final Entity target;
    protected double damage;
    protected boolean cancelled;
    
    public MyPetDamageEvent(final MyPet myPet, final Entity target, final double damage) {
        this.myPet = myPet;
        this.target = target;
        this.damage = damage;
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
    
    public Entity getTarget() {
        return this.target;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = Math.max(0.0, damage);
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean b) {
        this.cancelled = b;
    }
    
    public HandlerList getHandlers() {
        return MyPetDamageEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetDamageEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
