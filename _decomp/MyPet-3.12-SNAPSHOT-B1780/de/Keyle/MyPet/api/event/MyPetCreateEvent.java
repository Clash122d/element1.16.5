// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class MyPetCreateEvent extends Event
{
    protected static final HandlerList handlers;
    private final StoredMyPet myPet;
    private final Source source;
    
    public MyPetCreateEvent(final StoredMyPet myPet, final Source source) {
        this.myPet = myPet;
        this.source = source;
    }
    
    public Source getSource() {
        return this.source;
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public Player getPlayer() {
        return this.myPet.getOwner().getPlayer();
    }
    
    public StoredMyPet getMyPet() {
        return this.myPet;
    }
    
    public HandlerList getHandlers() {
        return MyPetCreateEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetCreateEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum Source
    {
        Leash, 
        AdminCommand, 
        PetShop, 
        Other;
    }
}
