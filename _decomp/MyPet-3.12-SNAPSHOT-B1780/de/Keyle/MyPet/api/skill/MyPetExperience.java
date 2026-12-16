// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill;

import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import java.util.UUID;
import java.util.WeakHashMap;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.event.MyPetLevelDownEvent;
import de.Keyle.MyPet.api.event.MyPetLevelUpEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetExpEvent;
import de.Keyle.MyPet.api.skill.experience.MonsterExperience;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import de.Keyle.MyPet.api.skill.experience.modifier.PermissionModifier;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.skill.experience.ExperienceCalculatorManager;
import java.util.HashMap;
import de.Keyle.MyPet.api.skill.experience.modifier.ExperienceModifier;
import java.util.Map;
import de.Keyle.MyPet.api.skill.experience.ExperienceCalculator;
import de.Keyle.MyPet.api.skill.experience.ExperienceCache;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.skill.experience.modifier.GlobalModifier;

public class MyPetExperience
{
    public static final GlobalModifier GLOBAL_MODIFIER;
    protected final MyPet myPet;
    protected int level;
    protected double exp;
    protected double maxExp;
    protected ExperienceCache cache;
    protected ExperienceCalculator expCalculator;
    protected Map<String, ExperienceModifier> modifier;
    
    public MyPetExperience(final MyPet pet) {
        this.level = 1;
        this.exp = 0.0;
        this.maxExp = Double.MAX_VALUE;
        this.modifier = new HashMap<String, ExperienceModifier>();
        this.myPet = pet;
        this.expCalculator = MyPetApi.getServiceManager().getService((Class<? extends ExperienceCalculatorManager>)ExperienceCalculatorManager.class).get().getCalculator();
        this.cache = MyPetApi.getServiceManager().getService((Class<? extends ExperienceCache>)ExperienceCache.class).get();
        this.modifier.put("Global", MyPetExperience.GLOBAL_MODIFIER);
        this.modifier.put("Permission", new PermissionModifier(this.myPet));
    }
    
    protected double modifyExp(final double exp) {
        double returnVal = exp;
        for (final ExperienceModifier modifier : this.modifier.values()) {
            returnVal = modifier.modify(returnVal, exp);
        }
        return returnVal;
    }
    
    public void addModifier(final String id, final ExperienceModifier modifier) {
        this.modifier.put(id, modifier);
    }
    
    public ExperienceModifier removeModifier(final String id) {
        return this.modifier.remove(id);
    }
    
    public double setMaxLevel(final int level) {
        this.maxExp = this.getExpByLevel(level);
        if (this.exp > this.maxExp) {
            return this.setExp(this.maxExp);
        }
        return 0.0;
    }
    
    public double setExp(double exp) {
        exp -= this.exp;
        return this.updateExp(exp, true);
    }
    
    public double addExp(final double exp) {
        return this.addExp(exp, false);
    }
    
    public double addExp(double exp, final boolean modify) {
        if (modify) {
            exp = this.modifyExp(exp);
        }
        return this.updateExp(exp, false);
    }
    
    public double addExp(final Entity entity) {
        return this.addExp(entity, false);
    }
    
    public double addExp(final Entity entity, final boolean modify) {
        final MonsterExperience monsterExperience = MonsterExperience.getMonsterExperience(entity);
        if (monsterExperience != MonsterExperience.UNKNOWN) {
            double exp = monsterExperience.getRandomExp();
            if (modify) {
                exp = this.modifyExp(exp);
            }
            return this.updateExp(exp, false);
        }
        return 0.0;
    }
    
    public double addExp(final Entity entity, final int percent) {
        return this.addExp(entity, percent, false);
    }
    
    public double addExp(final Entity entity, final int percent, final boolean modify) {
        final MonsterExperience monsterExperience = MonsterExperience.getMonsterExperience(entity);
        if (monsterExperience != MonsterExperience.UNKNOWN) {
            double exp = monsterExperience.getRandomExp();
            if (modify) {
                exp = this.modifyExp(exp);
            }
            exp = exp * percent / 100.0;
            return this.updateExp(exp, false);
        }
        return 0.0;
    }
    
