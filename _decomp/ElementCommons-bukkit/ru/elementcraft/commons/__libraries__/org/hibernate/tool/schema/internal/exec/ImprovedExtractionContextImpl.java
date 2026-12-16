// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;

public class ImprovedExtractionContextImpl implements ExtractionContext
{
    private final ServiceRegistry serviceRegistry;
    private final JdbcEnvironment jdbcEnvironment;
    private final SqlStringGenerationContext context;
    private final DdlTransactionIsolator ddlTransactionIsolator;
    private final DatabaseObjectAccess databaseObjectAccess;
    private DatabaseMetaData jdbcDatabaseMetaData;
    
    public ImprovedExtractionContextImpl(final ServiceRegistry serviceRegistry, final JdbcEnvironment jdbcEnvironment, final SqlStringGenerationContext context, final DdlTransactionIsolator ddlTransactionIsolator, final DatabaseObjectAccess databaseObjectAccess) {
        this.serviceRegistry = serviceRegistry;
        this.jdbcEnvironment = jdbcEnvironment;
        this.context = context;
        this.ddlTransactionIsolator = ddlTransactionIsolator;
        this.databaseObjectAccess = databaseObjectAccess;
    }
    
    @Override
    public ServiceRegistry getServiceRegistry() {
        return this.serviceRegistry;
    }
    
    @Override
    public JdbcEnvironment getJdbcEnvironment() {
        return this.jdbcEnvironment;
    }
    
    @Override
    public SqlStringGenerationContext getSqlStringGenerationContext() {
        return this.context;
    }
    
    @Override
    public Connection getJdbcConnection() {
        return this.ddlTransactionIsolator.getIsolatedConnection();
    }
    
    @Override
    public DatabaseMetaData getJdbcDatabaseMetaData() {
        if (this.jdbcDatabaseMetaData == null) {
            try {
                this.jdbcDatabaseMetaData = this.getJdbcConnection().getMetaData();
            }
            catch (final SQLException e) {
                throw this.jdbcEnvironment.getSqlExceptionHelper().convert(e, "Unable to obtain JDBC DatabaseMetaData");
            }
        }
        return this.jdbcDatabaseMetaData;
    }
    
    @Override
    public Identifier getDefaultCatalog() {
        return this.context.getDefaultCatalog();
    }
    
    @Override
    public Identifier getDefaultSchema() {
        return this.context.getDefaultSchema();
    }
    
    @Override
    public DatabaseObjectAccess getDatabaseObjectAccess() {
        return this.databaseObjectAccess;
    }
    
    @Override
    public void cleanup() {
        if (this.jdbcDatabaseMetaData != null) {
            this.jdbcDatabaseMetaData = null;
        }
    }
}
