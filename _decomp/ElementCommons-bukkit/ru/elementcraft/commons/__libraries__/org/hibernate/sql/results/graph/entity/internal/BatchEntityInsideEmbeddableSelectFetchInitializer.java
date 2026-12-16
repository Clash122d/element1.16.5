// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import java.util.HashMap;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;

public class BatchEntityInsideEmbeddableSelectFetchInitializer extends AbstractBatchEntitySelectFetchInitializer<BatchEntityInsideEmbeddableSelectFetchInitializerData>
{
    protected final Setter referencedModelPartSetter;
    protected final AttributeMapping[] rootEmbeddableAttributes;
    protected final Getter[] rootEmbeddableGetters;
    protected final Type[] rootEmbeddablePropertyTypes;
    public static final Serializable BATCH_PROPERTY;
    
    public BatchEntityInsideEmbeddableSelectFetchInitializer(final InitializerParent<?> parentAccess, final ToOneAttributeMapping referencedModelPart, final NavigablePath fetchedNavigable, final EntityPersister concreteDescriptor, final DomainResult<?> keyResult, final boolean affectedByFilter, final AssemblerCreationState creationState) {
        super(parentAccess, referencedModelPart, fetchedNavigable, concreteDescriptor, keyResult, affectedByFilter, creationState);
        this.referencedModelPartSetter = referencedModelPart.getAttributeMetadata().getPropertyAccess().getSetter();
        final String rootEmbeddablePropertyName = getRootEmbeddablePropertyName(this.owningEntityInitializer, parentAccess, referencedModelPart);
        this.rootEmbeddableAttributes = this.getParentEntityAttributes(rootEmbeddablePropertyName);
        final Getter[] getters = new Getter[this.rootEmbeddableAttributes.length];
        for (int i = 0; i < this.rootEmbeddableAttributes.length; ++i) {
            if (this.rootEmbeddableAttributes[i] != null) {
                getters[i] = this.rootEmbeddableAttributes[i].getAttributeMetadata().getPropertyAccess().getGetter();
            }
        }
        this.rootEmbeddableGetters = getters;
        this.rootEmbeddablePropertyTypes = this.getParentEntityAttributeTypes(rootEmbeddablePropertyName);
    }
    
    @Override
    protected InitializerData createInitializerData(final RowProcessingState rowProcessingState) {
        return new BatchEntityInsideEmbeddableSelectFetchInitializerData(this, rowProcessingState);
    }
    
    protected Type[] getParentEntityAttributeTypes(final String attributeName) {
        final EntityPersister entityDescriptor = this.owningEntityInitializer.getEntityDescriptor();
        final Type[] attributeTypes = new Type[entityDescriptor.getRootEntityDescriptor().getSubclassEntityNames().size()];
        this.initializeAttributeType(attributeTypes, entityDescriptor, attributeName);
        for (final EntityMappingType subMappingType : entityDescriptor.getSubMappingTypes()) {
            this.initializeAttributeType(attributeTypes, subMappingType.getEntityPersister(), attributeName);
        }
        return attributeTypes;
    }
    
    protected void initializeAttributeType(final Type[] attributeTypes, final EntityPersister entityDescriptor, final String attributeName) {
        if (this.rootEmbeddableAttributes[entityDescriptor.getSubclassId()] != null) {
            attributeTypes[entityDescriptor.getSubclassId()] = entityDescriptor.getPropertyType(attributeName);
        }
    }
    
    @Override
    protected void registerToBatchFetchQueue(final BatchEntityInsideEmbeddableSelectFetchInitializerData data) {
        super.registerToBatchFetchQueue(data);
        data.setInstance(BatchEntityInsideEmbeddableSelectFetchInitializer.BATCH_PROPERTY);
    }
    
    @Override
    public void initializeInstance(final BatchEntityInsideEmbeddableSelectFetchInitializerData data) {
        super.initializeInstance(data);
        if (data.getInstance() == BatchEntityInsideEmbeddableSelectFetchInitializer.BATCH_PROPERTY) {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final InitializerData owningData = this.owningEntityInitializer.getData(rowProcessingState);
            final int owningEntitySubclassId = this.owningEntityInitializer.getConcreteDescriptor(owningData).getSubclassId();
            final AttributeMapping rootEmbeddableAttribute = this.rootEmbeddableAttributes[owningEntitySubclassId];
            if (rootEmbeddableAttribute != null) {
                HashMap<EntityKey, List<ParentInfo>> toBatchLoad = data.toBatchLoad;
                if (toBatchLoad == null) {
                    final HashMap<EntityKey, List<ParentInfo>> toBatchLoad2 = new HashMap<EntityKey, List<ParentInfo>>();
                    data.toBatchLoad = toBatchLoad2;
                    toBatchLoad = toBatchLoad2;
                }
                toBatchLoad.computeIfAbsent(data.entityKey, key -> new ArrayList()).add(new ParentInfo(this.owningEntityInitializer.getTargetInstance(owningData), this.parent.getResolvedInstance(rowProcessingState), rootEmbeddableAttribute.getStateArrayPosition(), owningEntitySubclassId));
            }
        }
    }
    
