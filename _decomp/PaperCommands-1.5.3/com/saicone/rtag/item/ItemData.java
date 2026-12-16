// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item;

import java.util.Comparator;
import java.util.LinkedHashMap;
import com.saicone.rtag.util.ChatComponent;
import java.util.HashMap;
import com.saicone.rtag.util.ItemMaterialTag;
import java.util.Iterator;
import com.saicone.rtag.tag.TagList;
import com.saicone.rtag.Rtag;
import com.saicone.rtag.util.ServerInstance;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagCompound;
import java.util.function.Function;
import java.util.TreeMap;
import java.util.Map;

public class ItemData
{
    private static final String ROOT_PATH = "==root";
    private static final Map<String, Object> COMPONENT_PATHS;
    private static final Map<String, Object> TAG_PATHS;
    private static final TreeMap<Float, Function<Map<String, Object>, Boolean>> COMPONENT_DETECTORS;
    private static final TreeMap<Float, Function<Map<String, Object>, Boolean>> TAG_DETECTORS;
    
    ItemData() {
    }
    
    public static Object[] getComponentPath(final Object... path) throws IndexOutOfBoundsException {
        return getComponentPath(0, 0, path);
    }
    
    public static Object[] getComponentPath(final int srcPos, final int destPos, final Object... src) throws IndexOutOfBoundsException {
        if (src == null) {
            return null;
        }
        if (srcPos < 0 || srcPos >= src.length) {
            throw new IndexOutOfBoundsException("Source position out of range:" + srcPos);
        }
        Map<String, Object> map = ItemData.TAG_PATHS;
        Object[] componentPath = null;
        int i = srcPos;
        while (i < src.length) {
            final Object value = map.get(String.valueOf(src[i]));
            if (value instanceof Map) {
                map = (Map)value;
                ++i;
            }
            else {
                if (value instanceof Object[]) {
                    componentPath = (Object[])value;
                    break;
                }
                componentPath = map.get("==root");
                --i;
                break;
            }
        }
        if (componentPath == null) {
            return src;
        }
        if (destPos < 0 || destPos >= componentPath.length) {
            throw new IndexOutOfBoundsException("Destination position out of range:" + srcPos);
        }
        ++i;
        final int srcLength = src.length - i;
        final int destLength = componentPath.length - destPos;
        final Object[] path = new Object[srcLength + destLength];
        System.arraycopy(componentPath, destPos, path, 0, destLength);
        if (i < src.length) {
            System.arraycopy(src, i, path, destLength, srcLength);
        }
        return path;
    }
    
    public static Object[] getTagPath(final Object... path) throws IndexOutOfBoundsException {
        return getTagPath(1, 0, path);
    }
    
    public static Object[] getTagPath(final int srcPos, final int destPos, final Object... src) throws IndexOutOfBoundsException {
        if (src == null) {
            return null;
        }
        if (srcPos < 0 || srcPos >= src.length) {
            throw new IndexOutOfBoundsException("Source position out of range:" + srcPos);
        }
        Map<String, Object> map = ItemData.COMPONENT_PATHS;
        Object[] tagPath = null;
        int i = srcPos;
        while (i < src.length) {
            String key = String.valueOf(src[i]);
            if (i == srcPos && !key.contains(":")) {
                key = "minecraft:" + key;
            }
            final Object value = map.get(key);
            if (value instanceof Map) {
                map = (Map)value;
                ++i;
            }
            else {
                if (value instanceof Object[]) {
                    tagPath = (Object[])value;
                    break;
                }
                return src;
            }
        }
        if (tagPath == null) {
            return src;
        }
        if (destPos < 0 || destPos >= tagPath.length) {
            throw new IndexOutOfBoundsException("Destination position out of range:" + srcPos);
        }
        ++i;
        final int srcLength = src.length - i;
        final int destLength = tagPath.length - destPos;
        final Object[] path = new Object[srcLength + destLength];
        System.arraycopy(tagPath, destPos, path, 0, destLength);
        if (i < src.length) {
            System.arraycopy(src, i, path, destLength, srcLength);
        }
        return path;
    }
    
