// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.spi.JdbcResourceTransactionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;

public class JdbcResourceLocalTransactionCoordinatorBuilderImpl implements TransactionCoordinatorBuilder
{
    public static final String SHORT_NAME = "jdbc";
    public static final JdbcResourceLocalTransactionCoordinatorBuilderImpl INSTANCE;
    
    @Override
    public TransactionCoordinator buildTransactionCoordinator(final TransactionCoordinatorOwner owner, final Options options) {
        if (owner instanceof JdbcResourceTransactionAccess) {
            return new JdbcResourceLocalTransactionCoordinatorImpl(this, owner, (JdbcResourceTransactionAccess)owner);
        }
        throw new HibernateException("Could not determine ResourceLocalTransactionAccess to use in building TransactionCoordinator");
    }
    
    @Override
    public boolean isJta() {
        return false;
    }
    
    @Override
    public PhysicalConnectionHandlingMode getDefaultConnectionHandlingMode() {
        return PhysicalConnectionHandlingMode.DELAYED_ACQUISITION_AND_RELEASE_AFTER_TRANSACTION;
    }
    
    @Override
    public DdlTransactionIsolator buildDdlTransactionIsolator(final JdbcContext jdbcContext) {
        return new DdlTransactionIsolatorNonJtaImpl(jdbcContext);
    }
    
    static {
        INSTANCE = new JdbcResourceLocalTransactionCoordinatorBuilderImpl();
    }
}
