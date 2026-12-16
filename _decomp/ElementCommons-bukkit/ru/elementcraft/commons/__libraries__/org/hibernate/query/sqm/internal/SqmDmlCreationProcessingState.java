// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;

public class SqmDmlCreationProcessingState extends SqmCreationProcessingStateImpl
{
    public SqmDmlCreationProcessingState(final SqmQuery<?> processingQuery, final SqmCreationState creationState) {
        super(processingQuery, creationState);
    }
}
