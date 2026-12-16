// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Creature;

public interface MyPetBukkitEntity extends Creature
{
    MyPet getMyPet();
    
    MyPetMinecraftEntity getHandle();
    
    boolean canMove();
    
    void setSitting(final boolean p0);
    
    boolean isSitting();
    
    MyPetType getPetType();
    
    MyPetPlayer getOwner();
    
    void removeEntity();
    
    void setTarget(final LivingEntity p0, final TargetPriority p1);
    
    void setTarget(final LivingEntity p0);
    
    void forgetTarget();
}
