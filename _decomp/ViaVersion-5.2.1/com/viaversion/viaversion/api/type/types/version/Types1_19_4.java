// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.version;

import com.viaversion.viaversion.api.type.types.entitydata.EntityDataListType;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes;
import com.viaversion.viaversion.api.type.types.entitydata.EntityDataType;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_19_4;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;

public final class Types1_19_4
{
    public static final ParticleType PARTICLE;
    public static final EntityDataTypes1_19_4 ENTITY_DATA_TYPES;
    public static final Type<EntityData> ENTITY_DATA;
    public static final Type<List<EntityData>> ENTITY_DATA_LIST;
    
    static {
        PARTICLE = new ParticleType();
        ENTITY_DATA_TYPES = new EntityDataTypes1_19_4(Types1_19_4.PARTICLE);
        ENTITY_DATA = new EntityDataType(Types1_19_4.ENTITY_DATA_TYPES);
        ENTITY_DATA_LIST = new EntityDataListType(Types1_19_4.ENTITY_DATA);
    }
}
