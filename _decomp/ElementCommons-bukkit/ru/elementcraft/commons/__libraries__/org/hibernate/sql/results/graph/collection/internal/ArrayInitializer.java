// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import java.lang.reflect.Array;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentArrayHolder;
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

public class ArrayInitializer extends AbstractImmediateCollectionInitializer<ImmediateCollectionInitializerData>
{
    private final DomainResultAssembler<Integer> listIndexAssembler;
    private final DomainResultAssembler<?> elementAssembler;
    private final int indexBase;
    
    public ArrayInitializer(final NavigablePath navigablePath, final PluralAttributeMapping arrayDescriptor, final InitializerParent<?> parent, final LockMode lockMode, final DomainResult<?> collectionKeyResult, final DomainResult<?> collectionValueKeyResult, final boolean isResultInitializer, final AssemblerCreationState creationState, final Fetch listIndexFetch, final Fetch elementFetch) {
        super(navigablePath, arrayDescriptor, parent, lockMode, collectionKeyResult, collectionValueKeyResult, isResultInitializer, creationState);
        this.listIndexAssembler = (DomainResultAssembler<Integer>)listIndexFetch.createAssembler(this, creationState);
        this.elementAssembler = elementFetch.createAssembler(this, creationState);
        this.indexBase = this.getCollectionAttributeMapping().getIndexMetadata().getListIndexBase();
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
    public PersistentArrayHolder<?> getCollectionInstance(final ImmediateCollectionInitializerData data) {
        return (PersistentArrayHolder)super.getCollectionInstance(data);
    }
    
    @Override
    protected void readCollectionRow(final ImmediateCollectionInitializerData data, final List<Object> loadingState) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final Integer indexValue = this.listIndexAssembler.assemble(rowProcessingState);
        if (indexValue == null) {
            throw new HibernateException("Illegal null value for array index encountered while reading: " + this.getCollectionAttributeMapping().getNavigableRole());
        }
        final Object element = this.elementAssembler.assemble(rowProcessingState);
        if (element == null) {
            return;
        }
        int index = indexValue;
        if (this.indexBase != 0) {
            index -= this.indexBase;
        }
        for (int i = loadingState.size(); i <= index; ++i) {
            loadingState.add(i, null);
        }
        loadingState.set(index, element);
    }
    
    @Override
    public void initializeInstanceFromParent(final Object parentInstance, final ImmediateCollectionInitializerData data) {
        final Object[] array = (Object[])this.getInitializedPart().getValue(parentInstance);
        assert array != null;
        data.setCollectionInstance(data.getRowProcessingState().getSession().getPersistenceContextInternal().getCollectionHolder(array));
        data.setState(Initializer.State.INITIALIZED);
        this.initializeSubInstancesFromParent(data);
    }
    
    @Override
    protected void initializeSubInstancesFromParent(final ImmediateCollectionInitializerData data) {
        final Initializer<?> initializer = this.elementAssembler.getInitializer();
        if (initializer != null) {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final Iterator iter = this.getCollectionInstance(data).elements();
            while (iter.hasNext()) {
                initializer.initializeInstanceFromParent(iter.next(), rowProcessingState);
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
                final PersistentArrayHolder<?> arrayHolder = this.getCollectionInstance(data);
                assert arrayHolder != null;
                initializer.resolveInstance(Array.get(arrayHolder.getArray(), index), rowProcessingState);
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
        return "ArrayInitializer{" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
}
