// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries;

import java.util.concurrent.ThreadLocalRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;
import java.util.EnumSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.Color;
import java.util.Iterator;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import java.util.Objects;
import org.bukkit.potion.PotionType;
import java.util.Optional;
import javax.annotation.Nonnull;
import org.bukkit.potion.PotionEffectType;
import java.util.Set;

public enum XPotion
{
    ABSORPTION(new String[] { "ABSORB" }), 
    BAD_OMEN(new String[] { "OMEN_BAD", "PILLAGER" }), 
    BLINDNESS(new String[] { "BLIND" }), 
    CONDUIT_POWER(new String[] { "CONDUIT", "POWER_CONDUIT" }), 
    DARKNESS(new String[0]), 
    DOLPHINS_GRACE(new String[] { "DOLPHIN", "GRACE" }), 
    FIRE_RESISTANCE(new String[] { "FIRE_RESIST", "RESIST_FIRE", "FIRE_RESISTANCE" }), 
    GLOWING(new String[] { "GLOW", "SHINE", "SHINY" }), 
    HASTE(new String[] { "FAST_DIGGING", "SUPER_PICK", "DIGFAST", "DIG_SPEED", "QUICK_MINE", "SHARP" }), 
    HEALTH_BOOST(new String[] { "BOOST_HEALTH", "BOOST", "HP" }), 
    HERO_OF_THE_VILLAGE(new String[] { "HERO", "VILLAGE_HERO" }), 
    HUNGER(new String[] { "STARVE", "HUNGRY" }), 
    INFESTED(new String[0]), 
    INSTANT_DAMAGE(new String[] { "INJURE", "DAMAGE", "HARMING", "INFLICT", "HARM" }), 
    INSTANT_HEALTH(new String[] { "HEALTH", "INSTA_HEAL", "INSTANT_HEAL", "INSTA_HEALTH", "HEAL" }), 
    INVISIBILITY(new String[] { "INVISIBLE", "VANISH", "INVIS", "DISAPPEAR", "HIDE" }), 
    JUMP_BOOST(new String[] { "LEAP", "JUMP" }), 
    LEVITATION(new String[] { "LEVITATE" }), 
    LUCK(new String[] { "LUCKY" }), 
    MINING_FATIGUE(new String[] { "SLOW_DIGGING", "FATIGUE", "DULL", "DIGGING", "SLOW_DIG", "DIG_SLOW" }), 
    NAUSEA(new String[] { "CONFUSION", "SICKNESS", "SICK" }), 
    NIGHT_VISION(new String[] { "VISION", "VISION_NIGHT" }), 
    OOZING(new String[0]), 
    POISON(new String[] { "VENOM" }), 
    RAID_OMEN(new String[0]), 
    REGENERATION(new String[] { "REGEN" }), 
    RESISTANCE(new String[] { "DAMAGE_RESISTANCE", "ARMOR", "DMG_RESIST", "DMG_RESISTANCE" }), 
    SATURATION(new String[] { "FOOD" }), 
    SLOWNESS(new String[] { "SLOW", "SLUGGISH" }), 
    SLOW_FALLING(new String[] { "SLOW_FALL", "FALL_SLOW" }), 
    SPEED(new String[] { "SPRINT", "RUNFAST", "SWIFT", "FAST" }), 
    STRENGTH(new String[] { "INCREASE_DAMAGE", "BULL", "STRONG", "ATTACK" }), 
    TRIAL_OMEN(new String[0]), 
    UNLUCK(new String[] { "UNLUCKY" }), 
    WATER_BREATHING(new String[] { "WATER_BREATH", "UNDERWATER_BREATHING", "UNDERWATER_BREATH", "AIR" }), 
    WEAKNESS(new String[] { "WEAK" }), 
    WEAVING(new String[0]), 
    WIND_CHARGED(new String[0]), 
    WITHER(new String[] { "DECAY" });
    
    public static final XPotion[] VALUES;
    public static final Set<XPotion> DEBUFFS;
    private static final XPotion[] POTIONEFFECTTYPE_MAPPING;
    private final PotionEffectType type;
    
    private XPotion(final String[] aliases) {
        PotionEffectType tempType = PotionEffectType.getByName(this.name());
        Data.NAMES.put(this.name(), this);
        for (final String legacy : aliases) {
            Data.NAMES.put(legacy, this);
            if (tempType == null) {
                tempType = PotionEffectType.getByName(this.name());
            }
        }
        this.type = tempType;
    }
    
