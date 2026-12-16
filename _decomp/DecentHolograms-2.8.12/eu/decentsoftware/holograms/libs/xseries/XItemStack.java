// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.xseries;

import java.util.function.BiPredicate;
import java.util.Collection;
import java.util.function.Predicate;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;
import java.util.LinkedHashMap;
import org.bukkit.World;
import java.util.Optional;
import org.bukkit.inventory.EquipmentSlot;
import java.util.UUID;
import org.bukkit.entity.TropicalFish;
import org.bukkit.entity.Axolotl;
import org.bukkit.inventory.meta.trim.TrimPattern;
import org.bukkit.Registry;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.block.Banner;
import org.bukkit.entity.EntityType;
import org.bukkit.DyeColor;
import com.google.common.base.Enums;
import org.bukkit.block.banner.PatternType;
import org.bukkit.Bukkit;
import com.google.common.base.Strings;
import javax.annotation.Nullable;
import java.util.function.Consumer;
import org.bukkit.configuration.MemoryConfiguration;
import org.bukkit.NamespacedKey;
import org.bukkit.material.MaterialData;
import org.bukkit.Location;
import org.bukkit.inventory.meta.trim.ArmorTrim;
import org.bukkit.map.MapView;
import org.bukkit.potion.PotionType;
import com.google.common.collect.Multimap;
import java.util.List;
import java.util.Set;
import java.util.Iterator;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.material.SpawnEgg;
import org.bukkit.inventory.meta.SpawnEggMeta;
import org.bukkit.inventory.meta.SuspiciousStewMeta;
import org.bukkit.inventory.meta.TropicalFishBucketMeta;
import org.bukkit.inventory.meta.CrossbowMeta;
import org.bukkit.inventory.meta.CompassMeta;
import org.bukkit.inventory.meta.AxolotlBucketMeta;
import org.bukkit.inventory.meta.ArmorMeta;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.block.banner.Pattern;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.block.ShulkerBox;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.Attribute;
import java.util.ArrayList;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.inventory.meta.Damageable;
import java.util.Objects;
import java.util.function.Function;
import org.bukkit.configuration.ConfigurationSection;
import javax.annotation.Nonnull;
import java.util.Locale;
import org.bukkit.block.BlockState;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ItemFlag;

public final class XItemStack
{
    public static final ItemFlag[] ITEM_FLAGS;
    private static final XMaterial DEFAULT_MATERIAL;
    private static final boolean SUPPORTS_POTION_COLOR;
    
    private XItemStack() {
    }
    
    public static boolean isDefaultItem(final ItemStack item) {
        return XItemStack.DEFAULT_MATERIAL.isSimilar(item);
    }
    
    private static BlockState safeBlockState(final BlockStateMeta meta) {
        try {
            return meta.getBlockState();
        }
        catch (final IllegalStateException ex) {
            if (ex.getMessage().toLowerCase(Locale.ENGLISH).contains("missing blockstate")) {
                return null;
            }
            throw ex;
        }
        catch (final ClassCastException ex2) {
            return null;
        }
    }
    
    public static void serialize(@Nonnull final ItemStack item, @Nonnull final ConfigurationSection config) {
        serialize(item, config, Function.identity());
    }
    
