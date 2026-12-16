// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionBuilder;

public abstract class AbstractDelegatingSessionBuilder implements SessionBuilder
{
    private final SessionBuilder delegate;
    
    public AbstractDelegatingSessionBuilder(final SessionBuilder delegate) {
        this.delegate = delegate;
    }
    
    protected SessionBuilder getThis() {
        return this;
    }
    
    protected SessionBuilder delegate() {
        return this.delegate;
    }
    
    @Override
    public Session openSession() {
        return this.delegate.openSession();
    }
    
    @Override
    public SessionBuilder interceptor(final Interceptor interceptor) {
        this.delegate.interceptor(interceptor);
        return this;
    }
    
    @Override
    public SessionBuilder noInterceptor() {
        this.delegate.noInterceptor();
        return this;
    }
    
    @Override
    public SessionBuilder statementInspector(final StatementInspector statementInspector) {
        this.delegate.statementInspector(statementInspector);
        return this;
    }
    
    @Override
    public SessionBuilder connection(final Connection connection) {
        this.delegate.connection(connection);
        return this;
    }
    
    @Override
    public SessionBuilder autoJoinTransactions(final boolean autoJoinTransactions) {
        this.delegate.autoJoinTransactions(autoJoinTransactions);
        return this;
    }
    
    @Override
    public SessionBuilder autoClose(final boolean autoClose) {
        this.delegate.autoClose(autoClose);
        return this;
    }
    
    @Override
    public SessionBuilder tenantIdentifier(final String tenantIdentifier) {
        this.delegate.tenantIdentifier(tenantIdentifier);
        return this;
    }
    
    @Override
    public SessionBuilder tenantIdentifier(final Object tenantIdentifier) {
        this.delegate.tenantIdentifier(tenantIdentifier);
        return this;
    }
    
    @Override
    public SessionBuilder eventListeners(final SessionEventListener... listeners) {
        this.delegate.eventListeners(listeners);
        return this;
    }
    
    @Override
    public SessionBuilder clearEventListeners() {
        this.delegate.clearEventListeners();
        return this;
    }
    
    @Override
    public SessionBuilder jdbcTimeZone(final TimeZone timeZone) {
        this.delegate.jdbcTimeZone(timeZone);
        return this;
    }
    
    @Override
    public SessionBuilder connectionHandlingMode(final PhysicalConnectionHandlingMode mode) {
        this.delegate.connectionHandlingMode(mode);
        return this;
    }
    
    @Override
    public SessionBuilder autoClear(final boolean autoClear) {
        this.delegate.autoClear(autoClear);
        return this;
    }
    
    @Override
    public SessionBuilder flushMode(final FlushMode flushMode) {
        this.delegate.flushMode(flushMode);
        return this;
    }
}
