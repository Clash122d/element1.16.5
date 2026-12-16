// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import de.Keyle.MyPet.api.event.MyPetSelectSkilltreeEvent;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.skill.Skills;
import org.bukkit.Location;
import java.util.Optional;
import de.Keyle.MyPet.api.skill.MyPetExperience;
import de.Keyle.MyPet.api.util.Scheduler;

public interface MyPet extends StoredMyPet, Scheduler
{
    MyPetExperience getExperience();
    
    void removePet();
    
    void removePet(final boolean p0);
    
    SpawnFlags createEntity();
    
    PetState getStatus();
    
    void setStatus(final PetState p0);
    
    Optional<Location> getLocation();
    
    double getMaxHealth();
    
    Skills getSkills();
    
    boolean autoAssignSkilltree();
    
    Optional<MyPetBukkitEntity> getEntity();
    
    double getDamage();
    
    double getRangedDamage();
    
    boolean isPassiv();
    
    boolean hasTarget();
    
    void decreaseSaturation(final double p0);
    
    boolean setSkilltree(final Skilltree p0, final MyPetSelectSkilltreeEvent.Source p1);
    
    public enum PetState
    {
        Dead, 
        Despawned, 
        PetState, 
        Here;
    }
    
    public enum SpawnFlags
    {
        Success, 
        NoSpace, 
        AlreadyHere, 
        Dead, 
        Canceled, 
        OwnerDead, 
        Flying, 
        Spectator, 
        WrongWorldGroup, 
        NotAllowed, 
        InvalidPosition;
    }
}
