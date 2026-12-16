// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.entitydata;

import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes;

public final class EntityDataType extends ModernEntityDataType
{
    private final EntityDataTypes dataTypes;
    
    public EntityDataType(final EntityDataTypes dataTypes) {
        this.dataTypes = dataTypes;
    }
    
    @Override
    protected com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType getType(final int index) {
        return this.dataTypes.byId(index);
    }
}
