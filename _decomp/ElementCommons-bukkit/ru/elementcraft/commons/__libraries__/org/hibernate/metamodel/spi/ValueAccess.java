// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ValueAccess
{
    Object[] getValues();
    
    default <T> T getValue(final int i, final Class<T> clazz) {
        return clazz.cast(this.getValues()[i]);
    }
    
    default Object getOwner() {
        return null;
    }
}
