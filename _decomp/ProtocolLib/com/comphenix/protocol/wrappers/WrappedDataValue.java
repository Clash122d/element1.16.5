// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;

public class WrappedDataValue extends AbstractWrapper
{
    private static final Class<?> HANDLE_TYPE;
    private static ConstructorAccessor constructor;
    private final StructureModifier<Object> modifier;
    
    public WrappedDataValue(final Object handle) {
        super(WrappedDataValue.HANDLE_TYPE);
        this.setHandle(handle);
        this.modifier = new StructureModifier<Object>(this.handleType).withTarget(handle);
    }
    
    public WrappedDataValue(final int index, final WrappedDataWatcher.Serializer serializer, final Object value) {
        this(newHandle(index, serializer, value));
    }
    
    public static WrappedDataValue fromWrappedValue(final int index, final WrappedDataWatcher.Serializer serializer, final Object value) {
        return new WrappedDataValue(index, serializer, (value == null) ? null : WrappedWatchableObject.getUnwrapped(value));
    }
    
    private static Object newHandle(final int index, final WrappedDataWatcher.Serializer serializer, final Object value) {
        if (WrappedDataValue.constructor == null) {
            WrappedDataValue.constructor = Accessors.getConstructorAccessor(WrappedDataValue.HANDLE_TYPE.getConstructors()[0]);
        }
        return WrappedDataValue.constructor.invoke(index, serializer.getHandle(), value);
    }
    
    public int getIndex() {
        return this.modifier.withType(Integer.TYPE).read(0);
    }
    
    public void setIndex(final int index) {
        this.modifier.withType(Integer.TYPE).write(0, index);
    }
    
    public WrappedDataWatcher.Serializer getSerializer() {
        final Object serializer = this.modifier.readSafely(1);
        if (serializer == null) {
            return null;
        }
        final WrappedDataWatcher.Serializer wrapper = WrappedDataWatcher.Registry.fromHandle(serializer);
        if (wrapper != null) {
            return wrapper;
        }
        return new WrappedDataWatcher.Serializer(null, serializer, false);
    }
    
    public void setSerializer(final WrappedDataWatcher.Serializer serializer) {
        this.modifier.writeSafely(1, (serializer == null) ? null : serializer.getHandle());
    }
    
    public Object getValue() {
        return WrappedWatchableObject.getWrapped(this.getRawValue());
    }
    
    public void setValue(final Object value) {
        this.setRawValue(WrappedWatchableObject.getUnwrapped(value));
    }
    
    public Object getRawValue() {
        return this.modifier.readSafely(2);
    }
    
    public void setRawValue(final Object value) {
        this.modifier.writeSafely(2, value);
    }
    
    static {
        HANDLE_TYPE = MinecraftReflection.getNullableNMS("network.syncher.SynchedEntityData$DataValue", "network.syncher.DataWatcher$b", "network.syncher.DataWatcher$c");
    }
}
