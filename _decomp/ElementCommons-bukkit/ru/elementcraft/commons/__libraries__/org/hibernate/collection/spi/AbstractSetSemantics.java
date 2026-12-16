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
import java.util.Set;

public abstract class AbstractSetSemantics<SE extends Set<E>, E> implements CollectionSemantics<SE, E>
{
    @Override
    public Class<? extends Set> getCollectionJavaType() {
        return Set.class;
    }
    
    @Override
    public Iterator<E> getElementIterator(final SE rawCollection) {
        if (rawCollection == null) {
            return null;
        }
        return rawCollection.iterator();
    }
    
    @Override
    public void visitElements(final SE rawCollection, final Consumer<? super E> action) {
        if (rawCollection != null) {
            rawCollection.forEach(action);
        }
    }
    
    @Override
    public CollectionInitializerProducer createInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, final String resultVariable, final Fetch indexFetch, final Fetch elementFetch, final DomainResultCreationState creationState) {
        assert indexFetch == null;
        return InitializerProducerBuilder.createSetInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, elementFetch, creationState);
    }
}
