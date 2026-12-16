// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class MyPetNameEvent extends Event
{
    private static final HandlerList handlers;
    private MyPet myPet;
    private String newName;
    
    public MyPetNameEvent(final MyPet myPet, final String newName) {
        this.myPet = myPet;
        this.newName = newName;
    }
    
    public HandlerList getHandlers() {
        return MyPetNameEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetNameEvent.handlers;
    }
    
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    public String getNewName() {
        return this.newName;
    }
    
    public void setNewName(final String newName) {
        this.newName = newName;
    }
    
    static {
        handlers = new HandlerList();
    }
}
