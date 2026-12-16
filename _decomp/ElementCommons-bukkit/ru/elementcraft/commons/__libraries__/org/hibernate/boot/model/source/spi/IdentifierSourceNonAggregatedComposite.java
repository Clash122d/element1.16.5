// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.List;

public interface IdentifierSourceNonAggregatedComposite extends CompositeIdentifierSource
{
    List<SingularAttributeSource> getAttributeSourcesMakingUpIdentifier();
    
    EmbeddableSource getIdClassSource();
}
