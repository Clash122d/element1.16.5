// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.InitializerProducerBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionInitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Consumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;

public class CustomCollectionTypeSemantics<CE, E> implements CollectionSemantics<CE, E>
{
    private final CollectionType collectionType;
    
    public CustomCollectionTypeSemantics(final CollectionType collectionType) {
        this.collectionType = collectionType;
    }
    
    public CollectionType getCollectionType() {
        return this.collectionType;
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return this.collectionType.getCollectionClassification();
    }
    
    @Override
    public Class<?> getCollectionJavaType() {
        return this.collectionType.getReturnedClass();
    }
    
    @Override
    public CE instantiateRaw(final int anticipatedSize, final CollectionPersister collectionDescriptor) {
        return (CE)this.collectionType.instantiate(anticipatedSize);
    }
    
    @Override
    public Iterator<E> getElementIterator(final CE rawCollection) {
        return (Iterator<E>)this.collectionType.getElementsIterator(rawCollection);
    }
    
    @Override
    public void visitElements(final CE rawCollection, final Consumer<? super E> action) {
        this.getElementIterator(rawCollection).forEachRemaining(action);
    }
    
    @Override
    public CollectionInitializerProducer createInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, final String resultVariable, final Fetch indexFetch, final Fetch elementFetch, final DomainResultCreationState creationState) {
        return InitializerProducerBuilder.createCollectionTypeWrapperInitializerProducer(navigablePath, attributeMapping, this.getCollectionClassification(), fetchParent, selected, indexFetch, elementFetch, creationState);
    }
    
    @Override
    public PersistentCollection<E> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return (PersistentCollection<E>)this.collectionType.instantiate(session, collectionDescriptor, key);
    }
    
    @Override
    public PersistentCollection<E> wrap(final CE rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return (PersistentCollection<E>)this.collectionType.wrap(session, rawCollection);
    }
}
