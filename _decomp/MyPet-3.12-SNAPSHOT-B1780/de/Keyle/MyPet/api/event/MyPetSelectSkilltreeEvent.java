// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class MyPetSelectSkilltreeEvent extends Event
{
    private static final HandlerList handlers;
    protected final StoredMyPet myPet;
    protected final Skilltree skilltree;
    private final Source source;
    
    public MyPetSelectSkilltreeEvent(final StoredMyPet myPet, final Skilltree skilltree, final Source source) {
        this.myPet = myPet;
        this.skilltree = skilltree;
        this.source = source;
    }
    
    public Source getSource() {
        return this.source;
    }
    
    public StoredMyPet getMyPet() {
        return this.myPet;
    }
    
    public Skilltree getSkilltree() {
        return this.skilltree;
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public Player getPlayer() {
        return this.myPet.getOwner().getPlayer();
    }
    
    public HandlerList getHandlers() {
        return MyPetSelectSkilltreeEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetSelectSkilltreeEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum Source
    {
        Auto, 
        PlayerCommand, 
        AdminCommand, 
        AdminCreation, 
        BossShopPro, 
        Shop, 
        Other;
    }
}
