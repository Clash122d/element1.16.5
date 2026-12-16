// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;

public interface SessionBuilder
{
    Session openSession();
    
    SessionBuilder interceptor(final Interceptor p0);
    
    SessionBuilder noInterceptor();
    
    SessionBuilder statementInspector(final StatementInspector p0);
    
    SessionBuilder connection(final Connection p0);
    
    SessionBuilder connectionHandlingMode(final PhysicalConnectionHandlingMode p0);
    
    SessionBuilder autoJoinTransactions(final boolean p0);
    
    SessionBuilder autoClear(final boolean p0);
    
    SessionBuilder flushMode(final FlushMode p0);
    
    @Deprecated(forRemoval = true)
    SessionBuilder tenantIdentifier(final String p0);
    
    SessionBuilder tenantIdentifier(final Object p0);
    
    SessionBuilder eventListeners(final SessionEventListener... p0);
    
    SessionBuilder clearEventListeners();
    
    SessionBuilder jdbcTimeZone(final TimeZone p0);
    
    SessionBuilder autoClose(final boolean p0);
}
