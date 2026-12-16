// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_16_1to1_16_2.data;

import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.util.TagUtil;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import java.util.HashMap;
import com.viaversion.nbt.tag.CompoundTag;
import java.util.Map;
import com.viaversion.viaversion.api.data.MappingDataBase;

public class MappingData1_16_2 extends MappingDataBase
{
    private final Map<String, CompoundTag> dimensionDataMap;
    private CompoundTag dimensionRegistry;
    
    public MappingData1_16_2() {
        super("1.16", "1.16.2");
        this.dimensionDataMap = new HashMap<String, CompoundTag>();
    }
    
    public void loadExtras(final CompoundTag data) {
        this.dimensionRegistry = MappingDataLoader.INSTANCE.loadNBTFromFile("dimension-registry-1.16.2.nbt");
        final ListTag<CompoundTag> dimensions = TagUtil.getRegistryEntries(this.dimensionRegistry, "dimension_type");
        for (final CompoundTag dimension : dimensions) {
            final CompoundTag dimensionData = dimension.getCompoundTag("element").copy();
            this.dimensionDataMap.put(dimension.getStringTag("name").getValue(), dimensionData);
        }
    }
    
    public Map<String, CompoundTag> getDimensionDataMap() {
        return this.dimensionDataMap;
    }
    
    public CompoundTag getDimensionRegistry() {
        return this.dimensionRegistry.copy();
    }
}
