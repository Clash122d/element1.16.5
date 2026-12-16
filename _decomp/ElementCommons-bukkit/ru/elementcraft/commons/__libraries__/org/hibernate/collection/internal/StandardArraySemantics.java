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
import java.util.function.Consumer;
import java.util.Arrays;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentArrayHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;

public class StandardArraySemantics<E> implements CollectionSemantics<E[], E>
{
    public static final StandardArraySemantics<?> INSTANCE;
    
    private StandardArraySemantics() {
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.ARRAY;
    }
    
    @Override
    public Class<Object[]> getCollectionJavaType() {
        return Object[].class;
    }
    
    @Override
    public E[] instantiateRaw(final int anticipatedSize, final CollectionPersister collectionDescriptor) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public PersistentCollection<E> instantiateWrapper(final Object key, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentArrayHolder<E>(session, collectionDescriptor);
    }
    
    @Override
    public PersistentCollection<E> wrap(final E[] rawCollection, final CollectionPersister collectionDescriptor, final SharedSessionContractImplementor session) {
        return new PersistentArrayHolder<E>(session, rawCollection);
    }
    
    @Override
    public Iterator<E> getElementIterator(final E[] rawCollection) {
        return Arrays.stream(rawCollection).iterator();
    }
    
    @Override
    public void visitElements(final E[] array, final Consumer<? super E> action) {
        if (array == null) {
            return;
        }
        for (final E element : array) {
            action.accept(element);
        }
    }
    
    @Override
    public CollectionInitializerProducer createInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, final String resultVariable, final Fetch indexFetch, final Fetch elementFetch, final DomainResultCreationState creationState) {
        return InitializerProducerBuilder.createArrayInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, indexFetch, elementFetch, creationState);
    }
    
    static {
        INSTANCE = new StandardArraySemantics<Object>();
    }
}
