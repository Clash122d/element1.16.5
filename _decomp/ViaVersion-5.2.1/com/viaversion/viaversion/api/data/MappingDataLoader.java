// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.data;

import com.viaversion.nbt.io.NBTIO;
import com.viaversion.viaversion.api.Via;
import java.util.logging.Logger;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap;
import java.util.ArrayList;
import java.util.List;
import com.google.common.annotations.Beta;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.IntArrayTag;
import java.util.Arrays;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import com.viaversion.viaversion.libs.gson.JsonIOException;
import java.io.IOException;
import com.viaversion.viaversion.libs.gson.JsonSyntaxException;
import java.io.Reader;
import com.viaversion.viaversion.util.GsonUtil;
import java.io.FileReader;
import java.io.File;
import com.viaversion.viaversion.libs.gson.JsonObject;
import java.util.Iterator;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.Tag;
import java.util.HashMap;
import java.util.Map;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.io.TagReader;

public class MappingDataLoader
{
    public static final MappingDataLoader INSTANCE;
    public static final TagReader<CompoundTag> MAPPINGS_READER;
    private static final Map<String, String[]> GLOBAL_IDENTIFIER_INDEXES;
    private static final byte DIRECT_ID = 0;
    private static final byte SHIFTS_ID = 1;
    private static final byte CHANGES_ID = 2;
    private static final byte IDENTITY_ID = 3;
    private final Map<String, CompoundTag> mappingsCache;
    private final Class<?> dataLoaderClass;
    private final String dataPath;
    private boolean cacheValid;
    
    public MappingDataLoader(final Class<?> dataLoaderClass, final String dataPath) {
        this.mappingsCache = new HashMap<String, CompoundTag>();
        this.cacheValid = true;
        this.dataLoaderClass = dataLoaderClass;
        this.dataPath = dataPath;
    }
    
    public static void loadGlobalIdentifiers() {
        final CompoundTag globalIdentifiers = MappingDataLoader.INSTANCE.loadNBT("identifier-table.nbt");
        for (final Map.Entry<String, Tag> entry : globalIdentifiers.entrySet()) {
            final ListTag<StringTag> value = entry.getValue();
            final String[] array = new String[value.size()];
            for (int i = 0, size = value.size(); i < size; ++i) {
                array[i] = value.get(i).getValue();
            }
            MappingDataLoader.GLOBAL_IDENTIFIER_INDEXES.put(entry.getKey(), array);
        }
    }
    
    public String identifierFromGlobalId(final String registry, final int globalId) {
        final String[] array = MappingDataLoader.GLOBAL_IDENTIFIER_INDEXES.get(registry);
        if (array == null) {
            throw new IllegalArgumentException("Unknown global identifier key: " + registry);
        }
        if (globalId < 0 || globalId >= array.length) {
            throw new IllegalArgumentException("Unknown global identifier index: " + globalId);
        }
        return array[globalId];
    }
    
    public void clearCache() {
        this.mappingsCache.clear();
        this.cacheValid = false;
    }
    
    public JsonObject loadFromDataDir(final String name) {
        final File file = new File(this.getDataFolder(), name);
        if (!file.exists()) {
            return this.loadData(name);
        }
        try (final FileReader reader = new FileReader(file)) {
            return GsonUtil.getGson().fromJson(reader, JsonObject.class);
        }
        catch (final JsonSyntaxException e) {
            this.getLogger().warning(name + " is badly formatted!");
            throw new RuntimeException(e);
        }
        catch (final IOException | JsonIOException e2) {
            throw new RuntimeException(e2);
        }
    }
    