    @Override
    protected void registerResolutionListener(final BatchEntityInsideEmbeddableSelectFetchInitializerData data) {
    }
    
    @Override
    public void endLoading(final BatchEntityInsideEmbeddableSelectFetchInitializerData data) {
        super.endLoading(data);
        final HashMap<EntityKey, List<ParentInfo>> toBatchLoad = data.toBatchLoad;
        if (toBatchLoad != null) {
            for (final Map.Entry<EntityKey, List<ParentInfo>> entry : toBatchLoad.entrySet()) {
                final EntityKey entityKey = entry.getKey();
                final List<ParentInfo> parentInfos = entry.getValue();
                final SharedSessionContractImplementor session = data.getRowProcessingState().getSession();
                final SessionFactoryImplementor factory = session.getFactory();
                final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
                final Object loadedInstance = AbstractBatchEntitySelectFetchInitializer.loadInstance(entityKey, this.toOneMapping, this.affectedByFilter, session);
                for (final ParentInfo parentInfo : parentInfos) {
                    final Object parentEntityInstance = parentInfo.parentEntityInstance;
                    final EntityEntry parentEntityEntry = persistenceContext.getEntry(parentEntityInstance);
                    this.referencedModelPartSetter.set(parentInfo.parentInstance, loadedInstance);
                    final Object[] loadedState = parentEntityEntry.getLoadedState();
                    if (loadedState != null) {
                        final int parentEntitySubclassId = parentInfo.parentEntitySubclassId;
                        final Object rootEmbeddable = this.rootEmbeddableGetters[parentEntitySubclassId].get(parentEntityInstance);
                        loadedState[parentInfo.propertyIndex] = this.rootEmbeddablePropertyTypes[parentEntitySubclassId].deepCopy(rootEmbeddable, factory);
                    }
                }
            }
            data.toBatchLoad = null;
        }
    }
    
    protected static String getRootEmbeddablePropertyName(final EntityInitializer<?> firstEntityInitializer, final InitializerParent<?> parent, final ToOneAttributeMapping referencedModelPart) {
        final NavigablePath entityPath = firstEntityInitializer.getNavigablePath();
        NavigablePath navigablePath = parent.getNavigablePath();
        if (navigablePath == entityPath) {
            return referencedModelPart.getPartName();
        }
        while (navigablePath.getParent() != entityPath) {
            navigablePath = navigablePath.getParent();
        }
        return navigablePath.getLocalName();
    }
    
    @Override
    public String toString() {
        return "BatchEntityInsideEmbeddableSelectFetchInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
    
    static {
        BATCH_PROPERTY = new Serializable() {
            @Override
            public String toString() {
                return "<batch>";
            }
            
            public Object readResolve() {
                return BatchEntityInsideEmbeddableSelectFetchInitializer.BATCH_PROPERTY;
            }
        };
    }
    
    public static class BatchEntityInsideEmbeddableSelectFetchInitializerData extends AbstractBatchEntitySelectFetchInitializerData
    {
        private HashMap<EntityKey, List<ParentInfo>> toBatchLoad;
        
        public BatchEntityInsideEmbeddableSelectFetchInitializerData(final BatchEntityInsideEmbeddableSelectFetchInitializer initializer, final RowProcessingState rowProcessingState) {
            super(initializer, rowProcessingState);
        }
    }
    
    private static class ParentInfo
    {
        private final Object parentEntityInstance;
        private final Object parentInstance;
        private final int propertyIndex;
        private final int parentEntitySubclassId;
        
        public ParentInfo(final Object parentEntityInstance, final Object parentInstance, final int propertyIndex, final int parentEntitySubclassId) {
            this.parentEntityInstance = parentEntityInstance;
            this.parentInstance = parentInstance;
            this.propertyIndex = propertyIndex;
            this.parentEntitySubclassId = parentEntitySubclassId;
        }
    }
}
