// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;

public interface CompositeTypeImplementor extends CompositeType
{
    void injectMappingModelPart(final EmbeddableValuedModelPart p0, final MappingModelCreationProcess p1);
    
    EmbeddableValuedModelPart getMappingModelPart();
}
