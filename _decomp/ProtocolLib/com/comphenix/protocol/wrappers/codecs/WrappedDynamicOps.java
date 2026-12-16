// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers.codecs;

import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.wrappers.AbstractWrapper;

public class WrappedDynamicOps extends AbstractWrapper
{
    private static final Class<?> HANDLE_TYPE;
    public static final FieldAccessor NBT_ACCESSOR;
    public static final FieldAccessor[] JSON_ACCESSORS;
    
    private WrappedDynamicOps(final Object handle) {
        super(WrappedDynamicOps.HANDLE_TYPE);
        this.setHandle(handle);
    }
    
    public static WrappedDynamicOps fromHandle(final Object handle) {
        return new WrappedDynamicOps(handle);
    }
    
    public static WrappedDynamicOps json(final boolean compressed) {
        return fromHandle(WrappedDynamicOps.JSON_ACCESSORS[compressed].get(null));
    }
    
    public static WrappedDynamicOps nbt() {
        return fromHandle(WrappedDynamicOps.NBT_ACCESSOR);
    }
    
    static {
        HANDLE_TYPE = MinecraftReflection.getDynamicOpsClass();
        NBT_ACCESSOR = Accessors.getFieldAccessor(MinecraftReflection.getNbtOpsClass(), MinecraftReflection.getNbtOpsClass(), false);
        JSON_ACCESSORS = Accessors.getFieldAccessorArray(MinecraftReflection.getJsonOpsClass(), MinecraftReflection.getJsonOpsClass(), false);
    }
}
