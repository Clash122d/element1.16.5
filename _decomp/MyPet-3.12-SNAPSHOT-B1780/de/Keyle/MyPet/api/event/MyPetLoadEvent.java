// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class MyPetLoadEvent extends Event
{
    private static final HandlerList handlers;
    private final StoredMyPet myPet;
    
    public MyPetLoadEvent(final StoredMyPet mypet) {
        this.myPet = mypet;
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
    
    public HandlerList getHandlers() {
        return MyPetLoadEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetLoadEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
