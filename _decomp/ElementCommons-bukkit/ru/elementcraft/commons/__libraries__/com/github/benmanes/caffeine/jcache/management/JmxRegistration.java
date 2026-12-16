// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.management;

import javax.management.MalformedObjectNameException;
import java.util.Locale;
import java.util.Iterator;
import javax.management.InstanceNotFoundException;
import javax.management.QueryExp;
import javax.management.JMException;
import javax.management.NotCompliantMBeanException;
import javax.management.MBeanRegistrationException;
import javax.management.InstanceAlreadyExistsException;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheException;
import javax.management.ObjectName;
import javax.management.MBeanServer;
import java.lang.management.ManagementFactory;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;

public final class JmxRegistration
{
    private JmxRegistration() {
    }
    
    public static void registerMXBean(final Cache<?, ?> cache, final Object mxbean, final MBeanType type) {
        final MBeanServer server = ManagementFactory.getPlatformMBeanServer();
        final ObjectName objectName = getObjectName(cache, type);
        register(server, objectName, mxbean);
    }
    
    public static void unregisterMXBean(final Cache<?, ?> cache, final MBeanType type) {
        final MBeanServer server = ManagementFactory.getPlatformMBeanServer();
        final ObjectName objectName = getObjectName(cache, type);
        unregister(server, objectName);
    }
    
    static void register(final MBeanServer server, final ObjectName objectName, final Object mbean) {
        try {
            if (!server.isRegistered(objectName)) {
                server.registerMBean(mbean, objectName);
            }
        }
        catch (final InstanceAlreadyExistsException | MBeanRegistrationException | NotCompliantMBeanException e) {
            throw new CacheException("Error registering " + objectName, (Throwable)e);
        }
    }
    
    static void unregister(final MBeanServer server, final ObjectName objectName) {
        try {
            for (final ObjectName name : server.queryNames(objectName, null)) {
                server.unregisterMBean(name);
            }
        }
        catch (final MBeanRegistrationException | InstanceNotFoundException e) {
            throw new CacheException("Error unregistering " + objectName, (Throwable)e);
        }
    }
    
    static ObjectName getObjectName(final Cache<?, ?> cache, final MBeanType type) {
        final String cacheManagerName = sanitize(cache.getCacheManager().getURI().toString());
        final String cacheName = sanitize(cache.getName());
        final String name = String.format(Locale.US, "ru.elementcraft.commons.__libraries__.javax.cache:type=Cache%s,CacheManager=%s,Cache=%s", type, cacheManagerName, cacheName);
        return newObjectName(name);
    }
    
    static ObjectName newObjectName(final String name) {
        try {
            return new ObjectName(name);
        }
        catch (final MalformedObjectNameException e) {
            final String msg = "Illegal ObjectName: " + name;
            throw new CacheException(msg, e);
        }
    }
    
    static String sanitize(final String name) {
        return (name == null) ? "" : name.replaceAll("[,:=\n]", ".");
    }
    
    public enum MBeanType
    {
        Configuration, 
        Statistics;
    }
}
