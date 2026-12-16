// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu;

import java.util.Objects;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.Component;
import java.util.function.Supplier;
import java.util.Collection;
import org.bukkit.persistence.PersistentDataType;
import org.by1337.bmenu.BMenuApi;
import org.bukkit.Material;
import java.util.Locale;
import org.by1337.bmenu.basehead.BaseHeadHook;
import org.by1337.blib.chat.placeholder.MultiPlaceholder;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.chat.Placeholderable;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import org.by1337.bmenu.menu.util.EnchantmentBuilder;
import org.bukkit.Color;
import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.ItemFlag;
import org.by1337.bmenu.menu.requirement.Requirements;
import org.by1337.bmenu.menu.click.IClick;
import org.by1337.bmenu.menu.click.ClickType;
import java.util.Map;
import java.util.List;
import org.bukkit.NamespacedKey;

public class MenuItemBuilder implements Comparable<MenuItemBuilder>
{
    public static final NamespacedKey MENU_ITEM_KEY;
    private int[] slots;
    private List<String> lore;
    private final String name;
    private Map<ClickType, IClick> clicks;
    private int amount;
    private String material;
    private Requirements viewRequirement;
    private Requirements anyClickRequirement;
    private int modelData;
    private List<ItemFlag> itemFlags;
    private List<PotionEffect> potionEffects;
    private Color color;
    private int priority;
    private List<EnchantmentBuilder> enchantments;
    private boolean hideEnchantments;
    private boolean hideAttributes;
    private boolean hideEffects;
    private boolean hideUnbreakable;
    private boolean unbreakable;
    
    public MenuItemBuilder(final int[] slots, final List<String> lore, @Nullable final String name, final Map<ClickType, IClick> clicks, final int amount, final String material, final Requirements anyClickRequirement) {
        this.viewRequirement = null;
        this.anyClickRequirement = null;
        this.modelData = 0;
        this.itemFlags = new ArrayList<ItemFlag>();
        this.potionEffects = new ArrayList<PotionEffect>();
        this.color = null;
        this.priority = 0;
        this.enchantments = new ArrayList<EnchantmentBuilder>();
        this.hideEnchantments = false;
        this.hideAttributes = false;
        this.hideEffects = false;
        this.hideUnbreakable = false;
        this.unbreakable = false;
        this.anyClickRequirement = anyClickRequirement;
        this.slots = slots;
        this.lore = lore;
        this.name = name;
        this.clicks = clicks;
        this.amount = amount;
        this.material = material;
    }
    
    public MenuItem build(final Menu menu) {
        return this.build(menu, null, new Placeholderable[0]);
    }
    
