// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.player;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Optional;
import de.Keyle.MyPet.util.nbt.TagBase;
import de.Keyle.MyPet.util.nbt.TagCompound;
import com.google.common.collect.BiMap;
import de.Keyle.MyPet.api.WorldGroup;
import java.util.UUID;
import de.Keyle.MyPet.api.util.NBTStorage;
import de.Keyle.MyPet.api.util.Scheduler;

public interface MyPetPlayer extends Scheduler, NBTStorage
{
    String getName();
    
    boolean hasCustomData();
    
    void setAutoRespawnEnabled(final boolean p0);
    
    boolean hasAutoRespawnEnabled();
    
    void setAutoRespawnMin(final int p0);
    
    int getAutoRespawnMin();
    
    float getPetLivingSoundVolume();
    
    void setPetLivingSoundVolume(final float p0);
    
    boolean isHealthBarActive();
    
    void setHealthBarActive(final boolean p0);
    
    boolean isCaptureHelperActive();
    
    void setCaptureHelperActive(final boolean p0);
    
    void setMyPetForWorldGroup(final String p0, final UUID p1);
    
    void setMyPetForWorldGroup(final WorldGroup p0, final UUID p1);
    
    UUID getMyPetForWorldGroup(final String p0);
    
    UUID getMyPetForWorldGroup(final WorldGroup p0);
    
    BiMap<String, UUID> getMyPetsForWorldGroups();
    
    String getWorldGroupForMyPet(final UUID p0);
    
    boolean hasMyPetInWorldGroup(final String p0);
    
    boolean hasMyPetInWorldGroup(final WorldGroup p0);
    
    void setExtendedInfo(final TagCompound p0);
    
    void addExtendedInfo(final String p0, final TagBase p1);
    
    Optional<TagBase> getExtendedInfo(final String p0);
    
    TagCompound getExtendedInfo();
    
    boolean isOnline();
    
    UUID getPlayerUUID();
    
    UUID getInternalUUID();
    
    UUID getOfflineUUID();
    
    UUID getMojangUUID();
    
    String getLanguage();
    
    boolean isMyPetAdmin();
    
    boolean hasMyPet();
    
    MyPet getMyPet();
    
    Player getPlayer();
    
    void sendMessage(final String p0);
    
    boolean sendMessage(final String p0, final int p1);
    
    DonateCheck.DonationRank getDonationRank();
    
    void checkForDonation();
}
