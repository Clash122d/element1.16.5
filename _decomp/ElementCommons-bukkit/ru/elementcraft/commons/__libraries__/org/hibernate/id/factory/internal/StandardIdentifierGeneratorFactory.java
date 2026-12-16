// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.StandardGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.GeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.GeneratorDefinitionResolver;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.IdentifierGeneratorStrategyProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.TableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.ForeignGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IncrementGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.SequenceStyleGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.SelectGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentityGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.Assigned;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.UUIDHexGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.GUIDGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.UUIDGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.GenerationTypeStrategyRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdGenFactoryLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.Helper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.GenerationTypeStrategy;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import java.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.IdentifierGeneratorFactory;

public class StandardIdentifierGeneratorFactory implements IdentifierGeneratorFactory, BeanContainer.LifecycleOptions, Serializable
{
    private final ConcurrentHashMap<GenerationType, GenerationTypeStrategy> generatorTypeStrategyMap;
    private final ConcurrentHashMap<String, Class<? extends Generator>> legacyGeneratorClassNameMap;
    private final ServiceRegistry serviceRegistry;
    private final BeanContainer beanContainer;
    private Dialect dialect;
    
    public StandardIdentifierGeneratorFactory(final ServiceRegistry serviceRegistry) {
        this(serviceRegistry, !Helper.allowExtensionsInCdi(serviceRegistry));
    }
    
    public StandardIdentifierGeneratorFactory(final ServiceRegistry serviceRegistry, final boolean ignoreBeanContainer) {
        this.generatorTypeStrategyMap = new ConcurrentHashMap<GenerationType, GenerationTypeStrategy>();
        this.legacyGeneratorClassNameMap = new ConcurrentHashMap<String, Class<? extends Generator>>();
        this.serviceRegistry = serviceRegistry;
        this.beanContainer = getBeanContainer(serviceRegistry, ignoreBeanContainer);
        this.registerJpaGenerators();
        this.logOverrides();
        this.registerPredefinedGenerators();
        this.registerUsingLegacyContributor();
    }
    
    private static BeanContainer getBeanContainer(final ServiceRegistry serviceRegistry, final boolean ignoreBeanContainer) {
        if (ignoreBeanContainer) {
            IdGenFactoryLogging.ID_GEN_FAC_LOGGER.debug("Ignoring CDI for resolving IdentifierGenerator instances as extended or delayed CDI support was enabled");
            return null;
        }
        final BeanContainer beanContainer = serviceRegistry.requireService(ManagedBeanRegistry.class).getBeanContainer();
        if (beanContainer == null) {
            IdGenFactoryLogging.ID_GEN_FAC_LOGGER.debug("Resolving IdentifierGenerator instances will not use CDI as it was not configured");
        }
        return beanContainer;
    }
    
    private void registerJpaGenerators() {
        this.generatorTypeStrategyMap.put(GenerationType.AUTO, AutoGenerationTypeStrategy.INSTANCE);
        this.generatorTypeStrategyMap.put(GenerationType.SEQUENCE, SequenceGenerationTypeStrategy.INSTANCE);
        this.generatorTypeStrategyMap.put(GenerationType.TABLE, TableGenerationTypeStrategy.INSTANCE);
        this.generatorTypeStrategyMap.put(GenerationType.IDENTITY, IdentityGenerationTypeStrategy.INSTANCE);
        this.generatorTypeStrategyMap.put(GenerationType.UUID, UUIDGenerationTypeStrategy.INSTANCE);
    }
    
    private void logOverrides() {
        this.serviceRegistry.requireService(ClassLoaderService.class).loadJavaServices(GenerationTypeStrategyRegistration.class).forEach(registration -> registration.registerStrategies((generationType, generationTypeStrategy) -> {
            final GenerationTypeStrategy previous = this.generatorTypeStrategyMap.put(generationType, generationTypeStrategy);
            if (previous != null) {
                IdGenFactoryLogging.ID_GEN_FAC_LOGGER.debugf("GenerationTypeStrategyRegistration [%s] overrode previous registration for GenerationType#%s : %s", registration, generationType.name(), previous);
            }
        }, this.serviceRegistry));
    }
    
    private void registerPredefinedGenerators() {
        this.register("uuid2", UUIDGenerator.class);
        this.register("guid", GUIDGenerator.class);
        this.register("uuid", UUIDHexGenerator.class);
        this.register("uuid.hex", UUIDHexGenerator.class);
        this.register("assigned", Assigned.class);
        this.register("identity", IdentityGenerator.class);
        this.register("select", SelectGenerator.class);
        this.register("sequence", SequenceStyleGenerator.class);
        this.register("increment", IncrementGenerator.class);
        this.register("foreign", ForeignGenerator.class);
        this.register("enhanced-sequence", SequenceStyleGenerator.class);
        this.register("enhanced-table", TableGenerator.class);
    }
    
