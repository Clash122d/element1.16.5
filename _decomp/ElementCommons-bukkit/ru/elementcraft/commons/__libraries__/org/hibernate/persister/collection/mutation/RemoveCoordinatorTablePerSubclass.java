// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationOperationGroupFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.MutationExecutorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.OneToManyPersister;

public class RemoveCoordinatorTablePerSubclass implements RemoveCoordinator
{
    private final OneToManyPersister mutationTarget;
    private final OperationProducer operationProducer;
    private final MutationExecutorService mutationExecutorService;
    private MutationOperationGroup[] operationGroups;
    
    public RemoveCoordinatorTablePerSubclass(final OneToManyPersister mutationTarget, final OperationProducer operationProducer, final ServiceRegistry serviceRegistry) {
        this.mutationTarget = mutationTarget;
        this.operationProducer = operationProducer;
        this.mutationExecutorService = serviceRegistry.getService(MutationExecutorService.class);
    }
    
    @Override
    public String toString() {
        return "RemoveCoordinator(" + this.mutationTarget.getRolePath();
    }
    
    @Override
    public CollectionMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public String getSqlString() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void deleteAllRows(final Object key, final SharedSessionContractImplementor session) {
        if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Deleting collection - %s : %s", this.mutationTarget.getRolePath(), key);
        }
        MutationOperationGroup[] operationGroups = this.operationGroups;
        if (operationGroups == null) {
            final MutationOperationGroup[] buildOperationGroups = this.buildOperationGroups();
            this.operationGroups = buildOperationGroups;
            operationGroups = buildOperationGroups;
        }
        final ForeignKeyDescriptor fkDescriptor = this.mutationTarget.getTargetPart().getKeyDescriptor();
        for (final MutationOperationGroup operationGroup : operationGroups) {
            final MutationExecutor mutationExecutor = this.mutationExecutorService.createExecutor(() -> null, operationGroup, session);
            try {
                fkDescriptor.getKeyPart().decompose(key, 0, mutationExecutor.getJdbcValueBindings(), null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
                mutationExecutor.execute(key, null, null, null, session);
            }
            finally {
                mutationExecutor.release();
            }
        }
    }
    
    private MutationOperationGroup[] buildOperationGroups() {
        final Collection<EntityMappingType> subMappingTypes = this.mutationTarget.getElementPersister().getRootEntityDescriptor().getSubMappingTypes();
        final MutationOperationGroup[] operationGroups = new MutationOperationGroup[subMappingTypes.size()];
        int i = 0;
        for (final EntityMappingType subMappingType : subMappingTypes) {
            operationGroups[i++] = this.buildOperationGroup(subMappingType.getEntityPersister());
        }
        return operationGroups;
    }
    
    private MutationOperationGroup buildOperationGroup(final EntityPersister elementPersister) {
        assert this.mutationTarget.getTargetPart() != null;
        assert this.mutationTarget.getTargetPart().getKeyDescriptor() != null;
        if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isTraceEnabled()) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.tracef("Starting RemoveCoordinator#buildOperationGroup - %s", this.mutationTarget.getRolePath());
        }
        final CollectionTableMapping collectionTableMapping = this.mutationTarget.getCollectionTableMapping();
        final MutatingTableReference tableReference = new MutatingTableReference(new CollectionTableMapping(elementPersister.getMappedTableDetails().getTableName(), collectionTableMapping.getSpaces(), collectionTableMapping.isJoinTable(), collectionTableMapping.isInverse(), collectionTableMapping.getInsertDetails(), collectionTableMapping.getUpdateDetails(), collectionTableMapping.isCascadeDeleteEnabled(), collectionTableMapping.getDeleteDetails(), collectionTableMapping.getDeleteRowDetails()));
        return MutationOperationGroupFactory.singleOperation(MutationType.DELETE, this.mutationTarget, this.operationProducer.createOperation(tableReference));
    }
}
