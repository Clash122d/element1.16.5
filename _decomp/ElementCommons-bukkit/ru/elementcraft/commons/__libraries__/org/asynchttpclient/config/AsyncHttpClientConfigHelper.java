// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.config;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

public class AsyncHttpClientConfigHelper
{
    private static volatile Config config;
    
    public static Config getAsyncHttpClientConfig() {
        if (AsyncHttpClientConfigHelper.config == null) {
            AsyncHttpClientConfigHelper.config = new Config();
        }
        return AsyncHttpClientConfigHelper.config;
    }
    
    public static void reloadProperties() {
        if (AsyncHttpClientConfigHelper.config != null) {
            AsyncHttpClientConfigHelper.config.reload();
        }
    }
    
    public static class Config
    {
        public static final String DEFAULT_AHC_PROPERTIES = "ahc-default.properties";
        public static final String CUSTOM_AHC_PROPERTIES = "ahc.properties";
        private final ConcurrentHashMap<String, String> propsCache;
        private final Properties defaultProperties;
        private volatile Properties customProperties;
        
        public Config() {
            this.propsCache = new ConcurrentHashMap<String, String>();
            this.defaultProperties = this.parsePropertiesFile("ahc-default.properties", true);
            this.customProperties = this.parsePropertiesFile("ahc.properties", false);
        }
        
        public void reload() {
            this.customProperties = this.parsePropertiesFile("ahc.properties", false);
            this.propsCache.clear();
        }
        
        private Properties parsePropertiesFile(final String file, final boolean required) {
            final Properties props = new Properties();
            final InputStream is = this.getClass().getResourceAsStream(file);
            if (is != null) {
                try {
                    props.load(is);
                    return props;
                }
                catch (final IOException e) {
                    throw new IllegalArgumentException("Can't parse config file " + file, e);
                }
            }
            if (required) {
                throw new IllegalArgumentException("Can't locate config file " + file);
            }
            return props;
        }
        
        public String getString(final String key) {
            return this.propsCache.computeIfAbsent(key, k -> {
                String value = System.getProperty(k);
                if (value == null) {
                    value = this.customProperties.getProperty(k);
                }
                if (value == null) {
                    value = this.defaultProperties.getProperty(k);
                }
                return value;
            });
        }
        
        public String[] getStringArray(final String key) {
            String s = this.getString(key);
            s = s.trim();
            if (s.isEmpty()) {
                return null;
            }
            final String[] rawArray = s.split(",");
            final String[] array = new String[rawArray.length];
            for (int i = 0; i < rawArray.length; ++i) {
                array[i] = rawArray[i].trim();
            }
            return array;
        }
        
        public int getInt(final String key) {
            return Integer.parseInt(this.getString(key));
        }
        
        public boolean getBoolean(final String key) {
            return Boolean.parseBoolean(this.getString(key));
        }
    }
}
