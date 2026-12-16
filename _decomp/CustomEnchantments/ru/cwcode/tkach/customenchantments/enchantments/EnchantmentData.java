// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import lombok.Generated;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import org.bukkit.inventory.EquipmentSlot;
import java.util.Set;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonIgnore;
import io.papermc.paper.enchantments.EnchantmentRarity;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

public class EnchantmentData implements RepositoryEntry<String>
{
    String enchantmentKey;
    Message displayName;
    @JsonIgnore
    EnchantmentRarity rarity;
    @JsonIgnore
    Set<EquipmentSlot> activeSlots;
    int startingLevel;
    int maxLevel;
    int enchantMinLevel;
    double chanceToEnchant;
    boolean isDiscoverable;
    boolean isTreasure;
    boolean isCursed;
    boolean isTradeable;
    
    @JsonCreator
    public EnchantmentData(@JsonProperty("enchantmentKey") final String enchantmentKey) {
        this.displayName = new Message("Some enchantment <level>");
        this.rarity = EnchantmentRarity.COMMON;
        this.activeSlots = Set.of();
        this.startingLevel = 1;
        this.maxLevel = 1;
        this.enchantMinLevel = 10;
        this.chanceToEnchant = 0.0;
        this.isDiscoverable = false;
        this.isTreasure = false;
        this.isCursed = false;
        this.isTradeable = false;
        this.enchantmentKey = enchantmentKey;
    }
    
    public String getKey() {
        return this.enchantmentKey;
    }
    
    @Generated
    public String getEnchantmentKey() {
        return this.enchantmentKey;
    }
    
    @Generated
    public Message getDisplayName() {
        return this.displayName;
    }
    
    @Generated
    public EnchantmentRarity getRarity() {
        return this.rarity;
    }
    
    @Generated
    public Set<EquipmentSlot> getActiveSlots() {
        return this.activeSlots;
    }
    
    @Generated
    public int getStartingLevel() {
        return this.startingLevel;
    }
    
    @Generated
    public int getMaxLevel() {
        return this.maxLevel;
    }
    
    @Generated
    public int getEnchantMinLevel() {
        return this.enchantMinLevel;
    }
    
    @Generated
    public double getChanceToEnchant() {
        return this.chanceToEnchant;
    }
    
    @Generated
    public boolean isDiscoverable() {
        return this.isDiscoverable;
    }
    
    @Generated
    public boolean isTreasure() {
        return this.isTreasure;
    }
    
    @Generated
    public boolean isCursed() {
        return this.isCursed;
    }
    
    @Generated
    public boolean isTradeable() {
        return this.isTradeable;
    }
}
