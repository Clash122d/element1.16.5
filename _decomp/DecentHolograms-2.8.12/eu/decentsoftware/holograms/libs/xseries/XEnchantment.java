// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries;

import java.util.HashMap;
import java.util.Map;
import java.util.Collections;
import java.util.EnumSet;
import com.google.common.base.Enums;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import java.util.Objects;
import java.util.Optional;
import org.bukkit.NamespacedKey;
import java.util.Locale;
import org.bukkit.Registry;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import java.util.Set;

public enum XEnchantment
{
    AQUA_AFFINITY(new String[] { "WATER_WORKER", "WATER_WORKER", "AQUA_AFFINITY", "WATER_MINE" }), 
    BANE_OF_ARTHROPODS(new String[] { "DAMAGE_ARTHROPODS", "ARDMG", "BANE_OF_ARTHROPOD", "ARTHROPOD" }), 
    BINDING_CURSE(new String[] { "BINDING_CURSE", "BIND_CURSE", "BINDING", "BIND" }), 
    BLAST_PROTECTION(new String[] { "PROTECTION_EXPLOSIONS", "BLAST_PROTECT", "EXPLOSIONS_PROTECTION", "EXPLOSION_PROTECTION", "BLAST_PROTECTION" }), 
    BREACH(new String[0]), 
    CHANNELING(new String[] { "CHANNELLING", "CHANELLING", "CHANELING", "CHANNEL" }), 
    DENSITY(new String[0]), 
    DEPTH_STRIDER(new String[] { "DEPTH", "STRIDER" }), 
    EFFICIENCY(new String[] { "DIG_SPEED", "MINE_SPEED", "CUT_SPEED" }), 
    FEATHER_FALLING(new String[] { "PROTECTION_FALL", "FALL_PROT", "FEATHER_FALL", "FALL_PROTECTION", "FEATHER_FALLING" }), 
    FIRE_ASPECT(new String[] { "FIRE", "MELEE_FIRE", "MELEE_FLAME" }), 
    FIRE_PROTECTION(new String[] { "PROTECTION_FIRE", "FIRE_PROT", "FIRE_PROTECT", "FIRE_PROTECTION", "FLAME_PROTECTION", "FLAME_PROTECT", "FLAME_PROT" }), 
    FLAME(new String[] { "ARROW_FIRE", "FLAME_ARROW", "FIRE_ARROW" }), 
    FORTUNE(new String[] { "LOOT_BONUS_BLOCKS", "BLOCKS_LOOT_BONUS", "FORT" }), 
    FROST_WALKER(new String[] { "FROST", "WALKER" }), 
    IMPALING(new String[] { "IMPALE", "OCEAN_DAMAGE", "OCEAN_DMG" }), 
    INFINITY(new String[] { "ARROW_INFINITE", "INF_ARROWS", "INFINITE_ARROWS", "INFINITE", "UNLIMITED", "UNLIMITED_ARROWS" }), 
    KNOCKBACK(new String[] { "K_BACK" }), 
    LOOTING(new String[] { "LOOT_BONUS_MOBS", "MOB_LOOT", "MOBS_LOOT_BONUS" }), 
    LOYALTY(new String[] { "LOYAL", "RETURN" }), 
    LUCK_OF_THE_SEA(new String[] { "LUCK", "LUCK_OF_SEA", "LUCK_OF_SEAS", "ROD_LUCK" }), 
    LURE(new String[] { "ROD_LURE" }), 
    MENDING(new String[0]), 
    MULTISHOT(new String[] { "TRIPLE_SHOT" }), 
    PIERCING(new String[0]), 
    POWER(new String[] { "ARROW_DAMAGE", "ARROW_POWER" }), 
    PROJECTILE_PROTECTION(new String[] { "PROTECTION_PROJECTILE", "PROJECTILE_PROTECTION", "PROJ_PROT" }), 
    PROTECTION(new String[] { "PROTECTION_ENVIRONMENTAL", "PROTECT" }), 
    PUNCH(new String[] { "ARROW_KNOCKBACK", "ARROWKB", "ARROW_PUNCH" }), 
    QUICK_CHARGE(new String[] { "QUICKCHARGE", "QUICK_DRAW", "FAST_CHARGE", "FAST_DRAW" }), 
    RESPIRATION(new String[] { "OXYGEN", "BREATH", "BREATHING" }), 
    RIPTIDE(new String[] { "RIP", "TIDE", "LAUNCH" }), 
    SHARPNESS(new String[] { "DAMAGE_ALL", "ALL_DAMAGE", "ALL_DMG", "SHARP" }), 
    SILK_TOUCH(new String[] { "SOFT_TOUCH" }), 
    SMITE(new String[] { "DAMAGE_UNDEAD", "UNDEAD_DAMAGE" }), 
    SOUL_SPEED(new String[] { "SPEED_SOUL", "SOUL_RUNNER" }), 
    SWEEPING_EDGE(new String[] { "SWEEPING", "SWEEPING_EDGE", "SWEEP_EDGE" }), 
    SWIFT_SNEAK(new String[] { "SNEAK_SWIFT" }), 
    THORNS(new String[] { "HIGHCRIT", "THORN", "HIGHERCRIT" }), 
    UNBREAKING(new String[] { "DURABILITY", "DURA" }), 
    VANISHING_CURSE(new String[] { "VANISHING_CURSE", "VANISH_CURSE", "VANISHING", "VANISH" }), 
    WIND_BURST(new String[0]);
    
