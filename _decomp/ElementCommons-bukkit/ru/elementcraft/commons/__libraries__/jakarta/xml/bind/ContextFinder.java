// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.xml.bind;

import java.util.logging.Handler;
import java.util.logging.ConsoleHandler;
import java.security.PrivilegedAction;
import java.util.Iterator;
import java.util.logging.Level;
import java.security.PrivilegedActionException;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.lang.reflect.Method;
import java.util.Map;
import java.net.URL;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Logger;

class ContextFinder
{
    private static final Logger logger;
    static final String DEFAULT_FACTORY_CLASS = "ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.ContextFactory";
    private static ServiceLoaderUtil.ExceptionHandler<JAXBException> EXCEPTION_HANDLER;
    
    private static Throwable handleInvocationTargetException(final InvocationTargetException x) throws JAXBException {
        final Throwable t = x.getTargetException();
        if (t == null) {
            return x;
        }
        if (t instanceof JAXBException) {
            throw (JAXBException)t;
        }
        if (t instanceof RuntimeException) {
            throw (RuntimeException)t;
        }
        if (t instanceof Error) {
            throw (Error)t;
        }
        return t;
    }
    
    private static JAXBException handleClassCastException(final Class<?> originalType, final Class<?> targetType) {
        final URL targetTypeURL = which(targetType);
        return new JAXBException(Messages.format("JAXBContext.IllegalCast", getClassClassLoader(originalType).getResource("ru/elementcraft/commons/__libraries__/jakarta/xml/bind/JAXBContext.class"), targetTypeURL));
    }
    
    static JAXBContext newInstance(final String contextPath, final Class<?>[] contextPathClasses, final String className, final ClassLoader classLoader, final Map<String, ?> properties) throws JAXBException {
        try {
            final Class<?> spFactory = ServiceLoaderUtil.safeLoadClass(className, "ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.ContextFactory", classLoader);
            return newInstance(contextPath, contextPathClasses, spFactory, classLoader, properties);
        }
        catch (final ClassNotFoundException x) {
            throw new JAXBException(Messages.format("ContextFinder.DefaultProviderNotFound"), x);
        }
        catch (final RuntimeException | JAXBException x2) {
            throw x2;
        }
        catch (final Exception x2) {
            throw new JAXBException(Messages.format("ContextFinder.CouldNotInstantiate", className, x2), x2);
        }
    }
    
    static JAXBContext newInstance(final String contextPath, final Class<?>[] contextPathClasses, final Class<?> spFactory, final ClassLoader classLoader, final Map<String, ?> properties) throws JAXBException {
        try {
            ModuleUtil.delegateAddOpensToImplModule(contextPathClasses, spFactory);
            Object context = null;
            try {
                final Method m = spFactory.getMethod("createContext", String.class, ClassLoader.class, Map.class);
                final Object obj = instantiateProviderIfNecessary(spFactory);
                context = m.invoke(obj, contextPath, classLoader, properties);
            }
            catch (final NoSuchMethodException ex) {}
            if (context == null) {
                final Method m = spFactory.getMethod("createContext", String.class, ClassLoader.class);
                final Object obj = instantiateProviderIfNecessary(spFactory);
                context = m.invoke(obj, contextPath, classLoader);
            }
            if (!(context instanceof JAXBContext)) {
                throw handleClassCastException(context.getClass(), JAXBContext.class);
            }
            return (JAXBContext)context;
        }
        catch (final InvocationTargetException x) {
            final Throwable e = handleInvocationTargetException(x);
            throw new JAXBException(Messages.format("ContextFinder.CouldNotInstantiate", spFactory, e), e);
        }
        catch (final Exception x2) {
            throw new JAXBException(Messages.format("ContextFinder.CouldNotInstantiate", spFactory, x2), x2);
        }
    }
    
    private static Object instantiateProviderIfNecessary(final Class<?> implClass) throws JAXBException {
        try {
            if (JAXBContextFactory.class.isAssignableFrom(implClass)) {
                return AccessController.doPrivileged((PrivilegedExceptionAction<Object>)new PrivilegedExceptionAction<Object>() {
                    @Override
                    public Object run() throws Exception {
                        return implClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                    }
                });
            }
            return null;
        }
        catch (final PrivilegedActionException x) {
            final Throwable e = (x.getCause() == null) ? x : x.getCause();
            throw new JAXBException(Messages.format("ContextFinder.CouldNotInstantiate", implClass, e), e);
        }
    }
    
