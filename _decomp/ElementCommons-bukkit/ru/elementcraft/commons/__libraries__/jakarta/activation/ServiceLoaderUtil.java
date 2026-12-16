// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

import java.util.Iterator;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

class ServiceLoaderUtil
{
    static <P, T extends Exception> P firstByServiceLoader(final Class<P> spiClass, final Logger logger, final ExceptionHandler<T> handler) throws T, Exception {
        logger.log(Level.FINE, "Using java.util.ServiceLoader to find {0}", spiClass.getName());
        try {
            final ServiceLoader<P> serviceLoader = ServiceLoader.load(spiClass);
            final Iterator<P> iterator = serviceLoader.iterator();
            if (iterator.hasNext()) {
                final P impl = iterator.next();
                logger.log(Level.FINE, "ServiceProvider loading Facility used; returning object [{0}]", impl.getClass().getName());
                return impl;
            }
        }
        catch (final Throwable t) {
            throw handler.createException(t, "Error while searching for service [" + spiClass.getName() + "]");
        }
        return null;
    }
    
    static void checkPackageAccess(final String className) {
        final SecurityManager s = System.getSecurityManager();
        if (s != null) {
            final int i = className.lastIndexOf(46);
            if (i != -1) {
                s.checkPackageAccess(className.substring(0, i));
            }
        }
    }
    
    static <P> Class<P> nullSafeLoadClass(final String className, final ClassLoader classLoader) throws ClassNotFoundException {
        if (classLoader == null) {
            return (Class<P>)Class.forName(className);
        }
        return (Class<P>)classLoader.loadClass(className);
    }
    
    static <P, T extends Exception> P newInstance(final String className, final String defaultImplClassName, final ClassLoader classLoader, final ExceptionHandler<T> handler) throws T, Exception {
        try {
            final Class<P> cls = safeLoadClass(className, defaultImplClassName, classLoader);
            return cls.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final ClassNotFoundException x) {
            throw handler.createException(x, "Provider " + className + " not found");
        }
        catch (final Exception x2) {
            throw handler.createException(x2, "Provider " + className + " could not be instantiated: " + x2);
        }
    }
    
    static <P> Class<P> safeLoadClass(final String className, final String defaultImplClassName, final ClassLoader classLoader) throws ClassNotFoundException {
        try {
            checkPackageAccess(className);
        }
        catch (final SecurityException se) {
            if (defaultImplClassName != null && defaultImplClassName.equals(className)) {
                return (Class<P>)Class.forName(className);
            }
            throw se;
        }
        return nullSafeLoadClass(className, classLoader);
    }
    
    static <T extends Exception> ClassLoader contextClassLoader(final ExceptionHandler<T> exceptionHandler) throws T, Exception {
        try {
            return Thread.currentThread().getContextClassLoader();
        }
        catch (final Exception x) {
            throw exceptionHandler.createException(x, x.toString());
        }
    }
    
    abstract static class ExceptionHandler<T extends Exception>
    {
        public abstract T createException(final Throwable p0, final String p1);
    }
}
