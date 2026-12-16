// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;

public class SqmQueryPartCreationProcessingStateStandardImpl extends SqmCreationProcessingStateImpl
{
    private final SqmCreationProcessingState parentState;
    
    public SqmQueryPartCreationProcessingStateStandardImpl(final SqmCreationProcessingState parentState, final SqmQuery<?> processingQuery, final SqmCreationState creationState) {
        super(processingQuery, creationState);
        this.parentState = parentState;
    }
    
    @Override
    public SqmCreationProcessingState getParentProcessingState() {
        return this.parentState;
    }
}
