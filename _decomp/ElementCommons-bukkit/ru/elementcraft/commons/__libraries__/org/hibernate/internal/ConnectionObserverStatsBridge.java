// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.ConnectionObserver;

public class ConnectionObserverStatsBridge implements ConnectionObserver, Serializable
{
    private final SessionFactoryImplementor sessionFactory;
    
    public ConnectionObserverStatsBridge(final SessionFactoryImplementor sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
    
    @Override
    public void physicalConnectionObtained(final Connection connection) {
        final StatisticsImplementor statistics = this.sessionFactory.getStatistics();
        if (statistics.isStatisticsEnabled()) {
            statistics.connect();
        }
    }
    
    @Override
    public void physicalConnectionReleased() {
    }
    
    @Override
    public void logicalConnectionClosed() {
    }
    
    @Override
    public void statementPrepared() {
        final StatisticsImplementor statistics = this.sessionFactory.getStatistics();
        if (statistics.isStatisticsEnabled()) {
            statistics.prepareStatement();
        }
    }
}
