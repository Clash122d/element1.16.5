// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.skill.OnHitSkill;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class MyPetOnHitSkillEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    protected boolean isCancelled;
    protected final MyPet myPet;
    protected final OnHitSkill skill;
    protected LivingEntity target;
    
    public MyPetOnHitSkillEvent(final MyPet myPet, final OnHitSkill skill, final LivingEntity target) {
        this.isCancelled = false;
        this.myPet = myPet;
        this.skill = skill;
        this.target = target;
    }
    
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    public OnHitSkill getSkill() {
        return this.skill;
    }
    
    public MyPetPlayer getOwner() {
        return this.myPet.getOwner();
    }
    
    public Player getPlayer() {
        return this.myPet.getOwner().getPlayer();
    }
    
    public LivingEntity getTarget() {
        return this.target;
    }
    
    public boolean isCancelled() {
        return this.isCancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.isCancelled = cancelled;
    }
    
    public HandlerList getHandlers() {
        return MyPetOnHitSkillEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetOnHitSkillEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
