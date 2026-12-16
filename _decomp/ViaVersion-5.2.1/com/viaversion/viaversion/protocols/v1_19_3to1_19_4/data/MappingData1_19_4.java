// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_19_3to1_19_4.data;

import com.viaversion.viaversion.api.data.MappingDataLoader;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.data.MappingDataBase;

public final class MappingData1_19_4 extends MappingDataBase
{
    private CompoundTag damageTypesRegistry;
    
    public MappingData1_19_4() {
        super("1.19.3", "1.19.4");
    }
    
    @Override
    protected void loadExtras(final CompoundTag data) {
        this.damageTypesRegistry = MappingDataLoader.INSTANCE.loadNBTFromFile("damage-types-1.19.4.nbt");
    }
    
    public CompoundTag damageTypesRegistry() {
        return this.damageTypesRegistry.copy();
    }
}
