// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

import java.util.Iterator;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.logging.Level;
import java.util.logging.Logger;

class FactoryFinder
{
    private static final Logger logger;
    private static final ServiceLoaderUtil.ExceptionHandler<RuntimeException> EXCEPTION_HANDLER;
    private static final String OSGI_SERVICE_LOADER_CLASS_NAME = "org.glassfish.hk2.osgiresourcelocator.ServiceLoader";
    
    static <T> T find(final Class<T> factoryClass, final String defaultClassName, final boolean tryFallback) throws RuntimeException {
        final ClassLoader tccl = ServiceLoaderUtil.contextClassLoader(FactoryFinder.EXCEPTION_HANDLER);
        final String factoryId = factoryClass.getName();
        final String className = fromSystemProperty(factoryId);
        if (className != null) {
            T result = newInstance(className, defaultClassName, tccl);
            if (result != null) {
                return result;
            }
            result = newInstance(className, defaultClassName, FactoryFinder.class.getClassLoader());
            if (result != null) {
                return result;
            }
        }
        final T factory = ServiceLoaderUtil.firstByServiceLoader(factoryClass, FactoryFinder.logger, FactoryFinder.EXCEPTION_HANDLER);
        if (factory != null) {
            return factory;
        }
        if (isOsgi()) {
            final T result2 = lookupUsingOSGiServiceLoader(factoryId);
            if (result2 != null) {
                return result2;
            }
        }
        if (!tryFallback) {
            throw new RuntimeException("Provider for " + factoryId + " cannot be found", null);
        }
        if (defaultClassName == null) {
            throw new RuntimeException("Provider for " + factoryId + " cannot be found", null);
        }
        return newInstance(defaultClassName, defaultClassName, tccl);
    }
    
    private static <T> T newInstance(final String className, final String defaultClassName, final ClassLoader tccl) throws RuntimeException {
        return ServiceLoaderUtil.newInstance(className, defaultClassName, tccl, FactoryFinder.EXCEPTION_HANDLER);
    }
    
    private static String fromSystemProperty(final String factoryId) {
        final String systemProp = getSystemProperty(factoryId);
        return systemProp;
    }
    
    private static String getSystemProperty(final String property) {
        FactoryFinder.logger.log(Level.FINE, "Checking system property {0}", property);
        final String value = AccessController.doPrivileged((PrivilegedAction<String>)new PrivilegedAction<String>() {
            @Override
            public String run() {
                return System.getProperty(property);
            }
        });
        logFound(value);
        return value;
    }
    
    private static void logFound(final String value) {
        if (value != null) {
            FactoryFinder.logger.log(Level.FINE, "  found {0}", value);
        }
        else {
            FactoryFinder.logger.log(Level.FINE, "  not found");
        }
    }
    
    private static boolean isOsgi() {
        try {
            Class.forName("org.glassfish.hk2.osgiresourcelocator.ServiceLoader");
            return true;
        }
        catch (final ClassNotFoundException ex) {
            return false;
        }
    }
    
    private static <T> T lookupUsingOSGiServiceLoader(final String factoryId) {
        try {
            final Class<?> serviceClass = Class.forName(factoryId);
            final Class<?>[] args = { serviceClass };
            final Class<?> target = Class.forName("org.glassfish.hk2.osgiresourcelocator.ServiceLoader");
            final Method m = target.getMethod("lookupProviderInstances", Class.class);
            final Iterator<?> iter = ((Iterable)m.invoke(null, (Object[])args)).iterator();
            return (T)(iter.hasNext() ? iter.next() : null);
        }
        catch (final Exception ignored) {
            return null;
        }
    }
    
    static {
        logger = Logger.getLogger("ru.elementcraft.commons.__libraries__.jakarta.activation");
        EXCEPTION_HANDLER = new ServiceLoaderUtil.ExceptionHandler<RuntimeException>() {
            @Override
            public RuntimeException createException(final Throwable throwable, final String message) {
                return new RuntimeException(message, throwable);
            }
        };
    }
}