    private static JAXBContext newInstance(final Class<?>[] classes, final Map<String, ?> properties, final String className) throws JAXBException {
        return newInstance(classes, properties, className, getContextClassLoader());
    }
    
    private static JAXBContext newInstance(final Class<?>[] classes, final Map<String, ?> properties, final String className, final ClassLoader loader) throws JAXBException {
        Class<?> spi;
        try {
            spi = ServiceLoaderUtil.safeLoadClass(className, "ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.ContextFactory", loader);
        }
        catch (final ClassNotFoundException e) {
            throw new JAXBException(Messages.format("ContextFinder.DefaultProviderNotFound"), e);
        }
        if (ContextFinder.logger.isLoggable(Level.FINE)) {
            ContextFinder.logger.log(Level.FINE, "loaded {0} from {1}", new Object[] { className, which(spi) });
        }
        return newInstance(classes, properties, spi);
    }
    
    static JAXBContext newInstance(final Class<?>[] classes, final Map<String, ?> properties, final Class<?> spFactory) throws JAXBException {
        try {
            ModuleUtil.delegateAddOpensToImplModule(classes, spFactory);
            final Method m = spFactory.getMethod("createContext", Class[].class, Map.class);
            final Object obj = instantiateProviderIfNecessary(spFactory);
            final Object context = m.invoke(obj, classes, properties);
            if (!(context instanceof JAXBContext)) {
                throw handleClassCastException(context.getClass(), JAXBContext.class);
            }
            return (JAXBContext)context;
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            throw new JAXBException(e);
        }
        catch (final InvocationTargetException e2) {
            final Throwable x = handleInvocationTargetException(e2);
            throw new JAXBException(x);
        }
    }
    
    static JAXBContext find(final String factoryId, final String contextPath, final ClassLoader classLoader, final Map<String, ?> properties) throws JAXBException {
        if (contextPath == null || contextPath.isEmpty()) {
            throw new JAXBException(Messages.format("ContextFinder.NoPackageInContextPath"));
        }
        final Class<?>[] contextPathClasses = ModuleUtil.getClassesFromContextPath(contextPath, classLoader);
        String factoryName = classNameFromSystemProperties();
        if (factoryName != null) {
            return newInstance(contextPath, contextPathClasses, factoryName, classLoader, properties);
        }
        if (properties != null) {
            final Object factory = properties.get(factoryId);
            if (factory != null) {
                if (!(factory instanceof String)) {
                    throw new JAXBException(Messages.format("JAXBContext.IllegalCast", factory.getClass().getName(), "String"));
                }
                factoryName = (String)factory;
            }
            if (factoryName != null) {
                return newInstance(contextPath, contextPathClasses, factoryName, classLoader, properties);
            }
        }
        final JAXBContextFactory obj = ServiceLoaderUtil.firstByServiceLoader(JAXBContextFactory.class, ContextFinder.logger, ContextFinder.EXCEPTION_HANDLER);
        if (obj != null) {
            ModuleUtil.delegateAddOpensToImplModule(contextPathClasses, obj.getClass());
            return obj.createContext(contextPath, classLoader, properties);
        }
        final Iterable<Class<? extends JAXBContextFactory>> ctxFactories = ServiceLoaderUtil.lookupsUsingOSGiServiceLoader("ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContextFactory", ContextFinder.logger);
        if (ctxFactories != null) {
            for (final Class<? extends JAXBContextFactory> ctxFactory : ctxFactories) {
                try {
                    return newInstance(contextPath, contextPathClasses, ctxFactory, classLoader, properties);
                }
                catch (final Throwable t) {
                    ContextFinder.logger.log(Level.FINE, t, () -> "Error instantiating provivder " + ctxFactory);
                    continue;
                }
                break;
            }
        }
        ContextFinder.logger.fine("Trying to create the platform default provider");
        return newInstance(contextPath, contextPathClasses, "ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.ContextFactory", classLoader, properties);
    }
    
