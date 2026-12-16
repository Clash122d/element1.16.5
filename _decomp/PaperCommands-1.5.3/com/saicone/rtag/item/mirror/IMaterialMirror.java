// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item.mirror;

import java.util.Map;
import java.util.TreeMap;
import java.util.Iterator;
import com.saicone.rtag.Rtag;
import com.saicone.rtag.tag.TagCompound;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.util.ItemMaterialTag;
import com.google.common.cache.CacheBuilder;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.Cache;
import java.util.Set;
import com.saicone.rtag.item.ItemMirror;

public class IMaterialMirror implements ItemMirror
{
    private static final String SAVED_ID = "savedID";
    private static final Set<String> DAMAGEABLE;
    private final Cache<String, String> cache;
    private final Object defaultMaterial;
    
    public IMaterialMirror() {
        this(3L, TimeUnit.HOURS, "minecraft:paper");
    }
    
    public IMaterialMirror(final long duration, final TimeUnit unit, final String defaultMaterial) {
        this.cache = (Cache<String, String>)CacheBuilder.newBuilder().expireAfterAccess(duration, unit).build();
        Object tag;
        try {
            tag = TagBase.newTag(ItemMaterialTag.SERVER_VALUES.containsKey(defaultMaterial) ? defaultMaterial : "minecraft:paper");
        }
        catch (final Throwable t) {
            tag = null;
        }
        this.defaultMaterial = tag;
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final float from, final float to) {
        this.resolveMaterial(compound, id, this.getDamage(compound, null, from), null, from, to);
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        this.resolveSaved(compound, id, this.getDamage(compound, components, from), components, from, to);
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final float from, final float to) {
        if (from >= 9.0f && to < 9.0f && (id.equals("minecraft:potion") || id.equals("minecraft:splash_potion"))) {
            return;
        }
        this.resolveMaterial(compound, id, this.getDamage(compound, null, from), null, from, to);
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (from >= 9.0f && to < 9.0f && (id.equals("minecraft:potion") || id.equals("minecraft:splash_potion"))) {
            return;
        }
        this.resolveSaved(compound, id, this.getDamage(compound, components, from), components, from, to);
    }
    
    public void resolveSaved(final Object compound, final String id, final int damage, final Object components, final float from, final float to) {
        final String savedID = getSavedId(components, from, to);
        if (savedID != null) {
            String material = this.translate(savedID, from, to);
            if (material.equals("null")) {
                final String[] split = savedID.split(":", 3);
                if (split.length > 2) {
                    material = this.translate(savedID.substring(0, savedID.lastIndexOf(58)), from, to);
                    if (!material.equals("null") && from >= 13.0f && to >= 13.0f) {
                        material = material + ":" + split[2];
                    }
                }
            }
            if (!material.equals("null")) {
                this.resolveItem(compound, material, components, from, to);
                setSavedId(compound, null, from, to);
            }
        }
        else {
            this.resolveMaterial(compound, id, damage, components, from, to);
        }
    }
    
    public void resolveMaterial(final Object compound, final String id, final int damage, final Object components, final float from, final float to) {
        final boolean isEgg = from < 13.0f && from >= 9.0f && id.equalsIgnoreCase("minecraft:spawn_egg");
        final boolean saveDamage = from >= 13.0f || IMaterialMirror.DAMAGEABLE.contains(id.toLowerCase());
        String material;
        if (isEgg) {
            material = id + "=" + this.getEggEntity(compound, from);
        }
        else {
            material = id + ((!saveDamage && damage > 0) ? (":" + damage) : "");
        }
        final String newMaterial = this.translate(material, from, to);
        if (!material.equals(newMaterial)) {
            if (isEgg && (to >= 13.0f || to < 9.0f)) {
                TagCompound.remove(compound, "EntityTag");
            }
            if (newMaterial.equals("null")) {
                TagCompound.set(compound, "id", this.defaultMaterial);
                setSavedId(compound, material, from, to);
                this.setDamage(compound, components, 0, from, to);
                return;
            }
            this.resolveItem(compound, newMaterial, components, from, to);
        }
        if (saveDamage && damage > 0) {
            this.setDamage(compound, components, damage, from, to);
        }
    }
    
    public void resolveItem(final Object compound, final String material, final Object components, final float from, final float to) {
        String id;
        if (material.startsWith("minecraft:spawn_egg=")) {
            final String[] split = material.split("=", 2);
            id = split[0];
            Rtag.INSTANCE.set(compound, split[1], "EntityTag", "id");
        }
        else {
            final String[] split = material.split(":", 3);
            id = split[0] + ":" + split[1];
            try {
                this.setDamage(compound, components, (split.length > 2) ? Integer.parseInt(split[2]) : 0, from, to);
            }
            catch (final NumberFormatException ex) {}
        }
        TagCompound.set(compound, "id", TagBase.newTag(id));
    }
    
    public void setDamage(final Object compound, final Object components, final int damage, final float from, final float to) {
        if (from >= 20.04f && to >= 20.04f) {
            TagCompound.set(components, "minecraft:damage", TagBase.newTag(damage));
        }
        else if (to >= 13.0f) {
            if (from < 13.0f) {
                TagCompound.remove(compound, "Damage");
            }
            Rtag.INSTANCE.set(compound, damage, "tag", "Damage");
        }
        else {
            if (components != null && from >= 13.0f) {
                TagCompound.remove(components, "Damage");
            }
            TagCompound.set(compound, "Damage", TagBase.newTag((short)damage));
        }
    }
    
