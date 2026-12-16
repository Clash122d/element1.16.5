// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentArrayHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class CollectionAssembler implements DomainResultAssembler
{
    private final PluralAttributeMapping fetchedMapping;
    protected final CollectionInitializer<?> initializer;
    
    public CollectionAssembler(final PluralAttributeMapping fetchedMapping, final CollectionInitializer<?> initializer) {
        this.fetchedMapping = fetchedMapping;
        this.initializer = initializer;
    }
    
    @Override
    public Object assemble(final RowProcessingState rowProcessingState) {
        assert this.initializer.getData(rowProcessingState).getState() != Initializer.State.UNINITIALIZED && this.initializer.getData(rowProcessingState).getState() != Initializer.State.KEY_RESOLVED;
        final PersistentCollection<?> collectionInstance = this.initializer.getCollectionInstance(rowProcessingState);
        if (collectionInstance instanceof PersistentArrayHolder) {
            return collectionInstance.getValue();
        }
        return collectionInstance;
    }
    
    @Override
    public JavaType<?> getAssembledJavaType() {
        return this.fetchedMapping.getJavaType();
    }
    
    @Override
    public CollectionInitializer<?> getInitializer() {
        return this.initializer;
    }
    
    @Override
    public void resolveState(final RowProcessingState rowProcessingState) {
        this.initializer.resolveState(rowProcessingState);
    }
    
    @Override
    public void forEachResultAssembler(final BiConsumer consumer, final Object arg) {
        if (this.initializer.isResultInitializer()) {
            consumer.accept(this.initializer, arg);
        }
    }
}
