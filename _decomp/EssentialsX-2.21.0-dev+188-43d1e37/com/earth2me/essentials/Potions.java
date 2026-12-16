// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import com.earth2me.essentials.utils.RegistryUtil;
import java.util.HashMap;
import java.util.Set;
import java.util.Locale;
import com.earth2me.essentials.utils.NumberUtil;
import org.bukkit.potion.PotionEffectType;
import java.util.Map;

public final class Potions
{
    private static final Map<String, PotionEffectType> POTIONS;
    private static final Map<String, PotionEffectType> ALIASPOTIONS;
    
    private Potions() {
    }
    
    public static PotionEffectType getByName(final String name) {
        PotionEffectType peffect;
        if (NumberUtil.isInt(name)) {
            peffect = PotionEffectType.getById(Integer.parseInt(name));
        }
        else {
            peffect = PotionEffectType.getByName(name.toUpperCase(Locale.ENGLISH));
        }
        if (peffect == null) {
            peffect = Potions.POTIONS.get(name.toLowerCase(Locale.ENGLISH));
        }
        if (peffect == null) {
            peffect = Potions.ALIASPOTIONS.get(name.toLowerCase(Locale.ENGLISH));
        }
        return peffect;
    }
    
    public static Set<Map.Entry<String, PotionEffectType>> entrySet() {
        return Potions.POTIONS.entrySet();
    }
    