    private void registerUsingLegacyContributor() {
        final ConfigurationService configService = this.serviceRegistry.requireService(ConfigurationService.class);
        final Object providerSetting = configService.getSettings().get("hibernate.identifier_generator_strategy_provider");
        if (providerSetting != null) {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting2("hibernate.identifier_generator_strategy_provider", "supply a org.hibernate.id.factory.spi.GenerationTypeStrategyRegistration Java service");
            final IdentifierGeneratorStrategyProvider idGeneratorStrategyProvider = this.serviceRegistry.requireService(StrategySelector.class).resolveStrategy(IdentifierGeneratorStrategyProvider.class, providerSetting);
            for (final Map.Entry<String, Class<?>> entry : idGeneratorStrategyProvider.getStrategies().entrySet()) {
                final Class<? extends IdentifierGenerator> generatorClass = entry.getValue();
                this.register(entry.getKey(), generatorClass);
            }
        }
    }
    
    private void register(final String strategy, final Class<? extends Generator> generatorClass) {
        IdGenFactoryLogging.ID_GEN_FAC_LOGGER.debugf("Registering IdentifierGenerator strategy [%s] -> [%s]", strategy, generatorClass.getName());
        final Class<?> previous = this.legacyGeneratorClassNameMap.put(strategy, generatorClass);
        if (previous != null && IdGenFactoryLogging.ID_GEN_FAC_LOGGER.isDebugEnabled()) {
            IdGenFactoryLogging.ID_GEN_FAC_LOGGER.debugf("    - overriding [%s]", previous.getName());
        }
    }
    
    @Override
    public IdentifierGenerator createIdentifierGenerator(final GenerationType generationType, final String generatedValueGeneratorName, final String generatorName, final JavaType<?> javaType, final Properties config, final GeneratorDefinitionResolver definitionResolver) {
        final GenerationTypeStrategy strategy = this.generatorTypeStrategyMap.get(generationType);
        if (strategy != null) {
            return strategy.createIdentifierGenerator(generationType, generatorName, javaType, config, definitionResolver, this.serviceRegistry);
        }
        throw new UnsupportedOperationException("No GenerationTypeStrategy specified");
    }
    
    private Dialect getDialect() {
        if (this.dialect == null) {
            this.dialect = this.serviceRegistry.requireService(JdbcEnvironment.class).getDialect();
        }
        return this.dialect;
    }
    
    @Deprecated
    @Override
    public Generator createIdentifierGenerator(final String strategy, final Type type, final GeneratorCreationContext creationContext, final Properties parameters) {
        try {
            final Class<? extends Generator> clazz = this.getIdentifierGeneratorClass(strategy);
            Generator identifierGenerator;
            if (this.beanContainer == null || StandardGenerator.class.isAssignableFrom(clazz) || this.legacyGeneratorClassNameMap.containsKey(strategy)) {
                identifierGenerator = (Generator)clazz.newInstance();
            }
            else {
                identifierGenerator = (Generator)this.beanContainer.getBean(clazz, this, FallbackBeanInstanceProducer.INSTANCE).getBeanInstance();
            }
            if (identifierGenerator instanceof Configurable) {
                final Configurable configurable = (Configurable)identifierGenerator;
                if (creationContext != null) {
                    configurable.create(creationContext);
                }
                configurable.configure(type, parameters, this.serviceRegistry);
            }
            return identifierGenerator;
        }
        catch (final Exception e) {
            final String entityName = parameters.getProperty("entity_name");
            throw new MappingException(String.format("Could not instantiate id generator [entity-name=%s]", entityName), e);
        }
    }
    
    @Override
    public boolean canUseCachedReferences() {
        return false;
    }
    
    @Override
    public boolean useJpaCompliantCreation() {
        return true;
    }
    
    private Class<? extends Generator> getIdentifierGeneratorClass(String strategy) {
        final String s = strategy;
        switch (s) {
            case "hilo": {
                throw new UnsupportedOperationException("Support for 'hilo' generator has been removed");
            }
            case "native": {
                strategy = this.getDialect().getNativeIdentifierGeneratorStrategy();
                break;
            }
        }
        final Class<? extends Generator> generatorClass = this.legacyGeneratorClassNameMap.get(strategy);
        return (generatorClass != null) ? generatorClass : this.generatorClassForName(strategy);
    }
    
    private Class<? extends Generator> generatorClassForName(final String strategy) {
        try {
            final Class<? extends Generator> clazz = this.serviceRegistry.requireService(ClassLoaderService.class).classForName(strategy);
            if (!Generator.class.isAssignableFrom(clazz)) {
                throw new MappingException(clazz.getName() + " does not implement 'Generator'");
            }
            return clazz;
        }
        catch (final ClassLoadingException e) {
            throw new MappingException(String.format("Could not interpret id generator strategy [%s]", strategy));
        }
    }
}
