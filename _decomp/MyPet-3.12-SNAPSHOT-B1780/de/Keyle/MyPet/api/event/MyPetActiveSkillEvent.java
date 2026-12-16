// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.skill.ActiveSkill;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MyPetActiveSkillEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    protected boolean isCancelled;
    protected final MyPet myPet;
    protected final ActiveSkill skill;
    
    public MyPetActiveSkillEvent(final MyPet myPet, final ActiveSkill skill) {
        this.isCancelled = false;
        this.myPet = myPet;
        this.skill = skill;
    }
    
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    public ActiveSkill getSkill() {
        return this.skill;
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public Player getPlayer() {
        return this.myPet.getOwner().getPlayer();
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.isCancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return MyPetActiveSkillEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetActiveSkillEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
