// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.items;

import org.bukkit.material.MaterialData;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.Color;
import org.bukkit.DyeColor;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.Arrays;
import eu.decentsoftware.holograms.api.utils.Common;
import java.util.List;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class ItemBuilder implements Cloneable
{
    private ItemStack itemStack;
    
    public ItemBuilder(final Material material) {
        this(material, 1);
    }
    
    public ItemBuilder(final ItemStack itemStack) {
        this.itemStack = itemStack;
    }
    
    public ItemBuilder(final Material material, final int amount) {
        this(new ItemStack(material, amount));
    }
    
    public ItemBuilder(final Material material, final int amount, final short durability) {
        this(new ItemStack(material, amount, durability));
    }
    
    public ItemBuilder clone() {
        return new ItemBuilder(this.itemStack);
    }
    
    public ItemStack toItemStack() {
        return this.itemStack;
    }
    
    public ItemStack build() {
        return this.itemStack;
    }
    
    public ItemBuilder withItemStack(final ItemStack itemStack) {
        this.itemStack = itemStack;
        return this;
    }
    
    public ItemBuilder withMaterial(final Material material) {
        this.itemStack.setType(material);
        return this;
    }
    
    public ItemBuilder withAmount(final int amount) {
        this.itemStack.setAmount(amount);
        return this;
    }
    
    public ItemBuilder withDurability(final short durability) {
        this.itemStack.setDurability(durability);
        return this;
    }
    
    public ItemBuilder withInfiniteDurability() {
        this.itemStack.setDurability((short)32767);
        return this;
    }
    
    public ItemBuilder withName(final String displayName) {
        final ItemMeta meta = this.itemStack.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', displayName));
        }
        this.itemStack.setItemMeta(meta);
        return this;
    }
    
    public String getName() {
        final ItemMeta meta = this.itemStack.getItemMeta();
        if (meta != null) {
            return meta.getDisplayName();
        }
        return null;
    }
    
    public ItemBuilder withEmptyName() {
        final ItemMeta meta = this.itemStack.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(" ");
        }
        this.itemStack.setItemMeta(meta);
        return this;
    }
    
    public ItemBuilder withLore(final List<String> lore) {
        final ItemMeta meta = this.itemStack.getItemMeta();
        if (meta != null) {
            meta.setLore((List)Common.colorize(lore));
        }
        this.itemStack.setItemMeta(meta);
        return this;
    }
    
    public ItemBuilder withLore(final String... lore) {
        return this.withLore(Arrays.asList(lore));
    }
    
    public ItemBuilder withLoreLine(final String line) {
        final List<String> lore = this.getLore();
        if (lore != null) {
            lore.add(line);
            this.withLore(lore);
        }
        else {
            this.withLore(line);
        }
        return this;
    }
    
    public ItemBuilder withLoreLines(final String... lines) {
        return this.withLoreLines(Arrays.asList(lines));
    }
    
    public ItemBuilder withLoreLines(final List<String> lines) {
        final List<String> lore = this.getLore();
        if (lore != null) {
            lore.addAll(lines);
            this.withLore(lore);
        }
        else {
            this.withLore(lines);
        }
        return this;
    }
    
    public List<String> getLore() {
        final ItemMeta meta = this.itemStack.getItemMeta();
        if (meta != null) {
            return meta.getLore();
        }
        return Lists.newArrayList();
    }
    
    public ItemBuilder removeLore() {
        final ItemMeta meta = this.itemStack.getItemMeta();
        if (meta != null) {
            meta.setLore((List)null);
        }
        this.itemStack.setItemMeta(meta);
        return this;
    }
    
    public ItemBuilder withItemFlags(final ItemFlag... flags) {
        final ItemMeta meta = this.itemStack.getItemMeta();
        if (meta != null) {
            meta.addItemFlags(flags);
        }
        this.itemStack.setItemMeta(meta);
        return this;
    }
    
    public ItemBuilder removeItemFlags(final ItemFlag... flags) {
        final ItemMeta meta = this.itemStack.getItemMeta();
        if (meta != null) {
            meta.removeItemFlags(flags);
        }
        this.itemStack.setItemMeta(meta);
        return this;
    }
    
    public ItemBuilder withEnchantment(final Enchantment ench, final int level) {
        this.itemStack.removeEnchantment(ench);
        this.itemStack.addEnchantment(ench, level);
        return this;
    }
    
    public ItemBuilder withUnsafeEnchantment(final Enchantment ench, final int level) {
        this.itemStack.addUnsafeEnchantment(ench, level);
        return this;
    }
    
    public ItemBuilder removeEnchantment(final Enchantment ench) {
        this.itemStack.removeEnchantment(ench);
        return this;
    }
    
    public ItemBuilder withDyeColor(final DyeColor color) {
        this.itemStack.setDurability((short)color.getDyeData());
        return this;
    }
    
    public ItemBuilder withLeatherArmorColor(final Color color) {
        try {
            final LeatherArmorMeta meta = (LeatherArmorMeta)this.itemStack.getItemMeta();
            if (meta != null) {
                meta.setColor(color);
            }
            this.itemStack.setItemMeta((ItemMeta)meta);
        }
        catch (final ClassCastException ex) {}
        return this;
    }
    
    public ItemBuilder withPotionType(final PotionEffectType type) {
        try {
            final PotionMeta meta = (PotionMeta)this.itemStack.getItemMeta();
            if (meta != null) {
                meta.setMainEffect(type);
            }
            this.itemStack.setItemMeta((ItemMeta)meta);
        }
        catch (final ClassCastException ex) {}
        return this;
    }
    
    public ItemBuilder withCustomPotionEffect(final PotionEffect effect, final boolean overwrite) {
        try {
            final PotionMeta meta = (PotionMeta)this.itemStack.getItemMeta();
            if (meta != null) {
                meta.addCustomEffect(effect, overwrite);
            }
            this.itemStack.setItemMeta((ItemMeta)meta);
        }
        catch (final ClassCastException ex) {}
        return this;
    }
    
    public ItemBuilder removeCustomPotionEffect(final PotionEffectType type) {
        try {
            final PotionMeta meta = (PotionMeta)this.itemStack.getItemMeta();
            if (meta != null) {
                meta.removeCustomEffect(type);
            }
            this.itemStack.setItemMeta((ItemMeta)meta);
        }
        catch (final ClassCastException ex) {}
        return this;
    }
    
    public ItemBuilder clearCustomPotionEffects() {
        try {
            final PotionMeta meta = (PotionMeta)this.itemStack.getItemMeta();
            if (meta != null) {
                meta.clearCustomEffects();
            }
            this.itemStack.setItemMeta((ItemMeta)meta);
        }
        catch (final ClassCastException ex) {}
        return this;
    }
    
    public ItemBuilder withSkullOwner(final String playerName) {
        final Player owner = Bukkit.getPlayer(playerName);
        if (owner != null) {
            SkullUtils.setSkullOwner(this.itemStack, playerName);
            return this;
        }
        final String texture = SkullUtils.getTextureFromURLByPlayerName(playerName);
        if (texture != null) {
            SkullUtils.setSkullTexture(this.itemStack, texture);
        }
        return this;
    }
    
    public String getSkullOwner() {
        return SkullUtils.getSkullOwner(this.itemStack);
    }
    
    public ItemBuilder withSkullTexture(final String texture) {
        SkullUtils.setSkullTexture(this.itemStack, texture);
        return this;
    }
    
    public String getSkullTexture() {
        return SkullUtils.getSkullTexture(this.itemStack);
    }
    
    public ItemBuilder withData(final MaterialData data) {
        this.itemStack.setData(data);
        return this;
    }
    
    public ItemBuilder withMeta(final ItemMeta meta) {
        this.itemStack.setItemMeta(meta);
        return this;
    }
}
