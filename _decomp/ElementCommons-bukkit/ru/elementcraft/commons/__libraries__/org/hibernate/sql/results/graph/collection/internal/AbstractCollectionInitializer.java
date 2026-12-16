// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.AbstractInitializer;

public abstract class AbstractCollectionInitializer<Data extends CollectionInitializerData> extends AbstractInitializer<Data> implements CollectionInitializer<Data>
{
    protected final NavigablePath collectionPath;
    protected final PluralAttributeMapping collectionAttributeMapping;
    protected final Type keyTypeForEqualsHashCode;
    protected final boolean isResultInitializer;
    protected final InitializerParent<?> parent;
    protected final EntityInitializer<InitializerData> owningEntityInitializer;
    protected final DomainResultAssembler<?> collectionKeyResultAssembler;
    
    protected AbstractCollectionInitializer(final NavigablePath collectionPath, final PluralAttributeMapping collectionAttributeMapping, final InitializerParent<?> parent, final DomainResult<?> collectionKeyResult, final boolean isResultInitializer, final AssemblerCreationState creationState) {
        super(creationState);
        this.collectionPath = collectionPath;
        this.collectionAttributeMapping = collectionAttributeMapping;
        this.keyTypeForEqualsHashCode = collectionAttributeMapping.getCollectionDescriptor().getKeyType().getTypeForEqualsHashCode();
        this.isResultInitializer = isResultInitializer;
        this.parent = parent;
        this.owningEntityInitializer = (EntityInitializer<InitializerData>)Initializer.findOwningEntityInitializer(parent);
        this.collectionKeyResultAssembler = ((collectionKeyResult == null) ? null : collectionKeyResult.createResultAssembler(this, creationState));
    }
    
    @Override
    protected InitializerData createInitializerData(final RowProcessingState rowProcessingState) {
        return new CollectionInitializerData(rowProcessingState);
    }
    
    @Override
    public void resolveKey(final Data data) {
        if (data.getState() != Initializer.State.UNINITIALIZED) {
            return;
        }
        data.setState(Initializer.State.KEY_RESOLVED);
        data.collectionKeyValue = null;
        if (this.collectionKeyResultAssembler != null) {
            final Initializer<InitializerData> initializer = (Initializer<InitializerData>)this.collectionKeyResultAssembler.getInitializer();
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            if (initializer != null) {
                final InitializerData subData = initializer.getData(rowProcessingState);
                initializer.resolveKey(subData);
                if (subData.getState() == Initializer.State.MISSING) {
                    this.setMissing(data);
                }
                return;
            }
            data.collectionKeyValue = this.collectionKeyResultAssembler.assemble(rowProcessingState);
            if (data.collectionKeyValue == null) {
                this.setMissing(data);
            }
        }
    }
    
    @Override
    public void resolveState(final Data data) {
        if (this.collectionKeyResultAssembler != null) {
            this.collectionKeyResultAssembler.resolveState(data.getRowProcessingState());
        }
    }
    
    @Override
    public void resolveFromPreviousRow(final Data data) {
        if (data.getState() == Initializer.State.UNINITIALIZED) {
            if (data.collectionKey == null) {
                this.setMissing(data);
            }
            else {
                data.setState(Initializer.State.RESOLVED);
            }
        }
    }
    
    protected void setMissing(final Data data) {
        data.setState(Initializer.State.MISSING);
        data.collectionKey = null;
        data.collectionKeyValue = null;
        data.setCollectionInstance(null);
    }
    
    protected void resolveCollectionKey(final Data data, final boolean checkPreviousRow) {
        final CollectionKey oldKey = data.collectionKey;
        final PersistentCollection<?> oldCollectionInstance = data.getCollectionInstance();
        data.collectionKey = null;
        data.setCollectionInstance(null);
        if (data.collectionKeyValue == null) {
            if (this.collectionKeyResultAssembler == null) {
                assert this.owningEntityInitializer != null;
                data.collectionKeyValue = this.owningEntityInitializer.getEntityIdentifier(data.getRowProcessingState());
            }
            else {
                data.collectionKeyValue = this.collectionKeyResultAssembler.assemble(data.getRowProcessingState());
            }
            if (data.collectionKeyValue == null) {
                data.setState(Initializer.State.MISSING);
                data.collectionKey = null;
                data.setCollectionInstance(null);
                return;
            }
        }
        final CollectionPersister persister = this.collectionAttributeMapping.getCollectionDescriptor();
        if (checkPreviousRow && oldKey != null && this.areKeysEqual(oldKey.getKey(), data.collectionKeyValue)) {
            data.collectionKey = oldKey;
            data.setCollectionInstance(oldCollectionInstance);
            data.setState((oldCollectionInstance == null) ? Initializer.State.MISSING : Initializer.State.RESOLVED);
        }
        else {
            data.collectionKey = new CollectionKey(persister, data.collectionKeyValue);
            data.setState(Initializer.State.KEY_RESOLVED);
        }
    }
    
    private boolean areKeysEqual(final Object key1, final Object key2) {
        return (this.keyTypeForEqualsHashCode == null) ? key1.equals(key2) : this.keyTypeForEqualsHashCode.isEqual(key1, key2);
    }
    
    @Override
    protected void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> consumer, final InitializerData data) {
        if (this.collectionKeyResultAssembler != null) {
            final Initializer<?> initializer = this.collectionKeyResultAssembler.getInitializer();
            if (initializer != null) {
                consumer.accept(initializer, data.getRowProcessingState());
            }
        }
    }
    
    @Override
    public PersistentCollection<?> getCollectionInstance(final Data data) {
        return (data.getState() == Initializer.State.UNINITIALIZED || data.getState() == Initializer.State.MISSING) ? null : data.getCollectionInstance();
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.collectionPath;
    }
    
    public PluralAttributeMapping getCollectionAttributeMapping() {
        return this.collectionAttributeMapping;
    }
    
    @Override
    public PluralAttributeMapping getInitializedPart() {
        return this.getCollectionAttributeMapping();
    }
    
    @Override
    public InitializerParent<?> getParent() {
        return this.parent;
    }
    
    @Override
    public boolean isPartOfKey() {
        return false;
    }
    
    @Override
    public boolean isEager() {
        return true;
    }
    
    @Override
    public boolean hasLazySubInitializers() {
        return true;
    }
    
    @Override
    public boolean isResultInitializer() {
        return this.isResultInitializer;
    }
    
    public static class CollectionInitializerData extends InitializerData
    {
        protected Object collectionKeyValue;
        protected CollectionKey collectionKey;
        
        public CollectionInitializerData(final RowProcessingState rowProcessingState) {
            super(rowProcessingState);
        }
        
        public PersistentCollection<?> getCollectionInstance() {
            return (PersistentCollection)this.getInstance();
        }
        
        public void setCollectionInstance(final PersistentCollection<?> collectionInstance) {
            this.setInstance(collectionInstance);
        }
    }
}
