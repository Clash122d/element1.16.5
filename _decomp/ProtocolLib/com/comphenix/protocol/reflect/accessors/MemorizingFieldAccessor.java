// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.accessors;

import java.lang.reflect.Field;

final class MemorizingFieldAccessor implements FieldAccessor
{
    private static final Object NIL;
    private final FieldAccessor inner;
    private volatile Object fieldValue;
    
    public MemorizingFieldAccessor(final FieldAccessor inner) {
        this.fieldValue = MemorizingFieldAccessor.NIL;
        this.inner = inner;
    }
    
    @Override
    public Object get(final Object instance) {
        if (this.fieldValue == MemorizingFieldAccessor.NIL) {
            this.fieldValue = this.inner.get(instance);
        }
        return this.fieldValue;
    }
    
    @Override
    public void set(final Object instance, final Object value) {
        this.inner.set(instance, value);
        this.fieldValue = value;
    }
    
    @Override
    public Field getField() {
        return this.inner.getField();
    }
    
    static {
        NIL = new Object();
    }
}