    public static final XEnchantment[] VALUES;
    public static final Set<EntityType> EFFECTIVE_SMITE_ENTITIES;
    public static final Set<EntityType> EFFECTIVE_BANE_OF_ARTHROPODS_ENTITIES;
    @Nullable
    private final Enchantment enchantment;
    
    private XEnchantment(final String[] aliases) {
        Enchantment enchantment = getBukkitEnchant(this.name());
        Data.NAMES.put(this.name(), this);
        for (final String legacy : aliases) {
            Data.NAMES.put(legacy, this);
            if (enchantment == null) {
                enchantment = getBukkitEnchant(legacy);
            }
        }
        this.enchantment = enchantment;
    }
    
    private static Enchantment getBukkitEnchant(final String name) {
        if (Data.IS_SUPER_FLAT) {
            return (Enchantment)Registry.ENCHANTMENT.get(NamespacedKey.minecraft(name.toLowerCase(Locale.ENGLISH)));
        }
        if (Data.ISFLAT) {
            return Enchantment.getByKey(NamespacedKey.minecraft(name.toLowerCase(Locale.ENGLISH)));
        }
        return Enchantment.getByName(name);
    }
    
    public static boolean isSmiteEffectiveAgainst(@Nullable final EntityType type) {
        return type != null && XEnchantment.EFFECTIVE_SMITE_ENTITIES.contains(type);
    }
    
