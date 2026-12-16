// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public interface EntityLoader extends Loader
{
    EntityMappingType getLoadable();
}
