// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.InitializerProducerBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionInitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentList;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Consumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;

public class StandardListSemantics<E> implements CollectionSemantics<List<E>, E>
{
    public static final StandardListSemantics<?> INSTANCE;
    
    private StandardListSemantics() {
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.LIST;
    }
    
    @Override
    public Class<List> getCollectionJavaType() {
        return List.class;
    }
    
    @Override
    public List<E> instantiateRaw(final int anticipatedSize, final CollectionPersister collectionDescriptor) {
        return (List<E>)CollectionHelper.arrayList(anticipatedSize);
    }
    
    @Override
    public Iterator<E> getElementIterator(final List<E> rawCollection) {
        return rawCollection.iterator();
    }
    
    @Override
    public void visitElements(final List<E> rawCollection, final Consumer<? super E> action) {
        rawCollection.forEach(action);
    }
    
    @Override
    public PersistentCollection<E> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentList<E>(session);
    }
    
    @Override
    public PersistentCollection<E> wrap(final List<E> rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentList<E>(session, rawCollection);
    }
    
    @Override
    public CollectionInitializerProducer createInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, final String resultVariable, final Fetch indexFetch, final Fetch elementFetch, final DomainResultCreationState creationState) {
        return InitializerProducerBuilder.createListInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, indexFetch, elementFetch, creationState);
    }
    
    static {
        INSTANCE = new StandardListSemantics<Object>();
    }
}
