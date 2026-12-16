// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.version;

import com.viaversion.viaversion.api.type.types.chunk.ChunkSectionType1_8;
import com.viaversion.viaversion.api.type.types.entitydata.EntityDataListType;
import com.viaversion.viaversion.api.type.types.entitydata.EntityDataType1_8;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.type.Type;

public final class Types1_8
{
    public static final Type<EntityData> ENTITY_DATA;
    public static final Type<List<EntityData>> ENTITY_DATA_LIST;
    public static final Type<ChunkSection> CHUNK_SECTION;
    
    static {
        ENTITY_DATA = new EntityDataType1_8();
        ENTITY_DATA_LIST = new EntityDataListType(Types1_8.ENTITY_DATA);
        CHUNK_SECTION = new ChunkSectionType1_8();
    }
}