    public double removeCurrentExp(double exp) {
        if (exp > this.getCurrentExp()) {
            exp = this.getCurrentExp();
        }
        return this.updateExp(-exp, false);
    }
    
    public double removeExp(double exp) {
        exp = ((this.exp - exp < 0.0) ? this.exp : exp);
        return this.updateExp(-exp, false);
    }
    
    protected double updateExp(final double exp, final boolean quiet) {
        final MyPetExpEvent expEvent = new MyPetExpEvent(this.myPet, exp, quiet);
        Bukkit.getServer().getPluginManager().callEvent((Event)expEvent);
        if (expEvent.isCancelled()) {
            return 0.0;
        }
        final int oldLvl = this.level;
        final double oldExp = this.exp;
        this.exp += expEvent.getExp();
        this.exp = Math.max(0.0, Math.min(this.maxExp, this.exp));
        final int lvl = this.cache.getLevel(this.myPet.getWorldGroup(), this.myPet.getPetType(), this.exp);
        if (lvl != 0) {
            this.level = lvl;
        }
        else {
            this.level = this.calculateLevel();
        }
        if (oldLvl != this.level) {
            if (oldLvl < this.level) {
                Bukkit.getServer().getPluginManager().callEvent((Event)new MyPetLevelUpEvent(this.myPet, this.level, oldLvl, quiet));
            }
            else {
                Bukkit.getServer().getPluginManager().callEvent((Event)new MyPetLevelDownEvent(this.myPet, this.level, oldLvl, quiet));
            }
        }
        return this.exp - oldExp;
    }
    
    protected int calculateLevel() {
        int currentLevel = this.level;
        if (this.exp >= this.getExpByLevel(currentLevel + 1)) {
            for (double expForNextLevel = this.getExpByLevel(currentLevel + 1); this.exp >= expForNextLevel; expForNextLevel = this.getExpByLevel(++currentLevel + 1)) {}
        }
        else {
            double expForCurrentLevel = this.getExpByLevel(currentLevel);
            if (this.exp < expForCurrentLevel) {
                while (this.exp < expForCurrentLevel) {
                    expForCurrentLevel = this.getExpByLevel(--currentLevel);
                }
            }
        }
        return currentLevel;
    }
    
    public double getCurrentExp() {
        final double currentLevelExp = this.getExpByLevel(this.level);
        return this.exp - currentLevelExp;
    }
    
    public double getRequiredExp() {
        double requiredExp = this.getExpByLevel(this.level + 1);
        final double prevRequiredExp = this.getExpByLevel(this.level);
        requiredExp -= prevRequiredExp;
        if (requiredExp == 0.0) {
            MyPetApi.getLogger().warning("Level " + this.level + " and " + (this.level + 1) + " require the same amount of XP. Please change that.");
            requiredExp = Double.MAX_VALUE;
        }
        return requiredExp;
    }
    
    public double getExpByLevel(final int level) {
        if (level <= 1) {
            return 0.0;
        }
        double prev = 0.0;
        double exp;
        double next;
        try {
            if (level > 2) {
                prev = this.cache.getExp(this.myPet.getWorldGroup(), this.myPet.getPetType(), level - 1);
            }
            exp = this.cache.getExp(this.myPet.getWorldGroup(), this.myPet.getPetType(), level);
            next = this.cache.getExp(this.myPet.getWorldGroup(), this.myPet.getPetType(), level + 1);
        }
        catch (final ExperienceCache.LevelNotCalculatedException e) {
            if (level > 2) {
                prev = this.expCalculator.getExpByLevel(this.getMyPet(), level - 1);
                this.cache.insertExp(this.myPet.getWorldGroup(), this.myPet.getPetType(), level - 1, prev);
            }
            exp = this.expCalculator.getExpByLevel(this.getMyPet(), level);
            next = this.expCalculator.getExpByLevel(this.getMyPet(), level + 1);
            this.cache.insertExp(this.myPet.getWorldGroup(), this.myPet.getPetType(), level, exp);
            this.cache.insertExp(this.myPet.getWorldGroup(), this.myPet.getPetType(), level + 1, next);
        }
        if (prev == exp) {
            MyPetApi.getLogger().warning("Level " + (level - 1) + " and " + level + " require the same amount of XP. Please change that.");
            exp = Double.MAX_VALUE;
        }
        if (exp == next) {
            MyPetApi.getLogger().warning("Level " + level + " and " + (level + 1) + " require the same amount of XP. Please change that.");
            exp = Double.MAX_VALUE;
        }
        return exp;
    }
    