    static JAXBContext find(final Class<?>[] classes, final Map<String, ?> properties) throws JAXBException {
        String factoryClassName = classNameFromSystemProperties();
        if (factoryClassName != null) {
            return newInstance(classes, properties, factoryClassName);
        }
        if (properties != null) {
            final Object ctxFactory = properties.get("ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContextFactory");
            if (ctxFactory != null) {
                if (!(ctxFactory instanceof String)) {
                    throw new JAXBException(Messages.format("JAXBContext.IllegalCast", ctxFactory.getClass().getName(), "String"));
                }
                factoryClassName = (String)ctxFactory;
            }
            if (factoryClassName != null) {
                return newInstance(classes, properties, factoryClassName);
            }
        }
        final JAXBContextFactory factory = ServiceLoaderUtil.firstByServiceLoader(JAXBContextFactory.class, ContextFinder.logger, ContextFinder.EXCEPTION_HANDLER);
        if (factory != null) {
            ModuleUtil.delegateAddOpensToImplModule(classes, factory.getClass());
            return factory.createContext(classes, properties);
        }
        ContextFinder.logger.fine("Trying to create the platform default provider");
        final Class<?> ctxFactoryClass = ServiceLoaderUtil.lookupUsingOSGiServiceLoader("ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContextFactory", ContextFinder.logger);
        if (ctxFactoryClass != null) {
            return newInstance(classes, properties, ctxFactoryClass);
        }
        ContextFinder.logger.fine("Trying to create the platform default provider");
        return newInstance(classes, properties, "ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.ContextFactory");
    }
    
    private static String classNameFromSystemProperties() throws JAXBException {
        final String factoryClassName = getSystemProperty("ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContextFactory");
        if (factoryClassName != null) {
            return factoryClassName;
        }
        return null;
    }
    
    private static String getSystemProperty(final String property) {
        ContextFinder.logger.log(Level.FINE, "Checking system property {0}", property);
        final String value = AccessController.doPrivileged((PrivilegedAction<String>)new GetPropertyAction(property));
        if (value != null) {
            ContextFinder.logger.log(Level.FINE, "  found {0}", value);
        }
        else {
            ContextFinder.logger.log(Level.FINE, "  not found");
        }
        return value;
    }
    
    static URL which(final Class<?> clazz, ClassLoader loader) {
        final String classnameAsResource = clazz.getName().replace('.', '/') + ".class";
        if (loader == null) {
            loader = getSystemClassLoader();
        }
        return loader.getResource(classnameAsResource);
    }
    
    static URL which(final Class<?> clazz) {
        return which(clazz, getClassClassLoader(clazz));
    }
    
    private static ClassLoader getContextClassLoader() {
        if (System.getSecurityManager() == null) {
            return Thread.currentThread().getContextClassLoader();
        }
        return AccessController.doPrivileged((PrivilegedAction<ClassLoader>)new PrivilegedAction<ClassLoader>() {
            @Override
            public ClassLoader run() {
                return Thread.currentThread().getContextClassLoader();
            }
        });
    }
    
    private static ClassLoader getClassClassLoader(final Class<?> c) {
        if (System.getSecurityManager() == null) {
            return c.getClassLoader();
        }
        return AccessController.doPrivileged((PrivilegedAction<ClassLoader>)new PrivilegedAction<ClassLoader>() {
            @Override
            public ClassLoader run() {
                return c.getClassLoader();
            }
        });
    }
    
    private static ClassLoader getSystemClassLoader() {
        if (System.getSecurityManager() == null) {
            return ClassLoader.getSystemClassLoader();
        }
        return AccessController.doPrivileged((PrivilegedAction<ClassLoader>)new PrivilegedAction<ClassLoader>() {
            @Override
            public ClassLoader run() {
                return ClassLoader.getSystemClassLoader();
            }
        });
    }
    
    static {
        logger = Logger.getLogger("ru.elementcraft.commons.__libraries__.jakarta.xml.bind");
        try {
            if (AccessController.doPrivileged((PrivilegedAction<Object>)new GetPropertyAction("jaxb.debug")) != null) {
                ContextFinder.logger.setUseParentHandlers(false);
                ContextFinder.logger.setLevel(Level.ALL);
                final ConsoleHandler handler = new ConsoleHandler();
                handler.setLevel(Level.ALL);
                ContextFinder.logger.addHandler(handler);
            }
        }
        catch (final Throwable t) {}
        ContextFinder.EXCEPTION_HANDLER = new ServiceLoaderUtil.ExceptionHandler<JAXBException>() {
            @Override
            public JAXBException createException(final Throwable throwable, final String message) {
                return new JAXBException(message, throwable);
            }
        };
    }
}
