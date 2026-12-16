// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi;

import java.lang.reflect.InvocationHandler;
import java.util.Collection;
import java.util.List;
import java.io.InputStream;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceStreamLocator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceLocator;

public interface ClassLoaderService extends ResourceLocator, ResourceStreamLocator, Service, Stoppable
{
     <T> Class<T> classForName(final String p0);
    
    default <T> Class<T> classForTypeName(final String className) {
        switch (className) {
            case "boolean": {
                return (Class<T>)Boolean.TYPE;
            }
            case "byte": {
                return (Class<T>)Byte.TYPE;
            }
            case "char": {
                return (Class<T>)Character.TYPE;
            }
            case "short": {
                return (Class<T>)Short.TYPE;
            }
            case "int": {
                return (Class<T>)Integer.TYPE;
            }
            case "float": {
                return (Class<T>)Float.TYPE;
            }
            case "long": {
                return (Class<T>)Long.TYPE;
            }
            case "double": {
                return (Class<T>)Double.TYPE;
            }
            default: {
                return (Class<T>)this.classForName(className);
            }
        }
    }
    
    URL locateResource(final String p0);
    
    InputStream locateResourceStream(final String p0);
    
    List<URL> locateResources(final String p0);
    
     <S> Collection<S> loadJavaServices(final Class<S> p0);
    
     <T> T generateProxy(final InvocationHandler p0, final Class... p1);
    
    Package packageForNameOrNull(final String p0);
    
     <T> T workWithClassLoader(final Work<T> p0);
    
    public interface Work<T>
    {
        T doWork(final ClassLoader p0);
    }
}
