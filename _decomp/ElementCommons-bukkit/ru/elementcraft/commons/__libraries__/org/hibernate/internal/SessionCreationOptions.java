// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.synchronization.ExceptionMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import java.util.List;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;

public interface SessionCreationOptions
{
    boolean shouldAutoJoinTransactions();
    
    FlushMode getInitialSessionFlushMode();
    
    boolean isSubselectFetchEnabled();
    
    int getDefaultBatchFetchSize();
    
    boolean shouldAutoClose();
    
    boolean shouldAutoClear();
    
    Connection getConnection();
    
    Interceptor getInterceptor();
    
    StatementInspector getStatementInspector();
    
    PhysicalConnectionHandlingMode getPhysicalConnectionHandlingMode();
    
    String getTenantIdentifier();
    
    Object getTenantIdentifierValue();
    
    TimeZone getJdbcTimeZone();
    
    List<SessionEventListener> getCustomSessionEventListener();
    
    ExceptionMapper getExceptionMapper();
}
