// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import com.earth2me.essentials.utils.RegistryUtil;
import java.util.HashMap;
import java.util.Set;
import org.bukkit.NamespacedKey;
import java.util.Locale;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;

public final class Enchantments
{
    private static final Map<String, Enchantment> ENCHANTMENTS;
    private static final Map<String, Enchantment> ALIASENCHANTMENTS;
    private static boolean isFlat;
    
    private Enchantments() {
    }
    
    public static String getRealName(final Enchantment enchantment) {
        if (enchantment == null) {
            return null;
        }
        if (Enchantments.isFlat) {
            return enchantment.getKey().getKey();
        }
        return enchantment.getName().toLowerCase(Locale.ENGLISH);
    }
    
    public static Enchantment getByName(final String name) {
        if (name == null || name.isEmpty()) {
            return null;
        }
        Enchantment enchantment = null;
        if (Enchantments.isFlat) {
            try {
                enchantment = Enchantment.getByKey(NamespacedKey.minecraft(name.toLowerCase()));
            }
            catch (final IllegalArgumentException ex) {}
        }
        if (enchantment == null) {
            enchantment = Enchantment.getByName(name.toUpperCase());
        }
        if (enchantment == null) {
            enchantment = Enchantment.getByName(name.toLowerCase());
        }
        if (enchantment == null) {
            enchantment = Enchantment.getByName(name);
        }
        if (enchantment == null) {
            enchantment = Enchantments.ENCHANTMENTS.get(name.toLowerCase(Locale.ENGLISH));
        }
        if (enchantment == null) {
            enchantment = Enchantments.ALIASENCHANTMENTS.get(name.toLowerCase(Locale.ENGLISH));
        }
        return enchantment;
    }
    
    public static Set<Map.Entry<String, Enchantment>> entrySet() {
        return Enchantments.ENCHANTMENTS.entrySet();
    }
    
    public static Set<String> keySet() {
        return Enchantments.ENCHANTMENTS.keySet();
    }
    
    public static void registerEnchantment(final String name, final Enchantment enchantment) {
        if (Enchantments.ENCHANTMENTS.containsKey(name) || Enchantments.ALIASENCHANTMENTS.containsKey(name)) {
            return;
        }
        Enchantments.ENCHANTMENTS.put(name, enchantment);
    }
    
    public static void registerAlias(final String name, final Enchantment enchantment) {
        if (Enchantments.ENCHANTMENTS.containsKey(name) || Enchantments.ALIASENCHANTMENTS.containsKey(name) || !Enchantments.ENCHANTMENTS.containsValue(enchantment)) {
            return;
        }
        Enchantments.ALIASENCHANTMENTS.put(name, enchantment);
    }
    
