// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.accessors;

import java.lang.reflect.Constructor;

public interface ConstructorAccessor
{
    public static final ConstructorAccessor NO_OP_ACCESSOR = new ConstructorAccessor() {
        @Override
        public Object invoke(final Object... args) {
            return null;
        }
        
        @Override
        public Constructor<?> getConstructor() {
            return null;
        }
    };
    
    Object invoke(final Object... p0);
    
    Constructor<?> getConstructor();
}
