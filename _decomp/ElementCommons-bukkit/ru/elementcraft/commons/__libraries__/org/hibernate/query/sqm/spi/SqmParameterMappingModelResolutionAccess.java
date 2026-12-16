// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;

@FunctionalInterface
public interface SqmParameterMappingModelResolutionAccess
{
     <T> MappingModelExpressible<T> getResolvedMappingModelType(final SqmParameter<T> p0);
}
