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

public class ListInitializerProducer implements CollectionInitializerProducer
{
    private final PluralAttributeMapping attributeMapping;
    private final Fetch listIndexFetch;
    private final Fetch elementFetch;
    
    public ListInitializerProducer(final PluralAttributeMapping attributeMapping, final Fetch listIndexFetch, final Fetch elementFetch) {
        this.attributeMapping = attributeMapping;
        this.listIndexFetch = listIndexFetch;
        this.elementFetch = elementFetch;
    }
    
    @Override
    public CollectionInitializer<?> produceInitializer(final NavigablePath navigablePath, final PluralAttributeMapping attribute, final InitializerParent<?> parent, final LockMode lockMode, final DomainResult<?> collectionKeyResult, final DomainResult<?> collectionValueKeyResult, final boolean isResultInitializer, final AssemblerCreationState creationState) {
        return new ListInitializer(navigablePath, this.attributeMapping, parent, lockMode, collectionKeyResult, collectionValueKeyResult, isResultInitializer, creationState, this.listIndexFetch, this.elementFetch);
    }
}
