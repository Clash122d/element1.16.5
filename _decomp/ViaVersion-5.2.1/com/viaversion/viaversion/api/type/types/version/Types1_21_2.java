// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.version;

import com.viaversion.viaversion.api.type.types.entitydata.EntityDataListType;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes;
import com.viaversion.viaversion.api.type.types.entitydata.EntityDataType;
import com.viaversion.viaversion.api.type.types.item.ItemCostType1_20_5;
import com.viaversion.viaversion.api.type.types.ArrayType;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_21_2;
import com.viaversion.viaversion.api.minecraft.Particle;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.types.item.ItemType1_20_5;
import com.viaversion.viaversion.api.minecraft.data.StructuredData;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.types.item.StructuredDataType;

public final class Types1_21_2
{
    public static final StructuredDataType STRUCTURED_DATA;
    public static final Type<StructuredData<?>[]> STRUCTURED_DATA_ARRAY;
    public static final ItemType1_20_5 ITEM;
    public static final Type<Item[]> ITEM_ARRAY;
    public static final Type<Item> ITEM_COST;
    public static final Type<Item> OPTIONAL_ITEM_COST;
    public static final ParticleType PARTICLE;
    public static final Type<Particle[]> PARTICLES;
    public static final EntityDataTypes1_21_2 ENTITY_DATA_TYPES;
    public static final Type<EntityData> ENTITY_DATA;
    public static final Type<List<EntityData>> ENTITY_DATA_LIST;
    
    static {
        STRUCTURED_DATA = new StructuredDataType();
        STRUCTURED_DATA_ARRAY = new ArrayType((Type<Object>)Types1_21_2.STRUCTURED_DATA);
        ITEM = new ItemType1_20_5(Types1_21_2.STRUCTURED_DATA);
        ITEM_ARRAY = new ArrayType((Type<Object>)Types1_21_2.ITEM);
        ITEM_COST = new ItemCostType1_20_5(Types1_21_2.STRUCTURED_DATA_ARRAY);
        OPTIONAL_ITEM_COST = new ItemCostType1_20_5.OptionalItemCostType(Types1_21_2.ITEM_COST);
        PARTICLE = new ParticleType();
        PARTICLES = new ArrayType((Type<Object>)Types1_21_2.PARTICLE);
        ENTITY_DATA_TYPES = new EntityDataTypes1_21_2(Types1_21_2.ITEM, Types1_21_2.PARTICLE, Types1_21_2.PARTICLES);
        ENTITY_DATA = new EntityDataType(Types1_21_2.ENTITY_DATA_TYPES);
        ENTITY_DATA_LIST = new EntityDataListType(Types1_21_2.ENTITY_DATA);
    }
}
