// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class MyPetPlayerJoinEvent extends Event
{
    private static final HandlerList handlers;
    private final MyPetPlayer myPetPlayer;
    
    public MyPetPlayerJoinEvent(final MyPetPlayer myPetPlayer) {
        this.myPetPlayer = myPetPlayer;
    }
    
    public MyPetPlayer getPlayer() {
        return this.myPetPlayer;
    }
    
    public HandlerList getHandlers() {
        return MyPetPlayerJoinEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetPlayerJoinEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