    public static Float getItemVersion(final Object compound) {
        if (compound == null) {
            return null;
        }
        final Map<String, Object> value = TagCompound.getValue(compound);
        if (value.isEmpty()) {
            return null;
        }
        Object providedVersion = TagBase.getValue(value.get("DataVersion"));
        if (providedVersion == null) {
            providedVersion = TagBase.getValue(value.get("v"));
        }
        if (providedVersion instanceof Number) {
            final int dataVersion = ((Number)providedVersion).intValue();
            final int release = ServerInstance.release(dataVersion);
            return Float.parseFloat(ServerInstance.verNumber(dataVersion) + "." + ((release < 10) ? "0" : "") + release);
        }
        final Float detectedVersion = detectVersion(compound, value);
        String id = (String)TagBase.getValue(value.get("id"));
        if (id == null) {
            return null;
        }
        if (id.startsWith("minecraft:")) {
            id = id.substring(10);
        }
        if (detectedVersion != null && detectedVersion < 13.0f) {
            final int damage = Rtag.INSTANCE.getOptional(compound, "Damage").asInt(0);
            if (damage > 0) {
                id = id + ":" + damage;
            }
        }
        final Float materialVersion = findMaterialVersion(id, (detectedVersion == null) ? 8.0f : ((float)detectedVersion));
        final float finalVersion = Math.max((detectedVersion == null) ? 0.0f : ((float)detectedVersion), (materialVersion == null) ? 0.0f : ((float)materialVersion));
        return (finalVersion > 0.0f) ? Float.valueOf(finalVersion) : null;
    }
    
    private static Float detectVersion(final Object compound, final Map<String, Object> value) {
        final Object components = value.get("components");
        if (components != null || TagBase.getValue(value.get("Count")) instanceof Integer) {
            final Float version = detectComponentVersion(components);
            return (version == null) ? 20.04f : version;
        }
        final Float version = detectTagVersion(value.get("tag"));
        if (version == null || version < 9.01f) {
            final String entity = Rtag.INSTANCE.get(compound, "EntityTag", "id");
            if (entity != null) {
                if (!entity.equals(entity.toLowerCase())) {
                    return 9.01f;
                }
                if (entity.startsWith("minecraft:")) {
                    return 11.01f;
                }
                return 12.01f;
            }
        }
        return version;
    }
    
    private static Float detectComponentVersion(final Object compound) {
        if (compound == null) {
            return null;
        }
        Float result = null;
        final Map<String, Object> components = TagCompound.getValue(compound);
        if (components.containsKey("minecraft:bundle_contents")) {
            result = detectListVersion(components.get("minecraft:bundle_contents"), null);
        }
        if (components.containsKey("minecraft:container")) {
            result = maxVersion(result, detectListVersion(components.get("minecraft:container"), "item"));
        }
        return maxVersion(result, detectMapVersion(components, ItemData.COMPONENT_DETECTORS));
    }
    
    private static Float detectTagVersion(final Object compound) {
        if (compound == null) {
            return null;
        }
        Float result = null;
        final Map<String, Object> tag = TagCompound.getValue(compound);
        if (tag.containsKey("Items")) {
            result = detectListVersion(tag.get("Items"), null);
            if (result == null || result < 17.01f) {
                result = 17.01f;
            }
        }
        final Object blockEntityTag = tag.get("BlockEntityTag");
        if (TagCompound.isTagCompound(blockEntityTag)) {
            final Object items = TagCompound.get(blockEntityTag, "Items");
            result = maxVersion(result, detectListVersion(items, null));
            if (result == null || result < 9.01f) {
                result = 9.01f;
            }
        }
        return maxVersion(result, detectMapVersion(tag, ItemData.TAG_DETECTORS));
    }
    
