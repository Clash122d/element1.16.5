// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import org.bukkit.DyeColor;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.material.MaterialData;
import org.bukkit.Bukkit;
import java.util.EnumSet;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.ItemStack;
import java.util.Set;
import org.bukkit.Material;

public final class MaterialUtil
{
    public static final Material SPAWNER;
    private static final Set<Material> BEDS;
    private static final Set<Material> BANNERS;
    private static final Set<Material> EDITABLE_BOOKS;
    private static final Set<Material> FIREWORKS;
    private static final Set<Material> FIREWORK_CHARGE;
    private static final Set<Material> LEGACY_SKULLS;
    private static final Set<Material> LEATHER_ARMOR;
    private static final Set<Material> MOB_HEADS;
    private static final Set<Material> PLAYER_HEADS;
    private static final Set<Material> POTIONS;
    private static final Set<Material> SIGN_POSTS;
    private static final Set<Material> WALL_SIGNS;
    private static final Set<Material> HANGING_SIGNS;
    private static final Set<Material> HANGING_WALL_SIGNS;
    private static final Set<Material> HELMETS;
    private static final Set<Material> CHESTPLATES;
    private static final Set<Material> LEGGINGS;
    private static final Set<Material> BOOTS;
    
    private MaterialUtil() {
    }
    
    public static boolean isHelmet(final Material material) {
        return MaterialUtil.HELMETS.contains(material);
    }
    
    public static boolean isChestplate(final Material material) {
        return MaterialUtil.CHESTPLATES.contains(material);
    }
    
    public static boolean isLeggings(final Material material) {
        return MaterialUtil.LEGGINGS.contains(material);
    }
    
    public static boolean isBoots(final Material material) {
        return MaterialUtil.BOOTS.contains(material);
    }
    
    public static boolean isBed(final Material material) {
        return MaterialUtil.BEDS.contains(material);
    }
    
    public static boolean isBanner(final Material material) {
        return MaterialUtil.BANNERS.contains(material);
    }
    
    public static boolean isFirework(final Material material) {
        return MaterialUtil.FIREWORKS.contains(material);
    }
    
    public static boolean isFireworkCharge(final Material material) {
        return MaterialUtil.FIREWORK_CHARGE.contains(material);
    }
    
    public static boolean isLeatherArmor(final Material material) {
        return MaterialUtil.LEATHER_ARMOR.contains(material);
    }
    
    public static boolean isPlayerHead(final ItemStack stack) {
        return MaterialUtil.PLAYER_HEADS.contains(stack.getType()) || (VersionUtil.PRE_FLATTENING && MaterialUtil.LEGACY_SKULLS.contains(stack.getType()) && stack.getDurability() == 3);
    }
    
    public static boolean isPotion(final Material material) {
        return MaterialUtil.POTIONS.contains(material);
    }
    
    public static boolean isSignPost(final Material material) {
        return MaterialUtil.SIGN_POSTS.contains(material);
    }
    
    public static boolean isWallSign(final Material material) {
        return MaterialUtil.WALL_SIGNS.contains(material);
    }
    
    public static boolean isHangingSign(final Material material) {
        return MaterialUtil.HANGING_SIGNS.contains(material);
    }
    
    public static boolean isWallHangingSign(final Material material) {
        return MaterialUtil.HANGING_WALL_SIGNS.contains(material);
    }
    
    public static boolean isEditableBook(final Material material) {
        return MaterialUtil.EDITABLE_BOOKS.contains(material);
    }
    
    public static boolean isSign(final Material material) {
        return isSignPost(material) || isWallSign(material) || isHangingSign(material) || isWallHangingSign(material);
    }
    
    public static boolean isSkull(final Material material) {
        return MaterialUtil.PLAYER_HEADS.contains(material) || MaterialUtil.LEGACY_SKULLS.contains(material);
    }
    
