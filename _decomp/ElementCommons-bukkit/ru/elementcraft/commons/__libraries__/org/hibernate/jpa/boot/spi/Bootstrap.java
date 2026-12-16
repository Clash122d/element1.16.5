// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.internal.PersistenceUnitInfoDescriptor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceUnitInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.internal.PersistenceXmlParser;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.PersistenceUnitTransactionType;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.internal.EntityManagerFactoryBuilderImpl;
import java.util.Map;

public final class Bootstrap
{
    private Bootstrap() {
    }
    
    public static EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitDescriptor persistenceUnitDescriptor, final Map integration) {
        return new EntityManagerFactoryBuilderImpl(persistenceUnitDescriptor, integration);
    }
    
    public static EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final URL persistenceXmlUrl, final String persistenceUnitName, final Map integration) {
        return getEntityManagerFactoryBuilder(persistenceXmlUrl, persistenceUnitName, PersistenceUnitTransactionType.RESOURCE_LOCAL, integration);
    }
    
    public static EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final URL persistenceXmlUrl, final String persistenceUnitName, final PersistenceUnitTransactionType transactionType, final Map integration) {
        return new EntityManagerFactoryBuilderImpl(PersistenceXmlParser.parse(persistenceXmlUrl, transactionType, integration).get(persistenceUnitName), integration);
    }
    
    public static EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitDescriptor persistenceUnitDescriptor, final Map integration, final ClassLoader providedClassLoader) {
        return new EntityManagerFactoryBuilderImpl(persistenceUnitDescriptor, integration, providedClassLoader);
    }
    
    public static EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitDescriptor persistenceUnitDescriptor, final Map integration, final ClassLoaderService providedClassLoaderService) {
        return new EntityManagerFactoryBuilderImpl(persistenceUnitDescriptor, integration, providedClassLoaderService);
    }
    
    @Internal
    public static EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitDescriptor persistenceUnitDescriptor, final Map integration, final Consumer<EntityManagerFactoryBuilderImpl.MergedSettings> mergedSettingsBaseline) {
        return new EntityManagerFactoryBuilderImpl(persistenceUnitDescriptor, integration, mergedSettingsBaseline);
    }
    
    public static EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitInfo persistenceUnitInfo, final Map integration) {
        return getEntityManagerFactoryBuilder(new PersistenceUnitInfoDescriptor(persistenceUnitInfo), integration);
    }
    
    public static EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitInfo persistenceUnitInfo, final Map integration, final ClassLoader providedClassLoader) {
        return getEntityManagerFactoryBuilder(new PersistenceUnitInfoDescriptor(persistenceUnitInfo), integration, providedClassLoader);
    }
    
    public static EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitInfo persistenceUnitInfo, final Map integration, final ClassLoaderService providedClassLoaderService) {
        return getEntityManagerFactoryBuilder(new PersistenceUnitInfoDescriptor(persistenceUnitInfo), integration, providedClassLoaderService);
    }
    
    @Internal
    public static EntityManagerFactoryBuilder getEntityManagerFactoryBuilder(final PersistenceUnitInfo persistenceUnitInfo, final Map integration, final Consumer<EntityManagerFactoryBuilderImpl.MergedSettings> mergedSettingsBaseline) {
        return getEntityManagerFactoryBuilder(new PersistenceUnitInfoDescriptor(persistenceUnitInfo), integration, mergedSettingsBaseline);
    }
}
