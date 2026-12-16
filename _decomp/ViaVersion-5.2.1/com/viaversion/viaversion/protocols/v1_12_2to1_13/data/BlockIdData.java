// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.data;

import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.HashMap;
import java.util.Iterator;
import java.io.InputStream;
import java.io.IOException;
import java.util.logging.Level;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.google.common.collect.ObjectArrays;
import java.io.Reader;
import com.viaversion.viaversion.libs.gson.reflect.TypeToken;
import com.viaversion.viaversion.util.GsonUtil;
import java.io.InputStreamReader;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import java.util.Map;

public class BlockIdData
{
    public static final String[] PREVIOUS;
    public static final Map<String, String[]> blockIdMapping;
    public static final Map<String, String[]> fallbackReverseMapping;
    public static final Int2ObjectMap<String> numberIdToString;
    
    public static void init() {
        final InputStream stream = MappingData1_13.class.getClassLoader().getResourceAsStream("assets/viaversion/data/blockIds1.12to1.13.json");
        try (final InputStreamReader reader = new InputStreamReader(stream)) {
            final Map<String, String[]> map = GsonUtil.getGson().fromJson(reader, new TypeToken<Map<String, String[]>>() {}.getType());
            BlockIdData.blockIdMapping.putAll(map);
            for (final Map.Entry<String, String[]> entry : BlockIdData.blockIdMapping.entrySet()) {
                for (final String val : entry.getValue()) {
                    String[] previous = BlockIdData.fallbackReverseMapping.get(val);
                    if (previous == null) {
                        previous = BlockIdData.PREVIOUS;
                    }
                    BlockIdData.fallbackReverseMapping.put(val, (String[])ObjectArrays.concat((Object[])previous, (Object)entry.getKey()));
                }
            }
        }
        catch (final IOException e) {
            Protocol1_12_2To1_13.LOGGER.log(Level.SEVERE, "Failed to load block id mappings", e);
        }
        final InputStream blockS = MappingData1_13.class.getClassLoader().getResourceAsStream("assets/viaversion/data/blockNumberToString1.12.json");
        try (final InputStreamReader blockR = new InputStreamReader(blockS)) {
            final Map<Integer, String> map2 = GsonUtil.getGson().fromJson(blockR, new TypeToken<Map<Integer, String>>() {}.getType());
            BlockIdData.numberIdToString.putAll((Map<?, ?>)map2);
        }
        catch (final IOException e2) {
            Protocol1_12_2To1_13.LOGGER.log(Level.SEVERE, "Failed to load block number to string mappings", e2);
        }
    }
    
    static {
        PREVIOUS = new String[0];
        blockIdMapping = new HashMap<String, String[]>();
        fallbackReverseMapping = new HashMap<String, String[]>();
        numberIdToString = new Int2ObjectOpenHashMap<String>();
    }
}
