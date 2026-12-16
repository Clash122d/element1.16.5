// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.agent.builder;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassInjector;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.lang.reflect.Method;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.instrument.ClassFileTransformer;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class LambdaFactory
{
    private static final String FIELD_NAME = "CLASS_FILE_TRANSFORMERS";
    @SuppressFBWarnings(value = { "MS_MUTABLE_COLLECTION_PKGPROTECT" }, justification = "The field must be accessible by different class loader instances.")
    public static final Map<ClassFileTransformer, LambdaFactory> CLASS_FILE_TRANSFORMERS;
    private final Object target;
    private final Method dispatcher;
    
    public LambdaFactory(final Object target, final Method dispatcher) {
        this.target = target;
        this.dispatcher = dispatcher;
    }
    
    public static boolean register(final ClassFileTransformer classFileTransformer, final Object classFileFactory) {
        try {
            final TypeDescription typeDescription = TypeDescription.ForLoadedType.of(LambdaFactory.class);
            final Class<?> lambdaFactory = ClassInjector.UsingReflection.ofSystemClassLoader().inject(Collections.singletonMap(typeDescription, ClassFileLocator.ForClassLoader.read(LambdaFactory.class))).get(typeDescription);
            final Map<ClassFileTransformer, Object> classFileTransformers = (Map<ClassFileTransformer, Object>)lambdaFactory.getField("CLASS_FILE_TRANSFORMERS").get(null);
            synchronized (classFileTransformers) {
                try {
                    return classFileTransformers.isEmpty();
                }
                finally {
                    classFileTransformers.put(classFileTransformer, lambdaFactory.getConstructor(Object.class, Method.class).newInstance(classFileFactory, classFileFactory.getClass().getMethod("make", Object.class, String.class, Object.class, Object.class, Object.class, Object.class, Boolean.TYPE, List.class, List.class, Collection.class)));
                }
            }
        }
        catch (final RuntimeException exception) {
            throw exception;
        }
        catch (final Exception exception2) {
            throw new IllegalStateException("Could not register class file transformer", exception2);
        }
    }
    
    public static boolean release(final ClassFileTransformer classFileTransformer) {
        try {
            final Map<ClassFileTransformer, ?> classFileTransformers = (Map<ClassFileTransformer, ?>)ClassLoader.getSystemClassLoader().loadClass(LambdaFactory.class.getName()).getField("CLASS_FILE_TRANSFORMERS").get(null);
            synchronized (classFileTransformers) {
                return classFileTransformers.remove(classFileTransformer) != null && classFileTransformers.isEmpty();
            }
        }
        catch (final RuntimeException exception) {
            throw exception;
        }
        catch (final Exception exception2) {
            throw new IllegalStateException("Could not release class file transformer", exception2);
        }
    }
    
    private byte[] invoke(final Object caller, final String invokedName, final Object invokedType, final Object samMethodType, final Object implMethod, final Object instantiatedMethodType, final boolean serializable, final List<Class<?>> markerInterfaces, final List<?> additionalBridges, final Collection<ClassFileTransformer> classFileTransformers) {
        try {
            return (byte[])this.dispatcher.invoke(this.target, caller, invokedName, invokedType, samMethodType, implMethod, instantiatedMethodType, serializable, markerInterfaces, additionalBridges, classFileTransformers);
        }
        catch (final RuntimeException exception) {
            throw exception;
        }
        catch (final Exception exception2) {
            throw new IllegalStateException("Cannot create class for lambda expression", exception2);
        }
    }
    
    public static byte[] make(final Object caller, final String invokedName, final Object invokedType, final Object samMethodType, final Object implMethod, final Object instantiatedMethodType, final boolean serializable, final List<Class<?>> markerInterfaces, final List<?> additionalBridges) {
        return LambdaFactory.CLASS_FILE_TRANSFORMERS.values().iterator().next().invoke(caller, invokedName, invokedType, samMethodType, implMethod, instantiatedMethodType, serializable, markerInterfaces, additionalBridges, LambdaFactory.CLASS_FILE_TRANSFORMERS.keySet());
    }
    
    static {
        CLASS_FILE_TRANSFORMERS = new ConcurrentHashMap<ClassFileTransformer, LambdaFactory>();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((LambdaFactory)o).target) && this.dispatcher.equals(((LambdaFactory)o).dispatcher));
    }
    
    @Override
    public int hashCode() {
        return (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.dispatcher.hashCode();
    }
}
