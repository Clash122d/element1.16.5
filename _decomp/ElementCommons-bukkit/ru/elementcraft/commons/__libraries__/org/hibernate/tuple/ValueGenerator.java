// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.Session;

@Deprecated(since = "6.2", forRemoval = true)
public interface ValueGenerator<T>
{
    T generateValue(final Session p0, final Object p1);
    
    default T generateValue(final Session session, final Object owner, final Object currentValue) {
        return this.generateValue(session, owner);
    }
}
