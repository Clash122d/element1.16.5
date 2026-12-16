// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.entitydata.types;

import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;

public enum EntityDataTypes1_12 implements EntityDataType
{
    BYTE((Type<?>)Types.BYTE), 
    VAR_INT((Type<?>)Types.VAR_INT), 
    FLOAT((Type<?>)Types.FLOAT), 
    STRING((Type<?>)Types.STRING), 
    COMPONENT((Type<?>)Types.COMPONENT), 
    ITEM((Type<?>)Types.ITEM1_8), 
    BOOLEAN((Type<?>)Types.BOOLEAN), 
    ROTATIONS((Type<?>)Types.ROTATIONS), 
    BLOCK_POSITION((Type<?>)Types.BLOCK_POSITION1_8), 
    OPTIONAL_BLOCK_POSITION((Type<?>)Types.OPTIONAL_POSITION1_8), 
    DIRECTION((Type<?>)Types.VAR_INT), 
    OPTIONAL_UUID((Type<?>)Types.OPTIONAL_UUID), 
    OPTIONAL_BLOCK_STATE((Type<?>)Types.VAR_INT), 
    COMPOUND_TAG((Type<?>)Types.NAMED_COMPOUND_TAG);
    
    private final Type<?> type;
    
    private EntityDataTypes1_12(final Type<?> type) {
        this.type = type;
    }
    
    public static EntityDataTypes1_12 byId(final int id) {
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
