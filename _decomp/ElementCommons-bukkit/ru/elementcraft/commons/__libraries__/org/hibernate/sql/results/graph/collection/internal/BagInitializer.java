// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentIdentifierBag;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentBag;
import java.util.List;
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

public class BagInitializer extends AbstractImmediateCollectionInitializer<ImmediateCollectionInitializerData>
{
    private final DomainResultAssembler<?> elementAssembler;
    private final DomainResultAssembler<?> collectionIdAssembler;
    
    public BagInitializer(final NavigablePath navigablePath, final PluralAttributeMapping bagDescriptor, final InitializerParent<?> parent, final LockMode lockMode, final DomainResult<?> collectionKeyResult, final DomainResult<?> collectionValueKeyResult, final boolean isResultInitializer, final AssemblerCreationState creationState, final Fetch elementFetch, final Fetch collectionIdFetch) {
        super(navigablePath, bagDescriptor, parent, lockMode, collectionKeyResult, collectionValueKeyResult, isResultInitializer, creationState);
        this.elementAssembler = elementFetch.createAssembler(this, creationState);
        this.collectionIdAssembler = ((collectionIdFetch == null) ? null : collectionIdFetch.createAssembler(this, creationState));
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
    protected void readCollectionRow(final ImmediateCollectionInitializerData data, final List<Object> loadingState) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        if (this.collectionIdAssembler != null) {
            final Object collectionId = this.collectionIdAssembler.assemble(rowProcessingState);
            if (collectionId == null) {
                return;
            }
            final Object element = this.elementAssembler.assemble(rowProcessingState);
            if (element == null) {
                return;
            }
            loadingState.add(new Object[] { collectionId, element });
        }
        else {
            final Object element2 = this.elementAssembler.assemble(rowProcessingState);
            if (element2 != null) {
                loadingState.add(element2);
            }
        }
    }
    
    @Override
    protected void initializeSubInstancesFromParent(final ImmediateCollectionInitializerData data) {
        final Initializer<?> initializer = this.elementAssembler.getInitializer();
        if (initializer != null) {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final PersistentCollection<?> persistentCollection = this.getCollectionInstance(data);
            assert persistentCollection != null;
            if (persistentCollection instanceof PersistentBag) {
                for (final Object element : (PersistentBag)persistentCollection) {
                    initializer.initializeInstanceFromParent(element, rowProcessingState);
                }
            }
            else {
                for (final Object element : (PersistentIdentifierBag)persistentCollection) {
                    initializer.initializeInstanceFromParent(element, rowProcessingState);
                }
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
        return "BagInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
}
