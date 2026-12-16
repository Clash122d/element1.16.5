// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.CommaSeparatedStringHelper;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.internal.StandardRefCursorSupport;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.SQLStateType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.ExtractedDatabaseMetaData;

public class ExtractedDatabaseMetaDataImpl implements ExtractedDatabaseMetaData
{
    private final JdbcEnvironment jdbcEnvironment;
    private final JdbcConnectionAccess connectionAccess;
    private final String connectionCatalogName;
    private final String connectionSchemaName;
    private final boolean supportsRefCursors;
    private final boolean supportsNamedParameters;
    private final boolean supportsScrollableResults;
    private final boolean supportsGetGeneratedKeys;
    private final boolean supportsBatchUpdates;
    private final boolean supportsDataDefinitionInTransaction;
    private final boolean doesDataDefinitionCauseTransactionCommit;
    private final SQLStateType sqlStateType;
    private final boolean jdbcMetadataAccessible;
    private List<SequenceInformation> sequenceInformationList;
    
    private ExtractedDatabaseMetaDataImpl(final JdbcEnvironment jdbcEnvironment, final JdbcConnectionAccess connectionAccess, final String connectionCatalogName, final String connectionSchemaName, final boolean supportsRefCursors, final boolean supportsNamedParameters, final boolean supportsScrollableResults, final boolean supportsGetGeneratedKeys, final boolean supportsBatchUpdates, final boolean supportsDataDefinitionInTransaction, final boolean doesDataDefinitionCauseTransactionCommit, final SQLStateType sqlStateType, final boolean jdbcMetadataIsAccessible) {
        this.jdbcEnvironment = jdbcEnvironment;
        this.connectionAccess = connectionAccess;
        this.connectionCatalogName = connectionCatalogName;
        this.connectionSchemaName = connectionSchemaName;
        this.supportsRefCursors = supportsRefCursors;
        this.supportsNamedParameters = supportsNamedParameters;
        this.supportsScrollableResults = supportsScrollableResults;
        this.supportsGetGeneratedKeys = supportsGetGeneratedKeys;
        this.supportsBatchUpdates = supportsBatchUpdates;
        this.supportsDataDefinitionInTransaction = supportsDataDefinitionInTransaction;
        this.doesDataDefinitionCauseTransactionCommit = doesDataDefinitionCauseTransactionCommit;
        this.sqlStateType = sqlStateType;
        this.jdbcMetadataAccessible = jdbcMetadataIsAccessible;
    }
    
    @Override
    public boolean supportsRefCursors() {
        return this.supportsRefCursors;
    }
    
    @Override
    public JdbcEnvironment getJdbcEnvironment() {
        return this.jdbcEnvironment;
    }
    
    @Override
    public boolean supportsNamedParameters() {
        return this.supportsNamedParameters;
    }
    
    @Override
    public boolean supportsScrollableResults() {
        return this.supportsScrollableResults;
    }
    
    @Override
    public boolean supportsGetGeneratedKeys() {
        return this.supportsGetGeneratedKeys;
    }
    
    @Override
    public boolean supportsBatchUpdates() {
        return this.supportsBatchUpdates;
    }
    
    @Override
    public boolean supportsDataDefinitionInTransaction() {
        return this.supportsDataDefinitionInTransaction;
    }
    
    @Override
    public boolean doesDataDefinitionCauseTransactionCommit() {
        return this.doesDataDefinitionCauseTransactionCommit;
    }
    
    @Override
    public SQLStateType getSqlStateType() {
        return this.sqlStateType;
    }
    
    @Override
    public String getConnectionCatalogName() {
        return this.connectionCatalogName;
    }
    
    @Override
    public String getConnectionSchemaName() {
        return this.connectionSchemaName;
    }
    
    @Override
    public synchronized List<SequenceInformation> getSequenceInformationList() {
        if (this.jdbcMetadataAccessible) {
            if (this.sequenceInformationList == null) {
                this.sequenceInformationList = this.sequenceInformationList();
            }
            return this.sequenceInformationList;
        }
        return Collections.emptyList();
    }
    
    public boolean isJdbcMetadataAccessible() {
        return this.jdbcMetadataAccessible;
    }
    
    private List<SequenceInformation> sequenceInformationList() {
        final JdbcEnvironment jdbcEnvironment = this.jdbcEnvironment;
        final Dialect dialect = this.jdbcEnvironment.getDialect();
        Connection connection = null;
        try {
            final Connection c;
            connection = (c = this.connectionAccess.obtainConnection());
            final Iterable<SequenceInformation> sequenceInformationIterable = dialect.getSequenceInformationExtractor().extractMetadata(new ExtractionContext.EmptyExtractionContext() {
                @Override
                public Connection getJdbcConnection() {
                    return c;
                }
                
                @Override
                public JdbcEnvironment getJdbcEnvironment() {
                    return jdbcEnvironment;
                }
            });
            return (List<SequenceInformation>)StreamSupport.stream(sequenceInformationIterable.spliterator(), false).collect((Collector<? super SequenceInformation, ?, List<? super SequenceInformation>>)Collectors.toList());
        }
        catch (final SQLException e) {
            throw new HibernateException("Could not fetch the SequenceInformation from the database", e);
        }
        finally {
            if (connection != null) {
                try {
                    this.connectionAccess.releaseConnection(connection);
                }
                catch (final SQLException ex) {}
            }
        }
    }
    
