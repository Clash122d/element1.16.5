// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import java.sql.Connection;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;

public class NonContextualJdbcConnectionAccess implements JdbcConnectionAccess, Serializable
{
    private final SessionEventListener listener;
    private final ConnectionProvider connectionProvider;
    private final SharedSessionContractImplementor session;
    
    public NonContextualJdbcConnectionAccess(final SessionEventListener listener, final ConnectionProvider connectionProvider, final SharedSessionContractImplementor session) {
        Objects.requireNonNull(listener);
        Objects.requireNonNull(connectionProvider);
        this.listener = listener;
        this.connectionProvider = connectionProvider;
        this.session = session;
    }
    
    @Override
    public Connection obtainConnection() throws SQLException {
        final EventManager eventManager = this.session.getEventManager();
        final HibernateMonitoringEvent jdbcConnectionAcquisitionEvent = eventManager.beginJdbcConnectionAcquisitionEvent();
        try {
            this.listener.jdbcConnectionAcquisitionStart();
            return this.connectionProvider.getConnection();
        }
        finally {
            eventManager.completeJdbcConnectionAcquisitionEvent(jdbcConnectionAcquisitionEvent, this.session, null);
            this.listener.jdbcConnectionAcquisitionEnd();
        }
    }
    
    @Override
    public void releaseConnection(final Connection connection) throws SQLException {
        final EventManager eventManager = this.session.getEventManager();
        final HibernateMonitoringEvent jdbcConnectionReleaseEvent = eventManager.beginJdbcConnectionReleaseEvent();
        try {
            this.listener.jdbcConnectionReleaseStart();
            this.connectionProvider.closeConnection(connection);
        }
        finally {
            eventManager.completeJdbcConnectionReleaseEvent(jdbcConnectionReleaseEvent, this.session, null);
            this.listener.jdbcConnectionReleaseEnd();
        }
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return this.connectionProvider.supportsAggressiveRelease();
    }
}
