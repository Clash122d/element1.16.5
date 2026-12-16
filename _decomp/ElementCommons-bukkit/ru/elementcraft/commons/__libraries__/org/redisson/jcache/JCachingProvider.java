// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache;

import java.net.URISyntaxException;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.OptionalFeature;
import java.util.Collections;
import java.util.Iterator;
import java.net.URL;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonProcessingException;
import java.io.FileNotFoundException;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.Redisson;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheException;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheManager;
import java.net.URI;
import java.util.Map;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.javax.cache.spi.CachingProvider;

public class JCachingProvider implements CachingProvider
{
    private static final Logger LOG;
    private final Map<ClassLoader, Map<URI, CacheManager>> managers;
    private static final String DEFAULT_URI_PATH = "jsr107-default-config";
    private static URI defaulturi;
    
    public JCachingProvider() {
        this.managers = new ConcurrentHashMap<ClassLoader, Map<URI, CacheManager>>();
    }
    
    @Override
    public CacheManager getCacheManager(URI uri, ClassLoader classLoader, final Properties properties) {
        if (uri == null) {
            uri = this.getDefaultURI();
        }
        if (uri == null) {
            throw new CacheException("Uri is not defined. Can't load default configuration");
        }
        if (classLoader == null) {
            classLoader = this.getDefaultClassLoader();
        }
        final Map<URI, CacheManager> value = this.managers.computeIfAbsent(classLoader, k -> new ConcurrentHashMap());
        CacheManager manager = value.get(uri);
        if (manager != null) {
            return manager;
        }
        final Config config = this.loadConfig(uri);
        Redisson redisson = null;
        if (config != null) {
            redisson = (Redisson)Redisson.create(config);
        }
        manager = new JCacheManager(redisson, classLoader, this, properties, uri);
        final CacheManager oldManager = value.putIfAbsent(uri, manager);
        if (oldManager != null) {
            if (redisson != null) {
                redisson.shutdown();
            }
            manager = oldManager;
        }
        JCachingProvider.LOG.info("JCacheManager created with uri: {} and properties: {}", (Object)uri, (Object)properties);
        return manager;
    }
    
    private Config loadConfig(final URI uri) {
        Config config = null;
        try {
            URL yamlUrl = null;
            if ("jsr107-default-config".equals(uri.getPath())) {
                yamlUrl = JCachingProvider.class.getResource("/redisson-jcache.yaml");
            }
            else {
                yamlUrl = uri.toURL();
            }
            if (yamlUrl == null) {
                throw new FileNotFoundException("/redisson-jcache.yaml");
            }
            config = Config.fromYAML(yamlUrl);
        }
        catch (final JsonProcessingException e) {
            throw new CacheException(e);
        }
        catch (final IOException e2) {
            try {
                URL jsonUrl = null;
                if ("jsr107-default-config".equals(uri.getPath())) {
                    jsonUrl = JCachingProvider.class.getResource("/redisson-jcache.json");
                }
                else {
                    jsonUrl = uri.toURL();
                }
                if (jsonUrl != null) {
                    config = Config.fromJSON(jsonUrl);
                }
            }
            catch (final IOException ex) {}
        }
        return config;
    }
    
    @Override
    public ClassLoader getDefaultClassLoader() {
        return this.getClass().getClassLoader();
    }
    
    @Override
    public URI getDefaultURI() {
        return JCachingProvider.defaulturi;
    }
    
    @Override
    public Properties getDefaultProperties() {
        return new Properties();
    }
    
    @Override
    public CacheManager getCacheManager(final URI uri, final ClassLoader classLoader) {
        return this.getCacheManager(uri, classLoader, this.getDefaultProperties());
    }
    
    @Override
    public CacheManager getCacheManager() {
        return this.getCacheManager(this.getDefaultURI(), this.getDefaultClassLoader());
    }
    
    @Override
    public void close() {
        for (final ClassLoader classLoader : this.managers.keySet()) {
            this.close(classLoader);
        }
    }
    
    @Override
    public void close(final ClassLoader classLoader) {
        final Map<URI, CacheManager> uri2manager = this.managers.remove(classLoader);
        if (uri2manager != null) {
            for (final Map.Entry<URI, CacheManager> entry : uri2manager.entrySet()) {
                entry.getValue().close();
                JCachingProvider.LOG.info("JCacheManager closed with uri: {} and properties: {}", (Object)entry.getKey(), (Object)entry.getValue().getProperties());
            }
        }
    }
    
    @Override
    public void close(final URI uri, final ClassLoader classLoader) {
        final Map<URI, CacheManager> uri2manager = this.managers.get(classLoader);
        if (uri2manager == null) {
            return;
        }
        final CacheManager manager = uri2manager.remove(uri);
        if (manager == null) {
            return;
        }
        manager.close();
        JCachingProvider.LOG.info("JCacheManager closed with uri: {} and properties: {}", (Object)uri, (Object)manager.getProperties());
        if (uri2manager.isEmpty()) {
            this.managers.remove(classLoader, Collections.emptyMap());
        }
    }
    
    @Override
    public boolean isSupported(final OptionalFeature optionalFeature) {
        return false;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)JCachingProvider.class);
        try {
            JCachingProvider.defaulturi = new URI("jsr107-default-config");
        }
        catch (final URISyntaxException e) {
            throw new CacheException(e);
        }
    }
}