    @Nonnull
    private static String format(@Nonnull final String name) {
        final int len = name.length();
        final char[] chs = new char[len];
        int count = 0;
        boolean appendUnderline = false;
        for (int i = 0; i < len; ++i) {
            final char ch = name.charAt(i);
            if (!appendUnderline && count != 0 && (ch == '-' || ch == ' ' || ch == '_') && chs[count] != '_') {
                appendUnderline = true;
            }
            else if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                if (appendUnderline) {
                    chs[count++] = '_';
                    appendUnderline = false;
                }
                chs[count++] = (char)(ch & '_');
            }
        }
        return new String(chs, 0, count);
    }
    
    @Nonnull
    public static Optional<XPotion> matchXPotion(@Nonnull final String potion) {
        if (potion == null || potion.isEmpty()) {
            throw new IllegalArgumentException("Cannot match XPotion of a null or empty potion effect type");
        }
        final PotionEffectType idType = fromId(potion);
        if (idType == null) {
            return Optional.ofNullable((XPotion)Data.NAMES.get(format(potion)));
        }
        final XPotion type = Data.NAMES.get(idType.getName());
        if (type == null) {
            throw new NullPointerException("Unsupported potion effect type ID: " + idType);
        }
        return Optional.of(type);
    }
    
    public static XPotion matchXPotion(@Nonnull final PotionType type) {
        return matchXPotion(type.name()).orElseThrow(() -> {
            new UnsupportedOperationException("PotionType " + type.name());
            return;
        });
    }
    
    @Nonnull
    public static XPotion matchXPotion(@Nonnull final PotionEffectType type) {
        Objects.requireNonNull(type, "Cannot match XPotion of a null potion effect type");
        return XPotion.POTIONEFFECTTYPE_MAPPING[type.getId()];
    }
    
    @Nullable
    private static PotionEffectType fromId(@Nonnull final String type) {
        try {
            final int id = Integer.parseInt(type);
            return PotionEffectType.getById(id);
        }
        catch (final NumberFormatException ex) {
            return null;
        }
    }
    
    private static List<String> split(@Nonnull final String str, final char separatorChar) {
        final List<String> list = new ArrayList<String>(5);
        boolean match = false;
        boolean lastMatch = false;
        final int len = str.length();
        int start = 0;
        for (int i = 0; i < len; ++i) {
            if (str.charAt(i) == separatorChar) {
                if (match) {
                    list.add(str.substring(start, i));
                    match = false;
                    lastMatch = true;
                }
                start = i + 1;
            }
            else {
                lastMatch = false;
                match = true;
            }
        }
        if (match || lastMatch) {
            list.add(str.substring(start, len));
        }
        return list;
    }
    
    @Nullable
    public static Effect parseEffect(@Nullable final String potion) {
        if (Strings.isNullOrEmpty(potion) || potion.equalsIgnoreCase("none")) {
            return null;
        }
        List<String> split = split(potion.replace(" ", ""), ',');
        if (split.isEmpty()) {
            split = split(potion, ' ');
        }
        double chance = 100.0;
        int chanceIndex = 0;
        if (split.size() > 2) {
            chanceIndex = split.get(2).indexOf(37);
            if (chanceIndex != -1) {
                try {
                    chance = Double.parseDouble(split.get(2).substring(chanceIndex + 1));
                }
                catch (final NumberFormatException ex) {
                    chance = 100.0;
                }
            }
        }
        final Optional<XPotion> typeOpt = matchXPotion(split.get(0));
        if (!typeOpt.isPresent()) {
            return null;
        }
        final PotionEffectType type = typeOpt.get().type;
        if (type == null) {
            return null;
        }
        int duration = 2400;
        int amplifier = 0;
        if (split.size() > 1) {
            duration = toInt(split.get(1), 1) * 20;
            if (split.size() > 2) {
                amplifier = toInt((chanceIndex <= 0) ? split.get(2) : split.get(2).substring(0, chanceIndex), 1) - 1;
            }
        }
        return new Effect(new PotionEffect(type, duration, amplifier), chance);
    }
    
    private static int toInt(final String str, final int defaultValue) {
        try {
            return Integer.parseInt(str);
        }
        catch (final NumberFormatException nfe) {
            return defaultValue;
        }
    }
    
    public static void addEffects(@Nonnull final LivingEntity entity, @Nullable final List<String> effects) {
        Objects.requireNonNull(entity, "Cannot add potion effects to null entity");
        for (final Effect effect : parseEffects(effects)) {
            effect.apply(entity);
        }
    }
    
    public static List<Effect> parseEffects(@Nullable final List<String> effectsString) {
        if (effectsString == null || effectsString.isEmpty()) {
            return new ArrayList<Effect>();
        }
        final List<Effect> effects = new ArrayList<Effect>(effectsString.size());
        for (final String effectStr : effectsString) {
            final Effect effect = parseEffect(effectStr);
            if (effect != null) {
                effects.add(effect);
            }
        }
        return effects;
    }
    
    @Nonnull
    public static ThrownPotion throwPotion(@Nonnull final LivingEntity entity, @Nullable final Color color, @Nullable final PotionEffect... effects) {
        Objects.requireNonNull(entity, "Cannot throw potion from null entity");
        final ItemStack potion = (Material.getMaterial("SPLASH_POTION") == null) ? new ItemStack(Material.POTION, 1, (short)16398) : new ItemStack(Material.SPLASH_POTION);
        final PotionMeta meta = (PotionMeta)potion.getItemMeta();
        meta.setColor(color);
        if (effects != null) {
            for (final PotionEffect effect : effects) {
                meta.addCustomEffect(effect, true);
            }
        }
        potion.setItemMeta((ItemMeta)meta);
        final ThrownPotion thrownPotion = (ThrownPotion)entity.launchProjectile((Class)ThrownPotion.class);
        thrownPotion.setItem(potion);
        return thrownPotion;
    }
    
    @Nonnull
    public static ItemStack buildItemWithEffects(@Nonnull final Material type, @Nullable final Color color, @Nullable final PotionEffect... effects) {
        Objects.requireNonNull(type, "Cannot build an effected item with null type");
        if (!canHaveEffects(type)) {
            throw new IllegalArgumentException("Cannot build item with " + type.name() + " potion type");
        }
        final ItemStack item = new ItemStack(type);
        final PotionMeta meta = (PotionMeta)item.getItemMeta();
        meta.setColor(color);
        meta.setDisplayName((type == Material.POTION) ? "Potion" : ((type == Material.SPLASH_POTION) ? "Splash Potion" : ((type == Material.TIPPED_ARROW) ? "Tipped Arrow" : "Lingering Potion")));
        if (effects != null) {
            for (final PotionEffect effect : effects) {
                meta.addCustomEffect(effect, true);
            }
        }
        item.setItemMeta((ItemMeta)meta);
        return item;
    }
    
    public static boolean canHaveEffects(@Nullable final Material material) {
        return material != null && (material.name().endsWith("POTION") || material.name().startsWith("TIPPED_ARROW"));
    }
    
    @Nullable
    public PotionEffectType getPotionEffectType() {
        return this.type;
    }
    
    public boolean isSupported() {
        return this.type != null;
    }
    
    @Nullable
    public XPotion or(@Nullable final XPotion alternatePotion) {
        return this.isSupported() ? this : alternatePotion;
    }
    
    @Nullable
    public PotionType getPotionType() {
        return (this.type == null) ? null : PotionType.getByEffect(this.type);
    }
    
    @Nullable
    public PotionEffect buildPotionEffect(final int duration, final int amplifier) {
        return (this.type == null) ? null : new PotionEffect(this.type, duration, amplifier - 1);
    }
    
    @Override
    public String toString() {
        return Arrays.stream(this.name().split("_")).map(t -> t.charAt(0) + t.substring(1).toLowerCase()).collect((Collector<? super Object, ?, String>)Collectors.joining(" "));
    }
    
    static {
        VALUES = values();
        DEBUFFS = Collections.unmodifiableSet((Set<? extends XPotion>)EnumSet.of(XPotion.BAD_OMEN, XPotion.BLINDNESS, XPotion.NAUSEA, XPotion.INSTANT_DAMAGE, XPotion.HUNGER, XPotion.LEVITATION, XPotion.POISON, XPotion.SLOWNESS, XPotion.MINING_FATIGUE, XPotion.UNLUCK, XPotion.WEAKNESS, XPotion.WITHER));
        POTIONEFFECTTYPE_MAPPING = new XPotion[XPotion.VALUES.length + 1];
        for (final XPotion pot : XPotion.VALUES) {
            if (pot.type != null) {
                XPotion.POTIONEFFECTTYPE_MAPPING[pot.type.getId()] = pot;
            }
        }
    }
    
    private static final class Data
    {
        private static final Map<String, XPotion> NAMES;
        
        static {
            NAMES = new HashMap<String, XPotion>();
        }
    }
    
    public static class Effect
    {
        private PotionEffect effect;
        private double chance;
        
        public Effect(final PotionEffect effect, final double chance) {
            this.effect = effect;
            this.chance = chance;
        }
        
        public XPotion getXPotion() {
            return XPotion.matchXPotion(this.effect.getType());
        }
        
        public double getChance() {
            return this.chance;
        }
        
        public boolean hasChance() {
            return this.chance >= 100.0 || ThreadLocalRandom.current().nextDouble(0.0, 100.0) <= this.chance;
        }
        
        public void setChance(final double chance) {
            this.chance = chance;
        }
        
        public void apply(final LivingEntity entity) {
            if (this.hasChance()) {
                entity.addPotionEffect(this.effect);
            }
        }
        
        public PotionEffect getEffect() {
            return this.effect;
        }
        
        public void setEffect(final PotionEffect effect) {
            this.effect = effect;
        }
    }
}
