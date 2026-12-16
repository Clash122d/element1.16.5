// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;

public class ClassLoaderAccessImpl implements ClassLoaderAccess
{
    private static final Logger log;
    private final ClassLoaderService classLoaderService;
    private ClassLoader jpaTempClassLoader;
    
    public ClassLoaderAccessImpl(final ClassLoader jpaTempClassLoader, final ClassLoaderService classLoaderService) {
        this.jpaTempClassLoader = jpaTempClassLoader;
        this.classLoaderService = classLoaderService;
    }
    
    public ClassLoaderAccessImpl(final ClassLoader tempClassLoader, final ServiceRegistry serviceRegistry) {
        this(tempClassLoader, serviceRegistry.getService(ClassLoaderService.class));
    }
    
    public ClassLoaderAccessImpl(final ClassLoaderService classLoaderService) {
        this(null, classLoaderService);
    }
    
    public void injectTempClassLoader(final ClassLoader jpaTempClassLoader) {
        ClassLoaderAccessImpl.log.debugf("ClassLoaderAccessImpl#injectTempClassLoader(%s) [was %s]", jpaTempClassLoader, this.jpaTempClassLoader);
        this.jpaTempClassLoader = jpaTempClassLoader;
    }
    
    @Override
    public Class<?> classForName(final String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name of class to load cannot be null");
        }
        if (this.isSafeClass(name)) {
            return this.classLoaderService.classForName(name);
        }
        ClassLoaderAccessImpl.log.debugf("Not known whether passed class name [%s] is safe", name);
        if (this.jpaTempClassLoader == null) {
            ClassLoaderAccessImpl.log.debugf("No temp ClassLoader provided; using live ClassLoader for loading potentially unsafe class : %s", name);
            return this.classLoaderService.classForName(name);
        }
        ClassLoaderAccessImpl.log.debugf("Temp ClassLoader was provided, so we will use that : %s", name);
        try {
            return this.jpaTempClassLoader.loadClass(name);
        }
        catch (final ClassNotFoundException e) {
            throw new ClassLoadingException(name);
        }
    }
    
    private boolean isSafeClass(final String name) {
        return name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("jakarta.") || name.startsWith("ru.elementcraft.commons.__libraries__.org.hibernate.");
    }
    
    public ClassLoader getJpaTempClassLoader() {
        return this.jpaTempClassLoader;
    }
    
    @Override
    public URL locateResource(final String resourceName) {
        return this.classLoaderService.locateResource(resourceName);
    }
    
    public void release() {
    }
    
    static {
        log = Logger.getLogger(ClassLoaderAccessImpl.class);
    }
}