    public static void addDamageToEntity(final LivingEntity damager, final LivingEntity victim, final double damage) {
        if (victim.hasMetadata("MyPetDamageCount")) {
            for (final MetadataValue value : victim.getMetadata("MyPetDamageCount")) {
                if (value.getOwningPlugin().getName().equals("MyPet")) {
                    final Map<UUID, Double> damageMap = (Map<UUID, Double>)value.value();
                    if (damageMap.containsKey(damager.getUniqueId())) {
                        final double oldDamage = damageMap.get(damager.getUniqueId());
                        damageMap.put(damager.getUniqueId(), (victim.getHealth() < damage) ? (victim.getHealth() + oldDamage) : (damage + oldDamage));
                        break;
                    }
                    damageMap.put(damager.getUniqueId(), (victim.getHealth() < damage) ? victim.getHealth() : damage);
                    break;
                }
            }
        }
        else {
            final Map<UUID, Double> damageMap = new WeakHashMap<UUID, Double>();
            damageMap.put(damager.getUniqueId(), (victim.getHealth() < damage) ? victim.getHealth() : damage);
            victim.setMetadata("MyPetDamageCount", (MetadataValue)new FixedMetadataValue((Plugin)MyPetApi.getPlugin(), (Object)damageMap));
        }
    }
    
    public static double getDamageToEntity(final LivingEntity damager, final LivingEntity victim) {
        for (final MetadataValue value : victim.getMetadata("MyPetDamageCount")) {
            if (value.getOwningPlugin().getName().equals("MyPet")) {
                final Map<UUID, Double> damageMap = (Map<UUID, Double>)value.value();
                if (damageMap.containsKey(damager.getUniqueId())) {
                    return damageMap.get(damager.getUniqueId());
                }
                return 0.0;
            }
        }
        return 0.0;
    }
    
    public static double getDamageToEntityPercent(final LivingEntity damager, final LivingEntity victim) {
        if (victim.hasMetadata("MyPetDamageCount")) {
            final UUID damagerUUID = damager.getUniqueId();
            for (final MetadataValue value : victim.getMetadata("MyPetDamageCount")) {
                if (value.getOwningPlugin().getName().equals("MyPet")) {
                    final Map<UUID, Double> damageMap = (Map<UUID, Double>)value.value();
                    double allDamage = 0.0;
                    final double damagerDamage = damageMap.containsKey(damagerUUID) ? damageMap.get(damagerUUID) : 0.0;
                    for (final UUID entity : damageMap.keySet()) {
                        allDamage += damageMap.get(entity);
                    }
                    return damagerDamage / allDamage;
                }
            }
        }
        return 0.0;
    }
    
    public static Map<UUID, Double> getDamageToEntityPercent(final LivingEntity victim) {
        final Map<UUID, Double> damagePercentMap = new HashMap<UUID, Double>();
        if (victim.hasMetadata("MyPetDamageCount")) {
            for (final MetadataValue value : victim.getMetadata("MyPetDamageCount")) {
                if (value.getOwningPlugin().getName().equals("MyPet")) {
                    final Map<UUID, Double> damageMap = (Map<UUID, Double>)value.value();
                    double allDamage = 0.0;
                    for (final Double damage : damageMap.values()) {
                        allDamage += damage;
                    }
                    if (allDamage <= 0.0) {
                        return damagePercentMap;
                    }
                    for (final UUID entity : damageMap.keySet()) {
                        damagePercentMap.put(entity, damageMap.get(entity) / allDamage);
                    }
                    return damagePercentMap;
                }
            }
        }
        return damagePercentMap;
    }
    
    public MyPet getMyPet() {
        return this.myPet;
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public double getExp() {
        return this.exp;
    }
    
    public double getMaxExp() {
        return this.maxExp;
    }
    
    static {
        GLOBAL_MODIFIER = new GlobalModifier();
    }
}
