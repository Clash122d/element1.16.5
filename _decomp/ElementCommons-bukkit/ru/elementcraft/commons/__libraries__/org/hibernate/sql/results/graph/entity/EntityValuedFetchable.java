// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;

public interface EntityValuedFetchable extends Fetchable, EntityValuedModelPart
{
    EntityFetch generateFetch(final FetchParent p0, final NavigablePath p1, final FetchTiming p2, final boolean p3, final String p4, final DomainResultCreationState p5);
    
    boolean isOptional();
    
    boolean isUnwrapProxy();
}
