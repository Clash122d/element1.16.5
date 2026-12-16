// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.gui;

import lombok.Generated;
import org.bukkit.inventory.ItemFlag;
import me.realized.duels.util.compat.CompatUtil;
import org.bukkit.enchantments.Enchantment;
import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import me.realized.duels.util.compat.Skulls;
import org.bukkit.inventory.meta.SkullMeta;
import me.realized.duels.util.compat.Items;
import org.bukkit.entity.Player;
import java.util.Arrays;
import java.util.List;
import me.realized.duels.util.StringUtil;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.function.Consumer;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class Button<P extends JavaPlugin>
{
    protected final P plugin;
    private ItemStack displayed;
    
    public Button(final P plugin, final ItemStack displayed) {
        this.plugin = plugin;
        this.displayed = displayed;
    }
    
    protected void editMeta(final Consumer<ItemMeta> consumer) {
        final ItemMeta meta = this.getDisplayed().getItemMeta();
        consumer.accept(meta);
        this.getDisplayed().setItemMeta(meta);
    }
    
    protected void setDisplayName(final String name) {
        this.editMeta(meta -> meta.setDisplayName(StringUtil.color(name)));
    }
    
    protected void setLore(final List<String> lore) {
        this.editMeta(meta -> meta.setLore((List)StringUtil.color(lore)));
    }
    
    protected void setLore(final String... lore) {
        this.setLore(Arrays.asList(lore));
    }
    
    protected void setOwner(final Player player) {
        if (Items.equals(this.displayed, Items.HEAD)) {
            this.editMeta(meta -> Skulls.setProfile((SkullMeta)meta, player));
        }
    }
    
    protected void setGlow(final boolean glow) {
        if (this.displayed.getType().name().endsWith("GOLDEN_APPLE")) {
            final ItemStack item = glow ? Items.ENCHANTED_GOLDEN_APPLE.clone() : ItemBuilder.of(Material.GOLDEN_APPLE).build();
            item.setItemMeta(this.getDisplayed().getItemMeta());
            this.setDisplayed(item);
            return;
        }
        this.editMeta(meta -> {
            if (glow) {
                meta.addEnchant(Enchantment.DURABILITY, 1, false);
                if (CompatUtil.hasItemFlag()) {
                    meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
                }
            }
            else {
                meta.removeEnchant(Enchantment.DURABILITY);
                if (CompatUtil.hasItemFlag()) {
                    meta.removeItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
                }
            }
        });
    }
    
    public void update(final Player player) {
    }
    
    public void onClick(final Player player) {
    }
    
    @Generated
    public ItemStack getDisplayed() {
        return this.displayed;
    }
    
    @Generated
    public void setDisplayed(final ItemStack displayed) {
        this.displayed = displayed;
    }
}
