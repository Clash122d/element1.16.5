// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.java;

import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.Collection;
import java.util.Arrays;
import java.util.Iterator;
import net.kyori.adventure.text.Component;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import org.bukkit.inventory.ItemFlag;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import org.bukkit.Material;

public class JavaItemConfigurationBuilder
{
    private Material material;
    private int amount;
    private ComponentWrapper displayName;
    private List<ComponentWrapper> lore;
    private Set<ItemFlag> flags;
    private Map<Enchantment, Integer> enchantments;
    private String headTexture;
    private short durability;
    
    public JavaItemConfigurationBuilder() {
        this.material = Material.PLAYER_HEAD;
        this.amount = 1;
        this.displayName = null;
        this.lore = new ArrayList<ComponentWrapper>();
        this.flags = new HashSet<ItemFlag>();
        this.enchantments = new HashMap<Enchantment, Integer>();
        this.headTexture = null;
        this.durability = 0;
    }
    
    public JavaItemConfigurationBuilder setMaterial(final Material material) {
        this.material = material;
        return this;
    }
    
    public JavaItemConfigurationBuilder setAmount(final int amount) {
        this.amount = amount;
        return this;
    }
    
    public JavaItemConfigurationBuilder setDisplayName(final String displayName) {
        this.displayName = new ComponentWrapper(Component.text(displayName));
        return this;
    }
    
    public JavaItemConfigurationBuilder setLore(final List<String> lore) {
        final List<ComponentWrapper> componentWrappers = new ArrayList<ComponentWrapper>();
        for (final String l : lore) {
            componentWrappers.add(new ComponentWrapper(Component.text(l)));
        }
        this.lore = componentWrappers;
        return this;
    }
    
    public JavaItemConfigurationBuilder setFlags(final ItemFlag... flags) {
        this.flags = new HashSet<ItemFlag>(Arrays.asList(flags));
        return this;
    }
    
    public JavaItemConfigurationBuilder setEnchantments(final Map<Enchantment, Integer> enchantments) {
        this.enchantments = enchantments;
        return this;
    }
    
    public JavaItemConfigurationBuilder setHeadTexture(final String headTexture) {
        this.headTexture = headTexture;
        return this;
    }
    
    public JavaItemConfigurationBuilder setDurability(final short durability) {
        this.durability = durability;
        return this;
    }
    
    public ItemConfiguration build() {
        return new ItemConfiguration(this.material, this.amount, this.displayName, this.lore, this.flags, this.enchantments, this.headTexture, this.durability, null);
    }
}
