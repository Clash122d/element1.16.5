// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.java;

import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import org.bukkit.inventory.ItemFlag;
import java.util.Set;
import java.util.List;
import org.bukkit.Material;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class LegacyItemConfiguration
{
    private Material material;
    private int amount;
    private String displayName;
    private List<String> lore;
    private Set<ItemFlag> flags;
    private Map<Enchantment, Integer> enchantments;
    private String headTexture;
    private Short durability;
    
    public LegacyItemConfiguration(final Material material, final int amount, final String displayName, final List<String> lore, final Set<ItemFlag> flags, final Map<Enchantment, Integer> enchantments, final String headTexture, final Short durability) {
        this.material = Material.PLAYER_HEAD;
        this.amount = 1;
        this.displayName = null;
        this.lore = new ArrayList<String>();
        this.flags = new HashSet<ItemFlag>();
        this.enchantments = new HashMap<Enchantment, Integer>();
        this.headTexture = null;
        this.durability = null;
        this.material = material;
        this.amount = amount;
        this.displayName = displayName;
        this.lore = lore;
        this.flags = flags;
        this.enchantments = enchantments;
        this.headTexture = headTexture;
        this.durability = durability;
    }
    
    public LegacyItemConfiguration() {
        this.material = Material.PLAYER_HEAD;
        this.amount = 1;
        this.displayName = null;
        this.lore = new ArrayList<String>();
        this.flags = new HashSet<ItemFlag>();
        this.enchantments = new HashMap<Enchantment, Integer>();
        this.headTexture = null;
        this.durability = null;
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    public void setMaterial(final Material material) {
        this.material = material;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    public String getDisplayName() {
        return this.displayName;
    }
    
    public void setDisplayName(final String displayName) {
        this.displayName = displayName;
    }
    
    public List<String> getLore() {
        return this.lore;
    }
    
    public void setLore(final List<String> lore) {
        this.lore = lore;
    }
    
    public Set<ItemFlag> getFlags() {
        return this.flags;
    }
    
    public void setFlags(final Set<ItemFlag> flags) {
        this.flags = flags;
    }
    
    public Map<Enchantment, Integer> getEnchantments() {
        return this.enchantments;
    }
    
    public void setEnchantments(final Map<Enchantment, Integer> enchantments) {
        this.enchantments = enchantments;
    }
    
    public String getHeadTexture() {
        return this.headTexture;
    }
    
    public void setHeadTexture(final String headTexture) {
        this.headTexture = headTexture;
    }
    
    public Short getDurability() {
        return this.durability;
    }
    
    public void setDurability(final Short durability) {
        this.durability = durability;
    }
}
