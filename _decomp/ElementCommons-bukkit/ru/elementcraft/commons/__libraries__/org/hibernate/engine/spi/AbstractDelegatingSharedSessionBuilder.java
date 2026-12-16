// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.SessionBuilder;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionBuilder;

public abstract class AbstractDelegatingSharedSessionBuilder implements SharedSessionBuilder
{
    private final SharedSessionBuilder delegate;
    
    public AbstractDelegatingSharedSessionBuilder(final SharedSessionBuilder delegate) {
        this.delegate = delegate;
    }
    
    protected SharedSessionBuilder getThis() {
        return this;
    }
    
    public SharedSessionBuilder delegate() {
        return this.delegate;
    }
    
    @Override
    public Session openSession() {
        return this.delegate.openSession();
    }
    
    @Override
    public SharedSessionBuilder interceptor() {
        this.delegate.interceptor();
        return this;
    }
    
    @Override
    public SharedSessionBuilder connection() {
        this.delegate.connection();
        return this;
    }
    
    @Deprecated(since = "6.0")
    @Override
    public SharedSessionBuilder connectionReleaseMode() {
        this.delegate.connectionReleaseMode();
        return this;
    }
    
    @Override
    public SharedSessionBuilder connectionHandlingMode() {
        this.delegate.connectionHandlingMode();
        return this;
    }
    
    @Override
    public SharedSessionBuilder autoJoinTransactions() {
        this.delegate.autoJoinTransactions();
        return this;
    }
    
    @Override
    public SharedSessionBuilder autoClose() {
        this.delegate.autoClose();
        return this;
    }
    
    @Override
    public SharedSessionBuilder interceptor(final Interceptor interceptor) {
        this.delegate.interceptor(interceptor);
        return this;
    }
    
    @Override
    public SharedSessionBuilder noInterceptor() {
        this.delegate.noInterceptor();
        return this;
    }
    
    @Override
    public SharedSessionBuilder statementInspector(final StatementInspector statementInspector) {
        this.delegate.statementInspector(statementInspector);
        return this;
    }
    
    @Override
    public SharedSessionBuilder connection(final Connection connection) {
        this.delegate.connection(connection);
        return this;
    }
    
    @Override
    public SharedSessionBuilder autoJoinTransactions(final boolean autoJoinTransactions) {
        this.delegate.autoJoinTransactions(autoJoinTransactions);
        return this;
    }
    
    @Override
    public SharedSessionBuilder autoClose(final boolean autoClose) {
        this.delegate.autoClose(autoClose);
        return this;
    }
    
    @Override
    public SharedSessionBuilder tenantIdentifier(final String tenantIdentifier) {
        this.delegate.tenantIdentifier(tenantIdentifier);
        return this;
    }
    
    @Override
    public SharedSessionBuilder tenantIdentifier(final Object tenantIdentifier) {
        this.delegate.tenantIdentifier(tenantIdentifier);
        return this;
    }
    
    @Override
    public SharedSessionBuilder eventListeners(final SessionEventListener... listeners) {
        this.delegate.eventListeners(listeners);
        return this;
    }
    
    @Override
    public SharedSessionBuilder clearEventListeners() {
        this.delegate.clearEventListeners();
        return this;
    }
    
    @Override
    public SharedSessionBuilder connectionHandlingMode(final PhysicalConnectionHandlingMode mode) {
        this.delegate.connectionHandlingMode(mode);
        return this;
    }
    
    @Override
    public SharedSessionBuilder autoClear(final boolean autoClear) {
        this.delegate.autoClear(autoClear);
        return this;
    }
    
    @Override
    public SharedSessionBuilder flushMode(final FlushMode flushMode) {
        this.delegate.flushMode(flushMode);
        return this;
    }
    
    @Override
    public SharedSessionBuilder flushMode() {
        this.delegate.flushMode();
        return this;
    }
    
    @Override
    public SharedSessionBuilder jdbcTimeZone(final TimeZone timeZone) {
        this.delegate.jdbcTimeZone(timeZone);
        return this;
    }
}
