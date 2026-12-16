// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;

public interface HqlInterpretation<R>
{
    SqmStatement<R> getSqmStatement();
    
    ParameterMetadataImplementor getParameterMetadata();
    
    DomainParameterXref getDomainParameterXref();
    
    void validateResultType(final Class<?> p0);
}
