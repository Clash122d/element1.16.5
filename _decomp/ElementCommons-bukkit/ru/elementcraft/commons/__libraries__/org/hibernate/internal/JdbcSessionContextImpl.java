// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionContext;

public class JdbcSessionContextImpl implements JdbcSessionContext
{
    private final SessionFactoryImplementor sessionFactory;
    private final StatementInspector statementInspector;
    private final PhysicalConnectionHandlingMode connectionHandlingMode;
    private final JdbcServices jdbcServices;
    private final BatchBuilder batchBuilder;
    private final transient JdbcObserver jdbcObserver;
    
    public JdbcSessionContextImpl(final SessionFactoryImplementor sessionFactory, final StatementInspector statementInspector, final PhysicalConnectionHandlingMode connectionHandlingMode, final JdbcServices jdbcServices, final BatchBuilder batchBuilder, final JdbcObserver jdbcObserver) {
        this.sessionFactory = sessionFactory;
        this.statementInspector = statementInspector;
        this.connectionHandlingMode = connectionHandlingMode;
        this.jdbcServices = jdbcServices;
        this.batchBuilder = batchBuilder;
        this.jdbcObserver = jdbcObserver;
        if (statementInspector == null) {
            throw new IllegalArgumentException("StatementInspector cannot be null");
        }
    }
    
    @Override
    public boolean isScrollableResultSetsEnabled() {
        return this.settings().isScrollableResultSetsEnabled();
    }
    
    @Override
    public boolean isGetGeneratedKeysEnabled() {
        return this.settings().isGetGeneratedKeysEnabled();
    }
    
    @Deprecated
    @Override
    public int getFetchSize() {
        return this.settings().getJdbcFetchSize();
    }
    
    @Override
    public Integer getFetchSizeOrNull() {
        return this.settings().getJdbcFetchSize();
    }
    
    @Override
    public JpaCompliance getJpaCompliance() {
        return this.settings().getJpaCompliance();
    }
    
    @Override
    public boolean isPreferUserTransaction() {
        return this.settings().isPreferUserTransaction();
    }
    
    @Override
    public boolean isJtaTrackByThread() {
        return this.settings().isJtaTrackByThread();
    }
    
    @Override
    public PhysicalConnectionHandlingMode getPhysicalConnectionHandlingMode() {
        return this.connectionHandlingMode;
    }
    
    @Override
    public boolean doesConnectionProviderDisableAutoCommit() {
        return this.settings().doesConnectionProviderDisableAutoCommit();
    }
    
    @Override
    public StatementInspector getStatementInspector() {
        return this.statementInspector;
    }
    
    @Deprecated
    @Override
    public JdbcObserver getObserver() {
        return this.jdbcObserver;
    }
    
    @Deprecated
    @Override
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    @Deprecated
    @Override
    public ServiceRegistry getServiceRegistry() {
        return this.sessionFactory.getServiceRegistry();
    }
    
    private SessionFactoryOptions settings() {
        return this.sessionFactory.getSessionFactoryOptions();
    }
    
    @Override
    public JdbcServices getJdbcServices() {
        return this.jdbcServices;
    }
    
    @Override
    public BatchBuilder getBatchBuilder() {
        return this.batchBuilder;
    }
    
    @Override
    public boolean isActive() {
        return !this.sessionFactory.isClosed();
    }
    
    @Override
    public StatisticsImplementor getStatistics() {
        return this.sessionFactory.getStatistics();
    }
}
