// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SqmCreationOptions
{
    default boolean useStrictJpaCompliance() {
        return false;
    }
    
    default boolean isPortableIntegerDivisionEnabled() {
        return false;
    }
}
