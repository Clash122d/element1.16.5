// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Consumer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import java.util.Collection;

public abstract class AbstractBagSemantics<E> implements BagSemantics<Collection<E>, E>
{
    @Override
    public Class<Collection> getCollectionJavaType() {
        return Collection.class;
    }
    
    @Override
    public Collection<E> instantiateRaw(final int anticipatedSize, final CollectionPersister collectionDescriptor) {
        if (anticipatedSize < 1) {
            return new ArrayList<E>();
        }
        return (Collection<E>)CollectionHelper.arrayList(anticipatedSize);
    }
    
    @Override
    public Iterator<E> getElementIterator(final Collection<E> rawCollection) {
        if (rawCollection == null) {
            return null;
        }
        return rawCollection.iterator();
    }
    
    @Override
    public void visitElements(final Collection<E> rawCollection, final Consumer<? super E> action) {
        if (rawCollection != null) {
            rawCollection.forEach(action);
        }
    }
    
    @Override
    public CollectionInitializerProducer createInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, final String resultVariable, final Fetch indexFetch, final Fetch elementFetch, final DomainResultCreationState creationState) {
        return InitializerProducerBuilder.createBagInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, elementFetch, creationState);
    }
}
