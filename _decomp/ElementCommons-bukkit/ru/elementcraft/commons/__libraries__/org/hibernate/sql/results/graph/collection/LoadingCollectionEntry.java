// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import java.util.function.BiConsumer;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;

public interface LoadingCollectionEntry
{
    CollectionPersister getCollectionDescriptor();
    
    CollectionInitializer<?> getInitializer();
    
    Object getKey();
    
    PersistentCollection<?> getCollectionInstance();
    
    void load(final Consumer<List<Object>> p0);
    
    default <T> void load(final T arg1, final BiConsumer<T, List<Object>> loadingEntryConsumer) {
        this.load(list -> loadingEntryConsumer.accept(arg1, list));
    }
    
    void finishLoading(final ExecutionContext p0);
}
