// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SqmCreationProcessingState
{
    SqmCreationProcessingState getParentProcessingState();
    
    SqmQuery<?> getProcessingQuery();
    
    SqmCreationState getCreationState();
    
    SqmPathRegistry getPathRegistry();
}