    public MenuItem build(final Menu menu, @Nullable ItemStack itemStack, final Placeholderable... placeholderables) {
        final MultiPlaceholder placeholder = new MultiPlaceholder(placeholderables);
        placeholder.add((Placeholderable)menu);
        if (this.viewRequirement != null && !this.viewRequirement.check((Placeholderable)placeholder, menu.viewer)) {
            menu.runCommands((List<String>)this.viewRequirement.getDenyCommands());
            return null;
        }
        if (itemStack == null) {
            final String tmpMaterial = placeholder.replace(this.material);
            if (tmpMaterial.startsWith("basehead-")) {
                itemStack = BaseHeadHook.getItem(tmpMaterial);
            }
            else {
                itemStack = new ItemStack(Material.valueOf(menu.replace(tmpMaterial).toUpperCase(Locale.ENGLISH)));
            }
        }
        else {
            itemStack = itemStack.clone();
        }
        ItemMeta im = itemStack.getItemMeta();
        if (im == null) {
            BMenuApi.getMessage().error(new Throwable("ItemMeta is null! " + String.valueOf(itemStack.getType())));
            itemStack = new ItemStack(Material.JIGSAW);
            im = itemStack.getItemMeta();
        }
        im.getPersistentDataContainer().set(MenuItemBuilder.MENU_ITEM_KEY, PersistentDataType.INTEGER, (Object)1);
        final List<Component> lore = new ArrayList<Component>(this.getOrDefault(im.lore(), (Supplier<List>)ArrayList::new));
        for (final String s : this.lore) {
            final String s2 = placeholder.replace(s);
            if (s2.contains("\n")) {
                for (final String string : s2.split("\n")) {
                    lore.add(BMenuApi.getMessage().componentBuilder(string).decoration(TextDecoration.ITALIC, false));
                }
            }
            else {
                lore.add(BMenuApi.getMessage().componentBuilder(s2).decoration(TextDecoration.ITALIC, false));
            }
        }
        im.lore((List)lore);
        if (this.name != null) {
            im.displayName(BMenuApi.getMessage().componentBuilder(placeholder.replace(this.name)).decoration(TextDecoration.ITALIC, false));
        }
        for (final ItemFlag itemFlag : this.itemFlags) {
            im.addItemFlags(new ItemFlag[] { itemFlag });
        }
        for (final PotionEffect potionEffect : this.potionEffects) {
            ((PotionMeta)im).addCustomEffect(potionEffect, true);
        }
        if (this.color != null) {
            ((PotionMeta)im).setColor(this.color);
        }
        for (final EnchantmentBuilder enchantmentBuilder : this.enchantments) {
            im.addEnchant(enchantmentBuilder.getEnchantment(), enchantmentBuilder.getLevel(), true);
        }
        if (this.modelData != 0) {
            im.setCustomModelData(Integer.valueOf(this.modelData));
        }
        if (this.hideEnchantments) {
            im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        }
        if (this.hideAttributes) {
            im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
        }
        if (this.hideEffects) {
            im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_POTION_EFFECTS });
        }
        if (this.hideUnbreakable) {
            im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_UNBREAKABLE });
        }
        if (this.unbreakable) {
            im.setUnbreakable(true);
        }
        itemStack.setItemMeta(im);
        itemStack.setAmount(this.amount);
        return new MenuItem(this.slots, itemStack, this.clicks, (Placeholderable)placeholder, this.anyClickRequirement);
    }
    
    public <T> T getOrDefault(@Nullable final T value, final Supplier<T> supplier) {
        if (value == null) {
            return supplier.get();
        }
        return value;
    }
    
    @Override
    public int compareTo(@NotNull final MenuItemBuilder o) {
        return Integer.compare(this.priority, o.getPriority());
    }
    
    public int[] getSlots() {
        return this.slots;
    }
    
    public List<String> getLore() {
        return this.lore;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Map<ClickType, IClick> getClicks() {
        return this.clicks;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public String getMaterial() {
        return this.material;
    }
    
    public Requirements getViewRequirement() {
        return this.viewRequirement;
    }
    
    public int getModelData() {
        return this.modelData;
    }
    
    public List<ItemFlag> getItemFlags() {
        return this.itemFlags;
    }
    
    public List<PotionEffect> getPotionEffects() {
        return this.potionEffects;
    }
    
    public Color getColor() {
        return this.color;
    }
    
    public int getPriority() {
        return this.priority;
    }
    
    public List<EnchantmentBuilder> getEnchantments() {
        return this.enchantments;
    }
    
    public boolean isHideEnchantments() {
        return this.hideEnchantments;
    }
    
    public boolean isHideAttributes() {
        return this.hideAttributes;
    }
    
    public boolean isHideEffects() {
        return this.hideEffects;
    }
    
    public boolean isHideUnbreakable() {
        return this.hideUnbreakable;
    }
    
    public boolean isUnbreakable() {
        return this.unbreakable;
    }
    
    public void setSlots(final int[] slots) {
        this.slots = slots;
    }
    
    public void setLore(final List<String> lore) {
        this.lore = lore;
    }
    
    public void setClicks(final HashMap<ClickType, IClick> clicks) {
        this.clicks = clicks;
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    public void setMaterial(final String material) {
        this.material = material;
    }
    
    public void setViewRequirement(final Requirements viewRequirement) {
        this.viewRequirement = viewRequirement;
    }
    
    public void setModelData(final int modelData) {
        this.modelData = modelData;
    }
    
    public void setItemFlags(final List<ItemFlag> itemFlags) {
        this.itemFlags = itemFlags;
    }
    
    public void setPotionEffects(final List<PotionEffect> potionEffects) {
        this.potionEffects = potionEffects;
    }
    
    public void setColor(final Color color) {
        this.color = color;
    }
    
    public void setPriority(final int priority) {
        this.priority = priority;
    }
    
    public void setEnchantments(final List<EnchantmentBuilder> enchantments) {
        this.enchantments = enchantments;
    }
    
    public void setHideEnchantments(final boolean hideEnchantments) {
        this.hideEnchantments = hideEnchantments;
    }
    
    public void setHideAttributes(final boolean hideAttributes) {
        this.hideAttributes = hideAttributes;
    }
    
    public void setHideEffects(final boolean hideEffects) {
        this.hideEffects = hideEffects;
    }
    
    public void setHideUnbreakable(final boolean hideUnbreakable) {
        this.hideUnbreakable = hideUnbreakable;
    }
    
    public void setUnbreakable(final boolean unbreakable) {
        this.unbreakable = unbreakable;
    }
    
    public Requirements getAnyClickRequirement() {
        return this.anyClickRequirement;
    }
    
    static {
        MENU_ITEM_KEY = Objects.requireNonNull(NamespacedKey.fromString("bmenu_item"));
    }
}
