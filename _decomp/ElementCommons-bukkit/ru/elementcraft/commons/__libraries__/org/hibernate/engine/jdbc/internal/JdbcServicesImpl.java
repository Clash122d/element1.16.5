// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.ExtractedDatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryAwareService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;

public class JdbcServicesImpl implements JdbcServices, ServiceRegistryAwareService, Configurable
{
    private ServiceRegistryImplementor serviceRegistry;
    private JdbcEnvironment jdbcEnvironment;
    private SqlStatementLogger sqlStatementLogger;
    private ParameterMarkerStrategy parameterMarkerStrategy;
    
    public JdbcServicesImpl() {
    }
    
    public JdbcServicesImpl(final ServiceRegistryImplementor serviceRegistry) {
        this.serviceRegistry = serviceRegistry;
    }
    
    @Override
    public void injectServices(final ServiceRegistryImplementor serviceRegistry) {
        this.serviceRegistry = serviceRegistry;
    }
    
    @Override
    public void configure(final Map<String, Object> configValues) {
        this.jdbcEnvironment = this.serviceRegistry.requireService(JdbcEnvironment.class);
        this.sqlStatementLogger = this.serviceRegistry.getService(SqlStatementLogger.class);
        this.parameterMarkerStrategy = this.serviceRegistry.getService(ParameterMarkerStrategy.class);
    }
    
    @Override
    public JdbcEnvironment getJdbcEnvironment() {
        return this.jdbcEnvironment;
    }
    
    @Override
    public JdbcConnectionAccess getBootstrapJdbcConnectionAccess() {
        return JdbcEnvironmentInitiator.buildBootstrapJdbcConnectionAccess(this.serviceRegistry);
    }
    
    @Override
    public Dialect getDialect() {
        if (this.jdbcEnvironment != null) {
            return this.jdbcEnvironment.getDialect();
        }
        return null;
    }
    
    @Override
    public SqlStatementLogger getSqlStatementLogger() {
        return this.sqlStatementLogger;
    }
    
    @Override
    public ParameterMarkerStrategy getParameterMarkerStrategy() {
        return this.parameterMarkerStrategy;
    }
    
    @Override
    public SqlExceptionHelper getSqlExceptionHelper() {
        assert this.jdbcEnvironment != null : "JdbcEnvironment was not found";
        return this.jdbcEnvironment.getSqlExceptionHelper();
    }
    
    @Override
    public ExtractedDatabaseMetaData getExtractedMetaDataSupport() {
        assert this.jdbcEnvironment != null : "JdbcEnvironment was not found";
        return this.jdbcEnvironment.getExtractedDatabaseMetaData();
    }
    
    @Override
    public LobCreator getLobCreator(final LobCreationContext lobCreationContext) {
        assert this.jdbcEnvironment != null : "JdbcEnvironment was not found";
        return this.jdbcEnvironment.getLobCreatorBuilder().buildLobCreator(lobCreationContext);
    }
}
