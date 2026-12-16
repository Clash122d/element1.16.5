// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import java.util.IdentityHashMap;

public interface PersistContext
{
    boolean add(final Object p0);
    
    default PersistContext create() {
        class Impl extends IdentityHashMap<Object, Object> implements PersistContext
        {
            Impl() {
                super(10);
            }
            
            @Override
            public boolean add(final Object entity) {
                return this.put(entity, entity) == null;
            }
        }
        
        return new Impl();
    }
}
