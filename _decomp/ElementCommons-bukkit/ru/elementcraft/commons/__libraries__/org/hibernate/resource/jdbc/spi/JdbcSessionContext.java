// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;

public interface JdbcSessionContext
{
    boolean isScrollableResultSetsEnabled();
    
    boolean isGetGeneratedKeysEnabled();
    
    Integer getFetchSizeOrNull();
    
    @Deprecated(since = "6.2", forRemoval = true)
    int getFetchSize();
    
    boolean doesConnectionProviderDisableAutoCommit();
    
    boolean isPreferUserTransaction();
    
    boolean isJtaTrackByThread();
    
    PhysicalConnectionHandlingMode getPhysicalConnectionHandlingMode();
    
    StatementInspector getStatementInspector();
    
    JpaCompliance getJpaCompliance();
    
    StatisticsImplementor getStatistics();
    
    @Deprecated(forRemoval = true)
    JdbcObserver getObserver();
    
    @Deprecated(since = "6.2")
    SessionFactoryImplementor getSessionFactory();
    
    @Deprecated(since = "6.2")
    ServiceRegistry getServiceRegistry();
    
    JdbcServices getJdbcServices();
    
    BatchBuilder getBatchBuilder();
    
    boolean isActive();
}
