// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import java.sql.Connection;

public interface StatelessSessionBuilder
{
    StatelessSession openStatelessSession();
    
    StatelessSessionBuilder connection(final Connection p0);
    
    @Deprecated(forRemoval = true)
    StatelessSessionBuilder tenantIdentifier(final String p0);
    
    StatelessSessionBuilder tenantIdentifier(final Object p0);
    
    StatelessSessionBuilder statementInspector(final StatementInspector p0);
}
