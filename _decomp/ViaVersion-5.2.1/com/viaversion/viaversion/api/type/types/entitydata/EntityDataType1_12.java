// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.entitydata;

import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_12;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;

public class EntityDataType1_12 extends ModernEntityDataType
{
    @Override
    protected EntityDataType getType(final int index) {
        return EntityDataTypes1_12.byId(index);
    }
}
