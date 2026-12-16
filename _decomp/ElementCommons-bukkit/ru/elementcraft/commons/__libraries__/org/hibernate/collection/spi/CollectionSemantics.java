// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Consumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface CollectionSemantics<CE, E>
{
    CollectionClassification getCollectionClassification();
    
    Class<?> getCollectionJavaType();
    
    CE instantiateRaw(final int p0, final CollectionPersister p1);
    
    PersistentCollection<E> instantiateWrapper(final Object p0, final CollectionPersister p1, final SharedSessionContractImplementor p2);
    
    PersistentCollection<E> wrap(final CE p0, final CollectionPersister p1, final SharedSessionContractImplementor p2);
    
    Iterator<E> getElementIterator(final CE p0);
    
    void visitElements(final CE p0, final Consumer<? super E> p1);
    
    default CollectionInitializerProducer createInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        return this.createInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, resultVariable, null, null, creationState);
    }
    
    default CollectionInitializerProducer createInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, final String resultVariable, final Fetch indexFetch, final Fetch elementFetch, final DomainResultCreationState creationState) {
        return InitializerProducerBuilder.createInitializerProducer(navigablePath, attributeMapping, this.getCollectionClassification(), fetchParent, selected, indexFetch, elementFetch, creationState);
    }
}
