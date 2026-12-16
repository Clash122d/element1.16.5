// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.util;

import java.util.List;
import java.util.ArrayList;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.enchantments.Enchantment;

public enum EnchantmentTag
{
    AQUA_AFFINITY(0, 6, new String[] { "WATER_WORKER" }), 
    BANE_OF_ARTHROPODS(0, 18, new String[] { "DAMAGE_ARTHROPODS" }), 
    BINDING_CURSE(11, 10, new String[] { "CURSE_OF_BINDING", "BINDING" }), 
    BLAST_PROTECTION(0, 3, new String[] { "PROTECTION_EXPLOSIONS", "EXPLOSIONS_PROTECTION" }), 
    CHANNELING(13, 68, new String[0]), 
    DEPTH_STRIDER(8, 8, new String[0]), 
    EFFICIENCY(0, 32, new String[] { "DIG_SPEED" }), 
    FEATHER_FALLING(0, 2, new String[] { "PROTECTION_FALL", "FALL_PROTECTION" }), 
    FIRE_ASPECT(0, 20, new String[0]), 
    FIRE_PROTECTION(0, 1, new String[] { "PROTECTION_FIRE" }), 
    FLAME(1, 50, new String[] { "ARROW_FIRE", "FIRE_ARROW", "FLAME_ARROW" }), 
    FORTUNE(0, 35, new String[] { "LOOT_BONUS_BLOCKS" }), 
    FROST_WALKER(9, 9, new String[0]), 
    IMPALING(13, 66, new String[0]), 
    INFINITY(1, 51, new String[] { "ARROW_INFINITE" }), 
    KNOCKBACK(0, 19, new String[0]), 
    LOOTING(0, 21, new String[] { "LOOT_BONUS_MOBS" }), 
    LOYALTY(13, 65, new String[0]), 
    LUCK_OF_THE_SEA(7, 61, new String[] { "LUCK", "LUCK_OF_SEA" }), 
    LURE(7, 62, new String[0]), 
    MENDING(9, 70, new String[0]), 
    MULTISHOT(14, 52, new String[0]), 
    PIERCING(14, 53, new String[0]), 
    POWER(1, 48, new String[] { "ARROW_DAMAGE", "ARROW_POWER" }), 
    PROJECTILE_PROTECTION(0, 4, new String[] { "PROTECTION_PROJECTILE" }), 
    PROTECTION(0, 0, new String[] { "PROTECTION_ENVIRONMENTAL" }), 
    PUNCH(11, 49, new String[] { "ARROW_KNOCKBACK" }), 
    QUICK_CHARGE(14, 54, new String[] { "QUICKCHARGE" }), 
    RESPIRATION(0, 5, new String[] { "OXYGEN" }), 
    RIPTIDE(13, 67, new String[0]), 
    SHARPNESS(0, 16, new String[] { "DAMAGE_ALL" }), 
    SILK_TOUCH(0, 33, new String[0]), 
    SMITE(0, 17, new String[] { "DAMAGE_UNDEAD" }), 
    SOUL_SPEED(16, 11, new String[0]), 
    SWEEPING(11, 22, new String[] { "SWEEPING_EDGE" }), 
    SWIFT_SNEAK(19, 12, new String[0]), 
    THORNS(4, 7, new String[0]), 
    UNBREAKING(0, 34, new String[] { "DURABILITY" }), 
    VANISHING_CURSE(11, 71, new String[] { "CURSE_OF_VANISHING", "VANISHING" }), 
    DENSITY(21, 81, new String[0]), 
    BREACH(21, 82, new String[0]), 
    WIND_BURST(21, 83, new String[0]);
    
    public static final EnchantmentTag[] VALUES;
    public static final EnchantmentTag[] LEGACY_VALUES;
    public static final EnchantmentTag[] SERVER_VALUES;
    public static final String TAG_KEY;
    public static final String STORED_KEY = "StoredEnchantments";
    private final int version;
    private final short id;
    private final String[] aliases;
    private final Enchantment enchantment;
    
    private EnchantmentTag(final int version, final int id, final String[] aliases) {
        this(version, (short)id, aliases);
    }
    
