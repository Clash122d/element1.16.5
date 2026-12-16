// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.samjakob.spigui.item;

import java.util.function.Function;
import java.util.function.Predicate;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.enchantments.Enchantment;
import java.util.List;
import java.util.Arrays;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class ItemBuilder
{
    private final ItemStack stack;
    
    public ItemBuilder(final Material material) {
        this.stack = new ItemStack(material);
    }
    
    public ItemBuilder(final ItemStack stack) {
        this.stack = stack;
    }
    
    public ItemBuilder type(final Material material) {
        this.stack.setType(material);
        return this;
    }
    
    public Material getType() {
        return this.stack.getType();
    }
    
    public ItemBuilder name(final String name) {
        final ItemMeta stackMeta = this.stack.getItemMeta();
        stackMeta.setDisplayName(ChatColor.RESET + ChatColor.translateAlternateColorCodes('&', name));
        this.stack.setItemMeta(stackMeta);
        return this;
    }
    
    public String getName() {
        if (!this.stack.hasItemMeta() || !this.stack.getItemMeta().hasDisplayName()) {
            return null;
        }
        return this.stack.getItemMeta().getDisplayName();
    }
    
    public ItemBuilder amount(final int amount) {
        this.stack.setAmount(amount);
        return this;
    }
    
    public int getAmount() {
        return this.stack.getAmount();
    }
    
    public ItemBuilder lore(final String... lore) {
        return this.lore(Arrays.asList(lore));
    }
    
    public ItemBuilder lore(final List<String> lore) {
        lore.replaceAll(textToTranslate -> ChatColor.RESET + ChatColor.translateAlternateColorCodes('&', textToTranslate));
        final ItemMeta stackMeta = this.stack.getItemMeta();
        stackMeta.setLore((List)lore);
        this.stack.setItemMeta(stackMeta);
        return this;
    }
    
    public List<String> getLore() {
        if (!this.stack.hasItemMeta() || !this.stack.getItemMeta().hasLore()) {
            return null;
        }
        return this.stack.getItemMeta().getLore();
    }
    
    public ItemBuilder color(final ItemDataColor color) {
        return this.durability(color.getValue());
    }
    
    public ItemBuilder data(final short data) {
        return this.durability(data);
    }
    
    public ItemBuilder durability(final short durability) {
        this.stack.setDurability(durability);
        return this;
    }
    
    public short getDurability() {
        return this.stack.getDurability();
    }
    
    public ItemDataColor getColor() {
        return ItemDataColor.getByValue(this.stack.getDurability());
    }
    
    public ItemBuilder enchant(final Enchantment enchantment, final int level) {
        this.stack.addUnsafeEnchantment(enchantment, level);
        return this;
    }
    
    public ItemBuilder unenchant(final Enchantment enchantment) {
        this.stack.removeEnchantment(enchantment);
        return this;
    }
    
    public ItemBuilder flag(final ItemFlag... flag) {
        final ItemMeta meta = this.stack.getItemMeta();
        meta.addItemFlags(flag);
        this.stack.setItemMeta(meta);
        return this;
    }
    
    public ItemBuilder deflag(final ItemFlag... flag) {
        final ItemMeta meta = this.stack.getItemMeta();
        meta.removeItemFlags(flag);
        this.stack.setItemMeta(meta);
        return this;
    }
    
    public ItemBuilder skullOwner(final String name) {
        if (!(this.stack.getItemMeta() instanceof SkullMeta)) {
            return this;
        }
        this.stack.setDurability((short)3);
        final SkullMeta meta = (SkullMeta)this.stack.getItemMeta();
        meta.setOwner(name);
        this.stack.setItemMeta((ItemMeta)meta);
        return this;
    }
    
    public ItemBuilder ifThen(final Predicate<ItemBuilder> ifTrue, final Function<ItemBuilder, Object> then) {
        if (ifTrue.test(this)) {
            then.apply(this);
        }
        return this;
    }
    
    public ItemStack build() {
        return this.get();
    }
    
    public ItemStack get() {
        return this.stack;
    }
}
