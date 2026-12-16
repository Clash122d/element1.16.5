// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.menu;

import com.google.common.collect.ImmutableMap;
import com.extendedclip.deluxemenus.hooks.ItemHook;
import java.util.function.Predicate;
import com.extendedclip.deluxemenus.config.DeluxeMenusConfig;
import org.bukkit.potion.PotionData;
import org.bukkit.potion.PotionType;
import java.util.Optional;
import java.util.Iterator;
import org.bukkit.entity.Player;
import com.extendedclip.deluxemenus.nbt.NbtProvider;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.FireworkEffect;
import org.bukkit.inventory.meta.FireworkEffectMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Arrays;
import java.util.Objects;
import com.extendedclip.deluxemenus.utils.StringUtils;
import com.extendedclip.deluxemenus.utils.VersionHelper;
import org.bukkit.Color;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.block.BlockState;
import org.bukkit.block.Banner;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.BannerMeta;
import java.util.logging.Level;
import com.extendedclip.deluxemenus.utils.DebugLevel;
import org.bukkit.Material;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.DeluxeMenus;
import com.extendedclip.deluxemenus.requirement.RequirementList;
import com.extendedclip.deluxemenus.action.ClickHandler;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.block.banner.Pattern;
import org.bukkit.potion.PotionEffect;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.DyeColor;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import java.util.function.Function;
import java.util.Map;

public class MenuItem implements Cloneable
{
    private static final Map<String, Function<PlayerInventory, ItemStack>> INVENTORY_ITEM_ACCESSORS;
    private String configMaterial;
    private short configData;
    private int configAmount;
    private String customModelData;
    private String configDynamicAmount;
    private String configDisplayName;
    private List<String> configLore;
    private DyeColor configBaseColor;
    private HeadType headType;
    private String placeholderData;
    private String rgb;
    private Map<Enchantment, Integer> enchantments;
    private List<PotionEffect> potionEffects;
    private List<Pattern> bannerMeta;
    private List<ItemFlag> itemFlags;
    private boolean unbreakable;
    private boolean hideAttributes;
    private boolean hideEnchants;
    private boolean hidePotionEffects;
    private boolean hideUnbreakable;
    private String lowercaseConfigMaterial;
    private boolean displayNameHasPlaceholders;
    private boolean loreHasPlaceholders;
    private String nbtString;
    private String nbtInt;
    private List<String> nbtStrings;
    private List<String> nbtInts;
    private int slot;
    private int priority;
    private boolean updatePlaceholders;
    private ClickHandler clickHandler;
    private ClickHandler leftClickHandler;
    private ClickHandler rightClickHandler;
    private ClickHandler shiftLeftClickHandler;
    private ClickHandler shiftRightClickHandler;
    private ClickHandler middleClickHandler;
    private RequirementList viewRequirements;
    private RequirementList clickRequirements;
    private RequirementList leftClickRequirements;
    private RequirementList rightClickRequirements;
    private RequirementList shiftLeftClickRequirements;
    private RequirementList shiftRightClickRequirements;
    private RequirementList middleClickRequirements;
    
    public MenuItem() {
        this.configDynamicAmount = null;
    }
    
    public MenuItem clone() {
        try {
            return (MenuItem)super.clone();
        }
        catch (final CloneNotSupportedException exception) {
            DeluxeMenus.printStacktrace("Something went wrong while trying to clone menu item.", exception);
            return new MenuItem();
        }
    }
    
