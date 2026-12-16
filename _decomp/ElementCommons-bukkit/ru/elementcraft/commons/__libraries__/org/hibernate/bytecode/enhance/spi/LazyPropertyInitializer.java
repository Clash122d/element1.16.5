// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi;

import java.util.Collections;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.io.Serializable;

public interface LazyPropertyInitializer
{
    public static final Serializable UNFETCHED_PROPERTY = new Serializable() {
        @Override
        public String toString() {
            return "<lazy>";
        }
        
        public Object readResolve() {
            return LazyPropertyInitializer.UNFETCHED_PROPERTY;
        }
    };
    
    Object initializeLazyProperty(final String p0, final Object p1, final SharedSessionContractImplementor p2);
    
    @Deprecated
    public interface InterceptorImplementor
    {
        default Set<String> getInitializedLazyAttributeNames() {
            return Collections.emptySet();
        }
        
        default void attributeInitialized(final String name) {
        }
    }
}
