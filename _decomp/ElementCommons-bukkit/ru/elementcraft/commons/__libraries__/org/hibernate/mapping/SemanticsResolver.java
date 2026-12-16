// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;

@FunctionalInterface
@Deprecated
@Remove
public interface SemanticsResolver
{
    CollectionSemantics<?, ?> resolve(final CollectionType p0);
}
