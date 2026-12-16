// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.config;

import lombok.Generated;
import org.bukkit.entity.EntityType;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MissionCondition
{
    private List<WrappedItemConfiguration> receiveItems;
    private Map<EntityType, Integer> kills;
    private Map<EntityType, Integer> magicKills;
    private int allKills;
    private int allMobsKills;
    private int allMagicKills;
    private int allMagicMobsKills;
    
    @Generated
    public List<WrappedItemConfiguration> getReceiveItems() {
        return this.receiveItems;
    }
    
    @Generated
    public Map<EntityType, Integer> getKills() {
        return this.kills;
    }
    
    @Generated
    public Map<EntityType, Integer> getMagicKills() {
        return this.magicKills;
    }
    
    @Generated
    public int getAllKills() {
        return this.allKills;
    }
    
    @Generated
    public int getAllMobsKills() {
        return this.allMobsKills;
    }
    
    @Generated
    public int getAllMagicKills() {
        return this.allMagicKills;
    }
    
    @Generated
    public int getAllMagicMobsKills() {
        return this.allMagicMobsKills;
    }
    
    @Generated
    public void setReceiveItems(final List<WrappedItemConfiguration> receiveItems) {
        this.receiveItems = receiveItems;
    }
    
    @Generated
    public void setKills(final Map<EntityType, Integer> kills) {
        this.kills = kills;
    }
    
    @Generated
    public void setMagicKills(final Map<EntityType, Integer> magicKills) {
        this.magicKills = magicKills;
    }
    
    @Generated
    public void setAllKills(final int allKills) {
        this.allKills = allKills;
    }
    
    @Generated
    public void setAllMobsKills(final int allMobsKills) {
        this.allMobsKills = allMobsKills;
    }
    
    @Generated
    public void setAllMagicKills(final int allMagicKills) {
        this.allMagicKills = allMagicKills;
    }
    
    @Generated
    public void setAllMagicMobsKills(final int allMagicMobsKills) {
        this.allMagicMobsKills = allMagicMobsKills;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MissionCondition)) {
            return false;
        }
        final MissionCondition other = (MissionCondition)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getAllKills() != other.getAllKills()) {
            return false;
        }
        if (this.getAllMobsKills() != other.getAllMobsKills()) {
            return false;
        }
        if (this.getAllMagicKills() != other.getAllMagicKills()) {
            return false;
        }
        if (this.getAllMagicMobsKills() != other.getAllMagicMobsKills()) {
            return false;
        }
        final Object this$receiveItems = this.getReceiveItems();
        final Object other$receiveItems = other.getReceiveItems();
        Label_0117: {
            if (this$receiveItems == null) {
                if (other$receiveItems == null) {
                    break Label_0117;
                }
            }
            else if (this$receiveItems.equals(other$receiveItems)) {
                break Label_0117;
            }
            return false;
        }
        final Object this$kills = this.getKills();
        final Object other$kills = other.getKills();
        Label_0154: {
            if (this$kills == null) {
                if (other$kills == null) {
                    break Label_0154;
                }
            }
            else if (this$kills.equals(other$kills)) {
                break Label_0154;
            }
            return false;
        }
        final Object this$magicKills = this.getMagicKills();
        final Object other$magicKills = other.getMagicKills();
        if (this$magicKills == null) {
            if (other$magicKills == null) {
                return true;
            }
        }
        else if (this$magicKills.equals(other$magicKills)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MissionCondition;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getAllKills();
        result = result * 59 + this.getAllMobsKills();
        result = result * 59 + this.getAllMagicKills();
        result = result * 59 + this.getAllMagicMobsKills();
        final Object $receiveItems = this.getReceiveItems();
        result = result * 59 + (($receiveItems == null) ? 43 : $receiveItems.hashCode());
        final Object $kills = this.getKills();
        result = result * 59 + (($kills == null) ? 43 : $kills.hashCode());
        final Object $magicKills = this.getMagicKills();
        result = result * 59 + (($magicKills == null) ? 43 : $magicKills.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MissionCondition(receiveItems=" + String.valueOf(this.getReceiveItems()) + ", kills=" + String.valueOf(this.getKills()) + ", magicKills=" + String.valueOf(this.getMagicKills()) + ", allKills=" + this.getAllKills() + ", allMobsKills=" + this.getAllMobsKills() + ", allMagicKills=" + this.getAllMagicKills() + ", allMagicMobsKills=" + this.getAllMagicMobsKills();
    }
    
    @Generated
    public MissionCondition(final List<WrappedItemConfiguration> receiveItems, final Map<EntityType, Integer> kills, final Map<EntityType, Integer> magicKills, final int allKills, final int allMobsKills, final int allMagicKills, final int allMagicMobsKills) {
        this.receiveItems = receiveItems;
        this.kills = kills;
        this.magicKills = magicKills;
        this.allKills = allKills;
        this.allMobsKills = allMobsKills;
        this.allMagicKills = allMagicKills;
        this.allMagicMobsKills = allMagicMobsKills;
    }
    
    @Generated
    public MissionCondition() {
    }
}
