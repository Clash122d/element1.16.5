// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.java;

import net.kyori.adventure.text.serializer.ComponentSerializer;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import net.kyori.adventure.text.Component;
import java.util.Collection;
import ru.elementcraft.commons.paper.ItemBuilder;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import java.util.Iterator;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.FastList;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.bukkit.inventory.ItemFlag;
import java.util.Set;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import java.util.List;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.Material;
import net.kyori.adventure.text.minimessage.MiniMessage;

public class JavaItemBuilder
{
    private static final MiniMessage MINI_MESSAGE;
    private Material material;
    private int amount;
    private ComponentLike displayName;
    private String headTexture;
    private Short durability;
    private List<ComponentLike> lore;
    private Map<Enchantment, Integer> enchantment;
    private Set<ItemFlag> flags;
    
    public JavaItemBuilder(final ItemConfiguration itemConfiguration) {
        this.amount = 1;
        this.headTexture = null;
        this.durability = null;
        this.lore = (List<ComponentLike>)FastList.objects.create();
        this.enchantment = (Map<Enchantment, Integer>)FastMap.newMap();
        this.flags = (Set<ItemFlag>)FastSet.objects.create();
        this.material = itemConfiguration.getMaterial();
        this.amount = itemConfiguration.getAmount();
        final ComponentWrapper componentWrapperDisplayName = itemConfiguration.getDisplayName();
        if (componentWrapperDisplayName != null) {
            this.displayName = componentWrapperDisplayName.asComponent();
        }
        this.headTexture = itemConfiguration.getHeadTexture();
        this.durability = itemConfiguration.getDurability();
        final List<ComponentLike> newLore = new ArrayList<ComponentLike>();
        for (final ComponentWrapper componentWrapper : itemConfiguration.getLore()) {
            newLore.add(componentWrapper.asComponent());
        }
        this.lore = newLore;
        this.enchantment = itemConfiguration.getEnchantments();
        this.flags = itemConfiguration.getFlags();
    }
    
    public JavaItemBuilder(final LegacyItemConfiguration legacyItemConfiguration) {
        this.amount = 1;
        this.headTexture = null;
        this.durability = null;
        this.lore = (List<ComponentLike>)FastList.objects.create();
        this.enchantment = (Map<Enchantment, Integer>)FastMap.newMap();
        this.flags = (Set<ItemFlag>)FastSet.objects.create();
        this.material = legacyItemConfiguration.getMaterial();
        this.amount = legacyItemConfiguration.getAmount();
        this.headTexture = legacyItemConfiguration.getHeadTexture();
        this.durability = legacyItemConfiguration.getDurability();
        this.enchantment = legacyItemConfiguration.getEnchantments();
        this.flags = legacyItemConfiguration.getFlags();
    }
    
    public JavaItemBuilder() {
        this.amount = 1;
        this.headTexture = null;
        this.durability = null;
        this.lore = (List<ComponentLike>)FastList.objects.create();
        this.enchantment = (Map<Enchantment, Integer>)FastMap.newMap();
        this.flags = (Set<ItemFlag>)FastSet.objects.create();
    }
    
    public JavaItemBuilder(final Material material) {
        this(material, (Short)0, 1);
    }
    
    public JavaItemBuilder(final Material material, final Short durability) {
        this(material, durability, 1);
    }
    
    public JavaItemBuilder(final Material material, final Short durability, final int amount) {
        this.amount = 1;
        this.headTexture = null;
        this.durability = null;
        this.lore = (List<ComponentLike>)FastList.objects.create();
        this.enchantment = (Map<Enchantment, Integer>)FastMap.newMap();
        this.flags = (Set<ItemFlag>)FastSet.objects.create();
        this.material = material;
        this.durability = durability;
        this.amount = amount;
    }
    
    public JavaItemBuilder replace(final String what, final String with) {
        if (this.displayName != null) {
            this.displayName = AdventureExtensionsKt.replace(this.displayName, what, with);
        }
        final List<ComponentLike> newLore = new ArrayList<ComponentLike>();
        for (final ComponentLike component : this.lore) {
            newLore.add(AdventureExtensionsKt.replace(component, what, with));
        }
        this.lore = newLore;
        return this;
    }
    
    public JavaItemBuilder replace(final String what, final ComponentLike with) {
        if (this.displayName != null) {
            this.displayName = AdventureExtensionsKt.replace(this.displayName, what, with);
        }
        final List<ComponentLike> newLore = new ArrayList<ComponentLike>();
        for (final ComponentLike component : this.lore) {
            newLore.add(AdventureExtensionsKt.replace(component, what, with));
        }
        this.lore = newLore;
        return this;
    }
    
    public ItemStack build() {
        return new ItemBuilder(this.material, this.amount, this.displayName, this.headTexture, this.durability, readWriteItemNBT -> readWriteItemNBT, this.lore, this.enchantment, Map.of(), this.flags).build();
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    public JavaItemBuilder setMaterial(final Material material) {
        this.material = material;
        return this;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public JavaItemBuilder setAmount(final int amount) {
        this.amount = amount;
        return this;
    }
    
    public ComponentLike getDisplayName() {
        return this.displayName;
    }
    
    public JavaItemBuilder setDisplayName(final ComponentLike displayName) {
        this.displayName = displayName;
        return this;
    }
    
    public JavaItemBuilder setDisplayName(final String displayName) {
        return this.setDisplayName(displayName, false);
    }
    
    public String getHeadTexture() {
        return this.headTexture;
    }
    
    public JavaItemBuilder setHeadTexture(final String headTexture) {
        this.headTexture = headTexture;
        return this;
    }
    
    public Short getDurability() {
        return this.durability;
    }
    
    public JavaItemBuilder setDurability(final Short durability) {
        this.durability = durability;
        return this;
    }
    
    public List<ComponentLike> getLore() {
        return this.lore;
    }
    
    public JavaItemBuilder setLore(final List<ComponentLike> lore) {
        this.lore = lore;
        return this;
    }
    
    public Map<Enchantment, Integer> getEnchantment() {
        return this.enchantment;
    }
    
    public JavaItemBuilder setEnchantment(final Map<Enchantment, Integer> enchantment) {
        this.enchantment = enchantment;
        return this;
    }
    
    public Set<ItemFlag> getFlags() {
        return this.flags;
    }
    
    public JavaItemBuilder setFlags(final Set<ItemFlag> flags) {
        this.flags = flags;
        return this;
    }
    
    public JavaItemBuilder setDisplayName(final String displayName, final boolean parse) {
        if (parse) {
            this.displayName = ((ComponentSerializer<I, ComponentLike, String>)JavaItemBuilder.MINI_MESSAGE).deserialize(displayName);
        }
        else {
            this.displayName = Component.text(displayName);
        }
        return this;
    }
    
    public JavaItemBuilder setLoreString(final List<String> lore) {
        return this.setLoreString(lore, false);
    }
    
    public JavaItemBuilder setLoreString(final List<String> lore, final boolean parse) {
        final List<ComponentLike> components = new ArrayList<ComponentLike>();
        if (parse) {
            for (final String l : lore) {
                components.add(((ComponentSerializer<I, ComponentLike, String>)JavaItemBuilder.MINI_MESSAGE).deserialize(l));
            }
        }
        else {
            for (final String l : lore) {
                components.add(Component.text(l));
            }
        }
        this.lore = components;
        return this;
    }
    
    static {
        MINI_MESSAGE = MiniMessage.miniMessage();
    }
}
