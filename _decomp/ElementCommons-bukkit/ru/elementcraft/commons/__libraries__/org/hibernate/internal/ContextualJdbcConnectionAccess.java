// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.MultiTenantConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;

public class ContextualJdbcConnectionAccess implements JdbcConnectionAccess, Serializable
{
    private final Object tenantIdentifier;
    private final SessionEventListener listener;
    private final MultiTenantConnectionProvider<Object> connectionProvider;
    private final SharedSessionContractImplementor session;
    
    public ContextualJdbcConnectionAccess(final Object tenantIdentifier, final SessionEventListener listener, final MultiTenantConnectionProvider<Object> connectionProvider, final SharedSessionContractImplementor session) {
        this.tenantIdentifier = tenantIdentifier;
        this.listener = listener;
        this.connectionProvider = connectionProvider;
        this.session = session;
    }
    
    @Override
    public Connection obtainConnection() throws SQLException {
        if (this.tenantIdentifier == null) {
            throw new HibernateException("Tenant identifier required");
        }
        final EventManager eventManager = this.session.getEventManager();
        final HibernateMonitoringEvent jdbcConnectionAcquisitionEvent = eventManager.beginJdbcConnectionAcquisitionEvent();
        try {
            this.listener.jdbcConnectionAcquisitionStart();
            return this.connectionProvider.getConnection(this.tenantIdentifier);
        }
        finally {
            eventManager.completeJdbcConnectionAcquisitionEvent(jdbcConnectionAcquisitionEvent, this.session, this.tenantIdentifier);
            this.listener.jdbcConnectionAcquisitionEnd();
        }
    }
    
    @Override
    public void releaseConnection(final Connection connection) throws SQLException {
        if (this.tenantIdentifier == null) {
            throw new HibernateException("Tenant identifier required");
        }
        final EventManager eventManager = this.session.getEventManager();
        final HibernateMonitoringEvent jdbcConnectionReleaseEvent = eventManager.beginJdbcConnectionReleaseEvent();
        try {
            this.listener.jdbcConnectionReleaseStart();
            this.connectionProvider.releaseConnection(this.tenantIdentifier, connection);
        }
        finally {
            eventManager.completeJdbcConnectionReleaseEvent(jdbcConnectionReleaseEvent, this.session, this.tenantIdentifier);
            this.listener.jdbcConnectionReleaseEnd();
        }
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return this.connectionProvider.supportsAggressiveRelease();
    }
}
