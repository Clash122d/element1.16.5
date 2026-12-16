// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceContributor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.internal.StandardServiceRegistryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import java.util.Properties;
import java.net.URL;
import java.io.File;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.StandardServiceInitiators;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.PropertiesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cfg.Environment;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi.LoadedConfig;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.internal.ConfigLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.internal.ProvidedService;
import java.util.List;
import java.util.Map;

public class StandardServiceRegistryBuilder
{
    public static final String DEFAULT_CFG_RESOURCE_NAME = "hibernate.cfg.xml";
    private final Map<String, Object> settings;
    private final List<StandardServiceInitiator<?>> initiators;
    private final List<ProvidedService<?>> providedServices;
    private boolean autoCloseRegistry;
    private final BootstrapServiceRegistry bootstrapServiceRegistry;
    private final ConfigLoader configLoader;
    private final LoadedConfig aggregatedCfgXml;
    
    public static StandardServiceRegistryBuilder forJpa(final BootstrapServiceRegistry bootstrapServiceRegistry) {
        return new StandardServiceRegistryBuilder(bootstrapServiceRegistry, new HashMap(), new LoadedConfig(null) {
            @Override
            protected void addConfigurationValues(final Map<String, Object> configurationValues) {
            }
        }) {
            @Override
            public StandardServiceRegistryBuilder configure(final LoadedConfig loadedConfig) {
                this.getAggregatedCfgXml().merge(loadedConfig);
                return this;
            }
        };
    }
    
    public StandardServiceRegistryBuilder() {
        this(new BootstrapServiceRegistryBuilder().enableAutoClose().build());
    }
    
    public StandardServiceRegistryBuilder(final BootstrapServiceRegistry bootstrapServiceRegistry) {
        this(bootstrapServiceRegistry, LoadedConfig.baseline());
    }
    
    protected StandardServiceRegistryBuilder(final BootstrapServiceRegistry bootstrapServiceRegistry, final Map<String, Object> settings, final LoadedConfig loadedConfig) {
        this.providedServices = new ArrayList<ProvidedService<?>>();
        this.autoCloseRegistry = true;
        this.bootstrapServiceRegistry = bootstrapServiceRegistry;
        this.configLoader = new ConfigLoader(bootstrapServiceRegistry);
        this.settings = settings;
        this.aggregatedCfgXml = loadedConfig;
        this.initiators = standardInitiatorList();
    }
    
    protected StandardServiceRegistryBuilder(final BootstrapServiceRegistry bootstrapServiceRegistry, final Map<String, Object> settings, final ConfigLoader loader, final LoadedConfig loadedConfig, final List<StandardServiceInitiator<?>> initiators) {
        this.providedServices = new ArrayList<ProvidedService<?>>();
        this.autoCloseRegistry = true;
        this.bootstrapServiceRegistry = bootstrapServiceRegistry;
        this.configLoader = loader;
        this.settings = settings;
        this.aggregatedCfgXml = loadedConfig;
        this.initiators = initiators;
    }
    
    public StandardServiceRegistryBuilder(final BootstrapServiceRegistry bootstrapServiceRegistry, final LoadedConfig loadedConfigBaseline) {
        this.providedServices = new ArrayList<ProvidedService<?>>();
        this.autoCloseRegistry = true;
        this.settings = PropertiesHelper.map(Environment.getProperties());
        this.bootstrapServiceRegistry = bootstrapServiceRegistry;
        this.configLoader = new ConfigLoader(bootstrapServiceRegistry);
        this.aggregatedCfgXml = loadedConfigBaseline;
        this.initiators = standardInitiatorList();
    }
    
    public ConfigLoader getConfigLoader() {
        return this.configLoader;
    }
    
    public LoadedConfig getAggregatedCfgXml() {
        return this.aggregatedCfgXml;
    }
    
    private static List<StandardServiceInitiator<?>> standardInitiatorList() {
        return new ArrayList<StandardServiceInitiator<?>>(StandardServiceInitiators.LIST);
    }
    
    public BootstrapServiceRegistry getBootstrapServiceRegistry() {
        return this.bootstrapServiceRegistry;
    }
    
    public StandardServiceRegistryBuilder loadProperties(final String resourceName) {
        this.settings.putAll(PropertiesHelper.map(this.configLoader.loadProperties(resourceName)));
        return this;
    }
    
    public StandardServiceRegistryBuilder loadProperties(final File file) {
        this.settings.putAll(PropertiesHelper.map(this.configLoader.loadProperties(file)));
        return this;
    }
    
    public StandardServiceRegistryBuilder configure() {
        return this.configure("hibernate.cfg.xml");
    }
    
    public StandardServiceRegistryBuilder configure(final String resourceName) {
        return this.configure(this.configLoader.loadConfigXmlResource(resourceName));
    }
    
    public StandardServiceRegistryBuilder configure(final File configurationFile) {
        return this.configure(this.configLoader.loadConfigXmlFile(configurationFile));
    }
    
    public StandardServiceRegistryBuilder configure(final URL url) {
        return this.configure(this.configLoader.loadConfigXmlUrl(url));
    }
    
    public StandardServiceRegistryBuilder configure(final LoadedConfig loadedConfig) {
        this.aggregatedCfgXml.merge(loadedConfig);
        this.settings.putAll(loadedConfig.getConfigurationValues());
        return this;
    }
    
    public StandardServiceRegistryBuilder applySetting(final String settingName, final Object value) {
        this.settings.put(settingName, value);
        return this;
    }
    
    public StandardServiceRegistryBuilder applySettings(final Map<String, Object> settings) {
        this.settings.putAll(settings);
        return this;
    }
    
    public StandardServiceRegistryBuilder applySettings(final Properties settings) {
        this.settings.putAll(PropertiesHelper.map(settings));
        return this;
    }
    
    public void clearSettings() {
        this.settings.clear();
    }
    
    public StandardServiceRegistryBuilder addInitiator(final StandardServiceInitiator<?> initiator) {
        this.initiators.add(initiator);
        return this;
    }
    
    public <T extends Service> StandardServiceRegistryBuilder addService(final Class<T> serviceRole, final T service) {
        this.providedServices.add(new ProvidedService<Object>((Class<Object>)serviceRole, service));
        return this;
    }
    
    public StandardServiceRegistryBuilder disableAutoClose() {
        this.autoCloseRegistry = false;
        return this;
    }
    
    public StandardServiceRegistryBuilder enableAutoClose() {
        this.autoCloseRegistry = true;
        return this;
    }
    
    public StandardServiceRegistry build() {
        this.applyServiceContributors();
        final Map<String, Object> settingsCopy = new HashMap<String, Object>(this.settings);
        settingsCopy.put("hibernate.boot.CfgXmlAccessService.key", this.aggregatedCfgXml);
        ConfigurationHelper.resolvePlaceHolders(settingsCopy);
        return StandardServiceRegistryImpl.create(this.autoCloseRegistry, this.bootstrapServiceRegistry, this.initiators, this.providedServices, settingsCopy);
    }
    
    private void applyServiceContributors() {
        final Iterable<ServiceContributor> serviceContributors = this.bootstrapServiceRegistry.requireService(ClassLoaderService.class).loadJavaServices(ServiceContributor.class);
        for (final ServiceContributor serviceContributor : serviceContributors) {
            serviceContributor.contribute(this);
        }
    }
    
    @Internal
    public Map<String, Object> getSettings() {
        return this.settings;
    }
    
    public static void destroy(final ServiceRegistry serviceRegistry) {
        if (serviceRegistry != null) {
            ((StandardServiceRegistryImpl)serviceRegistry).destroy();
        }
    }
}