    private static void setSavedId(final Object compound, final String savedID, final float from, final float to) {
        if (from >= 20.04f && to >= 20.04f) {
            Rtag.INSTANCE.set(compound, savedID, "components", "minecraft:custom_data", "savedID");
        }
        else {
            Rtag.INSTANCE.set(compound, savedID, "tag", "savedID");
        }
    }
    
    public int getDamage(final Object compound, final Object components, final float version) {
        Object damage;
        if (version >= 20.04f) {
            damage = ((components == null) ? null : TagCompound.get(components, "minecraft:damage"));
        }
        else if (version >= 13.0f) {
            damage = ((components == null) ? null : TagCompound.get(components, "Damage"));
        }
        else {
            damage = TagCompound.get(compound, "Damage");
        }
        if ((damage = TagBase.getValue(damage)) != null) {
            if (damage instanceof Number) {
                return ((Number)damage).intValue();
            }
            try {
                return Integer.parseInt(String.valueOf(damage));
            }
            catch (final NumberFormatException ex) {}
        }
        return 0;
    }
    
    private static String getSavedId(final Object components, final float from, final float to) {
        Object savedId;
        if (from >= 20.04f && to >= 20.04f) {
            savedId = Rtag.INSTANCE.getExact(components, "minecraft:custom_data", "savedID");
        }
        else {
            savedId = TagCompound.get(components, "savedID");
        }
        return (String)TagBase.getValue(savedId);
    }
    
    public String getEggEntity(final Object compound, final float version) {
        final String entity = Rtag.INSTANCE.get(compound, "EntityTag", "id");
        if (entity != null) {
            return entity;
        }
        if (version >= 12.0f) {
            return "pig";
        }
        if (version >= 11.0f) {
            return "minecraft:pig";
        }
        return "Pig";
    }
    
    public String translate(final String material, final float from, final float to) {
        String mat = (String)this.cache.getIfPresent((Object)material);
        if (mat == null) {
            if (ItemMaterialTag.SERVER_VALUES.containsKey(material)) {
                this.cache.put((Object)material, (Object)material);
            }
            else {
                this.compute(material, ItemMaterialTag.changeNameCase(material.replace("minecraft:", ""), true), from, to);
            }
            mat = (String)this.cache.getIfPresent((Object)material);
        }
        return mat;
    }
    
    private void compute(final String key, final String value, final float from, final float to) {
        for (ItemMaterialTag tag : ItemMaterialTag.SERVER_VALUES.values()) {
            final TreeMap<Float, String> names = tag.getNames();
            for (Float tagVersion : names.descendingKeySet()) {
                if (tagVersion <= from) {
                    final String tagName = names.get(tagVersion);
                    if (tagName.equals(value)) {
                        final Map.Entry<Float, String> entry = names.floorEntry(to);
                        if (entry == null) {
                            this.cache.put((Object)key, (Object)"null");
                        }
                        else {
                            this.cache.put((Object)key, "minecraft:" + ItemMaterialTag.changeNameCase(entry.getValue(), false));
                        }
                        return;
                    }
                    continue;
                }
            }
        }
        this.cache.put((Object)key, (Object)"null");
    }
    
    static {
        DAMAGEABLE = Set.of(new String[] { "minecraft:bow", "minecraft:carrot_on_a_stick", "minecraft:chainmail_boots", "minecraft:chainmail_chestplate", "minecraft:chainmail_helmet", "minecraft:chainmail_leggings", "minecraft:diamond_axe", "minecraft:diamond_boots", "minecraft:diamond_chestplate", "minecraft:diamond_helmet", "minecraft:diamond_hoe", "minecraft:diamond_leggings", "minecraft:diamond_pickaxe", "minecraft:diamond_shovel", "minecraft:diamond_sword", "minecraft:elytra", "minecraft:fishing_rod", "minecraft:flint_and_steel", "minecraft:golden_axe", "minecraft:golden_boots", "minecraft:golden_chestplate", "minecraft:golden_helmet", "minecraft:golden_hoe", "minecraft:golden_leggings", "minecraft:golden_pickaxe", "minecraft:golden_shovel", "minecraft:golden_sword", "minecraft:iron_axe", "minecraft:iron_boots", "minecraft:iron_chestplate", "minecraft:iron_helmet", "minecraft:iron_hoe", "minecraft:iron_leggings", "minecraft:iron_pickaxe", "minecraft:iron_shovel", "minecraft:iron_sword", "minecraft:leather_boots", "minecraft:leather_chestplate", "minecraft:leather_helmet", "minecraft:leather_leggings", "minecraft:shears", "minecraft:shield", "minecraft:stone_axe", "minecraft:stone_hoe", "minecraft:stone_pickaxe", "minecraft:stone_shovel", "minecraft:stone_sword", "minecraft:wooden_axe", "minecraft:wooden_hoe", "minecraft:wooden_pickaxe", "minecraft:wooden_shovel", "minecraft:wooden_sword" });
    }
}
