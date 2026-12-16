// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class DelayedCollectionInitializer extends AbstractNonJoinCollectionInitializer<CollectionInitializerData>
{
    public DelayedCollectionInitializer(final NavigablePath fetchedPath, final PluralAttributeMapping fetchedMapping, final InitializerParent<?> parent, final DomainResult<?> collectionKeyResult, final AssemblerCreationState creationState) {
        super(fetchedPath, fetchedMapping, parent, collectionKeyResult, false, creationState);
    }
    
    @Override
    public void resolveInstance(final CollectionInitializerData data) {
        this.resolveInstance(data, false);
    }
    
    @Override
    public void resolveInstance(final Object instance, final CollectionInitializerData data) {
        this.resolveInstance(instance, data, false);
    }
    
    @Override
    public boolean isEager() {
        return false;
    }
    
    @Override
    public boolean hasLazySubInitializers() {
        return false;
    }
    
    @Override
    public String toString() {
        return "DelayedCollectionInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
}
