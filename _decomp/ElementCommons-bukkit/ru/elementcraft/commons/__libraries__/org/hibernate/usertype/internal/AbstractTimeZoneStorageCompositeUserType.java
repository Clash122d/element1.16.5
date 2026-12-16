// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype.internal;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;

public abstract class AbstractTimeZoneStorageCompositeUserType<T> implements CompositeUserType<T>
{
    public static final String INSTANT_NAME = "instant";
    public static final String ZONE_OFFSET_NAME = "zoneOffset";
    
    @Override
    public boolean equals(final T x, final T y) {
        return x.equals(y);
    }
    
    @Override
    public int hashCode(final T x) {
        return x.hashCode();
    }
    
    @Override
    public T deepCopy(final T value) {
        return value;
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Override
    public Serializable disassemble(final T value) {
        return (Serializable)value;
    }
    
    @Override
    public T assemble(final Serializable cached, final Object owner) {
        return (T)cached;
    }
    
    @Override
    public T replace(final T detached, final T managed, final Object owner) {
        return detached;
    }
}
