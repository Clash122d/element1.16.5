// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.Bootstrap;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceUnitInfo;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.PersistenceUnitDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.ProviderChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.internal.ParsedPersistenceXmlDescriptor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.internal.PersistenceXmlParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi.EntityManagerFactoryBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.LoadState;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.ProviderUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.PersistenceUtilHelper;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceProvider;

public class HibernatePersistenceProvider implements PersistenceProvider
{
    private static final Logger log;
    private final PersistenceUtilHelper.MetadataCache cache;
    private final ProviderUtil providerUtil;
    
    public HibernatePersistenceProvider() {
        this.cache = new PersistenceUtilHelper.MetadataCache();
        this.providerUtil = new ProviderUtil() {
            @Override
            public LoadState isLoadedWithoutReference(final Object proxy, final String property) {
                return PersistenceUtilHelper.isLoadedWithoutReference(proxy, property, HibernatePersistenceProvider.this.cache);
            }
            
            @Override
            public LoadState isLoadedWithReference(final Object proxy, final String property) {
                return PersistenceUtilHelper.isLoadedWithReference(proxy, property, HibernatePersistenceProvider.this.cache);
            }
            
            @Override
            public LoadState isLoaded(final Object object) {
                return PersistenceUtilHelper.getLoadState(object);
            }
        };
    }
    
    @Override
    public EntityManagerFactory createEntityManagerFactory(final String persistenceUnitName, final Map properties) {
        HibernatePersistenceProvider.log.tracef("Starting createEntityManagerFactory for persistenceUnitName %s", persistenceUnitName);
        final EntityManagerFactoryBuilder builder = this.getEntityManagerFactoryBuilderOrNull(persistenceUnitName, properties);
        if (builder == null) {
            HibernatePersistenceProvider.log.trace("Could not obtain matching EntityManagerFactoryBuilder, returning null");
            return null;
        }
        return builder.build();
    }
    
    protected EntityManagerFactoryBuilder getEntityManagerFactoryBuilderOrNull(final String persistenceUnitName, final Map<?, ?> properties) {
        return this.getEntityManagerFactoryBuilderOrNull(persistenceUnitName, properties, null, null);
    }
    
    protected EntityManagerFactoryBuilder getEntityManagerFactoryBuilderOrNull(final String persistenceUnitName, final Map<?, ?> properties, final ClassLoader providedClassLoader) {
        return this.getEntityManagerFactoryBuilderOrNull(persistenceUnitName, properties, providedClassLoader, null);
    }
    
    protected EntityManagerFactoryBuilder getEntityManagerFactoryBuilderOrNull(final String persistenceUnitName, final Map<?, ?> properties, final ClassLoaderService providedClassLoaderService) {
        return this.getEntityManagerFactoryBuilderOrNull(persistenceUnitName, properties, null, providedClassLoaderService);
    }
    
    private EntityManagerFactoryBuilder getEntityManagerFactoryBuilderOrNull(final String persistenceUnitName, final Map<?, ?> properties, final ClassLoader providedClassLoader, final ClassLoaderService providedClassLoaderService) {
        HibernatePersistenceProvider.log.tracef("Attempting to obtain correct EntityManagerFactoryBuilder for persistenceUnitName : %s", persistenceUnitName);
        final Map<?, ?> integration = wrap(properties);
        List<ParsedPersistenceXmlDescriptor> units;
        try {
            units = PersistenceXmlParser.locatePersistenceUnits(integration);
        }
        catch (final Exception e) {
            HibernatePersistenceProvider.log.debug("Unable to locate persistence units", e);
            throw new PersistenceException("Unable to locate persistence units", e);
        }
        HibernatePersistenceProvider.log.debugf("Located and parsed %s persistence units; checking each", units.size());
        if (persistenceUnitName == null && units.size() > 1) {
            throw new PersistenceException("No name provided and multiple persistence units found");
        }
        for (final ParsedPersistenceXmlDescriptor persistenceUnit : units) {
            if (HibernatePersistenceProvider.log.isDebugEnabled()) {
                HibernatePersistenceProvider.log.debugf("Checking persistence-unit [name=%s, explicit-provider=%s] against incoming persistence unit name [%s]", persistenceUnit.getName(), persistenceUnit.getProviderClassName(), persistenceUnitName);
            }
            final boolean matches = persistenceUnitName == null || persistenceUnit.getName().equals(persistenceUnitName);
            if (!matches) {
                HibernatePersistenceProvider.log.debug("Excluding from consideration due to name mis-match");
            }
            else if (!ProviderChecker.isProvider(persistenceUnit, properties)) {
                HibernatePersistenceProvider.log.debug("Excluding from consideration due to provider mis-match");
            }
            else {
                if (providedClassLoaderService != null) {
                    return this.getEntityManagerFactoryBuilder(persistenceUnit, integration, providedClassLoaderService);
                }
                return this.getEntityManagerFactoryBuilder(persistenceUnit, integration, providedClassLoader);
            }
        }
        HibernatePersistenceProvider.log.debug("Found no matching persistence units");
        return null;
    }
    
    protected static Map<?, ?> wrap(final Map<?, ?> properties) {
        return (properties == null) ? Collections.emptyMap() : Collections.unmodifiableMap(properties);
    }
    
    @Override
    public EntityManagerFactory createContainerEntityManagerFactory(final PersistenceUnitInfo info, final Map properties) {
        if (HibernatePersistenceProvider.log.isTraceEnabled()) {
            HibernatePersistenceProvider.log.tracef("Starting createContainerEntityManagerFactory : %s", info.getPersistenceUnitName());
        }
        return this.getEntityManagerFactoryBuilder(info, properties).build();
    }
    
    @Override
    public void generateSchema(final PersistenceUnitInfo info, final Map map) {
        if (HibernatePersistenceProvider.log.isTraceEnabled()) {
            HibernatePersistenceProvider.log.tracef("Starting generateSchema : PUI.name=%s", info.getPersistenceUnitName());
        }
        final EntityManagerFactoryBuilder builder = this.getEntityManagerFactoryBuilder(info, map);
        builder.generateSchema();
    }
    
    @Override
    public boolean generateSchema(final String persistenceUnitName, final Map map) {
        HibernatePersistenceProvider.log.tracef("Starting generateSchema for persistenceUnitName %s", persistenceUnitName);
        final EntityManagerFactoryBuilder builder = this.getEntityManagerFactoryBuilderOrNull(persistenceUnitName, map);
        if (builder == null) {
            HibernatePersistenceProvider.log.trace("Could not obtain matching EntityManagerFactoryBuilder, returning false");
            return false;
        }
        builder.generateSchema();
        return true;
    }
    
    protected EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitInfo info, final Map<?, ?> integration) {
        return Bootstrap.getEntityManagerFactoryBuilder(info, integration);
    }
    
    protected EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitDescriptor persistenceUnitDescriptor, final Map<?, ?> integration, final ClassLoader providedClassLoader) {
        return Bootstrap.getEntityManagerFactoryBuilder(persistenceUnitDescriptor, integration, providedClassLoader);
    }
    
    protected EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitDescriptor persistenceUnitDescriptor, final Map<?, ?> integration, final ClassLoaderService providedClassLoaderService) {
        return Bootstrap.getEntityManagerFactoryBuilder(persistenceUnitDescriptor, integration, providedClassLoaderService);
    }
    
    @Override
    public ProviderUtil getProviderUtil() {
        return this.providerUtil;
    }
    
    static {
        log = Logger.getLogger(HibernatePersistenceProvider.class);
    }
}
