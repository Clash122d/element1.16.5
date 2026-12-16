// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcTypeNameMapper;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.IncubationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.StringTokenizer;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Properties;
import java.util.function.Supplier;
import java.util.Map;

public final class ConfigurationHelper
{
    private static final String PLACEHOLDER_START = "${";
    
    private ConfigurationHelper() {
    }
    
    public static String getString(final String name, final Map values) {
        final Object value = values.get(name);
        if (value == null) {
            return null;
        }
        return value.toString();
    }
    
    public static String getString(final String name, final Map values, final String defaultValue) {
        return getString(name, values, () -> defaultValue);
    }
    
    public static String getString(final String name, final Map<?, ?> values, final Supplier<String> defaultValueSupplier) {
        final Object value = values.get(name);
        if (value != null) {
            return value.toString();
        }
        return defaultValueSupplier.get();
    }
    
    public static boolean getBoolean(final String name, final Map values) {
        return getBoolean(name, values, false);
    }
    
    public static boolean getBoolean(final String name, final Map values, final boolean defaultValue) {
        final Object raw = values.get(name);
        final Boolean value = toBoolean(raw, defaultValue);
        if (value == null) {
            throw new ConfigurationException("Could not determine how to handle configuration raw [name=" + name + ", value=" + raw + "] as boolean");
        }
        return value;
    }
    
    public static Boolean toBoolean(final Object value, final boolean defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        if (value instanceof Boolean) {
            return (Boolean)value;
        }
        if (value instanceof String) {
            return Boolean.parseBoolean((String)value);
        }
        return null;
    }
    
    public static Boolean getBooleanWrapper(final String name, final Map values, final Boolean defaultValue) {
        final Object value = values.get(name);
        if (value == null) {
            return defaultValue;
        }
        if (value instanceof Boolean) {
            return (Boolean)value;
        }
        if (value instanceof String) {
            return Boolean.valueOf((String)value);
        }
        throw new ConfigurationException("Could not determine how to handle configuration value [name=" + name + ", value=" + value + "] as boolean");
    }
    
    public static int getInt(final String name, final Map values, final int defaultValue) {
        final Object value = values.get(name);
        if (value == null) {
            return defaultValue;
        }
        if (value instanceof Integer) {
            return (int)value;
        }
        if (value instanceof String) {
            return Integer.parseInt((String)value);
        }
        throw new ConfigurationException("Could not determine how to handle configuration value [name=" + name + ", value=" + value + "(" + value.getClass().getName() + ")] as int");
    }
    
    public static Integer getInteger(final String name, final Map values) {
        final Object value = values.get(name);
        if (value == null) {
            return null;
        }
        if (value instanceof Integer) {
            return (Integer)value;
        }
        if (!(value instanceof String)) {
            throw new ConfigurationException("Could not determine how to handle configuration value [name=" + name + ", value=" + value + "(" + value.getClass().getName() + ")] as Integer");
        }
        final String trimmed = value.toString().trim();
        if (trimmed.isEmpty()) {
            return null;
        }
        return Integer.valueOf(trimmed);
    }
    
    public static long getLong(final String name, final Map values, final int defaultValue) {
        final Object value = values.get(name);
        if (value == null) {
            return defaultValue;
        }
        if (value instanceof Long) {
            return (long)value;
        }
        if (value instanceof String) {
            return Long.parseLong((String)value);
        }
        throw new ConfigurationException("Could not determine how to handle configuration value [name=" + name + ", value=" + value + "(" + value.getClass().getName() + ")] as long");
    }
    
    public static Map clone(final Map<?, ?> configurationValues) {
        if (configurationValues == null) {
            return null;
        }
        if (configurationValues instanceof Properties) {
            return (Properties)((Properties)configurationValues).clone();
        }
        final HashMap clone = new HashMap();
        for (final Map.Entry entry : configurationValues.entrySet()) {
            clone.put(entry.getKey(), entry.getValue());
        }
        return clone;
    }
    