    public static boolean isAir(final Material material) {
        return material == Material.AIR || (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_14_4_R01) && material.isAir());
    }
    
    public static int getDamage(final ItemStack stack) {
        if (VersionUtil.PRE_FLATTENING) {
            return stack.getDurability();
        }
        if (stack.getItemMeta() instanceof Damageable) {
            return ((Damageable)stack.getItemMeta()).getDamage();
        }
        return 0;
    }
    
    public static void setDamage(final ItemStack stack, final int damage) {
        if (VersionUtil.PRE_FLATTENING) {
            stack.setDurability((short)damage);
        }
        else if (stack.getItemMeta() instanceof Damageable) {
            final Damageable damageable = (Damageable)stack.getItemMeta();
            damageable.setDamage(damage);
            stack.setItemMeta((ItemMeta)damageable);
        }
    }
    
    public static Material convertFromLegacy(final int id, final byte damage) {
        for (final Material material : EnumSet.allOf(Material.class)) {
            if (material.getId() == id) {
                try {
                    return Bukkit.getUnsafe().fromLegacy(new MaterialData(material, damage));
                }
                catch (final NoSuchMethodError error) {
                    break;
                }
            }
        }
        try {
            final Method getMaterialFromId = Material.class.getDeclaredMethod("getMaterial", Integer.TYPE);
            return (Material)getMaterialFromId.invoke(null, id);
        }
        catch (final NoSuchMethodException | IllegalAccessException | InvocationTargetException ex) {
            return null;
        }
    }
    
    public static DyeColor getColorOf(final Material material) {
        for (final DyeColor color : DyeColor.values()) {
            if (material.toString().contains(color.name())) {
                return color;
            }
        }
        return DyeColor.WHITE;
    }
    
    static {
        SPAWNER = EnumUtil.getMaterial("MOB_SPAWNER", "SPAWNER");
        HELMETS = EnumUtil.getAllMatching(Material.class, "LEATHER_HELMET", "CHAINMAIL_HELMET", "IRON_HELMET", "GOLD_HELMET", "GOLDEN_HELMET", "DIAMOND_HELMET", "NETHERITE_HELMET", "TURTLE_HELMET");
        CHESTPLATES = EnumUtil.getAllMatching(Material.class, "LEATHER_CHESTPLATE", "CHAINMAIL_CHESTPLATE", "IRON_CHESTPLATE", "GOLD_CHESTPLATE", "GOLDEN_CHESTPLATE", "DIAMOND_CHESTPLATE", "NETHERITE_CHESTPLATE", "ELYTRA");
        LEGGINGS = EnumUtil.getAllMatching(Material.class, "LEATHER_LEGGINGS", "CHAINMAIL_LEGGINGS", "IRON_LEGGINGS", "GOLD_LEGGINGS", "GOLDEN_LEGGINGS", "DIAMOND_LEGGINGS", "NETHERITE_LEGGINGS");
        BOOTS = EnumUtil.getAllMatching(Material.class, "LEATHER_BOOTS", "CHAINMAIL_BOOTS", "IRON_BOOTS", "GOLD_BOOTS", "GOLDEN_BOOTS", "DIAMOND_BOOTS", "NETHERITE_BOOTS");
        BEDS = EnumUtil.getAllMatching(Material.class, "BED", "BED_BLOCK", "WHITE_BED", "ORANGE_BED", "MAGENTA_BED", "LIGHT_BLUE_BED", "YELLOW_BED", "LIME_BED", "PINK_BED", "GRAY_BED", "LIGHT_GRAY_BED", "CYAN_BED", "PURPLE_BED", "BLUE_BED", "BROWN_BED", "GREEN_BED", "RED_BED", "BLACK_BED");
        BANNERS = EnumUtil.getAllMatching(Material.class, "BANNER", "WHITE_BANNER", "ORANGE_BANNER", "MAGENTA_BANNER", "LIGHT_BLUE_BANNER", "YELLOW_BANNER", "LIME_BANNER", "PINK_BANNER", "GRAY_BANNER", "LIGHT_GRAY_BANNER", "CYAN_BANNER", "PURPLE_BANNER", "BLUE_BANNER", "BROWN_BANNER", "GREEN_BANNER", "RED_BANNER", "BLACK_BANNER", "SHIELD");
        EDITABLE_BOOKS = EnumUtil.getAllMatching(Material.class, "WRITTEN_BOOK", "WRITABLE_BOOK", "BOOK_AND_QUILL");
        FIREWORKS = EnumUtil.getAllMatching(Material.class, "FIREWORK", "FIREWORK_ROCKET");
        FIREWORK_CHARGE = EnumUtil.getAllMatching(Material.class, "FIREWORK_CHARGE", "FIREWORK_STAR");
        LEATHER_ARMOR = EnumUtil.getAllMatching(Material.class, "LEATHER_HELMET", "LEATHER_CHESTPLATE", "LEATHER_LEGGINGS", "LEATHER_BOOTS");
        LEGACY_SKULLS = EnumUtil.getAllMatching(Material.class, "SKULL", "SKULL_ITEM");
        MOB_HEADS = EnumUtil.getAllMatching(Material.class, "SKELETON_SKULL", "SKELETON_WALL_SKULL", "WITHER_SKELETON_SKULL", "WITHER_SKELETON_WALL_SKULL", "CREEPER_HEAD", "CREEPER_WALL_HEAD", "ZOMBIE_HEAD", "ZOMBIE_WALL_HEAD", "DRAGON_HEAD", "DRAGON_WALL_HEAD", "PIGLIN_HEAD", "PIGLIN_WALL_HEAD");
        PLAYER_HEADS = EnumUtil.getAllMatching(Material.class, "PLAYER_HEAD", "PLAYER_WALL_HEAD");
        POTIONS = EnumUtil.getAllMatching(Material.class, "POTION", "SPLASH_POTION", "LINGERING_POTION", "TIPPED_ARROW");
        SIGN_POSTS = EnumUtil.getAllMatching(Material.class, "SIGN", "SIGN_POST", "ACACIA_SIGN", "BIRCH_SIGN", "DARK_OAK_SIGN", "JUNGLE_SIGN", "OAK_SIGN", "SPRUCE_SIGN", "CRIMSON_SIGN", "WARPED_SIGN", "MANGROVE_SIGN", "CHERRY_SIGN", "BAMBOO_SIGN", "PALE_OAK_SIGN");
        WALL_SIGNS = EnumUtil.getAllMatching(Material.class, "WALL_SIGN", "ACACIA_WALL_SIGN", "BIRCH_WALL_SIGN", "DARK_OAK_WALL_SIGN", "JUNGLE_WALL_SIGN", "OAK_WALL_SIGN", "SPRUCE_WALL_SIGN", "CRIMSON_WALL_SIGN", "WARPED_WALL_SIGN", "MANGROVE_WALL_SIGN", "CHERRY_WALL_SIGN", "BAMBOO_WALL_SIGN", "PALE_OAK_WALL_SIGN");
        HANGING_SIGNS = EnumUtil.getAllMatching(Material.class, "ACACIA_HANGING_SIGN", "BIRCH_HANGING_SIGN", "DARK_OAK_HANGING_SIGN", "JUNGLE_HANGING_SIGN", "OAK_HANGING_SIGN", "SPRUCE_HANGING_SIGN", "CRIMSON_HANGING_SIGN", "WARPED_HANGING_SIGN", "MANGROVE_HANGING_SIGN", "CHERRY_HANGING_SIGN", "BAMBOO_HANGING_SIGN", "PALE_OAK_HANGING_SIGN");
        HANGING_WALL_SIGNS = EnumUtil.getAllMatching(Material.class, "ACACIA_WALL_HANGING_SIGN", "BIRCH_WALL_HANGING_SIGN", "DARK_OAK_WALL_HANGING_SIGN", "JUNGLE_WALL_HANGING_SIGN", "OAK_WALL_HANGING_SIGN", "SPRUCE_WALL_HANGING_SIGN", "CRIMSON_WALL_HANGING_SIGN", "WARPED_WALL_HANGING_SIGN", "MANGROVE_WALL_HANGING_SIGN", "CHERRY_WALL_HANGING_SIGN", "BAMBOO_WALL_HANGING_SIGN", "PALE_OAK_WALL_HANGING_SIGN");
    }
}
