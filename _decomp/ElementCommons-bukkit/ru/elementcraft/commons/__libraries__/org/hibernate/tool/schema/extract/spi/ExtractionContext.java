// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.DatabaseMetaData;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ExtractionContext
{
    ServiceRegistry getServiceRegistry();
    
    JdbcEnvironment getJdbcEnvironment();
    
    SqlStringGenerationContext getSqlStringGenerationContext();
    
    Connection getJdbcConnection();
    
    DatabaseMetaData getJdbcDatabaseMetaData();
    
    @Incubating
    default <T> T getQueryResults(final String queryString, final Object[] positionalParameters, final ResultSetProcessor<T> resultSetProcessor) throws SQLException {
        try (final PreparedStatement statement = this.getJdbcConnection().prepareStatement(queryString)) {
            if (positionalParameters != null) {
                for (int i = 0; i < positionalParameters.length; ++i) {
                    statement.setObject(i + 1, positionalParameters[i]);
                }
            }
            try (final ResultSet resultSet = statement.executeQuery()) {
                return resultSetProcessor.process(resultSet);
            }
        }
    }
    
    Identifier getDefaultCatalog();
    
    Identifier getDefaultSchema();
    
    DatabaseObjectAccess getDatabaseObjectAccess();
    
    void cleanup();
    
    public abstract static class EmptyExtractionContext implements ExtractionContext
    {
        @Override
        public ServiceRegistry getServiceRegistry() {
            return null;
        }
        
        @Override
        public JdbcEnvironment getJdbcEnvironment() {
            return null;
        }
        
        @Override
        public SqlStringGenerationContext getSqlStringGenerationContext() {
            return null;
        }
        
        @Override
        public Connection getJdbcConnection() {
            return null;
        }
        
        @Override
        public DatabaseMetaData getJdbcDatabaseMetaData() {
            return null;
        }
        
        @Override
        public Identifier getDefaultCatalog() {
            return null;
        }
        
        @Override
        public Identifier getDefaultSchema() {
            return null;
        }
        
        @Override
        public DatabaseObjectAccess getDatabaseObjectAccess() {
            return null;
        }
        
        @Override
        public void cleanup() {
        }
    }
    
    @Incubating
    public interface DatabaseObjectAccess
    {
        TableInformation locateTableInformation(final QualifiedTableName p0);
        
        SequenceInformation locateSequenceInformation(final QualifiedSequenceName p0);
    }
    
    @Incubating
    public interface ResultSetProcessor<T>
    {
        T process(final ResultSet p0) throws SQLException;
    }
}
