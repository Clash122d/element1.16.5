// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentSet;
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

public class SetInitializer extends AbstractImmediateCollectionInitializer<ImmediateCollectionInitializerData>
{
    private final DomainResultAssembler<?> elementAssembler;
    
    public SetInitializer(final NavigablePath navigablePath, final PluralAttributeMapping setDescriptor, final InitializerParent<?> parent, final LockMode lockMode, final DomainResult<?> collectionKeyResult, final DomainResult<?> collectionValueKeyResult, final boolean isResultInitializer, final AssemblerCreationState creationState, final Fetch elementFetch) {
        super(navigablePath, setDescriptor, parent, lockMode, collectionKeyResult, collectionValueKeyResult, isResultInitializer, creationState);
        this.elementAssembler = elementFetch.createAssembler(this, creationState);
    }
    
    @Override
    protected void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> consumer, final InitializerData data) {
        super.forEachSubInitializer(consumer, data);
        final Initializer<?> initializer = this.elementAssembler.getInitializer();
        if (initializer != null) {
            consumer.accept(initializer, data.getRowProcessingState());
        }
    }
    
    @Override
    public PersistentSet<?> getCollectionInstance(final ImmediateCollectionInitializerData data) {
        return (PersistentSet)super.getCollectionInstance(data);
    }
    
    @Override
    protected void readCollectionRow(final ImmediateCollectionInitializerData data, final List<Object> loadingState) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final Object element = this.elementAssembler.assemble(rowProcessingState);
        if (element == null) {
            return;
        }
        loadingState.add(element);
    }
    
    @Override
    protected void initializeSubInstancesFromParent(final ImmediateCollectionInitializerData data) {
        final Initializer<?> initializer = this.elementAssembler.getInitializer();
        if (initializer != null) {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final PersistentSet<?> set = this.getCollectionInstance(data);
            assert set != null;
            for (final Object element : set) {
                initializer.initializeInstanceFromParent(element, rowProcessingState);
            }
        }
    }
    
    @Override
    protected void resolveInstanceSubInitializers(final ImmediateCollectionInitializerData data) {
        final Initializer<?> initializer = this.elementAssembler.getInitializer();
        if (initializer != null) {
            initializer.resolveKey(data.getRowProcessingState());
        }
    }
    
    @Override
    public DomainResultAssembler<?> getIndexAssembler() {
        return null;
    }
    
    @Override
    public DomainResultAssembler<?> getElementAssembler() {
        return this.elementAssembler;
    }
    
    @Override
    public String toString() {
        return "SetInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
}