    public static Properties maskOut(final Properties props, final String key) {
        final Properties clone = (Properties)props.clone();
        if (clone.get(key) != null) {
            clone.setProperty(key, "****");
        }
        return clone;
    }
    
    public static String extractPropertyValue(final String propertyName, final Properties properties) {
        String value = properties.getProperty(propertyName);
        if (value == null) {
            return null;
        }
        value = value.trim();
        if (value.isEmpty()) {
            return null;
        }
        return value;
    }
    
    public static String extractPropertyValue(final String propertyName, final Map properties) {
        String value = properties.get(propertyName);
        if (value == null) {
            return null;
        }
        value = value.trim();
        if (value.isEmpty()) {
            return null;
        }
        return value;
    }
    
    public static String extractValue(final String name, final Map values, final Supplier<String> fallbackValueFactory) {
        final String value = extractPropertyValue(name, values);
        if (value != null) {
            return value;
        }
        return fallbackValueFactory.get();
    }
    
    public static Map toMap(final String propertyName, final String delim, final Properties properties) {
        final Map map = new HashMap();
        final String value = extractPropertyValue(propertyName, properties);
        if (value != null) {
            final StringTokenizer tokens = new StringTokenizer(value, delim);
            while (tokens.hasMoreTokens()) {
                map.put(tokens.nextToken(), tokens.hasMoreElements() ? tokens.nextToken() : "");
            }
        }
        return map;
    }
    
    public static Map toMap(final String propertyName, final String delim, final Map properties) {
        final Map map = new HashMap();
        final String value = extractPropertyValue(propertyName, properties);
        if (value != null) {
            final StringTokenizer tokens = new StringTokenizer(value, delim);
            while (tokens.hasMoreTokens()) {
                map.put(tokens.nextToken(), tokens.hasMoreElements() ? tokens.nextToken() : "");
            }
        }
        return map;
    }
    
    public static String[] toStringArray(final String propertyName, final String delim, final Properties properties) {
        return toStringArray(extractPropertyValue(propertyName, properties), delim);
    }
    
    public static String[] toStringArray(final String stringForm, final String delim) {
        if (stringForm != null) {
            return StringHelper.split(delim, stringForm);
        }
        return ArrayHelper.EMPTY_STRING_ARRAY;
    }
    
    public static void resolvePlaceHolders(final Map<?, ?> configurationValues) {
        final Iterator itr = configurationValues.entrySet().iterator();
        while (itr.hasNext()) {
            final Map.Entry entry = itr.next();
            final Object value = entry.getValue();
            if (value instanceof String) {
                final String resolved = resolvePlaceHolder((String)value);
                if (value.equals(resolved)) {
                    continue;
                }
                if (resolved == null) {
                    itr.remove();
                }
                else {
                    entry.setValue(resolved);
                }
            }
        }
    }
    
    public static String resolvePlaceHolder(final String property) {
        if (property.indexOf("${") < 0) {
            return property;
        }
        final StringBuilder buff = new StringBuilder();
        final char[] chars = property.toCharArray();
        for (int pos = 0; pos < chars.length; ++pos) {
            if (chars[pos] == '$' && chars[pos + 1] == '{') {
                String systemPropertyName = "";
                int x;
                for (x = pos + 2; x < chars.length && chars[x] != '}'; ++x) {
                    systemPropertyName += chars[x];
                    if (x == chars.length - 1) {
                        throw new IllegalArgumentException("unmatched placeholder start [" + property);
                    }
                }
                final String systemProperty = extractFromSystem(systemPropertyName);
                buff.append((systemProperty == null) ? "" : systemProperty);
                pos = x + 1;
                if (pos >= chars.length) {
                    break;
                }
            }
            buff.append(chars[pos]);
        }
        final String rtn = buff.toString();
        return rtn.isEmpty() ? null : rtn;
    }
    
