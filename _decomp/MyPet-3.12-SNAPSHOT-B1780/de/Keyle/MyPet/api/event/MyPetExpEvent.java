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

public class MyPetExpEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final MyPet myPet;
    private boolean isCancelled;
    private double exp;
    private boolean quiet;
    
    public MyPetExpEvent(final MyPet myPet, final double exp, final boolean quiet) {
        this.isCancelled = false;
        this.myPet = myPet;
        this.exp = exp;
        this.quiet = quiet;
    }
    
    public MyPetExpEvent(final MyPet myPet, final double exp) {
        this(myPet, exp, false);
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
    
    public void setExp(final double exp) {
        this.exp = exp;
    }
    
    public double getExp() {
        return this.exp;
    }
    
    public boolean isQuiet() {
        return this.quiet;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean flag) {
        this.isCancelled = flag;
    }
    
    public HandlerList getHandlers() {
        return MyPetExpEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetExpEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