    public ItemStack getItemStack(@NotNull final MenuHolder holder) {
        final Player viewer = holder.getViewer();
        ItemStack itemStack = null;
        int amount = 1;
        if (this.isPlaceholderMaterial(this.lowercaseConfigMaterial)) {
            this.configMaterial = holder.setPlaceholders(this.configMaterial.substring("placeholder-".length()));
            this.lowercaseConfigMaterial = this.configMaterial.toLowerCase(Locale.ENGLISH);
        }
        if (this.isPlayerItem(this.lowercaseConfigMaterial)) {
            final ItemStack playerItem = MenuItem.INVENTORY_ITEM_ACCESSORS.get(this.lowercaseConfigMaterial).apply(viewer.getInventory());
            if (playerItem == null) {
                return new ItemStack(Material.STONE, amount);
            }
            itemStack = playerItem.clone();
            amount = playerItem.getAmount();
        }
        final int temporaryAmount = amount;
        if (this.isHeadItem(this.lowercaseConfigMaterial)) {
            itemStack = this.getItemFromHook(this.headType.getHookName(), holder.setPlaceholders(this.configMaterial.substring(this.headType.getPrefix().length()))).orElseGet(() -> DeluxeMenus.getInstance().getHead().clone());
        }
        else if (this.isItemsAdderItem(this.lowercaseConfigMaterial)) {
            itemStack = this.getItemFromHook("itemsadder", holder.setPlaceholders(this.configMaterial.substring("itemsadder-".length()))).orElseGet(() -> new ItemStack(Material.STONE, temporaryAmount));
        }
        else if (this.isOraxenItem(this.lowercaseConfigMaterial)) {
            itemStack = this.getItemFromHook("oraxen", holder.setPlaceholders(this.configMaterial.substring("oraxen-".length()))).orElseGet(() -> new ItemStack(Material.STONE, temporaryAmount));
        }
        else if (this.isWaterBottle(this.lowercaseConfigMaterial)) {
            itemStack = this.createWaterBottle(amount);
        }
        else if (itemStack == null) {
            final Material material = Material.getMaterial(this.configMaterial.toUpperCase(Locale.ROOT));
            if (material == null) {
                DeluxeMenus.debug(DebugLevel.HIGHEST, Level.WARNING, "Material: " + this.configMaterial + " is not valid! Setting to Stone.");
                itemStack = new ItemStack(Material.STONE, amount);
            }
            else {
                itemStack = new ItemStack(material, amount);
            }
        }
        if (this.isBanner(itemStack.getType())) {
            final BannerMeta meta = (BannerMeta)itemStack.getItemMeta();
            if (meta != null) {
                if (this.configBaseColor != null) {
                    meta.setBaseColor(this.configBaseColor);
                }
                if (this.bannerMeta != null) {
                    meta.setPatterns((List)this.bannerMeta);
                }
                itemStack.setItemMeta((ItemMeta)meta);
            }
        }
        if (this.isShield(itemStack.getType())) {
            final BlockStateMeta blockStateMeta = (BlockStateMeta)itemStack.getItemMeta();
            if (blockStateMeta != null) {
                final Banner banner = (Banner)blockStateMeta.getBlockState();
                if (this.configBaseColor != null) {
                    banner.setBaseColor(this.configBaseColor);
                    banner.update();
                    blockStateMeta.setBlockState((BlockState)banner);
                }
                if (this.bannerMeta != null) {
                    banner.setPatterns((List)this.bannerMeta);
                    banner.update();
                    blockStateMeta.setBlockState((BlockState)banner);
                }
                itemStack.setItemMeta((ItemMeta)blockStateMeta);
            }
        }
        if (this.isPotion(itemStack.getType())) {
            final PotionMeta meta2 = (PotionMeta)itemStack.getItemMeta();
            if (meta2 != null) {
                if (this.rgb != null) {
                    final String rgbString = holder.setPlaceholders(this.rgb);
                    final String[] parts = rgbString.split(",");
                    try {
                        meta2.setColor(Color.fromRGB(Integer.parseInt(parts[0].trim()), Integer.parseInt(parts[1].trim()), Integer.parseInt(parts[2].trim())));
                    }
                    catch (final Exception ex) {}
                }
                if (this.potionEffects != null && !this.potionEffects.isEmpty()) {
                    for (final PotionEffect effect : this.potionEffects) {
                        meta2.addCustomEffect(effect, true);
                    }
                }
                itemStack.setItemMeta((ItemMeta)meta2);
            }
        }
        if (itemStack.getType() == Material.AIR) {
            return itemStack;
        }
        if (this.placeholderData != null) {
            try {
                this.configData = Short.parseShort(holder.setPlaceholders(this.placeholderData));
            }
            catch (final Exception exception) {
                DeluxeMenus.printStacktrace("Invalid placeholder data found: " + holder.setPlaceholders(this.placeholderData), (Throwable)exception);
            }
        }
        if (this.configData > 0) {
            itemStack.setDurability(this.configData);
        }
        if (this.configAmount != -1) {
            amount = this.configAmount;
        }
        if (this.configDynamicAmount != null) {
            try {
                final int dynamicAmount = (int)Double.parseDouble(holder.setPlaceholders(this.configDynamicAmount));
                amount = Math.max(dynamicAmount, 1);
            }
            catch (final NumberFormatException ex2) {}
        }
        if (amount > 64) {
            amount = 64;
        }
        itemStack.setAmount(amount);
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return itemStack;
        }
        if (this.customModelData != null && VersionHelper.IS_CUSTOM_MODEL_DATA) {
            try {
                final int modelData = Integer.parseInt(holder.setPlaceholders(this.customModelData));
                if (modelData > 0) {
                    itemMeta.setCustomModelData(Integer.valueOf(modelData));
                }
            }
            catch (final Exception ex3) {}
        }
        if (this.configDisplayName != null) {
            final String displayName = holder.setPlaceholders(this.configDisplayName);
            itemMeta.setDisplayName(StringUtils.color(displayName));
        }
        if (this.configLore != null) {
            final Stream<Object> stream = this.configLore.stream();
            Objects.requireNonNull(holder);
            final List<String> lore = stream.map((Function<? super Object, ?>)holder::setPlaceholders).map((Function<? super Object, ?>)StringUtils::color).map(line -> line.split("\n")).flatMap((Function<? super Object, ? extends Stream<?>>)Arrays::stream).map(line -> line.split("\\\\n")).flatMap((Function<? super Object, ? extends Stream<?>>)Arrays::stream).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            itemMeta.setLore((List)lore);
        }
        if (this.itemFlags != null && !this.itemFlags.isEmpty()) {
            for (final ItemFlag flag : this.itemFlags) {
                itemMeta.addItemFlags(new ItemFlag[] { flag });
            }
        }
        if (this.hideAttributes) {
            itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
        }
        if (this.hideEnchants) {
            itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        }
        if (this.hidePotionEffects) {
            itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_POTION_EFFECTS });
        }
        if (this.unbreakable) {
            itemMeta.setUnbreakable(true);
        }
        if (this.hideUnbreakable) {
            itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_UNBREAKABLE });
        }
        if (itemMeta instanceof LeatherArmorMeta && this.rgb != null) {
            final String rgbString = holder.setPlaceholders(this.rgb);
            final String[] parts = rgbString.split(",");
            final LeatherArmorMeta leatherArmorMeta = (LeatherArmorMeta)itemMeta;
            try {
                leatherArmorMeta.setColor(Color.fromRGB(Integer.parseInt(parts[0].trim()), Integer.parseInt(parts[1].trim()), Integer.parseInt(parts[2].trim())));
                itemStack.setItemMeta((ItemMeta)leatherArmorMeta);
            }
            catch (final Exception exception2) {
                DeluxeMenus.printStacktrace("Invalid rgb colors found for leather armor: " + parts[0].trim() + ", " + parts[1].trim() + ", " + parts[2].trim(), (Throwable)exception2);
            }
        }
        else if (itemMeta instanceof FireworkEffectMeta && this.rgb != null) {
            final String rgbString = holder.setPlaceholders(this.rgb);
            final String[] parts = rgbString.split(",");
            final FireworkEffectMeta fireworkEffectMeta = (FireworkEffectMeta)itemMeta;
            try {
                fireworkEffectMeta.setEffect(FireworkEffect.builder().withColor(Color.fromRGB(Integer.parseInt(parts[0].trim()), Integer.parseInt(parts[1].trim()), Integer.parseInt(parts[2].trim()))).build());
                itemStack.setItemMeta((ItemMeta)fireworkEffectMeta);
            }
            catch (final Exception exception2) {
                DeluxeMenus.printStacktrace("Invalid rgb colors found for firework or firework star: " + parts[0].trim() + ", " + parts[1].trim() + ", " + parts[2].trim(), (Throwable)exception2);
            }
        }
        else if (itemMeta instanceof EnchantmentStorageMeta && this.enchantments != null) {
            final EnchantmentStorageMeta enchantmentStorageMeta = (EnchantmentStorageMeta)itemMeta;
            for (Map.Entry<Enchantment, Integer> entry : this.enchantments.entrySet()) {
                final boolean result = enchantmentStorageMeta.addStoredEnchant((Enchantment)entry.getKey(), (int)entry.getValue(), true);
                if (!result) {
                    DeluxeMenus.debug(DebugLevel.HIGHEST, Level.INFO, "Failed to add enchantment " + entry.getKey().getName() + " to item " + itemStack.getType());
                }
            }
            itemStack.setItemMeta((ItemMeta)enchantmentStorageMeta);
        }
        else {
            itemStack.setItemMeta(itemMeta);
        }
        if (!(itemMeta instanceof EnchantmentStorageMeta) && this.enchantments != null) {
            itemStack.addUnsafeEnchantments((Map)this.enchantments);
        }
        if (NbtProvider.isAvailable()) {
            if (this.nbtString != null) {
                final String tag = holder.setPlaceholders(this.nbtString);
                if (tag.contains(":")) {
                    final String[] parts = tag.split(":", 2);
                    itemStack = NbtProvider.setString(itemStack, parts[0], parts[1]);
                }
            }
            if (this.nbtInt != null) {
                final String tag = holder.setPlaceholders(this.nbtInt);
                if (tag.contains(":")) {
                    final String[] parts = tag.split(":");
                    itemStack = NbtProvider.setInt(itemStack, parts[0], Integer.parseInt(parts[1]));
                }
            }
            for (final String nbtTag : this.nbtStrings) {
                final String tag2 = holder.setPlaceholders(nbtTag);
                if (tag2.contains(":")) {
                    final String[] parts2 = tag2.split(":", 2);
                    itemStack = NbtProvider.setString(itemStack, parts2[0], parts2[1]);
                }
            }
            for (final String nbtTag : this.nbtInts) {
                final String tag2 = holder.setPlaceholders(nbtTag);
                if (tag2.contains(":")) {
                    final String[] parts2 = tag2.split(":");
                    itemStack = NbtProvider.setInt(itemStack, parts2[0], Integer.parseInt(parts2[1]));
                }
            }
        }
        return itemStack;
    }
    
    private boolean isPlaceholderMaterial(@NotNull final String material) {
        return material.startsWith("placeholder-");
    }
    
    private boolean isPlayerItem(@NotNull final String material) {
        return MenuItem.INVENTORY_ITEM_ACCESSORS.containsKey(material);
    }
    
    private boolean isHeadItem(@NotNull final String material) {
        final Optional<HeadType> headType = HeadType.parseHeadType(material);
        headType.ifPresent(type -> this.headType = type);
        return headType.isPresent();
    }
    
    private boolean isItemsAdderItem(@NotNull final String material) {
        return material.startsWith("itemsadder-");
    }
    
    private boolean isOraxenItem(@NotNull final String material) {
        return material.startsWith("oraxen-");
    }
    
    private boolean isWaterBottle(@NotNull final String material) {
        return material.equalsIgnoreCase("water_bottle");
    }
    
    private boolean isBanner(@NotNull final Material material) {
        return material.name().endsWith("_BANNER");
    }
    
    private boolean isShield(@NotNull final Material material) {
        return material == Material.SHIELD;
    }
    
    private boolean isPotion(@NotNull final Material material) {
        return material == Material.POTION || material == Material.SPLASH_POTION || material == Material.LINGERING_POTION;
    }
    
    @NotNull
    private ItemStack createWaterBottle(final int amount) {
        final ItemStack itemStack = new ItemStack(Material.POTION, amount);
        final PotionMeta itemMeta = (PotionMeta)itemStack.getItemMeta();
        if (itemMeta != null) {
            final PotionData potionData = new PotionData(PotionType.WATER);
            itemMeta.setBasePotionData(potionData);
            itemStack.setItemMeta((ItemMeta)itemMeta);
        }
        return itemStack;
    }
    
    @NotNull
    private Optional<ItemStack> getItemFromHook(final String hookName, final String... args) {
        return DeluxeMenus.getInstance().getItemHook(hookName).map(itemHook -> itemHook.getItem(args));
    }
    
    public ClickHandler getClickHandler() {
        return this.clickHandler;
    }
    
    public void setClickHandler(final ClickHandler clickHandler) {
        this.clickHandler = clickHandler;
    }
    
    public RequirementList getClickRequirements() {
        return this.clickRequirements;
    }
    
    public void setClickRequirements(final RequirementList clickRequirements) {
        this.clickRequirements = clickRequirements;
    }
    
    public void setPotionEffects(final List<PotionEffect> potionEffects) {
        this.potionEffects = potionEffects;
    }
    
    public String getCustomModelData() {
        return this.customModelData;
    }
    
    public void setCustomModelData(final String customModelData) {
        this.customModelData = customModelData;
    }
    
    public DyeColor getConfigBaseColor() {
        return this.configBaseColor;
    }
    
    public void setConfigBaseColor(final DyeColor configBaseColor) {
        this.configBaseColor = configBaseColor;
    }
    
    @NotNull
    public String getConfigMaterial() {
        return this.configMaterial;
    }
    
    public void setConfigMaterial(@NotNull final String configMaterial) {
        this.configMaterial = configMaterial;
        this.lowercaseConfigMaterial = configMaterial.toLowerCase(Locale.ROOT);
    }
    
    public short getConfigData() {
        return this.configData;
    }
    
    public void setConfigData(final Short configData) {
        this.configData = configData;
    }
    
    public int getConfigAmount() {
        return this.configAmount;
    }
    
    public void setConfigAmount(final int configAmount) {
        this.configAmount = configAmount;
    }
    
    public String getConfigDisplayName() {
        return this.configDisplayName;
    }
    
    public void setConfigDisplayName(final String configDisplayName) {
        this.configDisplayName = configDisplayName;
        if (this.configDisplayName != null) {
            this.displayNameHasPlaceholders = DeluxeMenusConfig.containsPlaceholders(this.configDisplayName);
        }
    }
    
    public List<String> getConfigLore() {
        return this.configLore;
    }
    
    public void setConfigLore(final List<String> configLore) {
        this.configLore = configLore;
        if (this.configLore != null) {
            this.loreHasPlaceholders = configLore.stream().anyMatch((Predicate<? super Object>)DeluxeMenusConfig::containsPlaceholders);
        }
    }
    
    public ClickHandler getLeftClickHandler() {
        return this.leftClickHandler;
    }
    
    public void setLeftClickHandler(final ClickHandler clickHandler) {
        this.leftClickHandler = clickHandler;
    }
    
    public ClickHandler getRightClickHandler() {
        return this.rightClickHandler;
    }
    
    public void setRightClickHandler(final ClickHandler clickHandler) {
        this.rightClickHandler = clickHandler;
    }
    
    public int getSlot() {
        return this.slot;
    }
    
    public void setSlot(final int slot) {
        this.slot = slot;
    }
    
    public int getPriority() {
        return this.priority;
    }
    
    public void setPriority(final int priority) {
        this.priority = priority;
    }
    
    public boolean hasViewRequirement() {
        return this.viewRequirements != null && this.viewRequirements.getRequirements() != null;
    }
    
    public RequirementList getViewRequirements() {
        return this.viewRequirements;
    }
    
    public void setViewRequirements(final RequirementList r) {
        this.viewRequirements = r;
    }
    
    public boolean displayNameHasPlaceholders() {
        return this.displayNameHasPlaceholders;
    }
    
    public boolean loreHasPlaceholders() {
        return this.loreHasPlaceholders;
    }
    
    public boolean updatePlaceholders() {
        return this.updatePlaceholders;
    }
    
    public void setUpdatePlaceholders(final boolean updatePlaceholders) {
        this.updatePlaceholders = updatePlaceholders;
    }
    
    public boolean hideAttributes() {
        return this.hideAttributes;
    }
    
    public void setHideAttributes(final boolean hide) {
        this.hideAttributes = hide;
    }
    
    public List<ItemFlag> itemFlags() {
        return this.itemFlags;
    }
    
    public void setItemFlags(final List<ItemFlag> flags) {
        this.itemFlags = flags;
    }
    
    public boolean hideEnchants() {
        return this.hideEnchants;
    }
    
    public void setHideEnchants(final boolean hideEnchants) {
        this.hideEnchants = hideEnchants;
    }
    
    public boolean hidePotionEffects() {
        return this.hidePotionEffects;
    }
    
    public void setHidePotionEffects(final boolean hidePotionEffects) {
        this.hidePotionEffects = hidePotionEffects;
    }
    
    public void setEnchantments(final Map<Enchantment, Integer> enchantments) {
        this.enchantments = enchantments;
    }
    
    public RequirementList getLeftClickRequirements() {
        return this.leftClickRequirements;
    }
    
    public void setLeftClickRequirements(final RequirementList leftClickRequirements) {
        this.leftClickRequirements = leftClickRequirements;
    }
    
    public RequirementList getRightClickRequirements() {
        return this.rightClickRequirements;
    }
    
    public void setRightClickRequirements(final RequirementList rightClickRequirements) {
        this.rightClickRequirements = rightClickRequirements;
    }
    
    public List<Pattern> getBannerMeta() {
        return this.bannerMeta;
    }
    
    public void setBannerMeta(final List<Pattern> bannerMeta) {
        this.bannerMeta = bannerMeta;
    }
    
    public String getConfigDynamicAmount() {
        return this.configDynamicAmount;
    }
    
    public void setConfigDynamicAmount(final String configDynamicAmount) {
        this.configDynamicAmount = configDynamicAmount;
    }
    
    public boolean hideUnbreakable() {
        return this.hideUnbreakable;
    }
    
    public void setHideUnbreakable(final boolean b) {
        this.hideUnbreakable = b;
    }
    
    public String getRGB() {
        return this.rgb;
    }
    
    public void setRGB(final String rgb) {
        this.rgb = rgb;
    }
    
    public boolean isUnbreakable() {
        return this.unbreakable;
    }
    
    public void setUnbreakable(final boolean unbreakable) {
        this.unbreakable = unbreakable;
    }
    
    public String getPlaceholderData() {
        return this.placeholderData;
    }
    
    public void setPlaceholderData(final String placeholderData) {
        this.placeholderData = placeholderData;
    }
    
    public ClickHandler getShiftLeftClickHandler() {
        return this.shiftLeftClickHandler;
    }
    
    public void setShiftLeftClickHandler(final ClickHandler shiftLeftClickHandler) {
        this.shiftLeftClickHandler = shiftLeftClickHandler;
    }
    
    public ClickHandler getShiftRightClickHandler() {
        return this.shiftRightClickHandler;
    }
    
    public void setShiftRightClickHandler(final ClickHandler shiftRightClickHandler) {
        this.shiftRightClickHandler = shiftRightClickHandler;
    }
    
    public RequirementList getShiftLeftClickRequirements() {
        return this.shiftLeftClickRequirements;
    }
    
    public void setShiftLeftClickRequirements(final RequirementList shiftLeftClickRequirements) {
        this.shiftLeftClickRequirements = shiftLeftClickRequirements;
    }
    
    public RequirementList getShiftRightClickRequirements() {
        return this.shiftRightClickRequirements;
    }
    
    public void setShiftRightClickRequirements(final RequirementList shiftRightClickRequirements) {
        this.shiftRightClickRequirements = shiftRightClickRequirements;
    }
    
    public ClickHandler getMiddleClickHandler() {
        return this.middleClickHandler;
    }
    
    public void setMiddleClickHandler(final ClickHandler middleClickHandler) {
        this.middleClickHandler = middleClickHandler;
    }
    
    public RequirementList getMiddleClickRequirements() {
        return this.middleClickRequirements;
    }
    
    public void setMiddleClickRequirements(final RequirementList middleClickRequirements) {
        this.middleClickRequirements = middleClickRequirements;
    }
    
    public String getNbtString() {
        return this.nbtString;
    }
    
    public void setNbtString(final String nbtString) {
        this.nbtString = nbtString;
    }
    
    public String getNbtInt() {
        return this.nbtInt;
    }
    
    public void setNbtInt(final String nbtInt) {
        this.nbtInt = nbtInt;
    }
    
    public List<String> getNbtStrings() {
        return this.nbtStrings;
    }
    
    public void setNbtStrings(final List<String> nbtStrings) {
        this.nbtStrings = nbtStrings;
    }
    
    public List<String> getNbtInts() {
        return this.nbtInts;
    }
    
    public void setNbtInts(final List<String> nbtInts) {
        this.nbtInts = nbtInts;
    }
    
    static {
        INVENTORY_ITEM_ACCESSORS = (Map)ImmutableMap.builder().put((Object)"main_hand", (Object)PlayerInventory::getItemInMainHand).put((Object)"off_hand", (Object)PlayerInventory::getItemInOffHand).put((Object)"armor_helmet", (Object)PlayerInventory::getHelmet).put((Object)"armor_chestplate", (Object)PlayerInventory::getChestplate).put((Object)"armor_leggings", (Object)PlayerInventory::getLeggings).put((Object)"armor_boots", (Object)PlayerInventory::getBoots).build();
    }
}
