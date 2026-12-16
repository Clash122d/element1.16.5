// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.sql.SQLException;
import java.sql.DatabaseMetaData;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;

public class ExtractionContextImpl implements ExtractionContext
{
    private final ServiceRegistry serviceRegistry;
    private final JdbcEnvironment jdbcEnvironment;
    private final SqlStringGenerationContext context;
    private final JdbcConnectionAccess jdbcConnectionAccess;
    private final DatabaseObjectAccess registeredTableAccess;
    private Connection jdbcConnection;
    private DatabaseMetaData jdbcDatabaseMetaData;
    
    public ExtractionContextImpl(final ServiceRegistry serviceRegistry, final JdbcEnvironment jdbcEnvironment, final SqlStringGenerationContext context, final JdbcConnectionAccess jdbcConnectionAccess, final DatabaseObjectAccess registeredTableAccess) {
        this.serviceRegistry = serviceRegistry;
        this.jdbcEnvironment = jdbcEnvironment;
        this.context = context;
        this.jdbcConnectionAccess = jdbcConnectionAccess;
        this.registeredTableAccess = registeredTableAccess;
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
        if (this.jdbcConnection == null) {
            try {
                this.jdbcConnection = this.jdbcConnectionAccess.obtainConnection();
            }
            catch (final SQLException e) {
                throw this.jdbcEnvironment.getSqlExceptionHelper().convert(e, "Unable to obtain JDBC Connection");
            }
        }
        return this.jdbcConnection;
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
        return this.registeredTableAccess;
    }
    
    @Override
    public void cleanup() {
        if (this.jdbcDatabaseMetaData != null) {
            this.jdbcDatabaseMetaData = null;
        }
        if (this.jdbcConnection != null) {
            try {
                this.jdbcConnectionAccess.releaseConnection(this.jdbcConnection);
            }
            catch (final SQLException ex) {}
        }
    }
}
