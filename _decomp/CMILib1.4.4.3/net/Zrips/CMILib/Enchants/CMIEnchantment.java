// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Enchants;

import net.Zrips.CMILib.Container.CMIText;
import org.bukkit.NamespacedKey;
import java.util.Iterator;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import java.util.Arrays;
import java.util.List;
import net.Zrips.CMILib.CMILib;
import java.util.HashMap;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;

public class CMIEnchantment
{
    private static final Map<String, Enchantment> byName;
    private static HashMap<String, String> enchantList;
    private static HashMap<String, String> transaltedEnchantList;
    
    public static void initialize() {
        final ConfigReader locale = CMILib.getInstance().getConfigManager().getLocaleConfig();
        final Enchantment[] enchants = Enchantment.values();
        final HashMap<String, List<String>> eList = new HashMap<String, List<String>>();
        eList.put("protection_environmental", Arrays.asList("Protection"));
        eList.put("protection_fire", Arrays.asList("FireProtection"));
        eList.put("protection_fall", Arrays.asList("FallProtection", "FeatherFalling"));
        eList.put("protection_explosions", Arrays.asList("BlastProtection"));
        eList.put("protection_projectile", Arrays.asList("ProjectileProtection"));
        eList.put("oxygen", Arrays.asList("Respiration"));
        eList.put("water_worker", Arrays.asList("AquaAffinity"));
        eList.put("thorns", Arrays.asList("Thorns"));
        eList.put("vanishing_curse", Arrays.asList("VanishingCurse"));
        eList.put("depth_strider", Arrays.asList("DepthStrider"));
        eList.put("damage_all", Arrays.asList("Sharpness"));
        eList.put("damage_undead", Arrays.asList("Smite"));
        eList.put("damage_arthropods", Arrays.asList("BaneOfArthropods"));
        eList.put("knockback", Arrays.asList("Knockback"));
        eList.put("fire_aspect", Arrays.asList("FireAspect"));
        eList.put("frost_walker", Arrays.asList("FrostWalker"));
        eList.put("loot_bonus_mobs", Arrays.asList("Looting"));
        eList.put("dig_speed", Arrays.asList("Efficiency"));
        eList.put("silk_touch", Arrays.asList("SilkTouch"));
        eList.put("durability", Arrays.asList("Unbreaking"));
        eList.put("loot_bonus_blocks", Arrays.asList("Fortune"));
        eList.put("arrow_damage", Arrays.asList("Power"));
        eList.put("arrow_knockback", Arrays.asList("Punch"));
        eList.put("arrow_fire", Arrays.asList("Flame"));
        eList.put("arrow_infinite", Arrays.asList("Infinity"));
        eList.put("luck", Arrays.asList("Luck"));
        eList.put("lure", Arrays.asList("Lure"));
        eList.put("mending", Arrays.asList("Mending"));
        eList.put("sweeping_edge", Arrays.asList("SweepingEdge"));
        eList.put("binding_curse", Arrays.asList("BindingCurse"));
        eList.put("loyalty", Arrays.asList("Loyalty"));
        eList.put("piercing", Arrays.asList("Piercing"));
        eList.put("multishot", Arrays.asList("Multishot"));
        eList.put("channeling", Arrays.asList("Channeling"));
        eList.put("riptide", Arrays.asList("Riptide"));
        eList.put("quickcharge", Arrays.asList("QuickCharge"));
        eList.put("impaling", Arrays.asList("Impaling"));
        CMIEnchantment.transaltedEnchantList.clear();
        for (final Enchantment one : enchants) {
            try {
                if (one != null) {
                    final String name = one.getName();
                    if (name != null) {
                        if (!name.isEmpty()) {
                            if (name != " ") {
                                if (!eList.containsKey(name.toLowerCase())) {
                                    try {
                                        String remade = name.substring(0, 1).toUpperCase() + name.substring(1, name.length());
                                        String r = "";
                                        for (final String oneS : name.split("_")) {
                                            r = r + oneS.substring(0, 1).toUpperCase() + oneS.substring(1, oneS.length());
                                        }
                                        if (!r.isEmpty()) {
                                            remade = r;
                                        }
                                        final List<String> ls = locale.get("info.EnchantAliases." + name.toLowerCase(), Arrays.asList(remade));
                                        for (final String oneE : ls) {
                                            CMIEnchantment.enchantList.put(oneE.replace("_", "").replace(" ", "").toLowerCase(), name.toLowerCase());
                                        }
                                    }
                                    catch (final Exception e) {}
                                }
                                else {
                                    final List<String> ls2 = locale.get("info.EnchantAliases." + name.toLowerCase(), eList.get(name.toLowerCase()));
                                    for (final String oneE2 : ls2) {
                                        if (!CMIEnchantment.transaltedEnchantList.containsKey(name.replace("_", "").toLowerCase())) {
                                            CMIEnchantment.transaltedEnchantList.put(name.replace("_", "").toLowerCase(), oneE2);
                                        }
                                        CMIEnchantment.enchantList.put(oneE2.replace("_", "").replace(" ", "").toLowerCase(), name.toLowerCase());
                                    }
                                }
                            }
                        }
                    }
                }
            }
            catch (final Exception | Error e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public static void saveEnchants() {
        for (final Enchantment one : Enchantment.values()) {
            if (one != null) {
                if (one.getName() != null) {
                    CMIEnchantment.byName.put(one.getName().replace("_", "").replace(" ", "").toLowerCase(), one);
                }
            }
        }
    }
    
    public static Enchantment get(final String nameId) {
        final Enchantment enchant = getByName(nameId);
        return enchant;
    }
    
    public static Enchantment getByName(String name) {
        final String original = name;
        name = name.replace("_", "").replace(" ", "").toLowerCase();
        final String tp = CMIEnchantment.enchantList.get(name);
        if (tp != null) {
            name = tp;
        }
        name = name.replace("_", "").replace(" ", "").toLowerCase();
        Enchantment got = CMIEnchantment.byName.get(name);
        if (got != null) {
            return got;
        }
        if (name.contains(":")) {
            final String[] split = name.split(":", 2);
            final Enchantment enchant = Enchantment.getByKey(new NamespacedKey(split[0], split[1]));
            if (enchant != null) {
                return enchant;
            }
        }
        try {
            got = Enchantment.getByName(original.toUpperCase());
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return got;
    }
    
    public static boolean isEnabled(final Enchantment enchant) {
        if (enchant == null || enchant.getName() == null) {
            return false;
        }
        for (final Enchantment one : Enchantment.values()) {
            if (one != null) {
                if (one.getName() != null) {
                    if (one.getName().equalsIgnoreCase(enchant.getName())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public static Enchantment[] values() {
        return CMIEnchantment.byName.values().toArray(new Enchantment[CMIEnchantment.byName.size()]);
    }
    
    public static String getName(final Enchantment enchant) {
        if (enchant == null || enchant.getName() == null) {
            return null;
        }
        final String name = enchant.getName().replace(" ", "").replace("_", "");
        final String got = CMIEnchantment.enchantList.get(name.toLowerCase());
        if (got != null) {
            return got;
        }
        for (final Map.Entry<String, String> oneEntry : CMIEnchantment.enchantList.entrySet()) {
            if (oneEntry.getValue().replace("_", "").replace(" ", "").equalsIgnoreCase(name) && !oneEntry.getValue().isEmpty()) {
                return oneEntry.getValue();
            }
        }
        return CMIText.firstToUpperCase(enchant.getName());
    }
    
    public static String getTranslatedName(final Enchantment enchant) {
        if (enchant == null || enchant.getName() == null) {
            return null;
        }
        final String name = enchant.getName().replace(" ", "").replace("_", "");
        final String got = CMIEnchantment.transaltedEnchantList.get(name.toLowerCase());
        if (got != null) {
            return got;
        }
        return CMIText.firstToUpperCase(enchant.getName());
    }
    
    public static HashMap<String, String> getEnchantList() {
        return CMIEnchantment.enchantList;
    }
    
    static {
        byName = new HashMap<String, Enchantment>();
        CMIEnchantment.enchantList = new HashMap<String, String>();
        CMIEnchantment.transaltedEnchantList = new HashMap<String, String>();
    }
}
