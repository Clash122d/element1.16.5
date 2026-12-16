// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.data;

import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.util.Int2IntBiMap;
import com.viaversion.viaversion.api.data.Int2IntMapBiMappings;
import com.viaversion.viaversion.util.Int2IntBiHashMap;
import com.viaversion.viaversion.api.data.BiMappings;
import com.viaversion.viaversion.api.data.Mappings;
import java.util.Iterator;
import com.viaversion.viaversion.libs.gson.JsonObject;
import java.io.IOException;
import com.google.common.io.CharStreams;
import java.nio.charset.StandardCharsets;
import java.io.Reader;
import com.viaversion.viaversion.libs.gson.reflect.TypeToken;
import java.io.InputStreamReader;
import com.viaversion.viaversion.util.GsonUtil;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import com.viaversion.viaversion.api.Via;
import com.viaversion.nbt.tag.CompoundTag;
import com.google.common.collect.HashBiMap;
import java.util.HashMap;
import com.google.common.collect.BiMap;
import java.util.Map;
import com.viaversion.viaversion.api.data.MappingDataBase;

public class MappingData1_13 extends MappingDataBase
{
    private final Map<String, int[]> blockTags;
    private final Map<String, int[]> itemTags;
    private final Map<String, int[]> fluidTags;
    private final BiMap<Short, String> oldEnchantmentsIds;
    private final Map<String, String> translateMapping;
    private final Map<String, String> mojangTranslation;
    private final BiMap<String, String> channelMappings;
    
    public MappingData1_13() {
        super("1.12", "1.13");
        this.blockTags = new HashMap<String, int[]>();
        this.itemTags = new HashMap<String, int[]>();
        this.fluidTags = new HashMap<String, int[]>();
        this.oldEnchantmentsIds = (BiMap<Short, String>)HashBiMap.create();
        this.translateMapping = new HashMap<String, String>();
        this.mojangTranslation = new HashMap<String, String>();
        this.channelMappings = (BiMap<String, String>)HashBiMap.create();
    }
    
    @Override
    protected void loadExtras(final CompoundTag data) {
        this.loadTags(this.blockTags, data.getCompoundTag("block_tags"));
        this.loadTags(this.itemTags, data.getCompoundTag("item_tags"));
        this.loadTags(this.fluidTags, data.getCompoundTag("fluid_tags"));
        final CompoundTag legacyEnchantments = data.getCompoundTag("legacy_enchantments");
        this.loadEnchantments((Map<Short, String>)this.oldEnchantmentsIds, legacyEnchantments);
        if (Via.getConfig().isSnowCollisionFix()) {
            this.blockMappings.setNewId(1248, 3416);
        }
        if (Via.getConfig().isInfestedBlocksFix()) {
            this.blockMappings.setNewId(1552, 1);
            this.blockMappings.setNewId(1553, 14);
            this.blockMappings.setNewId(1554, 3983);
            this.blockMappings.setNewId(1555, 3984);
            this.blockMappings.setNewId(1556, 3985);
            this.blockMappings.setNewId(1557, 3986);
        }
        final JsonObject object = MappingDataLoader.INSTANCE.loadFromDataDir("channelmappings-1.13.json");
        if (object != null) {
            for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
                final String oldChannel = entry.getKey();
                final String newChannel = entry.getValue().getAsString();
                if (!Key.isValid(newChannel)) {
                    this.getLogger().warning("Channel '" + newChannel + "' is not a valid 1.13 plugin channel, please check your configuration!");
                }
                else {
                    this.channelMappings.put((Object)oldChannel, (Object)newChannel);
                }
            }
        }
        final Map<String, String> translationMappingData = GsonUtil.getGson().fromJson(new InputStreamReader(MappingData1_13.class.getClassLoader().getResourceAsStream("assets/viaversion/data/mapping-lang-1.12-1.13.json")), new TypeToken<Map<String, String>>() {}.getType());
        String[] unmappedTranslationLines;
        try (final Reader reader = new InputStreamReader(MappingData1_13.class.getClassLoader().getResourceAsStream("assets/viaversion/data/en_US.properties"), StandardCharsets.UTF_8)) {
            unmappedTranslationLines = CharStreams.toString((Readable)reader).split("\n");
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        for (final String line : unmappedTranslationLines) {
            if (!line.isEmpty()) {
                final String[] keyAndTranslation = line.split("=", 2);
                if (keyAndTranslation.length == 2) {
                    final String key = keyAndTranslation[0];
                    final String translation = keyAndTranslation[1].replaceAll("%(\\d\\$)?d", "%$1s").trim();
                    this.mojangTranslation.put(key, translation);
                    if (translationMappingData.containsKey(key)) {
                        final String mappedKey = translationMappingData.get(key);
                        this.translateMapping.put(key, (mappedKey != null) ? mappedKey : key);
                    }
                }
            }
        }
    }
    
    @Override
    protected Mappings loadMappings(final CompoundTag data, final String key) {
        if (key.equals("blocks")) {
            return super.loadMappings(data, "blockstates");
        }
        if (key.equals("blockstates")) {
            return null;
        }
        return super.loadMappings(data, key);
    }
    
    @Override
    protected BiMappings loadBiMappings(final CompoundTag data, final String key) {
        if (key.equals("items")) {
            return (BiMappings)MappingDataLoader.INSTANCE.loadMappings(data, "items", size -> {
                final Int2IntBiHashMap map = new Int2IntBiHashMap(size);
                map.defaultReturnValue(-1);
                return map;
            }, Int2IntBiHashMap::put, (v, mappedSize) -> Int2IntMapBiMappings.of(v));
        }
        return super.loadBiMappings(data, key);
    }
    
    public static String validateNewChannel(final String newId) {
        if (!Key.isValid(newId)) {
            return null;
        }
        return Key.namespaced(newId);
    }
    
    private void loadTags(final Map<String, int[]> output, final CompoundTag newTags) {
        for (final Map.Entry<String, Tag> entry : newTags.entrySet()) {
            final IntArrayTag ids = entry.getValue();
            output.put(Key.namespaced(entry.getKey()), ids.getValue());
        }
    }
    
    private void loadEnchantments(final Map<Short, String> output, final CompoundTag enchantments) {
        for (final Map.Entry<String, Tag> enty : enchantments.entrySet()) {
            output.put(Short.parseShort(enty.getKey()), enty.getValue().getValue());
        }
    }
    
    public Map<String, int[]> getBlockTags() {
        return this.blockTags;
    }
    
    public Map<String, int[]> getItemTags() {
        return this.itemTags;
    }
    
    public Map<String, int[]> getFluidTags() {
        return this.fluidTags;
    }
    
    public BiMap<Short, String> getOldEnchantmentsIds() {
        return this.oldEnchantmentsIds;
    }
    
    public Map<String, String> getTranslateMapping() {
        return this.translateMapping;
    }
    
    public Map<String, String> getMojangTranslation() {
        return this.mojangTranslation;
    }
    
    public BiMap<String, String> getChannelMappings() {
        return this.channelMappings;
    }
}
