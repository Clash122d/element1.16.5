// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.PreparedStatementGroupSingleTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcInsertMutation;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectations;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.Batch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.JdbcBatchLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchBuilder;

public class BatchBuilderImpl implements BatchBuilder
{
    private final int globalBatchSize;
    
    public BatchBuilderImpl(final int globalBatchSize) {
        if (JdbcBatchLogging.BATCH_LOGGER.isTraceEnabled()) {
            JdbcBatchLogging.BATCH_LOGGER.tracef("Using standard BatchBuilder (%s)", globalBatchSize);
        }
        this.globalBatchSize = globalBatchSize;
    }
    
    public int getJdbcBatchSize() {
        return this.globalBatchSize;
    }
    
    @Override
    public Batch buildBatch(final BatchKey key, final Integer explicitBatchSize, final Supplier<PreparedStatementGroup> statementGroupSupplier, final JdbcCoordinator jdbcCoordinator) {
        final int batchSize = (explicitBatchSize == null) ? this.globalBatchSize : explicitBatchSize;
        assert batchSize > 1;
        return new BatchImpl(key, statementGroupSupplier.get(), batchSize, jdbcCoordinator);
    }
    
    @Internal
    public BatchImpl buildBatch(final BatchKey batchKey, final Integer sizeOverride, final String table, final SessionImplementor session, final String sql) {
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        final int batchSize = (sizeOverride == null) ? this.globalBatchSize : sizeOverride;
        return new BatchImpl(batchKey, new PreparedStatementGroupSingleTable(new JdbcInsertMutation(new TableMapping() {
            @Override
            public String getTableName() {
                return table;
            }
            
            @Override
            public int getRelativePosition() {
                return 0;
            }
            
            @Override
            public TableDetails.KeyDetails getKeyDetails() {
                return null;
            }
            
            @Override
            public boolean isOptional() {
                return false;
            }
            
            @Override
            public boolean isInverse() {
                return false;
            }
            
            @Override
            public boolean isIdentifierTable() {
                return true;
            }
            
            @Override
            public MutationDetails getInsertDetails() {
                return null;
            }
            
            @Override
            public MutationDetails getUpdateDetails() {
                return null;
            }
            
            @Override
            public boolean isCascadeDeleteEnabled() {
                return false;
            }
            
            @Override
            public MutationDetails getDeleteDetails() {
                return null;
            }
        }, null, sql, false, Expectations.NONE, Collections.emptyList()), session), batchSize, jdbcCoordinator);
    }
}
