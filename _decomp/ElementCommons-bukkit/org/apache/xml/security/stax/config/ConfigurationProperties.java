// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.config;

import java.util.List;
import org.apache.xml.security.configuration.PropertyType;
import org.apache.xml.security.configuration.PropertiesType;
import java.util.Properties;

public final class ConfigurationProperties
{
    private static Properties properties;
    private static Class<?> callingClass;
    
    private ConfigurationProperties() {
    }
    
    protected static synchronized void init(final PropertiesType propertiesType, final Class<?> callingClass) throws Exception {
        ConfigurationProperties.properties = new Properties();
        final List<PropertyType> handlerList = propertiesType.getProperty();
        for (int i = 0; i < handlerList.size(); ++i) {
            final PropertyType propertyType = handlerList.get(i);
            ConfigurationProperties.properties.setProperty(propertyType.getNAME(), propertyType.getVAL());
        }
        ConfigurationProperties.callingClass = callingClass;
    }
    
    public static String getProperty(final String key) {
        return ConfigurationProperties.properties.getProperty(key);
    }
    
    public static Class<?> getCallingClass() {
        return ConfigurationProperties.callingClass;
    }
}
