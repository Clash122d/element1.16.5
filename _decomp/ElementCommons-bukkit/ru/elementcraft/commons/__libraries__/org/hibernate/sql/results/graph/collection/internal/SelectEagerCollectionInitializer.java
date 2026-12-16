// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class SelectEagerCollectionInitializer extends AbstractNonJoinCollectionInitializer<CollectionInitializerData>
{
    public SelectEagerCollectionInitializer(final NavigablePath fetchedPath, final PluralAttributeMapping fetchedMapping, final InitializerParent<?> parent, final DomainResult<?> collectionKeyResult, final AssemblerCreationState creationState) {
        super(fetchedPath, fetchedMapping, parent, collectionKeyResult, false, creationState);
    }
    
    @Override
    public void resolveInstance(final CollectionInitializerData data) {
        this.resolveInstance(data, true);
    }
    
    @Override
    public void resolveInstance(final Object instance, final CollectionInitializerData data) {
        this.resolveInstance(instance, data, true);
    }
    
    @Override
    public void initializeInstanceFromParent(final Object parentInstance, final CollectionInitializerData data) {
        final Object instance = this.getInitializedPart().getValue(parentInstance);
        if (instance == null) {
            this.setMissing(data);
        }
        else {
            PersistentCollection<?> collection;
            if (this.collectionAttributeMapping.getCollectionDescriptor().getCollectionSemantics().getCollectionClassification() == CollectionClassification.ARRAY) {
                collection = data.getRowProcessingState().getSession().getPersistenceContextInternal().getCollectionHolder(instance);
            }
            else {
                collection = (PersistentCollection)instance;
            }
            data.setState(Initializer.State.INITIALIZED);
            data.setCollectionInstance(collection);
            collection.forceInitialization();
        }
    }
    
    @Override
    public String toString() {
        return "SelectEagerCollectionInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
}
