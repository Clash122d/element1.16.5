// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.accessors;

import java.lang.reflect.Field;

public interface FieldAccessor
{
    public static final FieldAccessor NO_OP_ACCESSOR = new FieldAccessor() {
        @Override
        public Object get(final Object instance) {
            return null;
        }
        
        @Override
        public void set(final Object instance, final Object value) {
        }
        
        @Override
        public Field getField() {
            return null;
        }
    };
    
    Object get(final Object p0);
    
    void set(final Object p0, final Object p1);
    
    Field getField();
}
