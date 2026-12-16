// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.compat;

import org.bukkit.potion.PotionType;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.Damageable;
import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public final class Items
{
    public static final ItemStack ORANGE_PANE;
    public static final ItemStack BLUE_PANE;
    public static final ItemStack RED_PANE;
    public static final ItemStack GRAY_PANE;
    public static final ItemStack WHITE_PANE;
    public static final ItemStack GREEN_PANE;
    public static final ItemStack HEAD;
    public static final Material SKELETON_HEAD;
    public static final ItemStack OFF;
    public static final ItemStack ON;
    public static final Material MUSHROOM_SOUP;
    public static final Material EMPTY_MAP;
    public static final Material SIGN;
    public static final ItemStack HEAL_SPLASH_POTION;
    public static final ItemStack WATER_BREATHING_POTION;
    public static final ItemStack ENCHANTED_GOLDEN_APPLE;
    
    private Items() {
    }
    
    public static boolean equals(final ItemStack item, final ItemStack other) {
        return item.getType() == other.getType() && getDurability(item) == getDurability(other);
    }
    
    public static ItemStack from(final String type, final short data) {
        return ItemBuilder.of(type, 1, data).name(" ").build();
    }
    
    public static ItemStack from(final String type) {
        return new ItemStack(Material.valueOf(type));
    }
    
    public static short getDurability(final ItemStack item) {
        if (CompatUtil.isPre1_13()) {
            return item.getDurability();
        }
        final ItemMeta meta;
        return (short)(((meta = item.getItemMeta()) == null) ? 0 : ((short)((Damageable)meta).getDamage()));
    }
    
    public static void setDurability(final ItemStack item, final short durability) {
        final ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            ((Damageable)meta).setDamage((int)durability);
            item.setItemMeta(meta);
        }
    }
    
    public static boolean isHealSplash(final ItemStack item) {
        if (CompatUtil.isPre1_9()) {
            return equals(Items.HEAL_SPLASH_POTION, item);
        }
        if (item.getType() != Material.SPLASH_POTION) {
            return false;
        }
        final PotionMeta meta = (PotionMeta)item.getItemMeta();
        return meta != null && meta.getBasePotionData().getType() == PotionType.INSTANT_HEAL;
    }
    
    static {
        ORANGE_PANE = ItemBuilder.of(Material.ORANGE_STAINED_GLASS_PANE, 1).name(" ").build();
        BLUE_PANE = ItemBuilder.of(Material.BLUE_STAINED_GLASS_PANE, 1).name(" ").build();
        RED_PANE = ItemBuilder.of(Material.RED_STAINED_GLASS_PANE, 1).build();
        GRAY_PANE = ItemBuilder.of(Material.GRAY_STAINED_GLASS_PANE, 1).name(" ").build();
        WHITE_PANE = ItemBuilder.of(Material.WHITE_STAINED_GLASS_PANE, 1).name(" ").build();
        GREEN_PANE = ItemBuilder.of(Material.GREEN_STAINED_GLASS_PANE, 1).build();
        HEAD = ItemBuilder.of(Material.PLAYER_HEAD, 1).build();
        SKELETON_HEAD = Material.SKELETON_SKULL;
        OFF = ItemBuilder.of(Material.RED_DYE, 1).build();
        ON = ItemBuilder.of(Material.GREEN_DYE, 1).build();
        MUSHROOM_SOUP = Material.MUSHROOM_STEW;
        EMPTY_MAP = Material.MAP;
        SIGN = Material.OAK_SIGN;
        HEAL_SPLASH_POTION = ItemBuilder.of(Material.SPLASH_POTION).potion(PotionType.INSTANT_HEAL, false, true).build();
        WATER_BREATHING_POTION = ItemBuilder.of(Material.POTION).potion(PotionType.WATER_BREATHING, false, false).build();
        ENCHANTED_GOLDEN_APPLE = ItemBuilder.of(Material.ENCHANTED_GOLDEN_APPLE, 1).build();
    }
}