    static {
        ENCHANTMENTS = new HashMap<String, Enchantment>();
        ALIASENCHANTMENTS = new HashMap<String, Enchantment>();
        final Enchantment SHARPNESS = RegistryUtil.valueOf(Enchantment.class, "DAMAGE_ALL", "SHARPNESS");
        Enchantments.ENCHANTMENTS.put("alldamage", SHARPNESS);
        Enchantments.ALIASENCHANTMENTS.put("alldmg", SHARPNESS);
        Enchantments.ENCHANTMENTS.put("sharpness", SHARPNESS);
        Enchantments.ALIASENCHANTMENTS.put("sharp", SHARPNESS);
        Enchantments.ALIASENCHANTMENTS.put("dal", SHARPNESS);
        final Enchantment BANE_OF_ARTHROPODS = RegistryUtil.valueOf(Enchantment.class, "DAMAGE_ARTHROPODS", "BANE_OF_ARTHROPODS");
        Enchantments.ENCHANTMENTS.put("ardmg", BANE_OF_ARTHROPODS);
        Enchantments.ENCHANTMENTS.put("baneofarthropods", BANE_OF_ARTHROPODS);
        Enchantments.ALIASENCHANTMENTS.put("baneofarthropod", BANE_OF_ARTHROPODS);
        Enchantments.ALIASENCHANTMENTS.put("arthropod", BANE_OF_ARTHROPODS);
        Enchantments.ALIASENCHANTMENTS.put("dar", BANE_OF_ARTHROPODS);
        final Enchantment SMITE = RegistryUtil.valueOf(Enchantment.class, "DAMAGE_UNDEAD", "SMITE");
        Enchantments.ENCHANTMENTS.put("undeaddamage", SMITE);
        Enchantments.ENCHANTMENTS.put("smite", SMITE);
        Enchantments.ALIASENCHANTMENTS.put("du", SMITE);
        final Enchantment EFFICIENCY = RegistryUtil.valueOf(Enchantment.class, "DIG_SPEED", "EFFICIENCY");
        Enchantments.ENCHANTMENTS.put("digspeed", EFFICIENCY);
        Enchantments.ENCHANTMENTS.put("efficiency", EFFICIENCY);
        Enchantments.ALIASENCHANTMENTS.put("minespeed", EFFICIENCY);
        Enchantments.ALIASENCHANTMENTS.put("cutspeed", EFFICIENCY);
        Enchantments.ALIASENCHANTMENTS.put("ds", EFFICIENCY);
        Enchantments.ALIASENCHANTMENTS.put("eff", EFFICIENCY);
        final Enchantment UNBREAKING = RegistryUtil.valueOf(Enchantment.class, "DURABILITY", "UNBREAKING");
        Enchantments.ENCHANTMENTS.put("durability", UNBREAKING);
        Enchantments.ALIASENCHANTMENTS.put("dura", UNBREAKING);
        Enchantments.ENCHANTMENTS.put("unbreaking", UNBREAKING);
        Enchantments.ALIASENCHANTMENTS.put("d", UNBREAKING);
        Enchantments.ENCHANTMENTS.put("thorns", Enchantment.THORNS);
        Enchantments.ENCHANTMENTS.put("highcrit", Enchantment.THORNS);
        Enchantments.ALIASENCHANTMENTS.put("thorn", Enchantment.THORNS);
        Enchantments.ALIASENCHANTMENTS.put("highercrit", Enchantment.THORNS);
        Enchantments.ALIASENCHANTMENTS.put("t", Enchantment.THORNS);
        Enchantments.ENCHANTMENTS.put("fireaspect", Enchantment.FIRE_ASPECT);
        Enchantments.ENCHANTMENTS.put("fire", Enchantment.FIRE_ASPECT);
        Enchantments.ALIASENCHANTMENTS.put("meleefire", Enchantment.FIRE_ASPECT);
        Enchantments.ALIASENCHANTMENTS.put("meleeflame", Enchantment.FIRE_ASPECT);
        Enchantments.ALIASENCHANTMENTS.put("fa", Enchantment.FIRE_ASPECT);
        Enchantments.ENCHANTMENTS.put("knockback", Enchantment.KNOCKBACK);
        Enchantments.ALIASENCHANTMENTS.put("kback", Enchantment.KNOCKBACK);
        Enchantments.ALIASENCHANTMENTS.put("kb", Enchantment.KNOCKBACK);
        Enchantments.ALIASENCHANTMENTS.put("k", Enchantment.KNOCKBACK);
        final Enchantment FORTUNE = RegistryUtil.valueOf(Enchantment.class, "LOOT_BONUS_BLOCKS", "FORTUNE");
        Enchantments.ALIASENCHANTMENTS.put("blockslootbonus", FORTUNE);
        Enchantments.ENCHANTMENTS.put("fortune", FORTUNE);
        Enchantments.ALIASENCHANTMENTS.put("fort", FORTUNE);
        Enchantments.ALIASENCHANTMENTS.put("lbb", FORTUNE);
        final Enchantment LOOTING = RegistryUtil.valueOf(Enchantment.class, "LOOT_BONUS_MOBS", "LOOTING");
        Enchantments.ALIASENCHANTMENTS.put("mobslootbonus", LOOTING);
        Enchantments.ENCHANTMENTS.put("mobloot", LOOTING);
        Enchantments.ENCHANTMENTS.put("looting", LOOTING);
        Enchantments.ALIASENCHANTMENTS.put("lbm", LOOTING);
        final Enchantment RESPIRATION = RegistryUtil.valueOf(Enchantment.class, "OXYGEN", "RESPIRATION");
        Enchantments.ALIASENCHANTMENTS.put("oxygen", RESPIRATION);
        Enchantments.ENCHANTMENTS.put("respiration", RESPIRATION);
        Enchantments.ALIASENCHANTMENTS.put("breathing", RESPIRATION);
        Enchantments.ENCHANTMENTS.put("breath", RESPIRATION);
        Enchantments.ALIASENCHANTMENTS.put("o", RESPIRATION);
        final Enchantment PROTECTION = RegistryUtil.valueOf(Enchantment.class, "PROTECTION_ENVIRONMENTAL", "PROTECTION");
        Enchantments.ENCHANTMENTS.put("protection", PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("prot", PROTECTION);
        Enchantments.ENCHANTMENTS.put("protect", PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("p", PROTECTION);
        final Enchantment BLAST_PROTECTION = RegistryUtil.valueOf(Enchantment.class, "PROTECTION_EXPLOSIONS", "BLAST_PROTECTION");
        Enchantments.ALIASENCHANTMENTS.put("explosionsprotection", BLAST_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("explosionprotection", BLAST_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("expprot", BLAST_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("blastprotection", BLAST_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("bprotection", BLAST_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("bprotect", BLAST_PROTECTION);
        Enchantments.ENCHANTMENTS.put("blastprotect", BLAST_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("pe", BLAST_PROTECTION);
        final Enchantment FEATHER_FALLING = RegistryUtil.valueOf(Enchantment.class, "PROTECTION_FALL", "FEATHER_FALLING");
        Enchantments.ALIASENCHANTMENTS.put("fallprotection", FEATHER_FALLING);
        Enchantments.ENCHANTMENTS.put("fallprot", FEATHER_FALLING);
        Enchantments.ENCHANTMENTS.put("featherfall", FEATHER_FALLING);
        Enchantments.ALIASENCHANTMENTS.put("featherfalling", FEATHER_FALLING);
        Enchantments.ALIASENCHANTMENTS.put("pfa", FEATHER_FALLING);
        final Enchantment FIRE_PROTECTION = RegistryUtil.valueOf(Enchantment.class, "PROTECTION_FIRE", "FIRE_PROTECTION");
        Enchantments.ALIASENCHANTMENTS.put("fireprotection", FIRE_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("flameprotection", FIRE_PROTECTION);
        Enchantments.ENCHANTMENTS.put("fireprotect", FIRE_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("flameprotect", FIRE_PROTECTION);
        Enchantments.ENCHANTMENTS.put("fireprot", FIRE_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("flameprot", FIRE_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("pf", FIRE_PROTECTION);
        final Enchantment PROJECTILE_PROTECTION = RegistryUtil.valueOf(Enchantment.class, "PROTECTION_PROJECTILE", "PROJECTILE_PROTECTION");
        Enchantments.ENCHANTMENTS.put("projectileprotection", PROJECTILE_PROTECTION);
        Enchantments.ENCHANTMENTS.put("projprot", PROJECTILE_PROTECTION);
        Enchantments.ALIASENCHANTMENTS.put("pp", PROJECTILE_PROTECTION);
        Enchantments.ENCHANTMENTS.put("silktouch", Enchantment.SILK_TOUCH);
        Enchantments.ALIASENCHANTMENTS.put("softtouch", Enchantment.SILK_TOUCH);
        Enchantments.ALIASENCHANTMENTS.put("st", Enchantment.SILK_TOUCH);
        final Enchantment AQUA_AFFINITY = RegistryUtil.valueOf(Enchantment.class, "WATER_WORKER", "AQUA_AFFINITY");
        Enchantments.ENCHANTMENTS.put("waterworker", AQUA_AFFINITY);
        Enchantments.ENCHANTMENTS.put("aquaaffinity", AQUA_AFFINITY);
        Enchantments.ALIASENCHANTMENTS.put("watermine", AQUA_AFFINITY);
        Enchantments.ALIASENCHANTMENTS.put("ww", AQUA_AFFINITY);
        final Enchantment FLAME = RegistryUtil.valueOf(Enchantment.class, "ARROW_FIRE", "FLAME");
        Enchantments.ALIASENCHANTMENTS.put("firearrow", FLAME);
        Enchantments.ENCHANTMENTS.put("flame", FLAME);
        Enchantments.ENCHANTMENTS.put("flamearrow", FLAME);
        Enchantments.ALIASENCHANTMENTS.put("af", FLAME);
        final Enchantment POWER = RegistryUtil.valueOf(Enchantment.class, "ARROW_DAMAGE", "POWER");
        Enchantments.ENCHANTMENTS.put("arrowdamage", POWER);
        Enchantments.ENCHANTMENTS.put("power", POWER);
        Enchantments.ALIASENCHANTMENTS.put("arrowpower", POWER);
        Enchantments.ALIASENCHANTMENTS.put("ad", POWER);
        final Enchantment PUNCH = RegistryUtil.valueOf(Enchantment.class, "ARROW_KNOCKBACK", "PUNCH");
        Enchantments.ENCHANTMENTS.put("arrowknockback", PUNCH);
        Enchantments.ALIASENCHANTMENTS.put("arrowkb", PUNCH);
        Enchantments.ENCHANTMENTS.put("punch", PUNCH);
        Enchantments.ALIASENCHANTMENTS.put("arrowpunch", PUNCH);
        Enchantments.ALIASENCHANTMENTS.put("ak", PUNCH);
        final Enchantment INFINITY = RegistryUtil.valueOf(Enchantment.class, "ARROW_INFINITE", "INFINITY");
        Enchantments.ALIASENCHANTMENTS.put("infinitearrows", INFINITY);
        Enchantments.ENCHANTMENTS.put("infarrows", INFINITY);
        Enchantments.ENCHANTMENTS.put("infinity", INFINITY);
        Enchantments.ALIASENCHANTMENTS.put("infinite", INFINITY);
        Enchantments.ALIASENCHANTMENTS.put("unlimited", INFINITY);
        Enchantments.ALIASENCHANTMENTS.put("unlimitedarrows", INFINITY);
        Enchantments.ALIASENCHANTMENTS.put("ai", INFINITY);
        final Enchantment LUCK_OF_THE_SEA = RegistryUtil.valueOf(Enchantment.class, "LUCK", "LUCK_OF_THE_SEA");
        Enchantments.ENCHANTMENTS.put("luck", LUCK_OF_THE_SEA);
        Enchantments.ALIASENCHANTMENTS.put("luckofsea", LUCK_OF_THE_SEA);
        Enchantments.ALIASENCHANTMENTS.put("luckofseas", LUCK_OF_THE_SEA);
        Enchantments.ALIASENCHANTMENTS.put("rodluck", LUCK_OF_THE_SEA);
        Enchantments.ENCHANTMENTS.put("lure", Enchantment.LURE);
        Enchantments.ALIASENCHANTMENTS.put("rodlure", Enchantment.LURE);
        Enchantments.ENCHANTMENTS.put("depthstrider", Enchantment.DEPTH_STRIDER);
        Enchantments.ALIASENCHANTMENTS.put("depth", Enchantment.DEPTH_STRIDER);
        Enchantments.ALIASENCHANTMENTS.put("strider", Enchantment.DEPTH_STRIDER);
        try {
            final Enchantment frostWalker = Enchantment.getByName("FROST_WALKER");
            if (frostWalker != null) {
                Enchantments.ENCHANTMENTS.put("frostwalker", frostWalker);
                Enchantments.ALIASENCHANTMENTS.put("frost", frostWalker);
                Enchantments.ALIASENCHANTMENTS.put("walker", frostWalker);
            }
            final Enchantment mending = Enchantment.getByName("MENDING");
            if (mending != null) {
                Enchantments.ENCHANTMENTS.put("mending", mending);
            }
        }
        catch (final IllegalArgumentException ex) {}
        try {
            final Enchantment bindingCurse = Enchantment.getByName("BINDING_CURSE");
            if (bindingCurse != null) {
                Enchantments.ENCHANTMENTS.put("bindingcurse", bindingCurse);
                Enchantments.ALIASENCHANTMENTS.put("bindcurse", bindingCurse);
                Enchantments.ALIASENCHANTMENTS.put("binding", bindingCurse);
                Enchantments.ALIASENCHANTMENTS.put("bind", bindingCurse);
            }
            final Enchantment vanishingCurse = Enchantment.getByName("VANISHING_CURSE");
            if (vanishingCurse != null) {
                Enchantments.ENCHANTMENTS.put("vanishingcurse", vanishingCurse);
                Enchantments.ALIASENCHANTMENTS.put("vanishcurse", vanishingCurse);
                Enchantments.ALIASENCHANTMENTS.put("vanishing", vanishingCurse);
                Enchantments.ALIASENCHANTMENTS.put("vanish", vanishingCurse);
            }
            final Enchantment sweeping = Enchantment.getByName("SWEEPING_EDGE");
            if (sweeping != null) {
                Enchantments.ENCHANTMENTS.put("sweepingedge", sweeping);
                Enchantments.ALIASENCHANTMENTS.put("sweepedge", sweeping);
                Enchantments.ALIASENCHANTMENTS.put("sweeping", sweeping);
            }
        }
        catch (final IllegalArgumentException ex2) {}
        try {
            final Enchantment loyalty = Enchantment.getByName("LOYALTY");
            if (loyalty != null) {
                Enchantments.ENCHANTMENTS.put("loyalty", loyalty);
                Enchantments.ALIASENCHANTMENTS.put("loyal", loyalty);
                Enchantments.ALIASENCHANTMENTS.put("return", loyalty);
            }
            final Enchantment impaling = Enchantment.getByName("IMPALING");
            if (impaling != null) {
                Enchantments.ENCHANTMENTS.put("impaling", impaling);
                Enchantments.ALIASENCHANTMENTS.put("impale", impaling);
                Enchantments.ALIASENCHANTMENTS.put("oceandamage", impaling);
                Enchantments.ALIASENCHANTMENTS.put("oceandmg", impaling);
            }
            final Enchantment riptide = Enchantment.getByName("RIPTIDE");
            if (riptide != null) {
                Enchantments.ENCHANTMENTS.put("riptide", riptide);
                Enchantments.ALIASENCHANTMENTS.put("rip", riptide);
                Enchantments.ALIASENCHANTMENTS.put("tide", riptide);
                Enchantments.ALIASENCHANTMENTS.put("launch", riptide);
            }
            final Enchantment channelling = Enchantment.getByName("CHANNELING");
            if (channelling != null) {
                Enchantments.ENCHANTMENTS.put("channelling", channelling);
                Enchantments.ALIASENCHANTMENTS.put("chanelling", channelling);
                Enchantments.ALIASENCHANTMENTS.put("channeling", channelling);
                Enchantments.ALIASENCHANTMENTS.put("chaneling", channelling);
                Enchantments.ALIASENCHANTMENTS.put("channel", channelling);
            }
        }
        catch (final IllegalArgumentException ex3) {}
        try {
            final Enchantment multishot = Enchantment.getByName("MULTISHOT");
            if (multishot != null) {
                Enchantments.ENCHANTMENTS.put("multishot", multishot);
                Enchantments.ALIASENCHANTMENTS.put("tripleshot", multishot);
            }
            final Enchantment quickCharge = Enchantment.getByName("QUICK_CHARGE");
            if (quickCharge != null) {
                Enchantments.ENCHANTMENTS.put("quickcharge", quickCharge);
                Enchantments.ALIASENCHANTMENTS.put("quickdraw", quickCharge);
                Enchantments.ALIASENCHANTMENTS.put("fastcharge", quickCharge);
                Enchantments.ALIASENCHANTMENTS.put("fastdraw", quickCharge);
            }
            final Enchantment piercing = Enchantment.getByName("PIERCING");
            if (piercing != null) {
                Enchantments.ENCHANTMENTS.put("piercing", piercing);
            }
        }
        catch (final IllegalArgumentException ex4) {}
        try {
            final Enchantment soulspeed = Enchantment.getByName("SOUL_SPEED");
            if (soulspeed != null) {
                Enchantments.ENCHANTMENTS.put("soulspeed", soulspeed);
                Enchantments.ALIASENCHANTMENTS.put("soilspeed", soulspeed);
                Enchantments.ALIASENCHANTMENTS.put("sandspeed", soulspeed);
            }
        }
        catch (final IllegalArgumentException ex5) {}
        try {
            final Enchantment swiftSneak = Enchantment.getByName("SWIFT_SNEAK");
            if (swiftSneak != null) {
                Enchantments.ENCHANTMENTS.put("swiftsneak", swiftSneak);
            }
        }
        catch (final IllegalArgumentException ex6) {}
        try {
            final Enchantment breach = Enchantment.getByName("BREACH");
            if (breach != null) {
                Enchantments.ENCHANTMENTS.put("breach", breach);
            }
            final Enchantment density = Enchantment.getByName("DENSITY");
            if (density != null) {
                Enchantments.ENCHANTMENTS.put("density", density);
            }
            final Enchantment windBurst = Enchantment.getByName("WIND_BURST");
            if (breach != null) {
                Enchantments.ENCHANTMENTS.put("windburst", windBurst);
                Enchantments.ALIASENCHANTMENTS.put("wind", windBurst);
                Enchantments.ALIASENCHANTMENTS.put("burst", windBurst);
            }
        }
        catch (final IllegalArgumentException ex7) {}
        try {
            final Class<?> namespacedKeyClass = Class.forName("org.bukkit.NamespacedKey");
            final Class<?> enchantmentClass = Class.forName("org.bukkit.enchantments.Enchantment");
            enchantmentClass.getDeclaredMethod("getByKey", namespacedKeyClass);
            Enchantments.isFlat = true;
        }
        catch (final ClassNotFoundException | NoSuchMethodException e) {
            Enchantments.isFlat = false;
        }
    }
}
