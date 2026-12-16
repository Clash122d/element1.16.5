// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading;

import java.util.Iterator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Map;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class InjectionClassLoader extends ClassLoader
{
    private final AtomicBoolean sealed;
    
    @SuppressFBWarnings(value = { "DP_DO_INSIDE_DO_PRIVILEGED" }, justification = "Must be invoked from targeting class loader type.")
    private static void doRegisterAsParallelCapable() {
        try {
            final Method method = ClassLoader.class.getDeclaredMethod("registerAsParallelCapable", (Class<?>[])new Class[0]);
            method.setAccessible(true);
            method.invoke(null, new Object[0]);
        }
        catch (final Throwable t) {}
    }
    
    protected InjectionClassLoader(@MaybeNull final ClassLoader parent, final boolean sealed) {
        super(parent);
        this.sealed = new AtomicBoolean(sealed);
    }
    
    public boolean isSealed() {
        return this.sealed.get();
    }
    
    public boolean seal() {
        return !this.sealed.getAndSet(true);
    }
    
    public Class<?> defineClass(final String name, final byte[] binaryRepresentation) throws ClassNotFoundException {
        return this.defineClasses(Collections.singletonMap(name, binaryRepresentation)).get(name);
    }
    
    public Map<String, Class<?>> defineClasses(final Map<String, byte[]> typeDefinitions) throws ClassNotFoundException {
        if (this.sealed.get()) {
            throw new IllegalStateException("Cannot inject classes into a sealed class loader");
        }
        return this.doDefineClasses(typeDefinitions);
    }
    
    protected abstract Map<String, Class<?>> doDefineClasses(final Map<String, byte[]> p0) throws ClassNotFoundException;
    
    static {
        doRegisterAsParallelCapable();
    }
    
    public enum Strategy implements ClassLoadingStrategy<InjectionClassLoader>
    {
        INSTANCE;
        
        public Map<TypeDescription, Class<?>> load(@MaybeNull final InjectionClassLoader classLoader, final Map<TypeDescription, byte[]> types) {
            if (classLoader == null) {
                throw new IllegalArgumentException("Cannot add types to bootstrap class loader: " + types);
            }
            final Map<String, byte[]> typeDefinitions = new LinkedHashMap<String, byte[]>();
            final Map<String, TypeDescription> typeDescriptions = new HashMap<String, TypeDescription>();
            for (final Map.Entry<TypeDescription, byte[]> entry : types.entrySet()) {
                typeDefinitions.put(entry.getKey().getName(), entry.getValue());
                typeDescriptions.put(entry.getKey().getName(), entry.getKey());
            }
            final Map<TypeDescription, Class<?>> loadedTypes = new HashMap<TypeDescription, Class<?>>();
            try {
                for (final Map.Entry<String, Class<?>> entry2 : classLoader.defineClasses(typeDefinitions).entrySet()) {
                    loadedTypes.put(typeDescriptions.get(entry2.getKey()), entry2.getValue());
                }
            }
            catch (final ClassNotFoundException exception) {
                throw new IllegalStateException("Cannot load classes: " + types, exception);
            }
            return loadedTypes;
        }
    }
}
