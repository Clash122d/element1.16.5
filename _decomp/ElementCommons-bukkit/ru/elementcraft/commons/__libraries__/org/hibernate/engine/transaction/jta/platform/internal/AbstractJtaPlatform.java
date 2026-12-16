// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.internal.jta.JtaStatusHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Transaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.spi.JndiService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryAwareService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;

public abstract class AbstractJtaPlatform implements JtaPlatform, Configurable, ServiceRegistryAwareService, TransactionManagerAccess
{
    private boolean cacheTransactionManager;
    private boolean cacheUserTransaction;
    private ServiceRegistryImplementor serviceRegistry;
    private final JtaSynchronizationStrategy tmSynchronizationStrategy;
    private TransactionManager transactionManager;
    private UserTransaction userTransaction;
    
    public AbstractJtaPlatform() {
        this.tmSynchronizationStrategy = new TransactionManagerBasedSynchronizationStrategy();
    }
    
    @Override
    public void injectServices(final ServiceRegistryImplementor serviceRegistry) {
        this.serviceRegistry = serviceRegistry;
    }
    
    protected ServiceRegistry serviceRegistry() {
        return this.serviceRegistry;
    }
    
    protected JndiService jndiService() {
        return this.serviceRegistry().requireService(JndiService.class);
    }
    
    protected abstract TransactionManager locateTransactionManager();
    
    protected abstract UserTransaction locateUserTransaction();
    
    @Override
    public void configure(final Map<String, Object> configValues) {
        this.cacheTransactionManager = ConfigurationHelper.getBoolean("hibernate.jta.cacheTransactionManager", configValues, this.canCacheTransactionManagerByDefault());
        this.cacheUserTransaction = ConfigurationHelper.getBoolean("hibernate.jta.cacheUserTransaction", configValues, this.canCacheUserTransactionByDefault());
    }
    
    protected boolean canCacheTransactionManagerByDefault() {
        return true;
    }
    
    protected boolean canCacheUserTransactionByDefault() {
        return false;
    }
    
    protected boolean canCacheTransactionManager() {
        return this.cacheTransactionManager;
    }
    
    protected boolean canCacheUserTransaction() {
        return this.cacheUserTransaction;
    }
    
    @Override
    public TransactionManager retrieveTransactionManager() {
        if (this.canCacheTransactionManager()) {
            if (this.transactionManager == null) {
                this.transactionManager = this.locateTransactionManager();
            }
            return this.transactionManager;
        }
        return this.locateTransactionManager();
    }
    
    @Override
    public TransactionManager getTransactionManager() {
        return this.retrieveTransactionManager();
    }
    
    @Override
    public UserTransaction retrieveUserTransaction() {
        if (this.canCacheUserTransaction()) {
            if (this.userTransaction == null) {
                this.userTransaction = this.locateUserTransaction();
            }
            return this.userTransaction;
        }
        return this.locateUserTransaction();
    }
    
    @Override
    public Object getTransactionIdentifier(final Transaction transaction) {
        return transaction;
    }
    
    protected JtaSynchronizationStrategy getSynchronizationStrategy() {
        return this.tmSynchronizationStrategy;
    }
    
    @Override
    public void registerSynchronization(final Synchronization synchronization) {
        this.getSynchronizationStrategy().registerSynchronization(synchronization);
    }
    
    @Override
    public boolean canRegisterSynchronization() {
        return this.getSynchronizationStrategy().canRegisterSynchronization();
    }
    
    @Override
    public int getCurrentStatus() throws SystemException {
        return this.retrieveTransactionManager().getStatus();
    }
    
    private final class TransactionManagerBasedSynchronizationStrategy implements JtaSynchronizationStrategy
    {
        @Override
        public void registerSynchronization(final Synchronization synchronization) {
            try {
                AbstractJtaPlatform.this.getTransactionManager().getTransaction().registerSynchronization(synchronization);
            }
            catch (final Exception e) {
                throw new JtaPlatformException("Could not access JTA Transaction to register synchronization", e);
            }
        }
        
        @Override
        public boolean canRegisterSynchronization() {
            return JtaStatusHelper.isActive(AbstractJtaPlatform.this.getTransactionManager());
        }
    }
}
