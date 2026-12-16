// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.java;

import java.util.Collection;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import org.bukkit.inventory.ItemFlag;
import java.util.Set;
import java.util.List;
import org.bukkit.Material;

public class JavaLegacyItemConfigurationBuilder
{
    private Material material;
    private int amount;
    private String displayName;
    private List<String> lore;
    private Set<ItemFlag> flags;
    private Map<Enchantment, Integer> enchantments;
    private String headTexture;
    private short durability;
    
    public JavaLegacyItemConfigurationBuilder() {
        this.material = Material.PLAYER_HEAD;
        this.amount = 1;
        this.displayName = null;
        this.lore = new ArrayList<String>();
        this.flags = new HashSet<ItemFlag>();
        this.enchantments = new HashMap<Enchantment, Integer>();
        this.headTexture = null;
        this.durability = 0;
    }
    
    public JavaLegacyItemConfigurationBuilder setMaterial(final Material material) {
        this.material = material;
        return this;
    }
    
    public JavaLegacyItemConfigurationBuilder setAmount(final int amount) {
        this.amount = amount;
        return this;
    }
    
    public JavaLegacyItemConfigurationBuilder setDisplayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }
    
    public JavaLegacyItemConfigurationBuilder setLore(final List<String> lore) {
        this.lore = lore;
        return this;
    }
    
    public JavaLegacyItemConfigurationBuilder setFlags(final ItemFlag... flags) {
        this.flags = new HashSet<ItemFlag>(Arrays.asList(flags));
        return this;
    }
    
    public JavaLegacyItemConfigurationBuilder setEnchantments(final Map<Enchantment, Integer> enchantments) {
        this.enchantments = enchantments;
        return this;
    }
    
    public JavaLegacyItemConfigurationBuilder setHeadTexture(final String headTexture) {
        this.headTexture = headTexture;
        return this;
    }
    
    public JavaLegacyItemConfigurationBuilder setDurability(final short durability) {
        this.durability = durability;
        return this;
    }
    
    public LegacyItemConfiguration build() {
        return new LegacyItemConfiguration(this.material, this.amount, this.displayName, this.lore, this.flags, this.enchantments, this.headTexture, this.durability);
    }
}