    public static boolean isArthropodsEffectiveAgainst(@Nullable final EntityType type) {
        return type != null && XEnchantment.EFFECTIVE_BANE_OF_ARTHROPODS_ENTITIES.contains(type);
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
    public static Optional<XEnchantment> matchXEnchantment(@Nonnull final String enchantment) {
        if (enchantment == null || enchantment.isEmpty()) {
            throw new IllegalArgumentException("Enchantment name cannot be null or empty");
        }
        return Optional.ofNullable((XEnchantment)Data.NAMES.get(format(enchantment)));
    }
    
    @Nonnull
    public static XEnchantment matchXEnchantment(@Nonnull final Enchantment enchantment) {
        Objects.requireNonNull(enchantment, "Cannot parse XEnchantment of a null enchantment");
        return Objects.requireNonNull((XEnchantment)Data.NAMES.get(enchantment.getName()), () -> "Unsupported enchantment: " + enchantment.getName());
    }
    
    @Nonnull
    public ItemStack getBook(final int level) {
        final ItemStack book = new ItemStack(Material.ENCHANTED_BOOK);
        final EnchantmentStorageMeta meta = (EnchantmentStorageMeta)book.getItemMeta();
        meta.addStoredEnchant(this.enchantment, level, true);
        book.setItemMeta((ItemMeta)meta);
        return book;
    }
    
    @Nullable
    public Enchantment getEnchant() {
        return this.enchantment;
    }
    
    public boolean isSupported() {
        return this.enchantment != null;
    }
    
    @Nullable
    public XEnchantment or(@Nullable final XEnchantment alternateEnchantment) {
        return this.isSupported() ? this : alternateEnchantment;
    }
    
    @Nonnull
    @Override
    public String toString() {
        return Arrays.stream(this.name().split("_")).map(t -> t.charAt(0) + t.substring(1).toLowerCase()).collect((Collector<? super Object, ?, String>)Collectors.joining(" "));
    }
    
    static {
        VALUES = values();
        final EntityType bee = (EntityType)Enums.getIfPresent((Class)EntityType.class, "BEE").orNull();
        final EntityType phantom = (EntityType)Enums.getIfPresent((Class)EntityType.class, "PHANTOM").orNull();
        final EntityType drowned = (EntityType)Enums.getIfPresent((Class)EntityType.class, "DROWNED").orNull();
        final EntityType witherSkeleton = (EntityType)Enums.getIfPresent((Class)EntityType.class, "WITHER_SKELETON").orNull();
        final EntityType skeletonHorse = (EntityType)Enums.getIfPresent((Class)EntityType.class, "SKELETON_HORSE").orNull();
        final EntityType stray = (EntityType)Enums.getIfPresent((Class)EntityType.class, "STRAY").orNull();
        final EntityType husk = (EntityType)Enums.getIfPresent((Class)EntityType.class, "HUSK").orNull();
        final Set<EntityType> arthorposEffective = EnumSet.of(EntityType.SPIDER, EntityType.CAVE_SPIDER, EntityType.SILVERFISH, EntityType.ENDERMITE);
        if (bee != null) {
            arthorposEffective.add(bee);
        }
        EFFECTIVE_BANE_OF_ARTHROPODS_ENTITIES = Collections.unmodifiableSet((Set<? extends EntityType>)arthorposEffective);
        final Set<EntityType> smiteEffective = EnumSet.of(EntityType.ZOMBIE, EntityType.SKELETON, EntityType.WITHER);
        if (phantom != null) {
            smiteEffective.add(phantom);
        }
        if (drowned != null) {
            smiteEffective.add(drowned);
        }
        if (witherSkeleton != null) {
            smiteEffective.add(witherSkeleton);
        }
        if (skeletonHorse != null) {
            smiteEffective.add(skeletonHorse);
        }
        if (stray != null) {
            smiteEffective.add(stray);
        }
        if (husk != null) {
            smiteEffective.add(husk);
        }
        EFFECTIVE_SMITE_ENTITIES = Collections.unmodifiableSet((Set<? extends EntityType>)smiteEffective);
    }
    
    private static final class Data
    {
        private static final boolean ISFLAT;
        private static final boolean IS_SUPER_FLAT;
        private static final Map<String, XEnchantment> NAMES;
        
        static {
            NAMES = new HashMap<String, XEnchantment>();
            boolean flat;
            try {
                final Class<?> namespacedKeyClass = Class.forName("org.bukkit.NamespacedKey");
                final Class<?> enchantmentClass = Class.forName("org.bukkit.enchantments.Enchantment");
                enchantmentClass.getDeclaredMethod("getByKey", namespacedKeyClass);
                flat = true;
            }
            catch (final ClassNotFoundException | NoSuchMethodException ex) {
                flat = false;
            }
            boolean superFlat;
            try {
                Class.forName("org.bukkit.Registry");
                superFlat = true;
            }
            catch (final ClassNotFoundException ex2) {
                superFlat = false;
            }
            ISFLAT = flat;
            IS_SUPER_FLAT = superFlat;
        }
    }
}