    private EnchantmentTag(final int version, final short id, final String[] aliases) {
        this.version = version;
        this.id = id;
        this.aliases = aliases;
        Enchantment enchantment = parseEnchantment(this.name());
        if (enchantment == null) {
            for (final String alias : aliases) {
                enchantment = parseEnchantment(alias);
                if (enchantment != null) {
                    break;
                }
            }
        }
        this.enchantment = enchantment;
    }
    
    private static Enchantment parseEnchantment(final String s) {
        if (ServerInstance.VERSION >= 20.03f) {
            return (Enchantment)Registry.ENCHANTMENT.match(s);
        }
        if (ServerInstance.Release.FLAT) {
            return Enchantment.getByKey(NamespacedKey.minecraft(s.toLowerCase()));
        }
        return Enchantment.getByName(s);
    }
    
    public int getVersion() {
        return this.version;
    }
    
    public short getId() {
        return this.id;
    }
    
    public String[] getAliases() {
        return this.aliases;
    }
    
    public Enchantment getEnchantment() {
        return this.enchantment;
    }
    
    public Object getKey() {
        if (ServerInstance.Release.LEGACY) {
            return this.id;
        }
        return "minecraft:" + this.name().toLowerCase();
    }
    
    public boolean compare(final Object name) {
        if (name instanceof Short) {
            return (short)name == this.id;
        }
        if (name instanceof String) {
            final String s = (String)name;
            if (this.name().equalsIgnoreCase(s)) {
                return true;
            }
            for (final String alias : this.aliases) {
                if (alias.equalsIgnoreCase(s)) {
                    return true;
                }
            }
        }
        else if (name instanceof Number) {
            try {
                return this.compareKey(Short.parseShort(String.valueOf(name)));
            }
            catch (final Exception ex) {}
        }
        return false;
    }
    
    public boolean compareKey(final Object key) {
        if (key instanceof Short) {
            return (short)key == this.id;
        }
        if (key instanceof String) {
            return this.name().equalsIgnoreCase(((String)key).replace("minecraft:", ""));
        }
        if (key instanceof Number) {
            try {
                return this.compareKey(Short.parseShort(String.valueOf(key)));
            }
            catch (final Exception ex) {}
        }
        return false;
    }
    
    public static Object parseName(final Object name) {
        if (name instanceof Short) {
            return name;
        }
        if (name instanceof Number) {
            try {
                return Short.parseShort(String.valueOf(name));
            }
            catch (final Exception ex) {}
        }
        return String.valueOf(name).replace("minecraft:", "").toUpperCase().replace(' ', '_');
    }
    
    public static String getEnchantmentKey(final ItemStack item) {
        if (item.getItemMeta() instanceof EnchantmentStorageMeta) {
            return "StoredEnchantments";
        }
        return EnchantmentTag.TAG_KEY;
    }
    
    public static EnchantmentTag of(final Object name) {
        if (name instanceof EnchantmentTag) {
            return (EnchantmentTag)name;
        }
        if (name instanceof Enchantment) {
            return of(((Enchantment)name).getName());
        }
        final Object finalName = parseName(name);
        for (final EnchantmentTag value : EnchantmentTag.VALUES) {
            if (value.compare(finalName)) {
                return value;
            }
        }
        return null;
    }
    
    static {
        VALUES = values();
        TAG_KEY = (ServerInstance.Release.LEGACY ? "ench" : "Enchantments");
        final List<EnchantmentTag> legacy = new ArrayList<EnchantmentTag>();
        final List<EnchantmentTag> server = new ArrayList<EnchantmentTag>();
        for (final EnchantmentTag tag : EnchantmentTag.VALUES) {
            if (tag.getVersion() <= 12) {
                legacy.add(tag);
            }
            if (tag.getVersion() <= ServerInstance.MAJOR_VERSION) {
                server.add(tag);
            }
        }
        LEGACY_VALUES = legacy.toArray(new EnchantmentTag[0]);
        SERVER_VALUES = server.toArray(new EnchantmentTag[0]);
    }
}
