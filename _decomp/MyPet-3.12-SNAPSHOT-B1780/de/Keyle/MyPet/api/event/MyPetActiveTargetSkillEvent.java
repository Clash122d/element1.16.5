// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import de.Keyle.MyPet.api.skill.ActiveSkill;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.HandlerList;

public class MyPetActiveTargetSkillEvent extends MyPetActiveSkillEvent
{
    private static final HandlerList handlers;
    protected LivingEntity target;
    
    public MyPetActiveTargetSkillEvent(final MyPet myPet, final ActiveSkill skill, final LivingEntity target) {
        super(myPet, skill);
        this.target = target;
    }
    
    public static HandlerList getHandlerList() {
        return MyPetActiveTargetSkillEvent.handlers;
    }
    
    public LivingEntity getTarget() {
        return this.target;
    }
    
    static {
        handlers = new HandlerList();
    }
}
