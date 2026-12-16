// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.version;

import com.viaversion.viaversion.api.type.types.entitydata.EntityDataListType;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes;
import com.viaversion.viaversion.api.type.types.entitydata.EntityDataType;
import com.viaversion.viaversion.api.type.types.chunk.ChunkSectionType1_13;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_13;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.type.Type;

public final class Types1_13
{
    public static final Type<ChunkSection> CHUNK_SECTION;
    public static final ParticleType PARTICLE;
    public static final EntityDataTypes1_13 ENTITY_DATA_TYPES;
    public static final Type<EntityData> ENTITY_DATA;
    public static final Type<List<EntityData>> ENTITY_DATA_LIST;
    
    static {
        CHUNK_SECTION = new ChunkSectionType1_13();
        PARTICLE = new ParticleType();
        ENTITY_DATA_TYPES = new EntityDataTypes1_13(Types1_13.PARTICLE);
        ENTITY_DATA = new EntityDataType(Types1_13.ENTITY_DATA_TYPES);
        ENTITY_DATA_LIST = new EntityDataListType(Types1_13.ENTITY_DATA);
    }
}
