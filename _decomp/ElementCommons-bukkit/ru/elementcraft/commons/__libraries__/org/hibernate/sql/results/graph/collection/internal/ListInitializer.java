// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentList;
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

public class ListInitializer extends AbstractImmediateCollectionInitializer<ImmediateCollectionInitializerData>
{
    private final DomainResultAssembler<Integer> listIndexAssembler;
    private final DomainResultAssembler<?> elementAssembler;
    private final int listIndexBase;
    
    public ListInitializer(final NavigablePath navigablePath, final PluralAttributeMapping attributeMapping, final InitializerParent<?> parent, final LockMode lockMode, final DomainResult<?> collectionKeyResult, final DomainResult<?> collectionValueKeyResult, final boolean isResultInitializer, final AssemblerCreationState creationState, final Fetch listIndexFetch, final Fetch elementFetch) {
        super(navigablePath, attributeMapping, parent, lockMode, collectionKeyResult, collectionValueKeyResult, isResultInitializer, creationState);
        this.listIndexAssembler = (DomainResultAssembler<Integer>)listIndexFetch.createAssembler(this, creationState);
        this.elementAssembler = elementFetch.createAssembler(this, creationState);
        this.listIndexBase = attributeMapping.getIndexMetadata().getListIndexBase();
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
    public PersistentList<?> getCollectionInstance(final ImmediateCollectionInitializerData data) {
        return (PersistentList)super.getCollectionInstance(data);
    }
    
    @Override
    protected void readCollectionRow(final ImmediateCollectionInitializerData data, final List<Object> loadingState) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final Integer indexValue = this.listIndexAssembler.assemble(rowProcessingState);
        if (indexValue == null) {
            throw new HibernateException("Illegal null value for list index encountered while reading: " + this.getCollectionAttributeMapping().getNavigableRole());
        }
        final Object element = this.elementAssembler.assemble(rowProcessingState);
        if (element == null) {
            return;
        }
        int index = indexValue;
        if (this.listIndexBase != 0) {
            index -= this.listIndexBase;
        }
        for (int i = loadingState.size(); i <= index; ++i) {
            loadingState.add(i, null);
        }
        loadingState.set(index, element);
    }
    
    @Override
    protected void initializeSubInstancesFromParent(final ImmediateCollectionInitializerData data) {
        final Initializer<?> initializer = this.elementAssembler.getInitializer();
        if (initializer != null) {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final PersistentList<?> list = this.getCollectionInstance(data);
            assert list != null;
            for (final Object element : list) {
                initializer.initializeInstanceFromParent(element, rowProcessingState);
            }
        }
    }
    
    @Override
    protected void resolveInstanceSubInitializers(final ImmediateCollectionInitializerData data) {
        final Initializer<?> initializer = this.elementAssembler.getInitializer();
        if (initializer != null) {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final Integer index = this.listIndexAssembler.assemble(rowProcessingState);
            if (index != null) {
                final PersistentList<?> list = this.getCollectionInstance(data);
                assert list != null;
                initializer.resolveInstance(list.get(index), rowProcessingState);
            }
        }
    }
    
    @Override
    public DomainResultAssembler<?> getIndexAssembler() {
        return this.listIndexAssembler;
    }
    
    @Override
    public DomainResultAssembler<?> getElementAssembler() {
        return this.elementAssembler;
    }
    
    @Override
    public String toString() {
        return "ListInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
}
