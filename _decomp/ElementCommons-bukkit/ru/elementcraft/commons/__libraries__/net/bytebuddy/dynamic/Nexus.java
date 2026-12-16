// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic;

import java.util.concurrent.ConcurrentHashMap;
import java.lang.ref.Reference;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

public class Nexus extends WeakReference<ClassLoader>
{
    public static final String PROPERTY = "ru.elementcraft.commons.__libraries__.net.bytebuddy.nexus.disabled";
    @AlwaysNull
    private static final ReferenceQueue<ClassLoader> NO_QUEUE;
    private static final ConcurrentMap<Nexus, Object> TYPE_INITIALIZERS;
    private final String name;
    private final int classLoaderHashCode;
    private final int identification;
    
    private Nexus(final Class<?> type, final int identification) {
        this(nonAnonymous(type.getName()), type.getClassLoader(), Nexus.NO_QUEUE, identification);
    }
    
    private Nexus(final String name, @MaybeNull final ClassLoader classLoader, @MaybeNull final ReferenceQueue<? super ClassLoader> referenceQueue, final int identification) {
        super(classLoader, (classLoader == null) ? null : referenceQueue);
        this.name = name;
        this.classLoaderHashCode = System.identityHashCode(classLoader);
        this.identification = identification;
    }
    
    private static String nonAnonymous(final String typeName) {
        final int anonymousLoaderIndex = typeName.indexOf(47);
        return (anonymousLoaderIndex == -1) ? typeName : typeName.substring(0, anonymousLoaderIndex);
    }
    
    public static void initialize(final Class<?> type, final int identification) throws Exception {
        final Object typeInitializer = Nexus.TYPE_INITIALIZERS.remove(new Nexus(type, identification));
        if (typeInitializer != null) {
            Class.forName("ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer", true, typeInitializer.getClass().getClassLoader()).getMethod("onLoad", Class.class).invoke(typeInitializer, type);
        }
    }
    
    public static void register(final String name, @MaybeNull final ClassLoader classLoader, @MaybeNull final ReferenceQueue<? super ClassLoader> referenceQueue, final int identification, final Object typeInitializer) {
        Nexus.TYPE_INITIALIZERS.put(new Nexus(name, classLoader, referenceQueue, identification), typeInitializer);
    }
    
    public static void clean(final Reference<? super ClassLoader> reference) {
        Nexus.TYPE_INITIALIZERS.remove(reference);
    }
    
    @Override
    public int hashCode() {
        int result = this.name.hashCode();
        result = 31 * result + this.classLoaderHashCode;
        result = 31 * result + this.identification;
        return result;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final Nexus nexus = (Nexus)other;
        return this.classLoaderHashCode == nexus.classLoaderHashCode && this.identification == nexus.identification && this.name.equals(nexus.name) && this.get() == nexus.get();
    }
    
    @Override
    public String toString() {
        return "Nexus{name='" + this.name + '\'' + ", classLoaderHashCode=" + this.classLoaderHashCode + ", identification=" + this.identification + ", classLoader=" + ((Reference<Object>)this).get() + '}';
    }
    
    static {
        NO_QUEUE = null;
        TYPE_INITIALIZERS = new ConcurrentHashMap<Nexus, Object>();
    }
}
