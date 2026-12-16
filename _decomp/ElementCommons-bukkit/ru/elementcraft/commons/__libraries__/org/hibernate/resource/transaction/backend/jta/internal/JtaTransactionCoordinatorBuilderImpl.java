// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec.JdbcContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryAwareService;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;

public class JtaTransactionCoordinatorBuilderImpl implements TransactionCoordinatorBuilder, ServiceRegistryAwareService
{
    public static final String SHORT_NAME = "jta";
    private JtaPlatform jtaPlatform;
    
    @Override
    public TransactionCoordinator buildTransactionCoordinator(final TransactionCoordinatorOwner owner, final Options options) {
        return new JtaTransactionCoordinatorImpl(this, owner, options.shouldAutoJoinTransaction(), this.jtaPlatform);
    }
    
    @Override
    public boolean isJta() {
        return true;
    }
    
    @Override
    public PhysicalConnectionHandlingMode getDefaultConnectionHandlingMode() {
        return PhysicalConnectionHandlingMode.DELAYED_ACQUISITION_AND_RELEASE_AFTER_STATEMENT;
    }
    
    @Override
    public DdlTransactionIsolator buildDdlTransactionIsolator(final JdbcContext jdbcContext) {
        return new DdlTransactionIsolatorJtaImpl(jdbcContext);
    }
    
    @Override
    public void injectServices(final ServiceRegistryImplementor serviceRegistry) {
        this.jtaPlatform = serviceRegistry.getService(JtaPlatform.class);
    }
}
