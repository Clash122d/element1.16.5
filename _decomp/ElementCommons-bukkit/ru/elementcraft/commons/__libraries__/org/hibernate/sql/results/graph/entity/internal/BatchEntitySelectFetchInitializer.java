// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;

public class BatchEntitySelectFetchInitializer extends AbstractBatchEntitySelectFetchInitializer<BatchEntitySelectFetchInitializerData>
{
    protected final AttributeMapping[] parentAttributes;
    protected final Setter referencedModelPartSetter;
    protected final Type referencedModelPartType;
    
    public BatchEntitySelectFetchInitializer(final InitializerParent<?> parentAccess, final ToOneAttributeMapping referencedModelPart, final NavigablePath fetchedNavigable, final EntityPersister concreteDescriptor, final DomainResult<?> keyResult, final boolean affectedByFilter, final AssemblerCreationState creationState) {
        super(parentAccess, referencedModelPart, fetchedNavigable, concreteDescriptor, keyResult, affectedByFilter, creationState);
        this.parentAttributes = this.getParentEntityAttributes(referencedModelPart.getAttributeName());
        this.referencedModelPartSetter = referencedModelPart.getPropertyAccess().getSetter();
        this.referencedModelPartType = referencedModelPart.findContainingEntityMapping().getEntityPersister().getPropertyType(referencedModelPart.getAttributeName());
    }
    
    @Override
    protected InitializerData createInitializerData(final RowProcessingState rowProcessingState) {
        return new BatchEntitySelectFetchInitializerData(this, rowProcessingState);
    }
    
    @Override
    protected void registerResolutionListener(final BatchEntitySelectFetchInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final InitializerData owningData = this.owningEntityInitializer.getData(rowProcessingState);
        HashMap<EntityKey, List<ParentInfo>> toBatchLoad = data.toBatchLoad;
        if (toBatchLoad == null) {
            final HashMap<EntityKey, List<ParentInfo>> toBatchLoad2 = new HashMap<EntityKey, List<ParentInfo>>();
            data.toBatchLoad = toBatchLoad2;
            toBatchLoad = toBatchLoad2;
        }
        final List<ParentInfo> parentInfos = toBatchLoad.computeIfAbsent(data.entityKey, key -> new ArrayList());
        final AttributeMapping parentAttribute;
        if (owningData.getState() != Initializer.State.INITIALIZED && (parentAttribute = this.parentAttributes[this.owningEntityInitializer.getConcreteDescriptor(owningData).getSubclassId()]) != null) {
            parentInfos.add(new ParentInfo(this.owningEntityInitializer.getTargetInstance(owningData), parentAttribute.getStateArrayPosition()));
        }
    }
    
    @Override
    public void endLoading(final BatchEntitySelectFetchInitializerData data) {
        super.endLoading(data);
        final HashMap<EntityKey, List<ParentInfo>> toBatchLoad = data.toBatchLoad;
        if (toBatchLoad != null) {
            final SharedSessionContractImplementor session = data.getRowProcessingState().getSession();
            final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
            for (final Map.Entry<EntityKey, List<ParentInfo>> entry : toBatchLoad.entrySet()) {
                final EntityKey entityKey = entry.getKey();
                final List<ParentInfo> parentInfos = entry.getValue();
                final Object instance = AbstractBatchEntitySelectFetchInitializer.loadInstance(entityKey, this.toOneMapping, this.affectedByFilter, session);
                for (final ParentInfo parentInfo : parentInfos) {
                    final Object parentInstance = parentInfo.parentInstance;
                    final EntityEntry entityEntry = persistenceContext.getEntry(parentInstance);
                    this.referencedModelPartSetter.set(parentInstance, instance);
                    final Object[] loadedState = entityEntry.getLoadedState();
                    if (loadedState != null) {
                        loadedState[parentInfo.propertyIndex] = this.referencedModelPartType.deepCopy(instance, session.getFactory());
                    }
                }
            }
            data.toBatchLoad = null;
        }
    }
    
    @Override
    public String toString() {
        return "BatchEntitySelectFetchInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
    
    public static class BatchEntitySelectFetchInitializerData extends AbstractBatchEntitySelectFetchInitializerData
    {
        private HashMap<EntityKey, List<ParentInfo>> toBatchLoad;
        
        public BatchEntitySelectFetchInitializerData(final BatchEntitySelectFetchInitializer initializer, final RowProcessingState rowProcessingState) {
            super(initializer, rowProcessingState);
        }
    }
    
    private static class ParentInfo
    {
        private final Object parentInstance;
        private final int propertyIndex;
        
        public ParentInfo(final Object parentInstance, final int propertyIndex) {
            this.parentInstance = parentInstance;
            this.propertyIndex = propertyIndex;
        }
    }
}
