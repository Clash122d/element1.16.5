// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import org.bukkit.entity.EntityType;
import java.util.Iterator;
import java.util.List;
import java.util.HashMap;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import de.Keyle.MyPet.api.util.ConfigItem;
import com.google.common.collect.ArrayListMultimap;
import java.util.Map;

public abstract class MyPetInfo
{
    private Map<MyPetType, Double> startHP;
    private Map<MyPetType, Double> startSpeed;
    private ArrayListMultimap<MyPetType, ConfigItem> food;
    private ArrayListMultimap<MyPetType, Settings> leashFlagSettings;
    private Map<MyPetType, Integer> customRespawnTimeFactor;
    private Map<MyPetType, Integer> customRespawnTimeFixed;
    private Map<MyPetType, Boolean> releaseOnDeath;
    private Map<MyPetType, Boolean> removeAfterRelease;
    private Map<MyPetType, ConfigItem> leashItem;
    
    public MyPetInfo() {
        this.startHP = new HashMap<MyPetType, Double>();
        this.startSpeed = new HashMap<MyPetType, Double>();
        this.food = (ArrayListMultimap<MyPetType, ConfigItem>)ArrayListMultimap.create();
        this.leashFlagSettings = (ArrayListMultimap<MyPetType, Settings>)ArrayListMultimap.create();
        this.customRespawnTimeFactor = new HashMap<MyPetType, Integer>();
        this.customRespawnTimeFixed = new HashMap<MyPetType, Integer>();
        this.releaseOnDeath = new HashMap<MyPetType, Boolean>();
        this.removeAfterRelease = new HashMap<MyPetType, Boolean>();
        this.leashItem = new HashMap<MyPetType, ConfigItem>();
    }
    
    public int getCustomRespawnTimeFactor(final MyPetType type) {
        if (this.customRespawnTimeFactor.containsKey(type)) {
            return this.customRespawnTimeFactor.get(type);
        }
        return 0;
    }
    
    public void setCustomRespawnTimeFactor(final MyPetType type, final int factor) {
        this.customRespawnTimeFactor.put(type, factor);
    }
    
    public int getCustomRespawnTimeFixed(final MyPetType type) {
        if (this.customRespawnTimeFixed.containsKey(type)) {
            return this.customRespawnTimeFixed.get(type);
        }
        return 0;
    }
    
    public void setCustomRespawnTimeFixed(final MyPetType type, final int factor) {
        this.customRespawnTimeFixed.put(type, factor);
    }
    
    public List<ConfigItem> getFood(final MyPetType type) {
        return this.food.get((Object)type);
    }
    
    public void clearFood(final MyPetType type) {
        this.food.removeAll((Object)type);
    }
    
    public void addFood(final MyPetType type, final ConfigItem foodToAdd) {
        for (final ConfigItem configItem : this.food.get((Object)type)) {
            if (configItem.compare(foodToAdd.getItem())) {
                return;
            }
        }
        this.food.put((Object)type, (Object)foodToAdd);
    }
    
    public List<Settings> getLeashFlagSettings(final MyPetType type) {
        return this.leashFlagSettings.get((Object)type);
    }
    
    public void addLeashFlagSetting(final MyPetType type, final Settings setting) {
        if (!this.leashFlagSettings.get((Object)type).contains(setting)) {
            this.leashFlagSettings.put((Object)type, (Object)setting);
        }
    }
    
    public void clearLeashFlagSettings(final MyPetType petType) {
        if (this.leashFlagSettings.containsKey((Object)petType)) {
            this.leashFlagSettings.get((Object)petType).clear();
        }
    }
    
    public double getStartHP(final MyPetType type) {
        if (this.startHP.containsKey(type)) {
            return this.startHP.get(type);
        }
        return 20.0;
    }
    
    public void setStartHP(final MyPetType type, final double hp) {
        this.startHP.put(type, hp);
    }
    
    public ConfigItem getLeashItem(final MyPetType type) {
        return this.leashItem.get(type);
    }
    
    public void setLeashItem(final MyPetType type, final ConfigItem configItem) {
        this.leashItem.put(type, configItem);
    }
    
    public double getSpeed(final MyPetType myPetType) {
        if (myPetType != null) {
            return this.startSpeed.get(myPetType);
        }
        return 0.30000001192092896;
    }
    
    public void setSpeed(final MyPetType type, final double speed) {
        this.startSpeed.put(type, speed);
    }
    
    public abstract boolean isLeashableEntityType(final EntityType p0);
    
    public void setReleaseOnDeath(final MyPetType myPetType, final boolean releaseOnDeath) {
        this.releaseOnDeath.put(myPetType, releaseOnDeath);
    }
    
    public void setRemoveAfterRelease(final MyPetType myPetType, final boolean removeAfterRelease) {
        this.removeAfterRelease.put(myPetType, removeAfterRelease);
    }
    
    public boolean getReleaseOnDeath(final MyPetType myPetType) {
        return myPetType != null && this.releaseOnDeath.containsKey(myPetType) && this.releaseOnDeath.get(myPetType);
    }
    
    public boolean getRemoveAfterRelease(final MyPetType myPetType) {
        return myPetType != null && this.removeAfterRelease.containsKey(myPetType) && this.removeAfterRelease.get(myPetType);
    }
}
