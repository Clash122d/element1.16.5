// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import java.util.Iterator;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class MapInitializer extends AbstractImmediateCollectionInitializer<ImmediateCollectionInitializerData>
{
    private final DomainResultAssembler<?> mapKeyAssembler;
    private final DomainResultAssembler<?> mapValueAssembler;
    
    public MapInitializer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final InitializerParent<?> parent, final LockMode lockMode, final DomainResult<?> collectionKeyResult, final DomainResult<?> collectionValueKeyResult, final boolean isResultInitializer, final AssemblerCreationState creationState, final Fetch mapKeyFetch, final Fetch mapValueFetch) {
        super(navigablePath, attributeMapping, parent, lockMode, collectionKeyResult, collectionValueKeyResult, isResultInitializer, creationState);
        this.mapKeyAssembler = mapKeyFetch.createAssembler(this, creationState);
        this.mapValueAssembler = mapValueFetch.createAssembler(this, creationState);
    }
    
    @Override
    protected void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> consumer, final InitializerData data) {
        super.forEachSubInitializer(consumer, data);
        final Initializer<?> keyInitializer = this.mapKeyAssembler.getInitializer();
        if (keyInitializer != null) {
            consumer.accept(keyInitializer, data.getRowProcessingState());
        }
        final Initializer<?> valueInitializer = this.mapValueAssembler.getInitializer();
        if (valueInitializer != null) {
            consumer.accept(valueInitializer, data.getRowProcessingState());
        }
    }
    
    @Override
    public PersistentMap<?, ?> getCollectionInstance(final ImmediateCollectionInitializerData data) {
        return (PersistentMap)super.getCollectionInstance(data);
    }
    
    @Override
    protected void readCollectionRow(final ImmediateCollectionInitializerData data, final List<Object> loadingState) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final Object key = this.mapKeyAssembler.assemble(rowProcessingState);
        if (key == null) {
            return;
        }
        final Object value = this.mapValueAssembler.assemble(rowProcessingState);
        if (value == null) {
            return;
        }
        loadingState.add(new Object[] { key, value });
    }
    
    @Override
    protected void initializeSubInstancesFromParent(final ImmediateCollectionInitializerData data) {
        final Initializer<?> keyInitializer = this.mapKeyAssembler.getInitializer();
        final Initializer<?> valueInitializer = this.mapValueAssembler.getInitializer();
        if (keyInitializer != null || valueInitializer != null) {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final PersistentMap<?, ?> map = this.getCollectionInstance(data);
            assert map != null;
            for (final Map.Entry<?, ?> entry : map.entrySet()) {
                if (keyInitializer != null) {
                    keyInitializer.initializeInstanceFromParent(entry.getKey(), rowProcessingState);
                }
                if (valueInitializer != null) {
                    valueInitializer.initializeInstanceFromParent(entry.getValue(), rowProcessingState);
                }
            }
        }
    }
    
    @Override
    protected void resolveInstanceSubInitializers(final ImmediateCollectionInitializerData data) {
        final Initializer<?> keyInitializer = this.mapKeyAssembler.getInitializer();
        final Initializer<?> valueInitializer = this.mapValueAssembler.getInitializer();
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        if (keyInitializer == null && valueInitializer != null) {
            final Object key = this.mapKeyAssembler.assemble(rowProcessingState);
            if (key != null) {
                final PersistentMap<?, ?> map = this.getCollectionInstance(data);
                assert map != null;
                valueInitializer.resolveInstance(map.get(key), rowProcessingState);
            }
        }
        else {
            if (keyInitializer != null) {
                keyInitializer.resolveKey(rowProcessingState);
            }
            if (valueInitializer != null) {
                valueInitializer.resolveKey(rowProcessingState);
            }
        }
    }
    
    @Override
    public DomainResultAssembler<?> getIndexAssembler() {
        return this.mapKeyAssembler;
    }
    
    @Override
    public DomainResultAssembler<?> getElementAssembler() {
        return this.mapValueAssembler;
    }
    
    @Override
    public String toString() {
        return "MapInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
}
