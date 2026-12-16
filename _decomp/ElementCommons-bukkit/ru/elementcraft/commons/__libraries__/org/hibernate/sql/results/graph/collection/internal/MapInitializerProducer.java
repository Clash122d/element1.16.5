// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionInitializerProducer;

public class MapInitializerProducer implements CollectionInitializerProducer
{
    private final PluralAttributeMapping mapDescriptor;
    private final Fetch mapKeyFetch;
    private final Fetch mapValueFetch;
    
    public MapInitializerProducer(final PluralAttributeMapping mapDescriptor, final Fetch mapKeyFetch, final Fetch mapValueFetch) {
        this.mapDescriptor = mapDescriptor;
        this.mapKeyFetch = mapKeyFetch;
        this.mapValueFetch = mapValueFetch;
    }
    
    @Override
    public CollectionInitializer<?> produceInitializer(final NavigablePath navigablePath, final PluralAttributeMapping attribute, final InitializerParent<?> parent, final LockMode lockMode, final DomainResult<?> collectionKeyResult, final DomainResult<?> collectionValueKeyResult, final boolean isResultInitializer, final AssemblerCreationState creationState) {
        return new MapInitializer(navigablePath, this.mapDescriptor, parent, lockMode, collectionKeyResult, collectionValueKeyResult, isResultInitializer, creationState, this.mapKeyFetch, this.mapValueFetch);
    }
}