    private static String extractFromSystem(final String systemPropertyName) {
        try {
            return System.getProperty(systemPropertyName);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    @Incubating
    public static synchronized int getPreferredSqlTypeCodeForBoolean(final StandardServiceRegistry serviceRegistry) {
        final Integer typeCode = serviceRegistry.requireService(ConfigurationService.class).getSetting("hibernate.type.preferred_boolean_jdbc_type", (ConfigurationService.Converter<Integer>)TypeCodeConverter.INSTANCE);
        if (typeCode != null) {
            IncubationLogger.INCUBATION_LOGGER.incubatingSetting("hibernate.type.preferred_boolean_jdbc_type");
            return typeCode;
        }
        return serviceRegistry.requireService(JdbcServices.class).getJdbcEnvironment().getDialect().getPreferredSqlTypeCodeForBoolean();
    }
    
    @Incubating
    public static synchronized int getPreferredSqlTypeCodeForDuration(final StandardServiceRegistry serviceRegistry) {
        final Integer explicitSetting = serviceRegistry.requireService(ConfigurationService.class).getSetting("hibernate.type.preferred_duration_jdbc_type", (ConfigurationService.Converter<Integer>)TypeCodeConverter.INSTANCE);
        if (explicitSetting != null) {
            IncubationLogger.INCUBATION_LOGGER.incubatingSetting("hibernate.type.preferred_duration_jdbc_type");
            return explicitSetting;
        }
        return 3015;
    }
    
    @Incubating
    public static synchronized int getPreferredSqlTypeCodeForUuid(final StandardServiceRegistry serviceRegistry) {
        final Integer explicitSetting = serviceRegistry.requireService(ConfigurationService.class).getSetting("hibernate.type.preferred_uuid_jdbc_type", (ConfigurationService.Converter<Integer>)TypeCodeConverter.INSTANCE);
        if (explicitSetting != null) {
            IncubationLogger.INCUBATION_LOGGER.incubatingSetting("hibernate.type.preferred_uuid_jdbc_type");
            return explicitSetting;
        }
        return 3000;
    }
    
    @Incubating
    public static synchronized int getPreferredSqlTypeCodeForInstant(final StandardServiceRegistry serviceRegistry) {
        final Integer explicitSetting = serviceRegistry.requireService(ConfigurationService.class).getSetting("hibernate.type.preferred_instant_jdbc_type", (ConfigurationService.Converter<Integer>)TypeCodeConverter.INSTANCE);
        if (explicitSetting != null) {
            IncubationLogger.INCUBATION_LOGGER.incubatingSetting("hibernate.type.preferred_instant_jdbc_type");
            return explicitSetting;
        }
        return 3003;
    }
    
    @Incubating
    public static synchronized int getPreferredSqlTypeCodeForArray(final StandardServiceRegistry serviceRegistry) {
        final Integer explicitSetting = serviceRegistry.requireService(ConfigurationService.class).getSetting("hibernate.type.preferred_array_jdbc_type", (ConfigurationService.Converter<Integer>)TypeCodeConverter.INSTANCE);
        if (explicitSetting != null) {
            IncubationLogger.INCUBATION_LOGGER.incubatingSetting("hibernate.type.preferred_array_jdbc_type");
            return explicitSetting;
        }
        return serviceRegistry.requireService(JdbcServices.class).getJdbcEnvironment().getDialect().getPreferredSqlTypeCodeForArray();
    }
    
    private static class TypeCodeConverter implements ConfigurationService.Converter<Integer>
    {
        public static final TypeCodeConverter INSTANCE;
        
        @Override
        public Integer convert(final Object value) {
            if (value instanceof Number) {
                return ((Number)value).intValue();
            }
            final String string = value.toString().toUpperCase(Locale.ROOT);
            final Integer typeCode = JdbcTypeNameMapper.getTypeCode(string);
            if (typeCode != null) {
                return typeCode;
            }
            try {
                return Integer.parseInt(string);
            }
            catch (final NumberFormatException ex) {
                throw new IllegalArgumentException(String.format("Couldn't interpret '%s' as JDBC type code or type code name", string));
            }
        }
        
        static {
            INSTANCE = new TypeCodeConverter();
        }
    }
}
