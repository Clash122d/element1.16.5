// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.Collections;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.Map;

public abstract class AbstractMapSemantics<MKV extends Map<K, V>, K, V> implements MapSemantics<MKV, K, V>
{
    @Override
    public Class<? extends Map> getCollectionJavaType() {
        return Map.class;
    }
    
    @Override
    public Iterator<K> getKeyIterator(final MKV rawMap) {
        if (rawMap == null) {
            return null;
        }
        return ((Map<K, V>)rawMap).keySet().iterator();
    }
    
    @Override
    public void visitKeys(final MKV rawMap, final Consumer<? super K> action) {
        if (rawMap != null) {
            rawMap.keySet().forEach(action);
        }
    }
    
    @Override
    public void visitEntries(final MKV rawMap, final BiConsumer<? super K, ? super V> action) {
        if (rawMap != null) {
            rawMap.forEach(action);
        }
    }
    
    @Override
    public Iterator<V> getElementIterator(final MKV rawMap) {
        if (rawMap == null) {
            return Collections.emptyIterator();
        }
        return ((Map<K, V>)rawMap).values().iterator();
    }
    
    @Override
    public void visitElements(final MKV rawMap, final Consumer<? super V> action) {
        if (rawMap != null) {
            rawMap.values().forEach(action);
        }
    }
    
    @Override
    public CollectionInitializerProducer createInitializerProducer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final FetchParent fetchParent, final boolean selected, final String resultVariable, final Fetch indexFetch, final Fetch elementFetch, final DomainResultCreationState creationState) {
        return InitializerProducerBuilder.createMapInitializerProducer(navigablePath, attributeMapping, fetchParent, selected, indexFetch, elementFetch, creationState);
    }
}