    public JsonObject loadData(final String name) {
        final InputStream stream = this.getResource(name);
        if (stream == null) {
            return null;
        }
        try (final InputStreamReader reader = new InputStreamReader(stream)) {
            return GsonUtil.getGson().fromJson(reader, JsonObject.class);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public CompoundTag loadNBT(final String name, final boolean cache) {
        if (!this.cacheValid) {
            return this.loadNBTFromFile(name);
        }
        CompoundTag data = this.mappingsCache.get(name);
        if (data != null) {
            return data;
        }
        data = this.loadNBTFromFile(name);
        if (cache && data != null) {
            this.mappingsCache.put(name, data);
        }
        return data;
    }
    
    public CompoundTag loadNBT(final String name) {
        return this.loadNBT(name, false);
    }
    
    public CompoundTag loadNBTFromFile(final String name) {
        final InputStream resource = this.getResource(name);
        if (resource == null) {
            return null;
        }
        try (final InputStream stream = new BufferedInputStream(resource)) {
            return MappingDataLoader.MAPPINGS_READER.read(stream);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public Mappings loadMappings(final CompoundTag mappingsTag, final String key) {
        return this.loadMappings(mappingsTag, key, size -> {
            final int[] array = new int[size];
            Arrays.fill(array, -1);
            return array;
        }, (array, id, mappedId) -> array[id] = mappedId, IntArrayMappings::of);
    }
    
    @Beta
    public <M extends Mappings, V> Mappings loadMappings(final CompoundTag mappingsTag, final String key, final MappingHolderSupplier<V> holderSupplier, final AddConsumer<V> addConsumer, final MappingsSupplier<M, V> mappingsSupplier) {
        final CompoundTag tag = mappingsTag.getCompoundTag(key);
        if (tag == null) {
            return null;
        }
        final int mappedSize = tag.getIntTag("mappedSize").asInt();
        final byte strategy = tag.getByteTag("id").asByte();
        if (strategy == 0) {
            final IntArrayTag valuesTag = tag.getIntArrayTag("val");
            return IntArrayMappings.of(valuesTag.getValue(), mappedSize);
        }
        V mappings;
        if (strategy == 1) {
            final int[] shiftsAt = tag.getIntArrayTag("at").getValue();
            final int[] shiftsTo = tag.getIntArrayTag("to").getValue();
            final int size = tag.getIntTag("size").asInt();
            mappings = holderSupplier.get(size);
            if (shiftsAt[0] != 0) {
                for (int to = shiftsAt[0], id = 0; id < to; ++id) {
                    addConsumer.addTo(mappings, id, id);
                }
            }
            for (int i = 0; i < shiftsAt.length; ++i) {
                final boolean isLast = i == shiftsAt.length - 1;
                final int from = shiftsAt[i];
                final int to2 = isLast ? size : shiftsAt[i + 1];
                int mappedId = shiftsTo[i];
                for (int id2 = from; id2 < to2; ++id2) {
                    addConsumer.addTo(mappings, id2, mappedId++);
                }
            }
        }
        else if (strategy == 2) {
            final int[] changesAt = tag.getIntArrayTag("at").getValue();
            final int[] values = tag.getIntArrayTag("val").getValue();
            final int size = tag.getIntTag("size").asInt();
            final boolean fillBetween = tag.get("nofill") == null;
            mappings = holderSupplier.get(size);
            int nextUnhandledId = 0;
            for (int j = 0; j < changesAt.length; ++j) {
                final int changedId = changesAt[j];
                if (fillBetween) {
                    for (int id3 = nextUnhandledId; id3 < changedId; ++id3) {
                        addConsumer.addTo(mappings, id3, id3);
                    }
                    nextUnhandledId = changedId + 1;
                }
                addConsumer.addTo(mappings, changedId, values[j]);
            }
        }
        else {
            if (strategy == 3) {
                final IntTag sizeTag = tag.getIntTag("size");
                return new IdentityMappings(sizeTag.asInt(), mappedSize);
            }
            throw new IllegalArgumentException("Unknown serialization strategy: " + strategy);
        }
        return mappingsSupplier.create(mappings, mappedSize);
    }
    
    public List<String> identifiersFromGlobalIds(final CompoundTag mappingsTag, final String key) {
        final Mappings mappings = this.loadMappings(mappingsTag, key);
        if (mappings == null) {
            return null;
        }
        final List<String> identifiers = new ArrayList<String>(mappings.size());
        for (int i = 0; i < mappings.size(); ++i) {
            identifiers.add(this.identifierFromGlobalId(key, mappings.getNewId(i)));
        }
        return identifiers;
    }
    
    public Object2IntMap<String> indexedObjectToMap(final JsonObject object) {
        final Object2IntMap<String> map = new Object2IntOpenHashMap<String>(object.size());
        map.defaultReturnValue(-1);
        for (final Map.Entry<String, JsonElement> entry : object.entrySet()) {
            map.put(entry.getValue().getAsString(), Integer.parseInt(entry.getKey()));
        }
        return map;
    }
    
    public Object2IntMap<String> arrayToMap(final JsonArray array) {
        final Object2IntMap<String> map = new Object2IntOpenHashMap<String>(array.size());
        map.defaultReturnValue(-1);
        for (int i = 0; i < array.size(); ++i) {
            map.put(array.get(i).getAsString(), i);
        }
        return map;
    }
    
    public Logger getLogger() {
        return Via.getPlatform().getLogger();
    }
    
    public File getDataFolder() {
        return Via.getPlatform().getDataFolder();
    }
    
    public InputStream getResource(final String name) {
        return this.dataLoaderClass.getClassLoader().getResourceAsStream(this.dataPath + name);
    }
    
    static {
        INSTANCE = new MappingDataLoader(MappingDataLoader.class, "assets/viaversion/data/");
        MAPPINGS_READER = NBTIO.reader(CompoundTag.class).named();
        GLOBAL_IDENTIFIER_INDEXES = new HashMap<String, String[]>();
    }
    
    @FunctionalInterface
    public interface MappingHolderSupplier<T>
    {
        T get(final int p0);
    }
    
    @FunctionalInterface
    public interface AddConsumer<T>
    {
        void addTo(final T p0, final int p1, final int p2);
    }
    
    @FunctionalInterface
    public interface MappingsSupplier<T extends Mappings, V>
    {
        T create(final V p0, final int p1);
    }
}
