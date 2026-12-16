// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.beans.BeanInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import java.util.Properties;
import java.util.Iterator;
import java.util.Collection;
import java.lang.reflect.Method;
import java.beans.PropertyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.beans.BeanInfoHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class ConnectionProviderInitiator implements StandardServiceInitiator<ConnectionProvider>
{
    private static final CoreMessageLogger LOG;
    public static final ConnectionProviderInitiator INSTANCE;
    public static final String C3P0_STRATEGY = "c3p0";
    public static final String PROXOOL_STRATEGY = "proxool";
    public static final String HIKARI_STRATEGY = "hikari";
    public static final String VIBUR_STRATEGY = "vibur";
    public static final String UCP_STRATEGY = "ucp";
    public static final String AGROAL_STRATEGY = "agroal";
    public static final String INJECTION_DATA = "hibernate.connection_provider.injection_data";
    private static final Map<String, String> LEGACY_CONNECTION_PROVIDER_MAPPING;
    private static final Set<String> SPECIAL_PROPERTIES;
    private static final Map<String, Integer> ISOLATION_VALUE_MAP;
    private static final Map<Integer, String> ISOLATION_VALUE_CONSTANT_NAME_MAP;
    private static final Map<Integer, String> ISOLATION_VALUE_NICE_NAME_MAP;
    private static final Map<String, String> CONDITIONAL_PROPERTIES;
    
    @Override
    public Class<ConnectionProvider> getServiceInitiated() {
        return ConnectionProvider.class;
    }
    
    @Override
    public ConnectionProvider initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        if (JdbcEnvironmentImpl.isMultiTenancyEnabled(registry)) {
            return null;
        }
        final StrategySelector strategySelector = registry.requireService(StrategySelector.class);
        final Object explicitSetting = configurationValues.get("hibernate.connection.provider_class");
        if (explicitSetting != null) {
            if (explicitSetting instanceof ConnectionProvider) {
                return (ConnectionProvider)explicitSetting;
            }
            if (explicitSetting instanceof Class) {
                final Class<?> providerClass = (Class<?>)explicitSetting;
                ConnectionProviderInitiator.LOG.instantiatingExplicitConnectionProvider(providerClass.getName());
                return this.instantiateExplicitConnectionProvider(providerClass);
            }
            String providerName = StringHelper.nullIfEmpty(explicitSetting.toString());
            if (providerName != null) {
                if (ConnectionProviderInitiator.LEGACY_CONNECTION_PROVIDER_MAPPING.containsKey(providerName)) {
                    final String actualProviderName = ConnectionProviderInitiator.LEGACY_CONNECTION_PROVIDER_MAPPING.get(providerName);
                    DeprecationLogger.DEPRECATION_LOGGER.connectionProviderClassDeprecated(providerName, actualProviderName);
                    providerName = actualProviderName;
                }
                ConnectionProviderInitiator.LOG.instantiatingExplicitConnectionProvider(providerName);
                final Class<?> providerClass2 = strategySelector.selectStrategyImplementor(ConnectionProvider.class, providerName);
                try {
                    return this.instantiateExplicitConnectionProvider(providerClass2);
                }
                catch (final Exception e) {
                    throw new HibernateException("Could not instantiate connection provider [" + providerName, (Throwable)e);
                }
            }
        }
        if (configurationValues.get("hibernate.connection.datasource") != null) {
            return new DatasourceConnectionProviderImpl();
        }
        ConnectionProvider connectionProvider = null;
        final Class<? extends ConnectionProvider> singleRegisteredProvider = this.getSingleRegisteredProvider(strategySelector);
        if (singleRegisteredProvider != null) {
            try {
                connectionProvider = (ConnectionProvider)singleRegisteredProvider.newInstance();
            }
            catch (final IllegalAccessException | InstantiationException e2) {
                throw new HibernateException("Could not instantiate singular-registered ConnectionProvider", e2);
            }
        }
        if (connectionProvider == null && c3p0ConfigDefined(configurationValues)) {
            connectionProvider = this.instantiateC3p0Provider(strategySelector);
        }
        if (connectionProvider == null && proxoolConfigDefined(configurationValues)) {
            connectionProvider = this.instantiateProxoolProvider(strategySelector);
        }
        if (connectionProvider == null && this.hikariConfigDefined(configurationValues)) {
            connectionProvider = this.instantiateHikariProvider(strategySelector);
        }
        if (connectionProvider == null && this.viburConfigDefined(configurationValues)) {
            connectionProvider = this.instantiateViburProvider(strategySelector);
        }
        if (connectionProvider == null && this.oracleUCPConfigDefined(configurationValues)) {
            connectionProvider = this.instantiateUCPProvider(strategySelector);
        }
        if (connectionProvider == null && this.agroalConfigDefined(configurationValues)) {
            connectionProvider = this.instantiateAgroalProvider(strategySelector);
        }
        if (connectionProvider == null && configurationValues.get("hibernate.connection.url") != null) {
            connectionProvider = new DriverManagerConnectionProviderImpl();
        }
        if (connectionProvider == null) {
            ConnectionProviderInitiator.LOG.noAppropriateConnectionProvider();
            connectionProvider = new UserSuppliedConnectionProviderImpl();
        }
        final Map<?, ?> injectionData = configurationValues.get("hibernate.connection_provider.injection_data");
        if (injectionData != null && injectionData.size() > 0) {
            final ConnectionProvider theConnectionProvider = connectionProvider;
            new BeanInfoHelper(connectionProvider.getClass()).applyToBeanInfo(connectionProvider, beanInfo -> {
                final PropertyDescriptor[] propertyDescriptors;
                final PropertyDescriptor[] descriptors = propertyDescriptors = beanInfo.getPropertyDescriptors();
                int i = 0;
                for (int length = propertyDescriptors.length; i < length; ++i) {
                    final PropertyDescriptor descriptor = propertyDescriptors[i];
                    final String propertyName = descriptor.getName();
                    if (injectionData.containsKey(propertyName)) {
                        final Method method = descriptor.getWriteMethod();
                        method.invoke(theConnectionProvider, injectionData.get(propertyName));
                    }
                }
                return;
            });
        }
        return connectionProvider;
    }
    
    private Class<? extends ConnectionProvider> getSingleRegisteredProvider(final StrategySelector strategySelector) {
        final Collection<Class<? extends ConnectionProvider>> implementors = strategySelector.getRegisteredStrategyImplementors(ConnectionProvider.class);
        if (implementors != null && implementors.size() == 1) {
            return implementors.iterator().next();
        }
        return null;
    }
    
    private ConnectionProvider instantiateExplicitConnectionProvider(final Class<?> providerClass) {
        try {
            return (ConnectionProvider)providerClass.newInstance();
        }
        catch (final Exception e) {
            throw new HibernateException("Could not instantiate connection provider [" + providerClass.getName(), (Throwable)e);
        }
    }
    
    private static boolean c3p0ConfigDefined(final Map<String, Object> configValues) {
        for (final String key : configValues.keySet()) {
            if (key.startsWith("hibernate.c3p0.")) {
                return true;
            }
        }
        return false;
    }
    
    private ConnectionProvider instantiateC3p0Provider(final StrategySelector strategySelector) {
        try {
            return (ConnectionProvider)strategySelector.selectStrategyImplementor(ConnectionProvider.class, "c3p0").newInstance();
        }
        catch (final Exception e) {
            ConnectionProviderInitiator.LOG.c3p0ProviderClassNotFound("c3p0");
            return null;
        }
    }
    
    private static boolean proxoolConfigDefined(final Map<String, Object> configValues) {
        for (final String key : configValues.keySet()) {
            if (key.startsWith("hibernate.proxool")) {
                return true;
            }
        }
        return false;
    }
    
    private ConnectionProvider instantiateProxoolProvider(final StrategySelector strategySelector) {
        try {
            return (ConnectionProvider)strategySelector.selectStrategyImplementor(ConnectionProvider.class, "proxool").newInstance();
        }
        catch (final Exception e) {
            ConnectionProviderInitiator.LOG.proxoolProviderClassNotFound("proxool");
            return null;
        }
    }
    
    private boolean hikariConfigDefined(final Map<String, Object> configValues) {
        for (final String key : configValues.keySet()) {
            if (key.startsWith("hibernate.hikari.")) {
                return true;
            }
        }
        return false;
    }
    
    private ConnectionProvider instantiateHikariProvider(final StrategySelector strategySelector) {
        try {
            return (ConnectionProvider)strategySelector.selectStrategyImplementor(ConnectionProvider.class, "hikari").newInstance();
        }
        catch (final Exception e) {
            ConnectionProviderInitiator.LOG.hikariProviderClassNotFound();
            return null;
        }
    }
    
    private boolean viburConfigDefined(final Map<String, Object> configValues) {
        for (final String key : configValues.keySet()) {
            if (key.startsWith("hibernate.vibur.")) {
                return true;
            }
        }
        return false;
    }
    
    private boolean agroalConfigDefined(final Map<String, Object> configValues) {
        for (final String key : configValues.keySet()) {
            if (key.startsWith("hibernate.agroal.")) {
                return true;
            }
        }
        return false;
    }
    
    private ConnectionProvider instantiateViburProvider(final StrategySelector strategySelector) {
        try {
            return (ConnectionProvider)strategySelector.selectStrategyImplementor(ConnectionProvider.class, "vibur").newInstance();
        }
        catch (final Exception e) {
            ConnectionProviderInitiator.LOG.viburProviderClassNotFound();
            return null;
        }
    }
    
    private ConnectionProvider instantiateAgroalProvider(final StrategySelector strategySelector) {
        try {
            return (ConnectionProvider)strategySelector.selectStrategyImplementor(ConnectionProvider.class, "agroal").newInstance();
        }
        catch (final Exception e) {
            ConnectionProviderInitiator.LOG.agroalProviderClassNotFound();
            return null;
        }
    }
    
    private boolean oracleUCPConfigDefined(final Map<String, Object> configValues) {
        for (final String key : configValues.keySet()) {
            if (key.startsWith("hibernate.oracleucp.")) {
                return true;
            }
        }
        return false;
    }
    
    private ConnectionProvider instantiateUCPProvider(final StrategySelector strategySelector) {
        try {
            return (ConnectionProvider)strategySelector.selectStrategyImplementor(ConnectionProvider.class, "ucp").newInstance();
        }
        catch (final Exception e) {
            ConnectionProviderInitiator.LOG.ucpProviderClassNotFound();
            return null;
        }
    }
    
    public static Properties getConnectionProperties(final Map<String, Object> properties) {
        final Properties result = new Properties();
        for (final Map.Entry<?, ?> entry : properties.entrySet()) {
            if (entry.getKey() instanceof String) {
                if (!(entry.getValue() instanceof String)) {
                    continue;
                }
                final String key = (String)entry.getKey();
                final String value = (String)entry.getValue();
                if (key.startsWith("hibernate.connection")) {
                    if (ConnectionProviderInitiator.SPECIAL_PROPERTIES.contains(key)) {
                        if (!"hibernate.connection.username".equals(key)) {
                            continue;
                        }
                        result.setProperty("user", value);
                    }
                    else {
                        result.setProperty(key.substring("hibernate.connection".length() + 1), value);
                    }
                }
                else {
                    if (!ConnectionProviderInitiator.CONDITIONAL_PROPERTIES.containsKey(key)) {
                        continue;
                    }
                    result.setProperty(ConnectionProviderInitiator.CONDITIONAL_PROPERTIES.get(key), value);
                }
            }
        }
        return result;
    }
    
    public static Integer extractIsolation(final Map<String, ?> settings) {
        return interpretIsolation(settings.get("hibernate.connection.isolation"));
    }
    
    public static Integer interpretIsolation(final Object setting) {
        if (setting == null) {
            return null;
        }
        if (setting instanceof Number) {
            return ((Number)setting).intValue();
        }
        final String settingAsString = setting.toString();
        if (StringHelper.isEmpty(settingAsString)) {
            return null;
        }
        if (ConnectionProviderInitiator.ISOLATION_VALUE_MAP.containsKey(settingAsString)) {
            return ConnectionProviderInitiator.ISOLATION_VALUE_MAP.get(settingAsString);
        }
        try {
            return Integer.valueOf(settingAsString);
        }
        catch (final NumberFormatException ex) {
            throw new HibernateException("Could not interpret transaction isolation setting [" + setting);
        }
    }
    
    public static String toIsolationConnectionConstantName(final Integer isolation) {
        final String name = ConnectionProviderInitiator.ISOLATION_VALUE_CONSTANT_NAME_MAP.get(isolation);
        if (name == null) {
            throw new HibernateException("Could not convert isolation value [" + isolation + "] to java.sql.Connection constant name");
        }
        return name;
    }
    
    public static String toIsolationNiceName(final Integer isolation) {
        String name = null;
        if (isolation != null) {
            name = ConnectionProviderInitiator.ISOLATION_VALUE_NICE_NAME_MAP.get(isolation);
        }
        if (name == null) {
            name = "<unknown>";
        }
        return name;
    }
    
    public static String extractSetting(final Map<String, Object> settings, final String... names) {
        for (int i = 0; i < names.length; ++i) {
            if (settings.containsKey(names[i])) {
                return settings.get(names[i]);
            }
        }
        return null;
    }
    
    public static void consumeSetting(final Map<String, Object> settings, final SettingConsumer consumer, final String... names) {
        for (int i = 0; i < names.length; ++i) {
            if (settings.containsKey(names[i])) {
                consumer.consumeSetting(names[i], settings.get(names[i]));
                return;
            }
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(ConnectionProviderInitiator.class);
        INSTANCE = new ConnectionProviderInitiator();
        LEGACY_CONNECTION_PROVIDER_MAPPING = Map.of("ru.elementcraft.commons.__libraries__.org.hibernate.connection.DatasourceConnectionProvider", DatasourceConnectionProviderImpl.class.getName(), "ru.elementcraft.commons.__libraries__.org.hibernate.connection.DriverManagerConnectionProvider", DriverManagerConnectionProviderImpl.class.getName(), "ru.elementcraft.commons.__libraries__.org.hibernate.connection.UserSuppliedConnectionProvider", UserSuppliedConnectionProviderImpl.class.getName());
        (SPECIAL_PROPERTIES = new HashSet<String>()).add("hibernate.connection.datasource");
        ConnectionProviderInitiator.SPECIAL_PROPERTIES.add("hibernate.connection.url");
        ConnectionProviderInitiator.SPECIAL_PROPERTIES.add("hibernate.connection.provider_class");
        ConnectionProviderInitiator.SPECIAL_PROPERTIES.add("hibernate.connection.pool_size");
        ConnectionProviderInitiator.SPECIAL_PROPERTIES.add("hibernate.connection.isolation");
        ConnectionProviderInitiator.SPECIAL_PROPERTIES.add("hibernate.connection.driver_class");
        ConnectionProviderInitiator.SPECIAL_PROPERTIES.add("hibernate.connection.username");
        ConnectionProviderInitiator.SPECIAL_PROPERTIES.add("hibernate.connection.provider_disables_autocommit");
        (ISOLATION_VALUE_MAP = new ConcurrentHashMap<String, Integer>()).put("TRANSACTION_NONE", 0);
        ConnectionProviderInitiator.ISOLATION_VALUE_MAP.put("NONE", 0);
        ConnectionProviderInitiator.ISOLATION_VALUE_MAP.put("TRANSACTION_READ_UNCOMMITTED", 1);
        ConnectionProviderInitiator.ISOLATION_VALUE_MAP.put("READ_UNCOMMITTED", 1);
        ConnectionProviderInitiator.ISOLATION_VALUE_MAP.put("TRANSACTION_READ_COMMITTED", 2);
        ConnectionProviderInitiator.ISOLATION_VALUE_MAP.put("READ_COMMITTED", 2);
        ConnectionProviderInitiator.ISOLATION_VALUE_MAP.put("TRANSACTION_REPEATABLE_READ", 4);
        ConnectionProviderInitiator.ISOLATION_VALUE_MAP.put("REPEATABLE_READ", 4);
        ConnectionProviderInitiator.ISOLATION_VALUE_MAP.put("TRANSACTION_SERIALIZABLE", 8);
        ConnectionProviderInitiator.ISOLATION_VALUE_MAP.put("SERIALIZABLE", 8);
        (ISOLATION_VALUE_CONSTANT_NAME_MAP = new ConcurrentHashMap<Integer, String>()).put(0, "TRANSACTION_NONE");
        ConnectionProviderInitiator.ISOLATION_VALUE_CONSTANT_NAME_MAP.put(1, "TRANSACTION_READ_UNCOMMITTED");
        ConnectionProviderInitiator.ISOLATION_VALUE_CONSTANT_NAME_MAP.put(2, "TRANSACTION_READ_COMMITTED");
        ConnectionProviderInitiator.ISOLATION_VALUE_CONSTANT_NAME_MAP.put(4, "TRANSACTION_REPEATABLE_READ");
        ConnectionProviderInitiator.ISOLATION_VALUE_CONSTANT_NAME_MAP.put(8, "TRANSACTION_SERIALIZABLE");
        (ISOLATION_VALUE_NICE_NAME_MAP = new ConcurrentHashMap<Integer, String>()).put(0, "NONE");
        ConnectionProviderInitiator.ISOLATION_VALUE_NICE_NAME_MAP.put(1, "READ_UNCOMMITTED");
        ConnectionProviderInitiator.ISOLATION_VALUE_NICE_NAME_MAP.put(2, "READ_COMMITTED");
        ConnectionProviderInitiator.ISOLATION_VALUE_NICE_NAME_MAP.put(4, "REPEATABLE_READ");
        ConnectionProviderInitiator.ISOLATION_VALUE_NICE_NAME_MAP.put(8, "SERIALIZABLE");
        CONDITIONAL_PROPERTIES = Map.of("hibernate.synonyms", "includeSynonyms");
    }
    
    @FunctionalInterface
    public interface SettingConsumer
    {
        void consumeSetting(final String p0, final String p1);
    }
}
