// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.EagerCollectionFetch;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.AbstractNonJoinedEntityFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import java.util.stream.StreamSupport;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface FetchList extends Iterable<Fetch>
{
    int size();
    
    boolean isEmpty();
    
    Fetch get(final Fetchable p0);
    
    void forEach(final Consumer<? super Fetch> p0);
    
    void indexedForEach(final IndexedConsumer<? super Fetch> p0);
    
    default Stream<Fetch> stream() {
        return StreamSupport.stream(this.spliterator(), false);
    }
    
    default boolean hasJoinFetches() {
        for (final Fetch fetch : this) {
            if (!(fetch instanceof BasicFetch) && !(fetch instanceof AbstractNonJoinedEntityFetch)) {
                if (fetch.getTiming() == FetchTiming.DELAYED) {
                    continue;
                }
                if (!(fetch instanceof EmbeddableResultGraphNode)) {
                    return true;
                }
                if (((EmbeddableResultGraphNode)fetch).hasJoinFetches()) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    default boolean containsCollectionFetches() {
        for (final Fetch fetch : this) {
            if (fetch instanceof EagerCollectionFetch) {
                return true;
            }
            if (fetch.asFetchParent() != null && fetch.asFetchParent().containsCollectionFetches()) {
                return true;
            }
        }
        return false;
    }
    
    default int getCollectionFetchesCount() {
        int collectionFetchesCount = 0;
        for (final Fetch fetch : this) {
            if (fetch instanceof EagerCollectionFetch) {
                ++collectionFetchesCount;
            }
            else {
                final FetchParent fetchParent = fetch.asFetchParent();
                if (fetchParent == null) {
                    continue;
                }
                collectionFetchesCount += fetchParent.getCollectionFetchesCount();
            }
        }
        return collectionFetchesCount;
    }
}
