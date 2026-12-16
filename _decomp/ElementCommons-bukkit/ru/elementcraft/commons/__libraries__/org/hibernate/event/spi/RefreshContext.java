// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import java.util.IdentityHashMap;

public interface RefreshContext
{
    boolean add(final Object p0);
    
    default boolean isEmpty() {
        return false;
    }
    
    default RefreshContext create() {
        class Impl extends IdentityHashMap<Object, Object> implements RefreshContext
        {
            Impl() {
                super(10);
            }
            
            @Override
            public boolean add(final Object entity) {
                return this.put(entity, entity) == null;
            }
            
            @Override
            public boolean isEmpty() {
                return this.size() == 0;
            }
        }
        
        return new Impl();
    }
}
