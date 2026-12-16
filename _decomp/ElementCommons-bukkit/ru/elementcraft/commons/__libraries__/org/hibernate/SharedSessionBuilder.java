// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.sql.Connection;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;

public interface SharedSessionBuilder extends SessionBuilder
{
    SharedSessionBuilder connection();
    
    SharedSessionBuilder interceptor();
    
    @Deprecated(since = "6.0")
    SharedSessionBuilder connectionReleaseMode();
    
    SharedSessionBuilder connectionHandlingMode();
    
    SharedSessionBuilder autoJoinTransactions();
    
    SharedSessionBuilder flushMode();
    
    SharedSessionBuilder autoClose();
    
    SharedSessionBuilder statementInspector(final StatementInspector p0);
    
    SharedSessionBuilder connectionHandlingMode(final PhysicalConnectionHandlingMode p0);
    
    SharedSessionBuilder autoClear(final boolean p0);
    
    SharedSessionBuilder flushMode(final FlushMode p0);
    
    @Deprecated(forRemoval = true)
    SharedSessionBuilder tenantIdentifier(final String p0);
    
    SharedSessionBuilder tenantIdentifier(final Object p0);
    
    SharedSessionBuilder eventListeners(final SessionEventListener... p0);
    
    SharedSessionBuilder clearEventListeners();
    
    SharedSessionBuilder jdbcTimeZone(final TimeZone p0);
    
    SharedSessionBuilder interceptor(final Interceptor p0);
    
    SharedSessionBuilder noInterceptor();
    
    SharedSessionBuilder connection(final Connection p0);
    
    SharedSessionBuilder autoJoinTransactions(final boolean p0);
    
    SharedSessionBuilder autoClose(final boolean p0);
}
