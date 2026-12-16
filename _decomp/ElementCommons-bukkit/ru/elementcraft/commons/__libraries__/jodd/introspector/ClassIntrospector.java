// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import java.util.Objects;

public interface ClassIntrospector
{
    default ClassIntrospector get() {
        return Implementation.classIntrospector;
    }
    
    ClassDescriptor lookup(final Class p0);
    
    void reset();
    
    public static class Implementation
    {
        private static ClassIntrospector classIntrospector;
        
        public static void set(final ClassIntrospector classIntrospector) {
            Objects.requireNonNull(classIntrospector);
            Implementation.classIntrospector = classIntrospector;
        }
        
        static {
            Implementation.classIntrospector = new CachingIntrospector();
        }
    }
}
