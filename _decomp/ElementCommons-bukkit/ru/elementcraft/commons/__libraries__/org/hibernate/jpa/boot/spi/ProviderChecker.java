// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.HibernatePersistenceProvider;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public final class ProviderChecker
{
    private static final Logger log;
    
    public static boolean isProvider(final PersistenceUnitDescriptor persistenceUnit, final Map integration) {
        return hibernateProviderNamesContain(extractRequestedProviderName(persistenceUnit, integration));
    }
    
    public static boolean hibernateProviderNamesContain(final String requestedProviderName) {
        ProviderChecker.log.tracef("Checking requested PersistenceProvider name [%s] against Hibernate provider names", requestedProviderName);
        return HibernatePersistenceProvider.class.getName().equals(requestedProviderName);
    }
    
    public static String extractRequestedProviderName(final PersistenceUnitDescriptor persistenceUnit, final Map integration) {
        final String integrationProviderName = extractProviderName(integration);
        if (integrationProviderName != null) {
            ProviderChecker.log.debugf("Integration provided explicit PersistenceProvider [%s]", integrationProviderName);
            return integrationProviderName;
        }
        final String persistenceUnitRequestedProvider = extractProviderName(persistenceUnit);
        if (persistenceUnitRequestedProvider != null) {
            if (ProviderChecker.log.isDebugEnabled()) {
                ProviderChecker.log.debugf("Persistence-unit [%s] requested PersistenceProvider [%s]", persistenceUnit.getName(), persistenceUnitRequestedProvider);
            }
            return persistenceUnitRequestedProvider;
        }
        ProviderChecker.log.debug("No PersistenceProvider explicitly requested, assuming Hibernate");
        return HibernatePersistenceProvider.class.getName();
    }
    
    private static String extractProviderName(final Map integration) {
        if (integration == null) {
            return null;
        }
        final String setting = NullnessHelper.coalesceSuppliedValues(() -> integration.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.provider"), () -> {
            final String value = integration.get("javax.persistence.provider");
            if (value != null) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting("javax.persistence.provider", "ru.elementcraft.commons.__libraries__.jakarta.persistence.provider");
            }
            return value;
        });
        return (setting == null) ? null : setting.trim();
    }
    
    private static String extractProviderName(final PersistenceUnitDescriptor persistenceUnit) {
        final String persistenceUnitRequestedProvider = persistenceUnit.getProviderClassName();
        return (persistenceUnitRequestedProvider == null) ? null : persistenceUnitRequestedProvider.trim();
    }
    
    private ProviderChecker() {
    }
    
    static {
        log = Logger.getLogger(ProviderChecker.class);
    }
}