    static {
        POTIONS = new HashMap<String, PotionEffectType>();
        ALIASPOTIONS = new HashMap<String, PotionEffectType>();
        Potions.POTIONS.put("speed", PotionEffectType.SPEED);
        Potions.ALIASPOTIONS.put("fast", PotionEffectType.SPEED);
        Potions.ALIASPOTIONS.put("runfast", PotionEffectType.SPEED);
        Potions.ALIASPOTIONS.put("sprint", PotionEffectType.SPEED);
        Potions.ALIASPOTIONS.put("swift", PotionEffectType.SPEED);
        final PotionEffectType SLOWNESS = RegistryUtil.valueOf(PotionEffectType.class, "SLOW", "SLOWNESS");
        Potions.POTIONS.put("slowness", SLOWNESS);
        Potions.ALIASPOTIONS.put("slow", SLOWNESS);
        Potions.ALIASPOTIONS.put("sluggish", SLOWNESS);
        final PotionEffectType HASTE = RegistryUtil.valueOf(PotionEffectType.class, "FAST_DIGGING", "HASTE");
        Potions.POTIONS.put("haste", HASTE);
        Potions.ALIASPOTIONS.put("superpick", HASTE);
        Potions.ALIASPOTIONS.put("quickmine", HASTE);
        Potions.ALIASPOTIONS.put("digspeed", HASTE);
        Potions.ALIASPOTIONS.put("digfast", HASTE);
        Potions.ALIASPOTIONS.put("sharp", HASTE);
        final PotionEffectType MINING_FATIGUE = RegistryUtil.valueOf(PotionEffectType.class, "SLOW_DIGGING", "MINING_FATIGUE");
        Potions.POTIONS.put("fatigue", MINING_FATIGUE);
        Potions.ALIASPOTIONS.put("slow", MINING_FATIGUE);
        Potions.ALIASPOTIONS.put("dull", MINING_FATIGUE);
        final PotionEffectType STRENGTH = RegistryUtil.valueOf(PotionEffectType.class, "INCREASE_DAMAGE", "STRENGTH");
        Potions.POTIONS.put("strength", STRENGTH);
        Potions.ALIASPOTIONS.put("strong", STRENGTH);
        Potions.ALIASPOTIONS.put("bull", STRENGTH);
        Potions.ALIASPOTIONS.put("attack", STRENGTH);
        final PotionEffectType INSTANT_HEALTH = RegistryUtil.valueOf(PotionEffectType.class, "HEAL", "INSTANT_HEALTH");
        Potions.POTIONS.put("heal", INSTANT_HEALTH);
        Potions.ALIASPOTIONS.put("healthy", INSTANT_HEALTH);
        Potions.ALIASPOTIONS.put("instaheal", INSTANT_HEALTH);
        final PotionEffectType INSTANT_DAMAGE = RegistryUtil.valueOf(PotionEffectType.class, "HARM", "INSTANT_DAMAGE");
        Potions.POTIONS.put("harm", INSTANT_DAMAGE);
        Potions.ALIASPOTIONS.put("harming", INSTANT_DAMAGE);
        Potions.ALIASPOTIONS.put("injure", INSTANT_DAMAGE);
        Potions.ALIASPOTIONS.put("damage", INSTANT_DAMAGE);
        Potions.ALIASPOTIONS.put("inflict", INSTANT_DAMAGE);
        final PotionEffectType JUMP_BOOST = RegistryUtil.valueOf(PotionEffectType.class, "JUMP", "JUMP_BOOST");
        Potions.POTIONS.put("jump", JUMP_BOOST);
        Potions.ALIASPOTIONS.put("leap", JUMP_BOOST);
        final PotionEffectType NAUSEA = RegistryUtil.valueOf(PotionEffectType.class, "CONFUSION", "NAUSEA");
        Potions.POTIONS.put("nausea", NAUSEA);
        Potions.ALIASPOTIONS.put("sick", NAUSEA);
        Potions.ALIASPOTIONS.put("sickness", NAUSEA);
        Potions.ALIASPOTIONS.put("confusion", NAUSEA);
        Potions.POTIONS.put("regeneration", PotionEffectType.REGENERATION);
        Potions.ALIASPOTIONS.put("regen", PotionEffectType.REGENERATION);
        final PotionEffectType RESISTANCE = RegistryUtil.valueOf(PotionEffectType.class, "DAMAGE_RESISTANCE", "RESISTANCE");
        Potions.POTIONS.put("resistance", RESISTANCE);
        Potions.ALIASPOTIONS.put("dmgresist", RESISTANCE);
        Potions.ALIASPOTIONS.put("armor", RESISTANCE);
        Potions.POTIONS.put("fireresist", PotionEffectType.FIRE_RESISTANCE);
        Potions.ALIASPOTIONS.put("fireresistance", PotionEffectType.FIRE_RESISTANCE);
        Potions.ALIASPOTIONS.put("resistfire", PotionEffectType.FIRE_RESISTANCE);
        Potions.POTIONS.put("waterbreath", PotionEffectType.WATER_BREATHING);
        Potions.ALIASPOTIONS.put("waterbreathing", PotionEffectType.WATER_BREATHING);
        Potions.POTIONS.put("invisibility", PotionEffectType.INVISIBILITY);
        Potions.ALIASPOTIONS.put("invisible", PotionEffectType.INVISIBILITY);
        Potions.ALIASPOTIONS.put("invis", PotionEffectType.INVISIBILITY);
        Potions.ALIASPOTIONS.put("vanish", PotionEffectType.INVISIBILITY);
        Potions.ALIASPOTIONS.put("disappear", PotionEffectType.INVISIBILITY);
        Potions.POTIONS.put("blindness", PotionEffectType.BLINDNESS);
        Potions.ALIASPOTIONS.put("blind", PotionEffectType.BLINDNESS);
        Potions.POTIONS.put("nightvision", PotionEffectType.NIGHT_VISION);
        Potions.ALIASPOTIONS.put("vision", PotionEffectType.NIGHT_VISION);
        Potions.POTIONS.put("hunger", PotionEffectType.HUNGER);
        Potions.ALIASPOTIONS.put("hungry", PotionEffectType.HUNGER);
        Potions.ALIASPOTIONS.put("starve", PotionEffectType.HUNGER);
        Potions.POTIONS.put("weakness", PotionEffectType.WEAKNESS);
        Potions.ALIASPOTIONS.put("weak", PotionEffectType.WEAKNESS);
        Potions.POTIONS.put("poison", PotionEffectType.POISON);
        Potions.ALIASPOTIONS.put("venom", PotionEffectType.POISON);
        Potions.POTIONS.put("wither", PotionEffectType.WITHER);
        Potions.ALIASPOTIONS.put("decay", PotionEffectType.WITHER);
        Potions.POTIONS.put("healthboost", PotionEffectType.HEALTH_BOOST);
        Potions.ALIASPOTIONS.put("boost", PotionEffectType.HEALTH_BOOST);
        Potions.POTIONS.put("absorption", PotionEffectType.ABSORPTION);
        Potions.ALIASPOTIONS.put("absorb", PotionEffectType.ABSORPTION);
        Potions.POTIONS.put("saturation", PotionEffectType.SATURATION);
        Potions.ALIASPOTIONS.put("food", PotionEffectType.SATURATION);
        Potions.POTIONS.put("waterbreathing", PotionEffectType.WATER_BREATHING);
        Potions.ALIASPOTIONS.put("underwaterbreathing", PotionEffectType.WATER_BREATHING);
        Potions.ALIASPOTIONS.put("waterbreath", PotionEffectType.WATER_BREATHING);
        Potions.ALIASPOTIONS.put("underwaterbreath", PotionEffectType.WATER_BREATHING);
        Potions.ALIASPOTIONS.put("air", PotionEffectType.WATER_BREATHING);
        try {
            Potions.POTIONS.put("glowing", PotionEffectType.GLOWING);
            Potions.ALIASPOTIONS.put("glow", PotionEffectType.GLOWING);
            Potions.POTIONS.put("levitation", PotionEffectType.LEVITATION);
            Potions.ALIASPOTIONS.put("levitate", PotionEffectType.LEVITATION);
            Potions.POTIONS.put("luck", PotionEffectType.LUCK);
            Potions.POTIONS.put("unluck", PotionEffectType.UNLUCK);
        }
        catch (final Throwable t) {}
        try {
            Potions.POTIONS.put("infested", PotionEffectType.INFESTED);
            Potions.ALIASPOTIONS.put("silverfish", PotionEffectType.INFESTED);
            Potions.POTIONS.put("oozing", PotionEffectType.OOZING);
            Potions.ALIASPOTIONS.put("ooze", PotionEffectType.OOZING);
            Potions.POTIONS.put("weaving", PotionEffectType.WEAVING);
            Potions.ALIASPOTIONS.put("weave", PotionEffectType.WEAVING);
            Potions.POTIONS.put("windcharged", PotionEffectType.WIND_CHARGED);
            Potions.ALIASPOTIONS.put("windcharge", PotionEffectType.WIND_CHARGED);
            Potions.ALIASPOTIONS.put("wind", PotionEffectType.WIND_CHARGED);
        }
        catch (final Throwable t2) {}
    }
}
