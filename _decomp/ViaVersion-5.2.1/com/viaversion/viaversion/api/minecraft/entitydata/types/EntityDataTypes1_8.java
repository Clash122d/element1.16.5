// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.entitydata.types;

import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;

public enum EntityDataTypes1_8 implements EntityDataType
{
    BYTE((Type<?>)Types.BYTE), 
    SHORT((Type<?>)Types.SHORT), 
    INT((Type<?>)Types.INT), 
    FLOAT((Type<?>)Types.FLOAT), 
    STRING((Type<?>)Types.STRING), 
    ITEM((Type<?>)Types.ITEM1_8), 
    BLOCK_POSITION((Type<?>)Types.VECTOR), 
    ROTATIONS((Type<?>)Types.ROTATIONS);
    
    private final Type<?> type;
    
    private EntityDataTypes1_8(final Type<?> type) {
        this.type = type;
    }
    
    public static EntityDataTypes1_8 byId(final int id) {
        return values()[id];
    }
    
    @Override
    public int typeId() {
        return this.ordinal();
    }
    
    @Override
    public Type type() {
        return this.type;
    }
}
