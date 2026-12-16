// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.auction;

import java.util.HashMap;
import org.bukkit.potion.PotionEffect;
import org.bukkit.enchantments.Enchantment;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.blib.nbt.NBT;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.by1337.blib.BLib;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Material;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.PotionMeta;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import java.util.Iterator;
import java.util.Locale;
import org.bukkit.configuration.MemorySection;
import org.by1337.blib.configuration.YamlContext;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.bukkit.plugin.Plugin;
import java.util.Map;

public class TagUtil
{
    private static final Map<String, String> tagAliases;
    
    public static void loadAliases(final Plugin plugin) {
        TagUtil.tagAliases.clear();
        final File file = new File(plugin.getDataFolder().getPath() + "/tagUtil.yml");
        if (!file.exists()) {
            plugin.saveResource("tagUtil.yml", true);
        }
        final YamlContext context = new YamlContext((MemorySection)YamlConfiguration.loadConfiguration(file));
        for (String tag : context.getHandle().getConfigurationSection("tags").getKeys(false)) {
            final List<String> list = context.getList("tags." + tag, (Class)String.class);
            list.forEach(str -> TagUtil.tagAliases.put(str.toLowerCase(Locale.ENGLISH), tag));
        }
    }
    
    public static HashSet<String> getTags(@NotNull final ItemStack itemStack) {
        final List<String> list = new ArrayList<String>();
        final Material material = itemStack.getType();
        list.add(material.name());
        final ItemMeta im = itemStack.getItemMeta();
        if (im.hasCustomModelData()) {
            list.add("customModelData:" + im.getCustomModelData());
        }
        final int i;
        itemStack.getEnchantments().forEach((e, i) -> {
            list.add(e.getKey().getKey());
            list.add(e.getKey().getKey() + ":" + i);
            return;
        });
        list.addAll(getTags(material));
        if (im != null) {
            if (im instanceof final PotionMeta potionMeta) {
                potionMeta.getCustomEffects().forEach(potionEffect -> {
                    list.add(potionEffect.getType().getName());
                    list.add(potionEffect.getType().getName() + ":" + potionEffect.getAmplifier());
                    return;
                });
                list.add(potionMeta.getBasePotionData().getType().name());
                if (potionMeta.getBasePotionData().isUpgraded()) {
                    list.add(potionMeta.getBasePotionData().getType().name() + ":1");
                }
            }
            list.addAll(parseTags(im.getPersistentDataContainer()));
            if (im instanceof final EnchantmentStorageMeta enchantmentStorageMeta) {
                enchantmentStorageMeta.getStoredEnchants().keySet().forEach(e -> list.add(e.getKey().getKey()));
            }
        }
        list.replaceAll(String::toLowerCase);
        for (final String str : list.toArray(new String[0])) {
            final String s = TagUtil.tagAliases.get(str);
            if (s != null) {
                list.add(s);
            }
        }
        return new HashSet<String>(list);
    }
    
    public static List<String> parseTags(final PersistentDataContainer pdc) {
        final CompoundTag compound = BLib.getApi().getParseCompoundTag().pdcToCompoundTag(pdc);
        final List<String> list = new ArrayList<String>();
        for (String key : compound.getTags().keySet()) {
            final NBT value = compound.get(key);
            if (value instanceof final CompoundTag cit) {
                for (String inner : cit.getTags().keySet()) {
                    list.add(key + ":" + String.valueOf(cit.get(inner).getAsObject()));
                }
            }
            else {
                list.add(key + ":" + String.valueOf(compound.get(key).getAsObject()));
            }
        }
        return list;
    }
    
    public static List<String> getTags(final Material material) {
        final List<String> list = new ArrayList<String>();
        if (material.isFlammable()) {
            list.add(Tags.IS_FLAMMABLE.getTag());
        }
        if (material.isBurnable()) {
            list.add(Tags.IS_BURNABLE.getTag());
        }
        if (material.isFuel()) {
            list.add(Tags.IS_FUEL.getTag());
        }
        if (material.hasGravity()) {
            list.add(Tags.HAS_GRAVITY.getTag());
        }
        if (material.isSolid()) {
            list.add(Tags.IS_SOLID.getTag());
        }
        if (material.isRecord()) {
            list.add(Tags.IS_RECORD.getTag());
        }
        if (material.isEdible()) {
            list.add(Tags.IS_EDIBLE.getTag());
        }
        if (material.isBlock()) {
            list.add(Tags.IS_BLOCK.getTag());
        }
        return list;
    }
    
    public static boolean matchesCategory(final Category category, final SellItem sellItem) {
        if (category.tags().contains("any")) {
            return true;
        }
        for (final String s : sellItem.getTags()) {
            if (category.tags().contains(s)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        tagAliases = new HashMap<String, String>();
    }
    
    public enum Tags
    {
        IS_FLAMMABLE("is_flammable"), 
        IS_BURNABLE("is_burnable"), 
        IS_FUEL("is_fuel"), 
        HAS_GRAVITY("has_gravity"), 
        IS_SOLID("is_solid"), 
        IS_RECORD("is_record"), 
        IS_EDIBLE("is_edible"), 
        IS_BLOCK("is_block"), 
        IS_TOOL("is_tool"), 
        IS_ARMOR("is_armor"), 
        IS_WEAPON("is_weapon"), 
        IS_SPAWN_AGG("is_spawn_agg");
        
        private final String tag;
        
        private Tags(final String tag) {
            this.tag = tag;
        }
        
        public String getTag() {
            return this.tag;
        }
    }
}
