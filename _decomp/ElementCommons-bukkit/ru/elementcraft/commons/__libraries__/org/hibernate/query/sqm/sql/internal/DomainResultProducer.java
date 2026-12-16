// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;

public interface DomainResultProducer<T>
{
    DomainResult<T> createDomainResult(final String p0, final DomainResultCreationState p1);
    
    void applySqlSelections(final DomainResultCreationState p0);
}
