// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.entitydata.types;

import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;

public abstract class AbstractEntityDataTypes implements EntityDataTypes
{
    private final EntityDataType[] values;
    
    protected AbstractEntityDataTypes(final int values) {
        this.values = new EntityDataType[values];
    }
    
    @Override
    public EntityDataType byId(final int id) {
        return this.values[id];
    }
    
    @Override
    public EntityDataType[] values() {
        return this.values;
    }
    
    protected EntityDataType add(final int typeId, final Type<?> type) {
        final EntityDataType dataType = EntityDataType.create(typeId, type);
        return this.values[typeId] = dataType;
    }
}