    public static class Builder
    {
        private final JdbcEnvironment jdbcEnvironment;
        private final boolean jdbcMetadataIsAccessible;
        private final JdbcConnectionAccess connectionAccess;
        private String connectionSchemaName;
        private String connectionCatalogName;
        private boolean supportsRefCursors;
        private boolean supportsNamedParameters;
        private boolean supportsScrollableResults;
        private boolean supportsGetGeneratedKeys;
        private boolean supportsBatchUpdates;
        private boolean supportsDataDefinitionInTransaction;
        private boolean doesDataDefinitionCauseTransactionCommit;
        private SQLStateType sqlStateType;
        
        public Builder(final JdbcEnvironment jdbcEnvironment, final boolean jdbcMetadataIsAccessible, final JdbcConnectionAccess connectionAccess) {
            this.supportsBatchUpdates = true;
            this.jdbcEnvironment = jdbcEnvironment;
            this.jdbcMetadataIsAccessible = jdbcMetadataIsAccessible;
            this.connectionAccess = connectionAccess;
        }
        
        public Builder apply(final DatabaseMetaData databaseMetaData) throws SQLException {
            this.connectionCatalogName = databaseMetaData.getConnection().getCatalog();
            this.supportsRefCursors = StandardRefCursorSupport.supportsRefCursors(databaseMetaData);
            this.supportsNamedParameters = databaseMetaData.supportsNamedParameters();
            this.supportsScrollableResults = databaseMetaData.supportsResultSetType(1004);
            this.supportsGetGeneratedKeys = databaseMetaData.supportsGetGeneratedKeys();
            this.supportsBatchUpdates = databaseMetaData.supportsBatchUpdates();
            this.supportsDataDefinitionInTransaction = !databaseMetaData.dataDefinitionIgnoredInTransactions();
            this.doesDataDefinitionCauseTransactionCommit = databaseMetaData.dataDefinitionCausesTransactionCommit();
            this.sqlStateType = SQLStateType.interpretReportedSQLStateType(databaseMetaData.getSQLStateType());
            return this;
        }
        
        private Set<String> parseKeywords(final String extraKeywordsString) {
            return CommaSeparatedStringHelper.split(extraKeywordsString);
        }
        
        public Builder setConnectionSchemaName(final String connectionSchemaName) {
            this.connectionSchemaName = connectionSchemaName;
            return this;
        }
        
        public Builder setConnectionCatalogName(final String connectionCatalogName) {
            this.connectionCatalogName = connectionCatalogName;
            return this;
        }
        
        public Builder setSupportsRefCursors(final boolean supportsRefCursors) {
            this.supportsRefCursors = supportsRefCursors;
            return this;
        }
        
        public Builder setSupportsNamedParameters(final boolean supportsNamedParameters) {
            this.supportsNamedParameters = supportsNamedParameters;
            return this;
        }
        
        public Builder setSupportsScrollableResults(final boolean supportsScrollableResults) {
            this.supportsScrollableResults = supportsScrollableResults;
            return this;
        }
        
        public Builder setSupportsGetGeneratedKeys(final boolean supportsGetGeneratedKeys) {
            this.supportsGetGeneratedKeys = supportsGetGeneratedKeys;
            return this;
        }
        
        public Builder setSupportsBatchUpdates(final boolean supportsBatchUpdates) {
            this.supportsBatchUpdates = supportsBatchUpdates;
            return this;
        }
        
        public Builder setSupportsDataDefinitionInTransaction(final boolean supportsDataDefinitionInTransaction) {
            this.supportsDataDefinitionInTransaction = supportsDataDefinitionInTransaction;
            return this;
        }
        
        public Builder setDoesDataDefinitionCauseTransactionCommit(final boolean doesDataDefinitionCauseTransactionCommit) {
            this.doesDataDefinitionCauseTransactionCommit = doesDataDefinitionCauseTransactionCommit;
            return this;
        }
        
        public Builder setSqlStateType(final SQLStateType sqlStateType) {
            this.sqlStateType = sqlStateType;
            return this;
        }
        
        public ExtractedDatabaseMetaDataImpl build() {
            return new ExtractedDatabaseMetaDataImpl(this.jdbcEnvironment, this.connectionAccess, this.connectionCatalogName, this.connectionSchemaName, this.supportsRefCursors, this.supportsNamedParameters, this.supportsScrollableResults, this.supportsGetGeneratedKeys, this.supportsBatchUpdates, this.supportsDataDefinitionInTransaction, this.doesDataDefinitionCauseTransactionCommit, this.sqlStateType, this.jdbcMetadataIsAccessible);
        }
    }
}
