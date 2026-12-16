// 
// Decompiled by Procyon v0.6.0
// 

package fr.mrmicky.fastinv;

import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.Color;
import org.bukkit.inventory.ItemFlag;
import java.util.Collection;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import java.util.function.Consumer;
import org.bukkit.enchantments.Enchantment;
import java.util.Objects;
import org.bukkit.Material;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;

public class ItemBuilder
{
    private final ItemStack item;
    private final ItemMeta meta;
    
    public ItemBuilder(final Material material) {
        this(new ItemStack(material));
    }
    
    public ItemBuilder(final ItemStack item) {
        this.item = Objects.requireNonNull(item, "item");
        this.meta = item.getItemMeta();
        if (this.meta == null) {
            throw new IllegalArgumentException("The type " + item.getType() + " don't support item meta");
        }
    }
    
    public ItemBuilder type(final Material material) {
        this.item.setType(material);
        return this;
    }
    
    public ItemBuilder data(final int data) {
        return this.durability((short)data);
    }
    
    public ItemBuilder durability(final short durability) {
        this.item.setDurability(durability);
        return this;
    }
    
    public ItemBuilder amount(final int amount) {
        this.item.setAmount(amount);
        return this;
    }
    
    public ItemBuilder enchant(final Enchantment enchantment) {
        return this.enchant(enchantment, 1);
    }
    
    public ItemBuilder enchant(final Enchantment enchantment, final int level) {
        this.meta.addEnchant(enchantment, level, true);
        return this;
    }
    
    public ItemBuilder removeEnchant(final Enchantment enchantment) {
        this.meta.removeEnchant(enchantment);
        return this;
    }
    
    public ItemBuilder removeEnchants() {
        final Set keySet = this.meta.getEnchants().keySet();
        final ItemMeta meta = this.meta;
        Objects.requireNonNull(meta);
        keySet.forEach(meta::removeEnchant);
        return this;
    }
    
    public ItemBuilder meta(final Consumer<ItemMeta> metaConsumer) {
        metaConsumer.accept(this.meta);
        return this;
    }
    
    public <T extends ItemMeta> ItemBuilder meta(final Class<T> metaClass, final Consumer<T> metaConsumer) {
        if (metaClass.isInstance(this.meta)) {
            metaConsumer.accept(metaClass.cast(this.meta));
        }
        return this;
    }
    
    public ItemBuilder name(final String name) {
        this.meta.setDisplayName(name);
        return this;
    }
    
    public ItemBuilder lore(final String lore) {
        return this.lore(Collections.singletonList(lore));
    }
    
    public ItemBuilder lore(final String... lore) {
        return this.lore(Arrays.asList(lore));
    }
    
    public ItemBuilder lore(final List<String> lore) {
        this.meta.setLore((List)lore);
        return this;
    }
    
    public ItemBuilder addLore(final String line) {
        final List<String> lore = this.meta.getLore();
        if (lore == null) {
            return this.lore(line);
        }
        lore.add(line);
        return this.lore(lore);
    }
    
    public ItemBuilder addLore(final String... lines) {
        return this.addLore(Arrays.asList(lines));
    }
    
    public ItemBuilder addLore(final List<String> lines) {
        final List<String> lore = this.meta.getLore();
        if (lore == null) {
            return this.lore(lines);
        }
        lore.addAll(lines);
        return this.lore(lore);
    }
    
    public ItemBuilder flags(final ItemFlag... flags) {
        this.meta.addItemFlags(flags);
        return this;
    }
    
    public ItemBuilder flags() {
        return this.flags(ItemFlag.values());
    }
    
    public ItemBuilder removeFlags(final ItemFlag... flags) {
        this.meta.removeItemFlags(flags);
        return this;
    }
    
    public ItemBuilder removeFlags() {
        return this.removeFlags(ItemFlag.values());
    }
    
    public ItemBuilder unbreakable() {
        return this.unbreakable(true);
    }
    
    public ItemBuilder unbreakable(final boolean unbreakable) {
        this.meta.setUnbreakable(unbreakable);
        return this;
    }
    
    public ItemBuilder armorColor(final Color color) {
        return this.meta(LeatherArmorMeta.class, armorMeta -> armorMeta.setColor(color));
    }
    
    public ItemStack build() {
        this.item.setItemMeta(this.meta);
        return this.item;
    }
}
