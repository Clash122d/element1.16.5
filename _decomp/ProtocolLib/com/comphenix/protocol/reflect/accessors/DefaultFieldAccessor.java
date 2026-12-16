// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.accessors;

import com.google.common.base.Preconditions;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;

final class DefaultFieldAccessor implements FieldAccessor
{
    private final Field field;
    private final boolean staticField;
    private final MethodHandle setter;
    private final MethodHandle getter;
    
    public DefaultFieldAccessor(final Field field, final MethodHandle setter, final MethodHandle getter, final boolean staticField) {
        this.field = (Field)Preconditions.checkNotNull((Object)field, (Object)"field");
        this.setter = (MethodHandle)Preconditions.checkNotNull((Object)setter, (Object)"setter");
        this.getter = (MethodHandle)Preconditions.checkNotNull((Object)getter, (Object)"getter");
        this.staticField = staticField;
    }
    
    @Override
    public Object get(final Object instance) {
        try {
            return this.staticField ? this.getter.invokeExact() : this.getter.invokeExact(instance);
        }
        catch (final Throwable throwable) {
            throw new IllegalStateException("Unable to read field value of " + this.field, throwable);
        }
    }
    
    @Override
    public void set(final Object instance, final Object value) {
        try {
            if (this.staticField) {
                this.setter.invokeExact(value);
            }
            else {
                this.setter.invokeExact(instance, value);
            }
        }
        catch (final Throwable throwable) {
            throw new IllegalStateException("Unable to set value of field " + this.field, throwable);
        }
    }
    
    @Override
    public Field getField() {
        return this.field;
    }
}
