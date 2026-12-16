// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.lang.reflect.Proxy;
import java.lang.reflect.InvocationHandler;
import java.util.Enumeration;
import java.io.InputStream;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Iterator;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;

public class ClassLoaderServiceImpl implements ClassLoaderService
{
    private static final CoreMessageLogger log;
    private static final String CLASS_PATH_SCHEME = "classpath://";
    private final ConcurrentMap<Class<?>, AggregatedServiceLoader<?>> serviceLoaders;
    private volatile AggregatedClassLoader aggregatedClassLoader;
    
    public ClassLoaderServiceImpl() {
        this(ClassLoaderServiceImpl.class.getClassLoader());
    }
    
    public ClassLoaderServiceImpl(final ClassLoader classLoader) {
        this(Collections.singletonList(classLoader), TcclLookupPrecedence.AFTER);
    }
    
    public ClassLoaderServiceImpl(final Collection<ClassLoader> providedClassLoaders, final TcclLookupPrecedence lookupPrecedence) {
        this.serviceLoaders = new ConcurrentHashMap<Class<?>, AggregatedServiceLoader<?>>();
        final LinkedHashSet<ClassLoader> orderedClassLoaderSet = new LinkedHashSet<ClassLoader>();
        if (providedClassLoaders != null) {
            for (final ClassLoader classLoader : providedClassLoaders) {
                if (classLoader != null) {
                    orderedClassLoaderSet.add(classLoader);
                }
            }
        }
        orderedClassLoaderSet.add(ClassLoaderServiceImpl.class.getClassLoader());
        this.aggregatedClassLoader = AccessController.doPrivileged((PrivilegedAction<AggregatedClassLoader>)new PrivilegedAction<AggregatedClassLoader>() {
            @Override
            public AggregatedClassLoader run() {
                return new AggregatedClassLoader(orderedClassLoaderSet, lookupPrecedence);
            }
        });
    }
    
    @Deprecated
    @Internal
    public static ClassLoaderServiceImpl fromConfigSettings(final Map configValues) {
        final List<ClassLoader> providedClassLoaders = new ArrayList<ClassLoader>();
        final Collection<ClassLoader> classLoaders = configValues.get("hibernate.classLoaders");
        if (classLoaders != null) {
            providedClassLoaders.addAll(classLoaders);
        }
        return new ClassLoaderServiceImpl(providedClassLoaders, TcclLookupPrecedence.from(configValues, TcclLookupPrecedence.AFTER));
    }
    
    @Override
    public <T> Class<T> classForName(final String className) {
        try {
            return (Class<T>)Class.forName(className, true, this.getAggregatedClassLoader());
        }
        catch (final Exception | LinkageError e) {
            throw new ClassLoadingException("Unable to load class [" + className, e);
        }
    }
    
    @Override
    public URL locateResource(String name) {
        try {
            return new URL(name);
        }
        catch (final Exception ex) {
            name = this.stripClasspathScheme(name);
            try {
                final URL url = this.getAggregatedClassLoader().getResource(name);
                if (url != null) {
                    return url;
                }
            }
            catch (final Exception ex2) {}
            if (name.startsWith("/")) {
                name = name.substring(1);
                try {
                    final URL url = this.getAggregatedClassLoader().getResource(name);
                    if (url != null) {
                        return url;
                    }
                }
                catch (final Exception ex3) {}
            }
            return null;
        }
    }
    
    @Override
    public InputStream locateResourceStream(String name) {
        try {
            ClassLoaderServiceImpl.log.tracef("trying via [new URL(\"%s\")]", name);
            return new URL(name).openStream();
        }
        catch (final Exception ex) {
            name = this.stripClasspathScheme(name);
            try {
                ClassLoaderServiceImpl.log.tracef("trying via [ClassLoader.getResourceAsStream(\"%s\")]", name);
                final InputStream stream = this.getAggregatedClassLoader().getResourceAsStream(name);
                if (stream != null) {
                    return stream;
                }
            }
            catch (final Exception ex2) {}
            final String stripped = name.startsWith("/") ? name.substring(1) : null;
            if (stripped != null) {
                try {
                    ClassLoaderServiceImpl.log.tracef("trying via [new URL(\"%s\")]", stripped);
                    return new URL(stripped).openStream();
                }
                catch (final Exception ex3) {
                    try {
                        ClassLoaderServiceImpl.log.tracef("trying via [ClassLoader.getResourceAsStream(\"%s\")]", stripped);
                        final InputStream stream2 = this.getAggregatedClassLoader().getResourceAsStream(stripped);
                        if (stream2 != null) {
                            return stream2;
                        }
                        return null;
                    }
                    catch (final Exception ex4) {}
                }
            }
            return null;
        }
    }
    
    @Override
    public List<URL> locateResources(final String name) {
        final ArrayList<URL> urls = new ArrayList<URL>();
        try {
            final Enumeration<URL> urlEnumeration = this.getAggregatedClassLoader().getResources(name);
            if (urlEnumeration != null && urlEnumeration.hasMoreElements()) {
                while (urlEnumeration.hasMoreElements()) {
                    urls.add(urlEnumeration.nextElement());
                }
            }
        }
        catch (final Exception ex) {}
        return urls;
    }
    
    @Override
    public <S> Collection<S> loadJavaServices(final Class<S> serviceContract) {
        AggregatedServiceLoader<S> serviceLoader = (AggregatedServiceLoader<S>)this.serviceLoaders.get(serviceContract);
        if (serviceLoader == null) {
            serviceLoader = AggregatedServiceLoader.create(this.getAggregatedClassLoader(), serviceContract);
            this.serviceLoaders.put(serviceContract, serviceLoader);
        }
        return serviceLoader.getAll();
    }
    
    @Override
    public <T> T generateProxy(final InvocationHandler handler, final Class... interfaces) {
        return (T)Proxy.newProxyInstance(this.getAggregatedClassLoader(), interfaces, handler);
    }
    
    @Override
    public Package packageForNameOrNull(final String packageName) {
        try {
            return Class.forName(packageName + ".package-info", true, (ClassLoader)this.getAggregatedClassLoader()).getPackage();
        }
        catch (final ClassNotFoundException e) {
            ClassLoaderServiceImpl.log.packageNotFound(packageName);
            return null;
        }
        catch (final LinkageError e2) {
            ClassLoaderServiceImpl.log.linkageError(packageName, e2);
            return null;
        }
    }
    
    @Override
    public <T> T workWithClassLoader(final Work<T> work) {
        return work.doWork(this.getAggregatedClassLoader());
    }
    
    private AggregatedClassLoader getAggregatedClassLoader() {
        final AggregatedClassLoader aggregated = this.aggregatedClassLoader;
        if (aggregated == null) {
            throw ClassLoaderServiceImpl.log.usingStoppedClassLoaderService();
        }
        return aggregated;
    }
    
    private String stripClasspathScheme(final String name) {
        if (name == null) {
            return null;
        }
        if (name.startsWith("classpath://")) {
            return name.substring("classpath://".length());
        }
        return name;
    }
    
    @Override
    public void stop() {
        for (final AggregatedServiceLoader<?> serviceLoader : this.serviceLoaders.values()) {
            serviceLoader.close();
        }
        this.serviceLoaders.clear();
        this.aggregatedClassLoader = null;
    }
    
    static {
        log = CoreLogging.messageLogger(ClassLoaderServiceImpl.class);
    }
}
