// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.hikaricp.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal.ConnectionProviderInitiator;
import java.util.Iterator;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariConfig;
import java.util.Map;

public class HikariConfigurationUtil
{
    public static final String CONFIG_PREFIX = "hibernate.hikari.";
    
    public static HikariConfig loadConfiguration(final Map<String, Object> props) {
        final Properties hikariProps = new Properties();
        copyProperty("hibernate.connection.autocommit", props, "autoCommit", hikariProps);
        copyProperty(props, "driverClassName", hikariProps, "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.driver", "hibernate.connection.driver_class", "javax.persistence.jdbc.driver");
        copyProperty(props, "jdbcUrl", hikariProps, "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.url", "hibernate.connection.url", "javax.persistence.jdbc.url");
        copyProperty(props, "username", hikariProps, "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.user", "hibernate.connection.username", "javax.persistence.jdbc.user");
        copyProperty(props, "password", hikariProps, "ru.elementcraft.commons.__libraries__.jakarta.persistence.jdbc.password", "hibernate.connection.password", "javax.persistence.jdbc.password");
        copyIsolationSetting(props, hikariProps);
        for (final String key : props.keySet()) {
            if (key.startsWith("hibernate.hikari.")) {
                hikariProps.setProperty(key.substring("hibernate.hikari.".length()), props.get(key));
            }
        }
        return new HikariConfig(hikariProps);
    }
    
    private static void copyProperty(final String srcKey, final Map<String, Object> src, final String dstKey, final Properties dst) {
        if (src.containsKey(srcKey)) {
            dst.setProperty(dstKey, src.get(srcKey));
        }
    }
    
    private static void copyProperty(final Map<String, Object> src, final String dstKey, final Properties dst, final String... srcKeys) {
        ConnectionProviderInitiator.consumeSetting(src, (name, value) -> dst.setProperty(dstKey, value), srcKeys);
    }
    
    private static void copyIsolationSetting(final Map<String, Object> props, final Properties hikariProps) {
        final Integer isolation = ConnectionProviderInitiator.extractIsolation(props);
        if (isolation != null) {
            hikariProps.put("transactionIsolation", ConnectionProviderInitiator.toIsolationConnectionConstantName(isolation));
        }
    }
}
