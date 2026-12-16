// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.internal.JdbcResourceLocalTransactionCoordinatorBuilderImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class TransactionCoordinatorBuilderInitiator implements StandardServiceInitiator<TransactionCoordinatorBuilder>
{
    public static final String LEGACY_SETTING_NAME = "hibernate.transaction.factory_class";
    public static final TransactionCoordinatorBuilderInitiator INSTANCE;
    
    @Override
    public TransactionCoordinatorBuilder initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        return registry.requireService(StrategySelector.class).resolveDefaultableStrategy(TransactionCoordinatorBuilder.class, determineStrategySelection(configurationValues), JdbcResourceLocalTransactionCoordinatorBuilderImpl.INSTANCE);
    }
    
    private static Object determineStrategySelection(final Map configurationValues) {
        final Object coordinatorStrategy = configurationValues.get("hibernate.transaction.coordinator_class");
        if (coordinatorStrategy != null) {
            return coordinatorStrategy;
        }
        final Object legacySetting = configurationValues.get("hibernate.transaction.factory_class");
        if (legacySetting != null) {
            DeprecationLogger.DEPRECATION_LOGGER.logDeprecatedTransactionFactorySetting("hibernate.transaction.factory_class", "hibernate.transaction.coordinator_class");
            return legacySetting;
        }
        return null;
    }
    
    @Override
    public Class<TransactionCoordinatorBuilder> getServiceInitiated() {
        return TransactionCoordinatorBuilder.class;
    }
    
    static {
        INSTANCE = new TransactionCoordinatorBuilderInitiator();
    }
}
