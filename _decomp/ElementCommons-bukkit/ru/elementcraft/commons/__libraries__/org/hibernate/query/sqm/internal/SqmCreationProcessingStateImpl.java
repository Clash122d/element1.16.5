// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal.SqmPathRegistryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;

public class SqmCreationProcessingStateImpl implements SqmCreationProcessingState
{
    private final SqmCreationState creationState;
    private final SqmQuery<?> processingQuery;
    private final SqmPathRegistryImpl processingIndex;
    
    public SqmCreationProcessingStateImpl(final SqmQuery<?> processingQuery, final SqmCreationState creationState) {
        this.processingQuery = processingQuery;
        this.creationState = creationState;
        this.processingIndex = new SqmPathRegistryImpl(this);
    }
    
    @Override
    public SqmCreationProcessingState getParentProcessingState() {
        return null;
    }
    
    @Override
    public SqmQuery<?> getProcessingQuery() {
        return this.processingQuery;
    }
    
    @Override
    public SqmCreationState getCreationState() {
        return this.creationState;
    }
    
    @Override
    public SqmPathRegistry getPathRegistry() {
        return this.processingIndex;
    }
}