    private static Float detectListVersion(final Object iterable, final String key) {
        if (!TagList.isTagList(iterable)) {
            return null;
        }
        Float result = null;
        for (final Object compound : TagList.getValue(iterable)) {
            Float version;
            if (key == null) {
                version = getItemVersion(compound);
            }
            else {
                version = getItemVersion(TagCompound.get(compound, key));
            }
            result = maxVersion(result, version);
        }
        return result;
    }
    
    private static Float detectMapVersion(final Map<String, Object> map, final TreeMap<Float, Function<Map<String, Object>, Boolean>> detectors) {
        for (final Map.Entry<Float, Function<Map<String, Object>, Boolean>> entry : detectors.entrySet()) {
            if (entry.getValue().apply(map)) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    private static Float maxVersion(final Float version1, final Float version2) {
        if (version1 == null) {
            return version2;
        }
        if (version2 == null) {
            return version1;
        }
        return Math.max(version1, version2);
    }
    
    private static Float findMaterialVersion(final String id, final float minimumVersion) {
        final String mat = id.contains(":") ? id.substring(id.indexOf(58) + 1) : id;
        for (final ItemMaterialTag material : ItemMaterialTag.VALUES) {
            for (final Map.Entry<Float, String> entry : material.getNames().entrySet()) {
                if (entry.getKey() < minimumVersion) {
                    continue;
                }
                if (entry.getValue().equalsIgnoreCase(mat)) {
                    return entry.getKey();
                }
            }
        }
        return null;
    }
    
    private static void loadPaths() {
        loadPath("minecraft:repair_cost", "tag", "RepairCost");
        loadPath("minecraft:unbreakable", "tag", "Unbreakable");
        loadPath("minecraft:stored_enchantments", "tag", "StoredEnchantments");
        loadPath("minecraft:custom_name", "tag", "display", "Name");
        loadPath("minecraft:lore", "tag", "display", "Lore");
        loadPath("minecraft:dyed_color", "tag", "display", "color");
        loadPath("minecraft:map_color", "tag", "display", "MapColor");
        loadPath("minecraft:map_decorations", "tag", "Decorations");
        loadPath("minecraft:map_id", "tag", "map");
        loadPath("minecraft:can_break", "tag", "CanDestroy");
        loadPath("minecraft:can_place_on", "tag", "CanPlaceOn");
        loadPath("minecraft:attribute_modifiers", "tag", "AttributeModifiers");
        loadPath("minecraft:charged_projectiles", "tag", "ChargedProjectiles");
        loadPath("minecraft:bundle_contents", "tag", "Items");
        loadPath("minecraft:custom_model_data", "tag", "CustomModelData");
        loadPath("minecraft:trim", "tag", "Trim");
        loadPath("minecraft:suspicious_stew_effects", "tag", "effects");
        loadPath("minecraft:debug_stick_state", "tag", "DebugProperty");
        loadPath("minecraft:entity_data", "tag", "EntityTag");
        loadPath("minecraft:instrument", "tag", "instrument");
        loadPath("minecraft:recipes", "tag", "Recipes");
        loadPath("minecraft:profile", new Object[] { "tag", "SkullOwner" }, (Map<String, Object>)Map.of("name", "Name", "id", "Id", "properties", "Properties"));
        loadPath("minecraft:note_block_sound", "tag", "BlockEntityTag", "note_block_sound");
        loadPath("minecraft:base_color", "tag", "BlockEntityTag", "Base");
        loadPath("minecraft:banner_patterns", "tag", "BlockEntityTag", "Patterns");
        loadPath("minecraft:pot_decorations", "tag", "BlockEntityTag", "sherds");
        loadPath("minecraft:container", "tag", "BlockEntityTag", "Items");
        loadPath("minecraft:bees", "tag", "BlockEntityTag", "Bees");
        loadPath("minecraft:lock", "tag", "BlockEntityTag", "Lock");
        loadPath("minecraft:container_loot", new Object[] { "tag", "BlockEntityTag" }, (Map<String, Object>)Map.of("loot_table", "LootTable", "seed", "LootTableSeed"));
        loadPath("minecraft:block_entity_data", "tag", "BlockEntityTag");
        loadPath("minecraft:block_state", "tag", "BlockStateTag");
        loadPath("minecraft:potion_contents", (Map<String, Object>)Map.of("potion", "Potion", "custom_color", "CustomPotionColor", "custom_effects", "custom_potion_effects"));
        loadPath("minecraft:written_book_content", (Map<String, Object>)Map.of("filtered_pages", "filtered_pages", "filtered_title", "filtered_title", "pages", "pages", "title", "title", "author", "author", "generation", "generation", "resolved", "resolved"));
        loadPath("minecraft:bucket_entity_data", (Map<String, Object>)Map.of("NoAI", "NoAI", "Silent", "Silent", "NoGravity", "NoGravity", "Glowing", "Glowing", "Invulnerable", "Invulnerable", "Health", "Health", "Age", "Age", "Variant", "Variant", "HuntingCooldown", "HuntingCooldown", "BucketVariantTag", "BucketVariantTag"));
        loadPath("minecraft:lodestone_tracker", Map.of("tracked", "LodestoneTracked", "target", Map.of("pos", "LodestonePos", "dimension", "LodestoneDimension")));
        loadPath("minecraft:firework_explosion", new Object[] { "tag", "Explosion" }, (Map<String, Object>)Map.of("shape", "Type", "colors", "Colors", "fade_colors", "FadeColors", "has_trail", "Trail", "has_twinkle", "Flicker"));
        loadPath("minecraft:fireworks", new Object[] { "tag", "Fireworks" }, (Map<String, Object>)Map.of("explosions", "Explosions", "flight_duration", "Flight"));
        loadPath("minecraft:damage", "tag", "Damage");
        loadPath("minecraft:enchantments", "tag", "Enchantments");
        loadPath("minecraft:custom_data", "tag");
        loadPath("minecraft:creative_slot_lock", "tag", "components", "minecraft:creative_slot_lock");
        loadPath("minecraft:intangible_projectile", "tag", "components", "minecraft:intangible_projectile");
        loadPath("minecraft:enchantment_glint_override", "tag", "components", "minecraft:enchantment_glint_override");
        loadPath("minecraft:map_post_processing", "tag", "components", "minecraft:map_post_processing");
        loadPath("minecraft:food", "tag", "components", "minecraft:food");
        loadPath("minecraft:max_stack_size", "tag", "components", "minecraft:max_stack_size");
        loadPath("minecraft:max_damage", "tag", "components", "minecraft:max_damage");
        loadPath("minecraft:fire_resistant", "tag", "components", "minecraft:fire_resistant");
        loadPath("minecraft:rarity", "tag", "components", "minecraft:rarity");
        loadPath("minecraft:tool", "tag", "components", "minecraft:tool");
        loadPath("minecraft:hide_tooltip", "tag", "components", "minecraft:hide_tooltip");
        loadPath("minecraft:item_name", "tag", "components", "minecraft:item_name");
        loadPath("minecraft:ominous_bottle_amplifier", "tag", "components", "minecraft:ominous_bottle_amplifier");
        loadPath("minecraft:jukebox_playable", "tag", "components", "minecraft:jukebox_playable");
        loadPath("minecraft:repairable", "tag", "components", "minecraft:repairable");
        loadPath("minecraft:enchantable", "tag", "components", "minecraft:enchantable");
        loadPath("minecraft:consumable", "tag", "components", "minecraft:consumable");
        loadPath("minecraft:use_cooldown", "tag", "components", "minecraft:use_cooldown");
        loadPath("minecraft:use_remainder", "tag", "components", "minecraft:use_remainder");
        loadPath("minecraft:item_model", "tag", "components", "minecraft:item_model");
        loadPath("minecraft:equippable", "tag", "components", "minecraft:equippable");
        loadPath("minecraft:glider", "tag", "components", "minecraft:glider");
        loadPath("minecraft:tooltip_style", "tag", "components", "minecraft:tooltip_style");
        loadPath("minecraft:death_protection", "tag", "components", "minecraft:death_protection");
        loadPath("minecraft:damage_resistant", "tag", "components", "minecraft:damage_resistant");
    }
    
    private static void loadPath(final String name, final Object... path) {
        ItemData.COMPONENT_PATHS.put(name, path);
        loadTagPath(path, new Object[] { name });
    }
    
    private static void loadPath(final String name, final Map<String, Object> aliases) {
        loadPath(name, new Object[] { "tag" }, aliases);
    }
    
    private static void loadPath(final String name, final Object[] path, final Map<String, Object> aliases) {
        ItemData.COMPONENT_PATHS.put(name, loadComponentPath(new Object[] { name }, path, aliases));
    }
    
    private static Map<String, Object> loadComponentPath(final Object[] root, final Object[] start, final Map<String, Object> path) {
        final Map<String, Object> map = new HashMap<String, Object>();
        for (final Map.Entry<String, Object> entry : path.entrySet()) {
            if (entry.getValue() instanceof Map) {
                map.put(entry.getKey(), loadComponentPath(append(root, entry.getKey()), start, entry.getValue()));
            }
            else {
                if (!(entry.getValue() instanceof String)) {
                    continue;
                }
                final Object[] tagPath = append(start, entry.getValue());
                map.put(entry.getKey(), tagPath);
                loadTagPath(tagPath, append(root, entry.getKey()));
            }
        }
        return map;
    }
    
    private static void loadTagPath(final Object[] tagPath, final Object[] componentPath) {
        Map<String, Object> map = ItemData.TAG_PATHS;
        if (tagPath.length >= 2) {
            for (int i = 0; i < tagPath.length - 1; ++i) {
                final String key = String.valueOf(tagPath[i]);
                Map<String, Object> subMap = map.get(key);
                if (subMap == null) {
                    subMap = new HashMap<String, Object>();
                    map.put(key, subMap);
                }
                map = subMap;
            }
        }
        final String key2 = String.valueOf(tagPath[tagPath.length - 1]);
        if (map.get(key2) instanceof Map) {
            map.get(key2).put("==root", appendFirst(componentPath, "components"));
        }
        else {
            map.put(key2, appendFirst(componentPath, "components"));
        }
    }
    
    private static void loadComponentDetectors() {
        ItemData.COMPONENT_DETECTORS.put(Float.valueOf(21.02f), components -> components.containsKey("minecraft:repairable") || components.containsKey("minecraft:enchantable") || components.containsKey("minecraft:consumable") || components.containsKey("minecraft:use_cooldown") || components.containsKey("minecraft:use_remainder"));
        ItemData.COMPONENT_DETECTORS.put(Float.valueOf(21.01f), components -> {
            if (components.containsKey("minecraft:jukebox_playable")) {
                return Boolean.valueOf(true);
            }
            else {
                final Object food = components.get("minecraft:food");
                if (food != null && TagCompound.get(food, "using_converts_to") != null) {
                    return Boolean.valueOf(true);
                }
                else {
                    final Object attributeModifiers = components.get("minecraft:attribute_modifiers");
                    return Boolean.valueOf(attributeModifiers != null && TagCompound.get(attributeModifiers, "id") != null);
                }
            }
        });
    }
    
    private static void loadTagDetectors() {
        ItemData.TAG_DETECTORS.put(Float.valueOf(20.02f), tag -> tag.containsKey("custom_potion_effects") || tag.containsKey("effects"));
        ItemData.TAG_DETECTORS.put(Float.valueOf(19.03f), tag -> hasHideFlag(tag, 128));
        ItemData.TAG_DETECTORS.put(Float.valueOf(16.02f), tag -> hasHideFlag(tag, 64));
        ItemData.TAG_DETECTORS.put(Float.valueOf(16.01f), tag -> tag.containsKey("SkullOwner") && TagBase.getValue(TagCompound.get(tag.get("SkullOwner"), "Id")) instanceof int[]);
        ItemData.TAG_DETECTORS.put(Float.valueOf(14.01f), tag -> {
            if (tag.containsKey("CustomModelData") || tag.containsKey("BlockStateTag")) {
                return Boolean.valueOf(true);
            }
            else {
                if (tag.containsKey("display")) {
                    final Object lore = TagCompound.get(tag.get("display"), "Lore");
                    if (lore != null) {
                        TagList.getValue(lore).iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Object line = iterator.next();
                            if (!ChatComponent.isChatComponent(TagBase.getValue(line))) {
                                return Boolean.valueOf(false);
                            }
                        }
                        return Boolean.valueOf(true);
                    }
                }
                return Boolean.valueOf(false);
            }
        });
        ItemData.TAG_DETECTORS.put(Float.valueOf(13.01f), tag -> {
            if (tag.containsKey("Damage") || tag.containsKey("Enchantments")) {
                return Boolean.valueOf(true);
            }
            else {
                if (tag.containsKey("StoredEnchantments")) {
                    final Object storedEnchantments = tag.get("StoredEnchantments");
                    TagList.getValue(storedEnchantments).iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final Object entry = iterator2.next();
                        final Object id = TagBase.getValue(TagCompound.get(entry, "id"));
                        if (id instanceof String) {
                            return Boolean.valueOf(true);
                        }
                    }
                }
                if (tag.containsKey("display")) {
                    final Object name = TagCompound.get(tag.get("display"), "Name");
                    if (name != null) {
                        return Boolean.valueOf(ChatComponent.isChatComponent(TagBase.getValue(name)));
                    }
                }
                return Boolean.valueOf(false);
            }
        });
        ItemData.TAG_DETECTORS.put(Float.valueOf(11.01f), tag -> hasEnchantment(tag, 10, 22, 49, 71));
        ItemData.TAG_DETECTORS.put(9.01f, tag -> {
            final boolean b;
            if (!tag.containsKey("Potion")) {
                if (!hasEnchantment(tag, 9, 70)) {
                    return Boolean.valueOf(b);
                }
            }
            return Boolean.valueOf(b);
        });
        ItemData.TAG_DETECTORS.put(Float.valueOf(8.01f), tag -> tag.containsKey("CanDestroy") || tag.containsKey("HideFlags") || tag.containsKey("BlockEntityTag"));
        ItemData.TAG_DETECTORS.put(Float.valueOf(7.01f), tag -> tag.containsKey("Unbreakable"));
    }
    
