// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.SelfExecutingUpdateOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.BatchKeyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.MutationExecutorService;

public class StandardMutationExecutorService implements MutationExecutorService
{
    private final int globalBatchSize;
    
    public StandardMutationExecutorService(final Map<String, Object> configurationValues) {
        this(ConfigurationHelper.getInt("hibernate.jdbc.batch_size", configurationValues, 1));
    }
    
    public StandardMutationExecutorService(final int globalBatchSize) {
        this.globalBatchSize = globalBatchSize;
    }
    
    @Override
    public MutationExecutor createExecutor(final BatchKeyAccess batchKeySupplier, final MutationOperationGroup operationGroup, final SharedSessionContractImplementor session) {
        final Integer sessionBatchSize = session.getJdbcCoordinator().getJdbcSessionOwner().getJdbcBatchSize();
        final int batchSizeToUse = (sessionBatchSize == null) ? this.globalBatchSize : sessionBatchSize;
        if (operationGroup.getNumberOfOperations() != 1) {
            return new MutationExecutorStandard(operationGroup, batchKeySupplier, batchSizeToUse, session);
        }
        final MutationOperation singleOperation = operationGroup.getSingleOperation();
        if (singleOperation instanceof SelfExecutingUpdateOperation) {
            return new MutationExecutorSingleSelfExecuting((SelfExecutingUpdateOperation)singleOperation, session);
        }
        final PreparableMutationOperation jdbcOperation = (PreparableMutationOperation)singleOperation;
        final BatchKey batchKey = batchKeySupplier.getBatchKey();
        if (jdbcOperation.canBeBatched(batchKey, batchSizeToUse)) {
            return new MutationExecutorSingleBatched(jdbcOperation, batchKey, batchSizeToUse, session);
        }
        return new MutationExecutorSingleNonBatched(jdbcOperation, (operationGroup.asEntityMutationOperationGroup() != null) ? operationGroup.asEntityMutationOperationGroup().getMutationDelegate() : null, session);
    }
}
