// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import java.util.UUID;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.util.nbt.TagCompound;

public interface StoredMyPet
{
    double getExp();
    
    void setExp(final double p0);
    
    double getHealth();
    
    void setHealth(final double p0);
    
    double getSaturation();
    
    void setSaturation(final double p0);
    
    TagCompound getInfo();
    
    void setInfo(final TagCompound p0);
    
    void setOwner(final MyPetPlayer p0);
    
    MyPetPlayer getOwner();
    
    String getPetName();
    
    void setPetName(final String p0);
    
    MyPetType getPetType();
    
    void setPetType(final MyPetType p0);
    
    boolean wantsToRespawn();
    
    void setWantsToRespawn(final boolean p0);
    
    int getRespawnTime();
    
    void setRespawnTime(final int p0);
    
    Skilltree getSkilltree();
    
    boolean setSkilltree(final Skilltree p0);
    
    TagCompound getSkillInfo();
    
    void setSkills(final TagCompound p0);
    
    UUID getUUID();
    
    void setUUID(final UUID p0);
    
    String getWorldGroup();
    
    void setWorldGroup(final String p0);
    
    long getLastUsed();
    
    void setLastUsed(final long p0);
}
