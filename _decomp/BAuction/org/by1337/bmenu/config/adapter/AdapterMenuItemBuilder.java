// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.config.adapter;

import java.util.Iterator;
import org.by1337.bmenu.menu.requirement.Requirement;
import java.util.Map;
import java.util.Collections;
import org.by1337.bmenu.menu.click.Click;
import org.by1337.bmenu.menu.click.IClick;
import org.by1337.bmenu.menu.click.ClickType;
import java.util.HashMap;
import org.by1337.bmenu.menu.requirement.Requirements;
import org.by1337.bmenu.menu.util.EnchantmentBuilder;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.Color;
import java.util.function.Predicate;
import org.bukkit.potion.PotionEffect;
import java.util.Objects;
import java.util.Locale;
import org.bukkit.potion.PotionEffectType;
import org.by1337.bmenu.BMenuApi;
import org.bukkit.inventory.ItemFlag;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.configuration.ConfigurationSection;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.bmenu.menu.MenuItemBuilder;
import org.by1337.blib.configuration.adapter.ClassAdapter;

public class AdapterMenuItemBuilder implements ClassAdapter<MenuItemBuilder>
{
    public ConfigurationSection serialize(final MenuItemBuilder obj, final YamlContext context) {
        throw new IllegalArgumentException();
    }
    
    public MenuItemBuilder deserialize(final YamlContext context) {
        final int amount = context.getAsInteger("amount", Integer.valueOf(1));
        final String material = context.getAsString("material", "STONE");
        final String displayName = context.getAsString("display_name", (String)null);
        final List<String> lore = context.getList("lore", (Class)String.class, (List)new ArrayList());
        final List<ItemFlag> flags = context.getList("item_flags", (Class)ItemFlag.class, (List)new ArrayList());
        final List<PotionEffect> effects = context.getList("potion_effects", (Class)String.class, (List)new ArrayList()).stream().map(str -> {
            final String[] args = str.split(";");
            if (args.length != 3) {
                BMenuApi.getMessage().error("expected <PotionEffectType>;<duration>;<amplifier>, not " + str);
                return null;
            }
            else {
                final PotionEffectType type = Objects.requireNonNull(PotionEffectType.getByName(args[0].toLowerCase(Locale.ENGLISH)), "PotionEffectType is null");
                final int duration = Integer.parseInt(args[1]);
                final int amplifier = Integer.parseInt(args[2]);
                return new PotionEffect(type, duration, amplifier);
            }
        }).filter(Objects::nonNull).toList();
        final Color color = (Color)context.getAs("hex", (Class)Color.class, (Object)null);
        final List<EnchantmentBuilder> enchantments = context.getList("enchantments", (Class)String.class, (List)new ArrayList()).stream().map(str -> {
            final String[] args2 = str.split(";");
            if (args2.length != 2) {
                BMenuApi.getMessage().error("was expected to be enchantmentid;level, not " + str);
                return null;
            }
            else {
                final Enchantment type2 = Objects.requireNonNull(Enchantment.getByKey(NamespacedKey.minecraft(args2[0].toLowerCase(Locale.ENGLISH))), "Enchantment is null");
                final int level = Integer.parseInt(args2[1]);
                return new EnchantmentBuilder(level, type2);
            }
        }).filter(Objects::nonNull).toList();
        final boolean hideEnchantments = context.getAsBoolean("hide_enchantments", Boolean.valueOf(false));
        final boolean hideAttributes = context.getAsBoolean("hide_attributes", Boolean.valueOf(false));
        final boolean hideEffects = context.getAsBoolean("hide_effects", Boolean.valueOf(false));
        final boolean hideUnbreakable = context.getAsBoolean("hide_unbreakable", Boolean.valueOf(false));
        final boolean unbreakable = context.getAsBoolean("unbreakable", Boolean.valueOf(false));
        final int model_data = context.getAsInteger("model_data", Integer.valueOf(0));
        final int priority = context.getAsInteger("priority", Integer.valueOf(0));
        final Requirements viewRequirement = (Requirements)context.getAs("view_requirement", (Class)Requirements.class, (Object)null);
        Requirements anyClickRequirement;
        if (context.getHandle().contains("any_click_requirement")) {
            anyClickRequirement = this.anyClickRequirementDeserialize((YamlContext)context.getAs("any_click_requirement", (Class)YamlContext.class));
        }
        else {
            anyClickRequirement = null;
        }
        final Map<ClickType, IClick> clicks = new HashMap<ClickType, IClick>();
        for (final ClickType clickType : ClickType.values()) {
            if (context.getHandle().contains(clickType.getConfigKeyClick())) {
                final List<String> commands = context.getList(clickType.getConfigKeyClick(), (Class)String.class, (List)new ArrayList());
                final Requirements requirements = (Requirements)context.getAs(clickType.getConfigKeyRequirement(), (Class)Requirements.class, (Object)null);
                final Click click = new Click(commands, requirements, clickType);
                clicks.put(click.getClickType(), click);
            }
        }
        final int[] slots = getSlots(context);
        final MenuItemBuilder menuItemBuilder = new MenuItemBuilder(slots, Collections.unmodifiableList((List<? extends String>)lore), displayName, clicks, amount, material, anyClickRequirement);
        menuItemBuilder.setItemFlags(flags);
        menuItemBuilder.setPotionEffects(effects);
        menuItemBuilder.setColor(color);
        menuItemBuilder.setHideEnchantments(hideEnchantments);
        menuItemBuilder.setHideAttributes(hideAttributes);
        menuItemBuilder.setHideEffects(hideEffects);
        menuItemBuilder.setHideUnbreakable(hideUnbreakable);
        menuItemBuilder.setUnbreakable(unbreakable);
        menuItemBuilder.setModelData(model_data);
        menuItemBuilder.setPriority(priority);
        menuItemBuilder.setViewRequirement(viewRequirement);
        menuItemBuilder.setEnchantments(enchantments);
        return menuItemBuilder;
    }
    
    public Requirements anyClickRequirementDeserialize(final YamlContext context) {
        final List<Requirement> requirementList = context.getMap("requirements", (Class)Requirement.class, (Map)new HashMap()).values().stream().toList();
        final List<String> denyCommands = Collections.unmodifiableList((List<? extends String>)context.getList("commands", (Class)String.class, (List)new ArrayList()));
        return new Requirements(requirementList, denyCommands);
    }
    
    public static int[] getSlots(final YamlContext context) {
        final List<Integer> slots = new ArrayList<Integer>();
        try {
            if (context.getHandle().contains("slot")) {
                slots.add(context.getAsInteger("slot"));
            }
            if (context.getHandle().contains("slots")) {
                for (final String str : context.getList("slots", (Class)String.class)) {
                    if (str.contains("-")) {
                        final String[] s = str.replace(" ", "").split("-");
                        for (int x = Integer.parseInt(s[0]), x2 = Integer.parseInt(s[1]), i = Math.min(x, x2); i <= Math.max(x, x2); ++i) {
                            slots.add(i);
                        }
                    }
                    else {
                        final int x3 = Integer.parseInt(str.replace(" ", ""));
                        slots.add(x3);
                    }
                }
            }
        }
        catch (final Exception e) {
            BMenuApi.getMessage().error((Throwable)e);
            return new int[] { 0 };
        }
        if (slots.isEmpty()) {
            return new int[] { 0 };
        }
        final int[] slot = new int[slots.size()];
        for (int x4 = 0; x4 < slots.size(); ++x4) {
            slot[x4] = slots.get(x4);
        }
        return slot;
    }
}
