// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class MyPetStatusEvent extends Event
{
    private static final HandlerList handlers;
    protected final StoredMyPet myPet;
    protected final MyPet.PetState state;
    
    public MyPetStatusEvent(final MyPet myPet, final MyPet.PetState state) {
        this.myPet = myPet;
        this.state = state;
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
        return MyPetStatusEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetStatusEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
