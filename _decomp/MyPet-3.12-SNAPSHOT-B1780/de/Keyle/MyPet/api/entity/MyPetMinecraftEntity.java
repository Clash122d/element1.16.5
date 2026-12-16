// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import org.bukkit.entity.LivingEntity;
import java.util.UUID;
import org.bukkit.Color;
import de.Keyle.MyPet.api.entity.ai.target.TargetPriority;
import de.Keyle.MyPet.api.entity.ai.navigation.AbstractNavigation;
import org.bukkit.Location;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.ai.AIGoalSelector;

public interface MyPetMinecraftEntity
{
    boolean isMyPet();
    
    MyPet getMyPet();
    
    AIGoalSelector getPathfinder();
    
    AIGoalSelector getTargetSelector();
    
    void setPathfinder();
    
    double getWalkSpeed();
    
    void makeSound(final String p0, final float p1, final float p2);
    
    MyPetBukkitEntity getBukkitEntity();
    
    MyPetPlayer getOwner();
    
    void updateNameTag();
    
    void setLocation(final Location p0);
    
    AbstractNavigation getPetNavigation();
    
    void updateVisuals();
    
    TargetPriority getTargetPriority();
    
    void forgetTarget();
    
    boolean hasTarget();
    
    boolean hasRider();
    
    void showPotionParticles(final Color p0);
    
    void hidePotionParticles();
    
    void setSitting(final boolean p0);
    
    boolean isSitting();
    
    UUID getUniqueID();
    
    LivingEntity getMyPetTarget();
    
    void setMyPetTarget(final LivingEntity p0, final TargetPriority p1);
}
