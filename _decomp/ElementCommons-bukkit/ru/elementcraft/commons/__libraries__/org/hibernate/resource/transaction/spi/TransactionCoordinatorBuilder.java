// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.internal.DdlTransactionIsolatorNonJtaImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.DdlTransactionIsolatorJtaImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface TransactionCoordinatorBuilder extends Service
{
    TransactionCoordinator buildTransactionCoordinator(final TransactionCoordinatorOwner p0, final Options p1);
    
    boolean isJta();
    
    PhysicalConnectionHandlingMode getDefaultConnectionHandlingMode();
    
    default DdlTransactionIsolator buildDdlTransactionIsolator(final JdbcContext jdbcContext) {
        return this.isJta() ? new DdlTransactionIsolatorJtaImpl(jdbcContext) : new DdlTransactionIsolatorNonJtaImpl(jdbcContext);
    }
    
    public interface Options
    {
        boolean shouldAutoJoinTransaction();
    }
}