    private static boolean hasHideFlag(final Map<String, Object> tag, final int flag) {
        if (tag.containsKey("HideFlags")) {
            final int flags = (int)TagBase.getValue(tag.get("HideFlags"));
            return (flags & flag) == flag && flags > 0;
        }
        return false;
    }
    
    private static boolean hasEnchantment(final Map<String, Object> tag, final int... enchants) {
        final Object enchantments = tag.getOrDefault("ench", tag.get("StoredEnchantments"));
        if (enchantments != null) {
            for (final Object entry : TagList.getValue(enchantments)) {
                final short id = (short)TagBase.getValue(TagCompound.get(entry, "id"));
                for (final int enchant : enchants) {
                    if (id == enchant) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    private static Object[] append(final Object[] array, final Object obj) {
        final Object[] a = new Object[array.length + 1];
        System.arraycopy(array, 0, a, 0, array.length);
        a[a.length - 1] = obj;
        return a;
    }
    
    private static Object[] appendFirst(final Object[] array, final Object obj) {
        final Object[] a = new Object[array.length + 1];
        System.arraycopy(array, 0, a, 1, array.length);
        a[0] = obj;
        return a;
    }
    
    static {
        COMPONENT_PATHS = new LinkedHashMap<String, Object>();
        TAG_PATHS = new LinkedHashMap<String, Object>();
        COMPONENT_DETECTORS = new TreeMap<Float, Function<Map<String, Object>, Boolean>>(Comparator.reverseOrder());
        TAG_DETECTORS = new TreeMap<Float, Function<Map<String, Object>, Boolean>>(Comparator.reverseOrder());
        loadPaths();
        loadComponentDetectors();
        loadTagDetectors();
    }
}
