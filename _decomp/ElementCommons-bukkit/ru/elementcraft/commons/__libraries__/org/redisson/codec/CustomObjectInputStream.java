// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import java.util.List;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.io.InvalidClassException;
import java.io.ObjectStreamClass;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.io.ObjectInputStream;

public class CustomObjectInputStream extends ObjectInputStream
{
    private final ClassLoader classLoader;
    private Set<String> allowedClasses;
    
    public CustomObjectInputStream(final ClassLoader classLoader, final InputStream in, final Set<String> allowedClasses) throws IOException {
        super(in);
        this.classLoader = classLoader;
        this.allowedClasses = allowedClasses;
    }
    
    public CustomObjectInputStream(final ClassLoader classLoader, final InputStream in) throws IOException {
        super(in);
        this.classLoader = classLoader;
    }
    
    @Override
    protected Class<?> resolveClass(final ObjectStreamClass desc) throws IOException, ClassNotFoundException {
        try {
            final String name = desc.getName();
            if (this.allowedClasses != null && !this.allowedClasses.contains(name)) {
                throw new InvalidClassException("Class " + name + " isn't allowed");
            }
            return Class.forName(name, false, this.classLoader);
        }
        catch (final ClassNotFoundException e) {
            return super.resolveClass(desc);
        }
    }
    
    @Override
    protected Class<?> resolveProxyClass(final String[] interfaces) throws IOException, ClassNotFoundException {
        final List<Class<?>> loadedClasses = new ArrayList<Class<?>>(interfaces.length);
        for (final String name : interfaces) {
            final Class<?> clazz = Class.forName(name, false, this.classLoader);
            loadedClasses.add(clazz);
        }
        return Proxy.getProxyClass(this.classLoader, (Class<?>[])loadedClasses.toArray(new Class[0]));
    }
}