    public static void serialize(@Nonnull final ItemStack item, @Nonnull final ConfigurationSection config, @Nonnull final Function<String, String> translator) {
        Objects.requireNonNull(item, "Cannot serialize a null item");
        Objects.requireNonNull(config, "Cannot serialize item from a null configuration section.");
        config.set("material", (Object)XMaterial.matchXMaterial(item).name());
        if (item.getAmount() > 1) {
            config.set("amount", (Object)item.getAmount());
        }
        final ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return;
        }
        if (XMaterial.supports(13)) {
            if (meta instanceof Damageable) {
                final Damageable damageable = (Damageable)meta;
                if (damageable.hasDamage()) {
                    config.set("damage", (Object)damageable.getDamage());
                }
            }
        }
        else {
            config.set("damage", (Object)item.getDurability());
        }
        if (meta.hasDisplayName()) {
            config.set("name", (Object)translator.apply(meta.getDisplayName()));
        }
        if (meta.hasLore()) {
            config.set("lore", meta.getLore().stream().map(translator).collect(Collectors.toList()));
        }
        if (XMaterial.supports(14) && meta.hasCustomModelData()) {
            config.set("custom-model-data", (Object)meta.getCustomModelData());
        }
        if (XMaterial.supports(11) && meta.isUnbreakable()) {
            config.set("unbreakable", (Object)true);
        }
        for (final Map.Entry<Enchantment, Integer> enchant : meta.getEnchants().entrySet()) {
            final String entry = "enchants." + XEnchantment.matchXEnchantment(enchant.getKey()).name();
            config.set(entry, (Object)enchant.getValue());
        }
        if (!meta.getItemFlags().isEmpty()) {
            final Set<ItemFlag> flags = meta.getItemFlags();
            final List<String> flagNames = new ArrayList<String>(flags.size());
            for (final ItemFlag flag : flags) {
                flagNames.add(flag.name());
            }
            config.set("flags", (Object)flagNames);
        }
        if (XMaterial.supports(13)) {
            final Multimap<Attribute, AttributeModifier> attributes = (Multimap<Attribute, AttributeModifier>)meta.getAttributeModifiers();
            if (attributes != null) {
                for (final Map.Entry<Attribute, AttributeModifier> attribute : attributes.entries()) {
                    final String path = "attributes." + attribute.getKey().name() + '.';
                    final AttributeModifier modifier = attribute.getValue();
                    config.set(path + "id", (Object)modifier.getUniqueId().toString());
                    config.set(path + "name", (Object)modifier.getName());
                    config.set(path + "amount", (Object)modifier.getAmount());
                    config.set(path + "operation", (Object)modifier.getOperation().name());
                    if (modifier.getSlot() != null) {
                        config.set(path + "slot", (Object)modifier.getSlot().name());
                    }
                }
            }
        }
        if (meta instanceof BlockStateMeta) {
            final BlockState state = safeBlockState((BlockStateMeta)meta);
            if (XMaterial.supports(11) && state instanceof ShulkerBox) {
                final ShulkerBox box = (ShulkerBox)state;
                final ConfigurationSection shulker = config.createSection("contents");
                int i = 0;
                for (final ItemStack itemInBox : box.getInventory().getContents()) {
                    if (itemInBox != null) {
                        serialize(itemInBox, shulker.createSection(Integer.toString(i)), translator);
                    }
                    ++i;
                }
            }
            else if (state instanceof CreatureSpawner) {
                final CreatureSpawner cs = (CreatureSpawner)state;
                if (cs.getSpawnedType() != null) {
                    config.set("spawner", (Object)cs.getSpawnedType().name());
                }
            }
        }
        else if (meta instanceof EnchantmentStorageMeta) {
            final EnchantmentStorageMeta book = (EnchantmentStorageMeta)meta;
            for (final Map.Entry<Enchantment, Integer> enchant2 : book.getStoredEnchants().entrySet()) {
                final String entry2 = "stored-enchants." + XEnchantment.matchXEnchantment(enchant2.getKey()).name();
                config.set(entry2, (Object)enchant2.getValue());
            }
        }
        else if (meta instanceof SkullMeta) {
            final String skull = SkullUtils.getSkinValue(meta);
            if (skull != null) {
                config.set("skull", (Object)skull);
            }
        }
        else if (meta instanceof BannerMeta) {
            final BannerMeta banner = (BannerMeta)meta;
            final ConfigurationSection patterns = config.createSection("patterns");
            for (final Pattern pattern : banner.getPatterns()) {
                patterns.set(pattern.getPattern().name(), (Object)pattern.getColor().name());
            }
        }
        else if (meta instanceof LeatherArmorMeta) {
            final LeatherArmorMeta leather = (LeatherArmorMeta)meta;
            final Color color = leather.getColor();
            config.set("color", (Object)(color.getRed() + ", " + color.getGreen() + ", " + color.getBlue()));
        }
        else if (meta instanceof PotionMeta) {
            if (XMaterial.supports(9)) {
                final PotionMeta potion = (PotionMeta)meta;
                final List<PotionEffect> customEffects = potion.getCustomEffects();
                final List<String> effects = new ArrayList<String>(customEffects.size());
                for (final PotionEffect effect : customEffects) {
                    effects.add(effect.getType().getName() + ", " + effect.getDuration() + ", " + effect.getAmplifier());
                }
                if (!effects.isEmpty()) {
                    config.set("effects", (Object)effects);
                }
                final PotionType basePotionType = potion.getBasePotionType();
                config.set("base-type", (Object)basePotionType.name());
                config.set("effects", (Object)potion.getCustomEffects().stream().map(x -> {
                    final NamespacedKey type = x.getType().getKey();
                    final String typeStr = type.getNamespace() + ':' + type.getKey();
                    return typeStr + ", " + x.getDuration() + ", " + x.getAmplifier();
                }));
                if (XItemStack.SUPPORTS_POTION_COLOR && potion.hasColor()) {
                    config.set("color", (Object)potion.getColor().asRGB());
                }
            }
        }
        else if (meta instanceof FireworkMeta) {
            final FireworkMeta firework = (FireworkMeta)meta;
            config.set("power", (Object)firework.getPower());
            int j = 0;
            for (final FireworkEffect fw : firework.getEffects()) {
                config.set("firework." + j + ".type", (Object)fw.getType().name());
                final ConfigurationSection fwc = config.getConfigurationSection("firework." + j);
                fwc.set("flicker", (Object)fw.hasFlicker());
                fwc.set("trail", (Object)fw.hasTrail());
                final List<Color> fwBaseColors = fw.getColors();
                final List<Color> fwFadeColors = fw.getFadeColors();
                final List<String> baseColors = new ArrayList<String>(fwBaseColors.size());
                final List<String> fadeColors = new ArrayList<String>(fwFadeColors.size());
                final ConfigurationSection colors = fwc.createSection("colors");
                for (final Color color2 : fwBaseColors) {
                    baseColors.add(color2.getRed() + ", " + color2.getGreen() + ", " + color2.getBlue());
                }
                colors.set("base", (Object)baseColors);
                for (final Color color2 : fwFadeColors) {
                    fadeColors.add(color2.getRed() + ", " + color2.getGreen() + ", " + color2.getBlue());
                }
                colors.set("fade", (Object)fadeColors);
                ++j;
            }
        }
        else if (meta instanceof BookMeta) {
            final BookMeta book2 = (BookMeta)meta;
            if (book2.getTitle() != null || book2.getAuthor() != null || book2.getGeneration() != null || !book2.getPages().isEmpty()) {
                final ConfigurationSection bookInfo = config.createSection("book");
                if (book2.getTitle() != null) {
                    bookInfo.set("title", (Object)book2.getTitle());
                }
                if (book2.getAuthor() != null) {
                    bookInfo.set("author", (Object)book2.getAuthor());
                }
                if (XMaterial.supports(9)) {
                    final BookMeta.Generation generation = book2.getGeneration();
                    if (generation != null) {
                        bookInfo.set("generation", (Object)book2.getGeneration().toString());
                    }
                }
                if (!book2.getPages().isEmpty()) {
                    bookInfo.set("pages", (Object)book2.getPages());
                }
            }
        }
        else if (meta instanceof MapMeta) {
            final MapMeta map = (MapMeta)meta;
            final ConfigurationSection mapSection = config.createSection("map");
            mapSection.set("scaling", (Object)map.isScaling());
            if (XMaterial.supports(11)) {
                if (map.hasLocationName()) {
                    mapSection.set("location", (Object)map.getLocationName());
                }
                if (map.hasColor()) {
                    final Color color3 = map.getColor();
                    mapSection.set("color", (Object)(color3.getRed() + ", " + color3.getGreen() + ", " + color3.getBlue()));
                }
            }
            if (XMaterial.supports(14) && map.hasMapView()) {
                final MapView mapView = map.getMapView();
                final ConfigurationSection view = mapSection.createSection("view");
                view.set("scale", (Object)mapView.getScale().toString());
                view.set("world", (Object)mapView.getWorld().getName());
                final ConfigurationSection centerSection = view.createSection("center");
                centerSection.set("x", (Object)mapView.getCenterX());
                centerSection.set("z", (Object)mapView.getCenterZ());
                view.set("locked", (Object)mapView.isLocked());
                view.set("tracking-position", (Object)mapView.isTrackingPosition());
                view.set("unlimited-tracking", (Object)mapView.isUnlimitedTracking());
            }
        }
        else {
            if (XMaterial.supports(20) && meta instanceof ArmorMeta) {
                final ArmorMeta armorMeta = (ArmorMeta)meta;
                if (armorMeta.hasTrim()) {
                    final ArmorTrim trim = armorMeta.getTrim();
                    final ConfigurationSection trimConfig = config.createSection("trim");
                    trimConfig.set("material", (Object)(trim.getMaterial().getKey().getNamespace() + ':' + trim.getMaterial().getKey().getKey()));
                    trimConfig.set("pattern", (Object)(trim.getPattern().getKey().getNamespace() + ':' + trim.getPattern().getKey().getKey()));
                }
            }
            if (XMaterial.supports(17) && meta instanceof AxolotlBucketMeta) {
                final AxolotlBucketMeta bucket = (AxolotlBucketMeta)meta;
                if (bucket.hasVariant()) {
                    config.set("color", (Object)bucket.getVariant().toString());
                }
            }
            if (XMaterial.supports(16) && meta instanceof CompassMeta) {
                final CompassMeta compass = (CompassMeta)meta;
                final ConfigurationSection subSection = config.createSection("lodestone");
                subSection.set("tracked", (Object)compass.isLodestoneTracked());
                if (compass.hasLodestone()) {
                    final Location location = compass.getLodestone();
                    subSection.set("location.world", (Object)location.getWorld().getName());
                    subSection.set("location.x", (Object)location.getX());
                    subSection.set("location.y", (Object)location.getY());
                    subSection.set("location.z", (Object)location.getZ());
                }
            }
            if (XMaterial.supports(14)) {
                if (meta instanceof CrossbowMeta) {
                    final CrossbowMeta crossbow = (CrossbowMeta)meta;
                    int j = 0;
                    for (final ItemStack projectiles : crossbow.getChargedProjectiles()) {
                        serialize(projectiles, config.getConfigurationSection("projectiles." + j), translator);
                        ++j;
                    }
                }
                else if (meta instanceof TropicalFishBucketMeta) {
                    final TropicalFishBucketMeta tropical = (TropicalFishBucketMeta)meta;
                    config.set("pattern", (Object)tropical.getPattern().name());
                    config.set("color", (Object)tropical.getBodyColor().name());
                    config.set("pattern-color", (Object)tropical.getPatternColor().name());
                }
                else if (meta instanceof SuspiciousStewMeta) {
                    final SuspiciousStewMeta stew = (SuspiciousStewMeta)meta;
                    final List<PotionEffect> customEffects = stew.getCustomEffects();
                    final List<String> effects = new ArrayList<String>(customEffects.size());
                    for (final PotionEffect effect : customEffects) {
                        effects.add(effect.getType().getName() + ", " + effect.getDuration() + ", " + effect.getAmplifier());
                    }
                    config.set("effects", (Object)effects);
                }
            }
            if (!XMaterial.supports(13)) {
                if (XMaterial.supports(11)) {
                    if (meta instanceof SpawnEggMeta) {
                        final SpawnEggMeta spawnEgg = (SpawnEggMeta)meta;
                        config.set("creature", (Object)spawnEgg.getSpawnedType().getName());
                    }
                }
                else {
                    final MaterialData data = item.getData();
                    if (data instanceof SpawnEgg) {
                        final SpawnEgg spawnEgg2 = (SpawnEgg)data;
                        config.set("creature", (Object)spawnEgg2.getSpawnedType().getName());
                    }
                }
            }
        }
    }
    
    public static Map<String, Object> serialize(@Nonnull final ItemStack item) {
        Objects.requireNonNull(item, "Cannot serialize a null item");
        final ConfigurationSection config = (ConfigurationSection)new MemoryConfiguration();
        serialize(item, config);
        return configSectionToMap(config);
    }
    
    @Nonnull
    public static ItemStack deserialize(@Nonnull final ConfigurationSection config) {
        return edit(new ItemStack(XItemStack.DEFAULT_MATERIAL.parseMaterial()), config, Function.identity(), null);
    }
    
    @Nonnull
    public static ItemStack deserialize(@Nonnull final Map<String, Object> serializedItem) {
        Objects.requireNonNull(serializedItem, "serializedItem cannot be null.");
        return deserialize(mapToConfigSection(serializedItem));
    }
    
    @Nonnull
    public static ItemStack deserialize(@Nonnull final ConfigurationSection config, @Nonnull final Function<String, String> translator) {
        return deserialize(config, translator, null);
    }
    
    @Nonnull
    public static ItemStack deserialize(@Nonnull final ConfigurationSection config, @Nonnull final Function<String, String> translator, @Nullable final Consumer<Exception> restart) {
        return edit(new ItemStack(XItemStack.DEFAULT_MATERIAL.parseMaterial()), config, translator, restart);
    }
    
    @Nonnull
    public static ItemStack deserialize(@Nonnull final Map<String, Object> serializedItem, @Nonnull final Function<String, String> translator) {
        Objects.requireNonNull(serializedItem, "serializedItem cannot be null.");
        Objects.requireNonNull(translator, "translator cannot be null.");
        return deserialize(mapToConfigSection(serializedItem), translator);
    }
    
    private static int toInt(final String str, final int defaultValue) {
        try {
            return Integer.parseInt(str);
        }
        catch (final NumberFormatException nfe) {
            return defaultValue;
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
    
    private static List<String> splitNewLine(final String str) {
        final int len = str.length();
        final List<String> list = new ArrayList<String>();
        int i = 0;
        int start = 0;
        boolean match = false;
        boolean lastMatch = false;
        while (i < len) {
            if (str.charAt(i) == '\n') {
                if (match) {
                    list.add(str.substring(start, i));
                    match = false;
                    lastMatch = true;
                }
                start = ++i;
            }
            else {
                lastMatch = false;
                match = true;
                ++i;
            }
        }
        if (match || lastMatch) {
            list.add(str.substring(start, i));
        }
        return list;
    }
    
    @Nonnull
    public static ItemStack edit(@Nonnull final ItemStack item, @Nonnull final ConfigurationSection config, @Nonnull final Function<String, String> translator, @Nullable final Consumer<Exception> restart) {
        Objects.requireNonNull(item, "Cannot operate on null ItemStack, considering using an AIR ItemStack instead");
        Objects.requireNonNull(config, "Cannot deserialize item to a null configuration section.");
        Objects.requireNonNull(translator, "Translator function cannot be null");
        final String materialName = config.getString("material");
        if (!Strings.isNullOrEmpty(materialName)) {
            final Optional<XMaterial> materialOpt = XMaterial.matchXMaterial(materialName);
            XMaterial material;
            if (materialOpt.isPresent()) {
                material = materialOpt.get();
            }
            else {
                final UnknownMaterialCondition unknownMaterialCondition = new UnknownMaterialCondition(materialName);
                if (restart == null) {
                    throw unknownMaterialCondition;
                }
                restart.accept(unknownMaterialCondition);
                if (!unknownMaterialCondition.hasSolution()) {
                    throw unknownMaterialCondition;
                }
                material = unknownMaterialCondition.solution;
            }
            if (!material.isSupported()) {
                final UnAcceptableMaterialCondition unsupportedMaterialCondition = new UnAcceptableMaterialCondition(material, UnAcceptableMaterialCondition.Reason.UNSUPPORTED);
                if (restart == null) {
                    throw unsupportedMaterialCondition;
                }
                restart.accept(unsupportedMaterialCondition);
                if (!unsupportedMaterialCondition.hasSolution()) {
                    throw unsupportedMaterialCondition;
                }
                material = unsupportedMaterialCondition.solution;
            }
            if (XTag.INVENTORY_NOT_DISPLAYABLE.isTagged(material)) {
                final UnAcceptableMaterialCondition unsupportedMaterialCondition = new UnAcceptableMaterialCondition(material, UnAcceptableMaterialCondition.Reason.NOT_DISPLAYABLE);
                if (restart == null) {
                    throw unsupportedMaterialCondition;
                }
                restart.accept(unsupportedMaterialCondition);
                if (!unsupportedMaterialCondition.hasSolution()) {
                    throw unsupportedMaterialCondition;
                }
                material = unsupportedMaterialCondition.solution;
            }
            material.setType(item);
        }
        final int amount = config.getInt("amount");
        if (amount > 1) {
            item.setAmount(amount);
        }
        final ItemMeta tempMeta = item.getItemMeta();
        ItemMeta meta;
        if (tempMeta == null) {
            meta = Bukkit.getItemFactory().getItemMeta(XMaterial.STONE.parseMaterial());
        }
        else {
            meta = tempMeta;
        }
        if (XMaterial.supports(13)) {
            if (meta instanceof Damageable) {
                final int damage = config.getInt("damage");
                if (damage > 0) {
                    ((Damageable)meta).setDamage(damage);
                }
            }
        }
        else {
            final int damage = config.getInt("damage");
            if (damage > 0) {
                item.setDurability((short)damage);
            }
        }
        BookMeta book = null;
        if (meta instanceof SkullMeta) {
            final String skull = config.getString("skull");
            if (skull != null) {
                SkullUtils.applySkin(meta, skull);
            }
        }
        else if (meta instanceof BannerMeta) {
            final BannerMeta banner = (BannerMeta)meta;
            final ConfigurationSection patterns = config.getConfigurationSection("patterns");
            if (patterns != null) {
                for (final String pattern : patterns.getKeys(false)) {
                    PatternType type = (PatternType)Enums.getIfPresent((Class)PatternType.class, pattern).orNull();
                    if (type == null) {
                        type = (PatternType)Enums.getIfPresent((Class)PatternType.class, pattern.toUpperCase(Locale.ENGLISH)).or((Object)PatternType.BASE);
                    }
                    final DyeColor color = (DyeColor)Enums.getIfPresent((Class)DyeColor.class, patterns.getString(pattern).toUpperCase(Locale.ENGLISH)).or((Object)DyeColor.WHITE);
                    banner.addPattern(new Pattern(color, type));
                }
            }
        }
        else if (meta instanceof LeatherArmorMeta) {
            final LeatherArmorMeta leather = (LeatherArmorMeta)meta;
            final String colorStr = config.getString("color");
            if (colorStr != null) {
                leather.setColor(parseColor(colorStr));
            }
        }
        else if (meta instanceof PotionMeta) {
            if (XMaterial.supports(9)) {
                final PotionMeta potion = (PotionMeta)meta;
                for (final String effects : config.getStringList("effects")) {
                    final XPotion.Effect effect = XPotion.parseEffect(effects);
                    if (effect.hasChance()) {
                        potion.addCustomEffect(effect.getEffect(), true);
                    }
                }
                final String baseType = config.getString("base-type");
                if (!Strings.isNullOrEmpty(baseType)) {
                    final double x;
                    XPotion.matchXPotion(baseType).ifPresent(x -> potion.setBasePotionType(x.getPotionType()));
                }
                if (XItemStack.SUPPORTS_POTION_COLOR && config.contains("color")) {
                    potion.setColor(Color.fromRGB(config.getInt("color")));
                }
            }
        }
        else if (meta instanceof BlockStateMeta) {
            final BlockStateMeta bsm = (BlockStateMeta)meta;
            final BlockState state = safeBlockState(bsm);
            if (state instanceof CreatureSpawner) {
                final CreatureSpawner spawner = (CreatureSpawner)state;
                final String spawnerStr = config.getString("spawner");
                if (!Strings.isNullOrEmpty(spawnerStr)) {
                    spawner.setSpawnedType((EntityType)Enums.getIfPresent((Class)EntityType.class, spawnerStr.toUpperCase(Locale.ENGLISH)).orNull());
                    spawner.update(true);
                    bsm.setBlockState((BlockState)spawner);
                }
            }
            else if (XMaterial.supports(11) && state instanceof ShulkerBox) {
                final ConfigurationSection shulkerSection = config.getConfigurationSection("contents");
                if (shulkerSection != null) {
                    final ShulkerBox box = (ShulkerBox)state;
                    for (final String key : shulkerSection.getKeys(false)) {
                        final ItemStack boxItem = deserialize(shulkerSection.getConfigurationSection(key));
                        final int slot = toInt(key, 0);
                        box.getInventory().setItem(slot, boxItem);
                    }
                    box.update(true);
                    bsm.setBlockState((BlockState)box);
                }
            }
            else if (state instanceof Banner) {
                final Banner banner2 = (Banner)state;
                final ConfigurationSection patterns2 = config.getConfigurationSection("patterns");
                if (!XMaterial.supports(14)) {
                    banner2.setBaseColor(DyeColor.WHITE);
                }
                if (patterns2 != null) {
                    for (final String pattern2 : patterns2.getKeys(false)) {
                        PatternType type2 = (PatternType)Enums.getIfPresent((Class)PatternType.class, pattern2).orNull();
                        if (type2 == null) {
                            type2 = (PatternType)Enums.getIfPresent((Class)PatternType.class, pattern2.toUpperCase(Locale.ENGLISH)).or((Object)PatternType.BASE);
                        }
                        final DyeColor color2 = (DyeColor)Enums.getIfPresent((Class)DyeColor.class, patterns2.getString(pattern2).toUpperCase(Locale.ENGLISH)).or((Object)DyeColor.WHITE);
                        banner2.addPattern(new Pattern(color2, type2));
                    }
                    banner2.update(true);
                    bsm.setBlockState((BlockState)banner2);
                }
            }
        }
        else if (meta instanceof FireworkMeta) {
            final FireworkMeta firework = (FireworkMeta)meta;
            firework.setPower(config.getInt("power"));
            final ConfigurationSection fireworkSection = config.getConfigurationSection("firework");
            if (fireworkSection != null) {
                final FireworkEffect.Builder builder = FireworkEffect.builder();
                for (final String fws : fireworkSection.getKeys(false)) {
                    final ConfigurationSection fw = config.getConfigurationSection("firework." + fws);
                    builder.flicker(fw.getBoolean("flicker"));
                    builder.trail(fw.getBoolean("trail"));
                    builder.with((FireworkEffect.Type)Enums.getIfPresent((Class)FireworkEffect.Type.class, fw.getString("type").toUpperCase(Locale.ENGLISH)).or((Object)FireworkEffect.Type.STAR));
                    final ConfigurationSection colorsSection = fw.getConfigurationSection("colors");
                    if (colorsSection != null) {
                        List<String> fwColors = colorsSection.getStringList("base");
                        List<Color> colors = new ArrayList<Color>(fwColors.size());
                        for (final String colorStr2 : fwColors) {
                            colors.add(parseColor(colorStr2));
                        }
                        builder.withColor((Iterable)colors);
                        fwColors = colorsSection.getStringList("fade");
                        colors = new ArrayList<Color>(fwColors.size());
                        for (final String colorStr2 : fwColors) {
                            colors.add(parseColor(colorStr2));
                        }
                        builder.withFade((Iterable)colors);
                    }
                    firework.addEffect(builder.build());
                }
            }
        }
        else if (meta instanceof BookMeta) {
            book = (BookMeta)meta;
            final ConfigurationSection bookInfo = config.getConfigurationSection("book");
            if (bookInfo != null) {
                book.setTitle(bookInfo.getString("title"));
                book.setAuthor(bookInfo.getString("author"));
                book.setPages(bookInfo.getStringList("pages"));
                if (XMaterial.supports(9)) {
                    final String generationValue = bookInfo.getString("generation");
                    if (generationValue != null) {
                        final BookMeta.Generation generation = (BookMeta.Generation)Enums.getIfPresent((Class)BookMeta.Generation.class, generationValue).orNull();
                        book.setGeneration(generation);
                    }
                }
            }
        }
        else if (meta instanceof MapMeta) {
            final MapMeta map = (MapMeta)meta;
            final ConfigurationSection mapSection = config.getConfigurationSection("map");
            if (mapSection != null) {
                map.setScaling(mapSection.getBoolean("scaling"));
                if (XMaterial.supports(11)) {
                    if (mapSection.isSet("location")) {
                        map.setLocationName(mapSection.getString("location"));
                    }
                    if (mapSection.isSet("color")) {
                        final Color color3 = parseColor(mapSection.getString("color"));
                        map.setColor(color3);
                    }
                }
                if (XMaterial.supports(14)) {
                    final ConfigurationSection view = mapSection.getConfigurationSection("view");
                    if (view != null) {
                        final World world = Bukkit.getWorld(view.getString("world"));
                        if (world != null) {
                            final MapView mapView = Bukkit.createMap(world);
                            mapView.setWorld(world);
                            mapView.setScale((MapView.Scale)Enums.getIfPresent((Class)MapView.Scale.class, view.getString("scale")).or((Object)MapView.Scale.NORMAL));
                            mapView.setLocked(view.getBoolean("locked"));
                            mapView.setTrackingPosition(view.getBoolean("tracking-position"));
                            mapView.setUnlimitedTracking(view.getBoolean("unlimited-tracking"));
                            final ConfigurationSection centerSection = view.getConfigurationSection("center");
                            if (centerSection != null) {
                                mapView.setCenterX(centerSection.getInt("x"));
                                mapView.setCenterZ(centerSection.getInt("z"));
                            }
                            map.setMapView(mapView);
                        }
                    }
                }
            }
        }
        else {
            if (XMaterial.supports(20) && meta instanceof ArmorMeta) {
                final ArmorMeta armorMeta = (ArmorMeta)meta;
                if (config.isSet("trim")) {
                    final ConfigurationSection trim = config.getConfigurationSection("trim");
                    final TrimMaterial trimMaterial = (TrimMaterial)Registry.TRIM_MATERIAL.get(NamespacedKey.fromString(trim.getString("material")));
                    final TrimPattern trimPattern = (TrimPattern)Registry.TRIM_PATTERN.get(NamespacedKey.fromString(trim.getString("pattern")));
                    armorMeta.setTrim(new ArmorTrim(trimMaterial, trimPattern));
                }
            }
            if (XMaterial.supports(17) && meta instanceof AxolotlBucketMeta) {
                final AxolotlBucketMeta bucket = (AxolotlBucketMeta)meta;
                final String variantStr = config.getString("color");
                if (variantStr != null) {
                    final Axolotl.Variant variant = (Axolotl.Variant)Enums.getIfPresent((Class)Axolotl.Variant.class, variantStr.toUpperCase(Locale.ENGLISH)).or((Object)Axolotl.Variant.BLUE);
                    bucket.setVariant(variant);
                }
            }
            if (XMaterial.supports(16) && meta instanceof CompassMeta) {
                final CompassMeta compass = (CompassMeta)meta;
                compass.setLodestoneTracked(config.getBoolean("tracked"));
                final ConfigurationSection lodestone = config.getConfigurationSection("lodestone");
                if (lodestone != null) {
                    final World world2 = Bukkit.getWorld(lodestone.getString("world"));
                    final double x = lodestone.getDouble("x");
                    final double y = lodestone.getDouble("y");
                    final double z = lodestone.getDouble("z");
                    compass.setLodestone(new Location(world2, x, y, z));
                }
            }
            if (XMaterial.supports(15) && meta instanceof SuspiciousStewMeta) {
                final SuspiciousStewMeta stew = (SuspiciousStewMeta)meta;
                for (final String effects : config.getStringList("effects")) {
                    final XPotion.Effect effect = XPotion.parseEffect(effects);
                    if (effect.hasChance()) {
                        stew.addCustomEffect(effect.getEffect(), true);
                    }
                }
            }
            if (XMaterial.supports(14)) {
                if (meta instanceof CrossbowMeta) {
                    final CrossbowMeta crossbow = (CrossbowMeta)meta;
                    final ConfigurationSection projectiles = config.getConfigurationSection("projectiles");
                    if (projectiles != null) {
                        for (final String projectile : projectiles.getKeys(false)) {
                            final ItemStack projectileItem = deserialize(config.getConfigurationSection("projectiles." + projectile));
                            crossbow.addChargedProjectile(projectileItem);
                        }
                    }
                }
                else if (meta instanceof TropicalFishBucketMeta) {
                    final TropicalFishBucketMeta tropical = (TropicalFishBucketMeta)meta;
                    final DyeColor color4 = (DyeColor)Enums.getIfPresent((Class)DyeColor.class, config.getString("color")).or((Object)DyeColor.WHITE);
                    final DyeColor patternColor = (DyeColor)Enums.getIfPresent((Class)DyeColor.class, config.getString("pattern-color")).or((Object)DyeColor.WHITE);
                    final TropicalFish.Pattern pattern3 = (TropicalFish.Pattern)Enums.getIfPresent((Class)TropicalFish.Pattern.class, config.getString("pattern")).or((Object)TropicalFish.Pattern.BETTY);
                    tropical.setBodyColor(color4);
                    tropical.setPatternColor(patternColor);
                    tropical.setPattern(pattern3);
                }
            }
            if (!XMaterial.supports(13)) {
                if (XMaterial.supports(11)) {
                    if (meta instanceof SpawnEggMeta) {
                        final String creatureName = config.getString("creature");
                        if (!Strings.isNullOrEmpty(creatureName)) {
                            final SpawnEggMeta spawnEgg = (SpawnEggMeta)meta;
                            final com.google.common.base.Optional<EntityType> creature = (com.google.common.base.Optional<EntityType>)Enums.getIfPresent((Class)EntityType.class, creatureName.toUpperCase(Locale.ENGLISH));
                            if (creature.isPresent()) {
                                spawnEgg.setSpawnedType((EntityType)creature.get());
                            }
                        }
                    }
                }
                else {
                    final MaterialData data = item.getData();
                    if (data instanceof SpawnEgg) {
                        final String creatureName2 = config.getString("creature");
                        if (!Strings.isNullOrEmpty(creatureName2)) {
                            final SpawnEgg spawnEgg2 = (SpawnEgg)data;
                            final com.google.common.base.Optional<EntityType> creature2 = (com.google.common.base.Optional<EntityType>)Enums.getIfPresent((Class)EntityType.class, creatureName2.toUpperCase(Locale.ENGLISH));
                            if (creature2.isPresent()) {
                                spawnEgg2.setSpawnedType((EntityType)creature2.get());
                            }
                            item.setData(data);
                        }
                    }
                }
            }
        }
        final String name = config.getString("name");
        if (!Strings.isNullOrEmpty(name)) {
            final String translated = translator.apply(name);
            meta.setDisplayName(translated);
        }
        else if (name != null && name.isEmpty()) {
            meta.setDisplayName(" ");
        }
        if (XMaterial.supports(11) && config.isSet("unbreakable")) {
            meta.setUnbreakable(config.getBoolean("unbreakable"));
        }
        if (XMaterial.supports(14)) {
            final int modelData = config.getInt("custom-model-data");
            if (modelData != 0) {
                meta.setCustomModelData(Integer.valueOf(modelData));
            }
        }
        if (config.isSet("lore")) {
            final List<String> lores = config.getStringList("lore");
            List<String> translatedLore;
            if (!lores.isEmpty()) {
                translatedLore = new ArrayList<String>(lores.size());
                for (final String lore : lores) {
                    if (lore.isEmpty()) {
                        translatedLore.add(" ");
                    }
                    else {
                        for (final String singleLore : splitNewLine(lore)) {
                            if (singleLore.isEmpty()) {
                                translatedLore.add(" ");
                            }
                            else {
                                translatedLore.add(translator.apply(singleLore));
                            }
                        }
                    }
                }
            }
            else {
                final String lore2 = config.getString("lore");
                translatedLore = new ArrayList<String>(10);
                if (!Strings.isNullOrEmpty(lore2)) {
                    for (final String singleLore2 : splitNewLine(lore2)) {
                        if (singleLore2.isEmpty()) {
                            translatedLore.add(" ");
                        }
                        else {
                            translatedLore.add(translator.apply(singleLore2));
                        }
                    }
                }
            }
            meta.setLore((List)translatedLore);
        }
        final ConfigurationSection enchants = config.getConfigurationSection("enchants");
        String ench = null;
        if (enchants != null) {
            final Iterator iterator13 = enchants.getKeys(false).iterator();
            while (iterator13.hasNext()) {
                ench = (String)iterator13.next();
                final Optional<XEnchantment> enchant = XEnchantment.matchXEnchantment(ench);
                enchant.ifPresent(xEnchantment -> meta.addEnchant(xEnchantment.getEnchant(), enchants.getInt(ench), true));
            }
        }
        else if (config.getBoolean("glow")) {
            meta.addEnchant(XEnchantment.UNBREAKING.getEnchant(), 1, false);
            meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        }
        final ConfigurationSection enchantment = config.getConfigurationSection("stored-enchants");
        if (enchantment != null) {
            for (final String ench2 : enchantment.getKeys(false)) {
                final Optional<XEnchantment> enchant2 = XEnchantment.matchXEnchantment(ench2);
                final EnchantmentStorageMeta book2 = (EnchantmentStorageMeta)meta;
                enchant2.ifPresent(xEnchantment -> book.addStoredEnchant(xEnchantment.getEnchant(), enchantment.getInt(ench), true));
            }
        }
        final List<String> flags = config.getStringList("flags");
        if (!flags.isEmpty()) {
            for (String flag : flags) {
                flag = flag.toUpperCase(Locale.ENGLISH);
                if (flag.equals("ALL")) {
                    meta.addItemFlags(XItemStack.ITEM_FLAGS);
                    break;
                }
                final ItemFlag itemFlag = (ItemFlag)Enums.getIfPresent((Class)ItemFlag.class, flag).orNull();
                if (itemFlag == null) {
                    continue;
                }
                meta.addItemFlags(new ItemFlag[] { itemFlag });
            }
        }
        else {
            final String allFlags = config.getString("flags");
            if (!Strings.isNullOrEmpty(allFlags) && allFlags.equalsIgnoreCase("ALL")) {
                meta.addItemFlags(XItemStack.ITEM_FLAGS);
            }
        }
        if (XMaterial.supports(13)) {
            final ConfigurationSection attributes = config.getConfigurationSection("attributes");
            if (attributes != null) {
                for (final String attribute : attributes.getKeys(false)) {
                    final Attribute attributeInst = (Attribute)Enums.getIfPresent((Class)Attribute.class, attribute.toUpperCase(Locale.ENGLISH)).orNull();
                    if (attributeInst == null) {
                        continue;
                    }
                    final ConfigurationSection section = attributes.getConfigurationSection(attribute);
                    if (section == null) {
                        continue;
                    }
                    final String attribId = section.getString("id");
                    final UUID id = (attribId != null) ? UUID.fromString(attribId) : UUID.randomUUID();
                    final EquipmentSlot slot2 = (section.getString("slot") != null) ? ((EquipmentSlot)Enums.getIfPresent((Class)EquipmentSlot.class, section.getString("slot")).or((Object)EquipmentSlot.HAND)) : null;
                    final AttributeModifier modifier = new AttributeModifier(id, section.getString("name"), section.getDouble("amount"), (AttributeModifier.Operation)Enums.getIfPresent((Class)AttributeModifier.Operation.class, section.getString("operation")).or((Object)AttributeModifier.Operation.ADD_NUMBER), slot2);
                    meta.addAttributeModifier(attributeInst, modifier);
                }
            }
        }
        item.setItemMeta(meta);
        return item;
    }
    
    @Nonnull
    private static ConfigurationSection mapToConfigSection(@Nonnull final Map<?, ?> map) {
        final ConfigurationSection config = (ConfigurationSection)new MemoryConfiguration();
        for (final Map.Entry<?, ?> entry : map.entrySet()) {
            final String key = entry.getKey().toString();
            Object value = entry.getValue();
            if (value == null) {
                continue;
            }
            if (value instanceof Map) {
                value = mapToConfigSection((Map<?, ?>)value);
            }
            config.set(key, value);
        }
        return config;
    }
    
    @Nonnull
    private static Map<String, Object> configSectionToMap(@Nonnull final ConfigurationSection config) {
        final Map<String, Object> map = new LinkedHashMap<String, Object>();
        for (final String key : config.getKeys(false)) {
            Object value = config.get(key);
            if (value == null) {
                continue;
            }
            if (value instanceof ConfigurationSection) {
                value = configSectionToMap((ConfigurationSection)value);
            }
            map.put(key, value);
        }
        return map;
    }
    
    @Nonnull
    public static Color parseColor(@Nullable final String str) {
        if (Strings.isNullOrEmpty(str)) {
            return Color.BLACK;
        }
        final List<String> rgb = split(str.replace(" ", ""), ',');
        if (rgb.size() < 3) {
            return Color.WHITE;
        }
        return Color.fromRGB(toInt(rgb.get(0), 0), toInt(rgb.get(1), 0), toInt(rgb.get(2), 0));
    }
    
    @Nonnull
    public static List<ItemStack> giveOrDrop(@Nonnull final Player player, @Nullable final ItemStack... items) {
        return giveOrDrop(player, false, items);
    }
    
    @Nonnull
    public static List<ItemStack> giveOrDrop(@Nonnull final Player player, final boolean split, @Nullable final ItemStack... items) {
        if (items == null || items.length == 0) {
            return new ArrayList<ItemStack>();
        }
        final List<ItemStack> leftOvers = addItems((Inventory)player.getInventory(), split, items);
        final World world = player.getWorld();
        final Location location = player.getLocation();
        for (final ItemStack drop : leftOvers) {
            world.dropItemNaturally(location, drop);
        }
        return leftOvers;
    }
    
    public static List<ItemStack> addItems(@Nonnull final Inventory inventory, final boolean split, @Nonnull final ItemStack... items) {
        return addItems(inventory, split, (Predicate<Integer>)null, items);
    }
    
    @Nonnull
    public static List<ItemStack> addItems(@Nonnull final Inventory inventory, final boolean split, @Nullable final Predicate<Integer> modifiableSlots, @Nonnull final ItemStack... items) {
        Objects.requireNonNull(inventory, "Cannot add items to null inventory");
        Objects.requireNonNull(items, "Cannot add null items to inventory");
        final List<ItemStack> leftOvers = new ArrayList<ItemStack>(items.length);
        final int invSize = inventory.getStorageContents().length;
        int lastEmpty = 0;
        for (final ItemStack item : items) {
            int lastPartial = 0;
            final int maxAmount = split ? item.getMaxStackSize() : inventory.getMaxStackSize();
            while (true) {
                final int firstPartial = (lastPartial >= invSize) ? -1 : firstPartial(inventory, item, lastPartial, modifiableSlots);
                if (firstPartial == -1) {
                    if (lastEmpty != -1) {
                        lastEmpty = firstEmpty(inventory, lastEmpty, modifiableSlots);
                    }
                    if (lastEmpty == -1) {
                        leftOvers.add(item);
                        break;
                    }
                    lastPartial = Integer.MAX_VALUE;
                    final int amount = item.getAmount();
                    if (amount <= maxAmount) {
                        inventory.setItem(lastEmpty, item);
                        break;
                    }
                    final ItemStack copy = item.clone();
                    copy.setAmount(maxAmount);
                    inventory.setItem(lastEmpty, copy);
                    item.setAmount(amount - maxAmount);
                    if (++lastEmpty != invSize) {
                        continue;
                    }
                    lastEmpty = -1;
                }
                else {
                    final ItemStack partialItem = inventory.getItem(firstPartial);
                    final int sum = item.getAmount() + partialItem.getAmount();
                    if (sum <= maxAmount) {
                        partialItem.setAmount(sum);
                        inventory.setItem(firstPartial, partialItem);
                        break;
                    }
                    partialItem.setAmount(maxAmount);
                    inventory.setItem(firstPartial, partialItem);
                    item.setAmount(sum - maxAmount);
                    lastPartial = firstPartial + 1;
                }
            }
        }
        return leftOvers;
    }
    
    public static int firstPartial(@Nonnull final Inventory inventory, @Nullable final ItemStack item, final int beginIndex) {
        return firstPartial(inventory, item, beginIndex, null);
    }
    
    public static int firstPartial(@Nonnull final Inventory inventory, @Nullable final ItemStack item, int beginIndex, @Nullable final Predicate<Integer> modifiableSlots) {
        if (item != null) {
            final ItemStack[] items = inventory.getStorageContents();
            final int invSize = items.length;
            if (beginIndex < 0 || beginIndex >= invSize) {
                throw new IndexOutOfBoundsException("Begin Index: " + beginIndex + ", Inventory storage content size: " + invSize);
            }
            while (beginIndex < invSize) {
                if (modifiableSlots == null || modifiableSlots.test(beginIndex)) {
                    final ItemStack cItem = items[beginIndex];
                    if (cItem != null && cItem.getAmount() < cItem.getMaxStackSize() && cItem.isSimilar(item)) {
                        return beginIndex;
                    }
                }
                ++beginIndex;
            }
        }
        return -1;
    }
    
    public static List<ItemStack> stack(@Nonnull final Collection<ItemStack> items) {
        return stack(items, ItemStack::isSimilar);
    }
    
    @Nonnull
    public static List<ItemStack> stack(@Nonnull final Collection<ItemStack> items, @Nonnull final BiPredicate<ItemStack, ItemStack> similarity) {
        Objects.requireNonNull(items, "Cannot stack null items");
        Objects.requireNonNull(similarity, "Similarity check cannot be null");
        final List<ItemStack> stacked = new ArrayList<ItemStack>(items.size());
        for (final ItemStack item : items) {
            if (item == null) {
                continue;
            }
            boolean add = true;
            for (final ItemStack stack : stacked) {
                if (similarity.test(item, stack)) {
                    stack.setAmount(stack.getAmount() + item.getAmount());
                    add = false;
                    break;
                }
            }
            if (!add) {
                continue;
            }
            stacked.add(item.clone());
        }
        return stacked;
    }
    
    public static int firstEmpty(@Nonnull final Inventory inventory, final int beginIndex) {
        return firstEmpty(inventory, beginIndex, null);
    }
    
    public static int firstEmpty(@Nonnull final Inventory inventory, int beginIndex, @Nullable final Predicate<Integer> modifiableSlots) {
        final ItemStack[] items = inventory.getStorageContents();
        final int invSize = items.length;
        if (beginIndex < 0 || beginIndex >= invSize) {
            throw new IndexOutOfBoundsException("Begin Index: " + beginIndex + ", Inventory storage content size: " + invSize);
        }
        while (beginIndex < invSize) {
            if (modifiableSlots == null || modifiableSlots.test(beginIndex)) {
                if (items[beginIndex] == null) {
                    return beginIndex;
                }
            }
            ++beginIndex;
        }
        return -1;
    }
    
    public static int firstPartialOrEmpty(@Nonnull final Inventory inventory, @Nullable final ItemStack item, int beginIndex) {
        if (item != null) {
            final ItemStack[] items = inventory.getStorageContents();
            final int len = items.length;
            if (beginIndex < 0 || beginIndex >= len) {
                throw new IndexOutOfBoundsException("Begin Index: " + beginIndex + ", Size: " + len);
            }
            while (beginIndex < len) {
                final ItemStack cItem = items[beginIndex];
                if (cItem == null || (cItem.getAmount() < cItem.getMaxStackSize() && cItem.isSimilar(item))) {
                    return beginIndex;
                }
                ++beginIndex;
            }
        }
        return -1;
    }
    
    static {
        ITEM_FLAGS = ItemFlag.values();
        DEFAULT_MATERIAL = XMaterial.NETHER_PORTAL;
        boolean supportsPotionColor = false;
        try {
            Class.forName("org.bukkit.inventory.meta.PotionMeta").getMethod("setColor", Color.class);
            supportsPotionColor = true;
        }
        catch (final Throwable t) {}
        SUPPORTS_POTION_COLOR = supportsPotionColor;
    }
    
    public static class MaterialCondition extends RuntimeException
    {
        protected XMaterial solution;
        
        public MaterialCondition(final String message) {
            super(message);
        }
        
        public void setSolution(final XMaterial solution) {
            this.solution = solution;
        }
        
        public boolean hasSolution() {
            return this.solution != null;
        }
    }
    
    public static final class UnknownMaterialCondition extends MaterialCondition
    {
        private final String material;
        
        public UnknownMaterialCondition(final String material) {
            super("Unknown material: " + material);
            this.material = material;
        }
        
        public String getMaterial() {
            return this.material;
        }
    }
    
    public static final class UnAcceptableMaterialCondition extends MaterialCondition
    {
        private final XMaterial material;
        private final Reason reason;
        
        public UnAcceptableMaterialCondition(final XMaterial material, final Reason reason) {
            super("Unacceptable material: " + material.name() + " (" + reason.name() + ')');
            this.material = material;
            this.reason = reason;
        }
        
        public Reason getReason() {
            return this.reason;
        }
        
        public XMaterial getMaterial() {
            return this.material;
        }
        
        public enum Reason
        {
            UNSUPPORTED, 
            NOT_DISPLAYABLE;
        }
    }
}
