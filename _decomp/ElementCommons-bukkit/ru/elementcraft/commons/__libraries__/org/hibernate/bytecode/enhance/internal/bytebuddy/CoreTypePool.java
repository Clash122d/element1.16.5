// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.function.Function;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;

public class CoreTypePool extends AbstractBase implements TypePool
{
    private final ClassLoader hibernateClassLoader;
    private final ConcurrentHashMap<String, Resolution> resolutions;
    private final CorePrefixFilter acceptedPrefixes;
    
    public CoreTypePool() {
        this(CorePrefixFilter.DEFAULT_INSTANCE);
    }
    
    @Deprecated
    public CoreTypePool(final String... acceptedPrefixes) {
        this(new CorePrefixFilter(acceptedPrefixes));
    }
    
    public CoreTypePool(final CorePrefixFilter acceptedPrefixes) {
        super(new CoreCacheProvider(acceptedPrefixes));
        this.hibernateClassLoader = CoreTypePool.class.getClassLoader();
        this.resolutions = new ConcurrentHashMap<String, Resolution>();
        this.acceptedPrefixes = Objects.requireNonNull(acceptedPrefixes);
    }
    
    @Override
    protected Resolution doDescribe(final String name) {
        if (!this.acceptedPrefixes.isCoreClassName(name)) {
            return new Resolution.Illegal(name);
        }
        final Resolution resolution = this.resolutions.get(name);
        if (resolution != null) {
            return resolution;
        }
        return this.resolutions.computeIfAbsent(name, this::actualResolve);
    }
    
    private Resolution actualResolve(final String name) {
        try {
            final Class<?> aClass = Class.forName(name, false, this.hibernateClassLoader);
            return new Resolution.Simple(TypeDescription.ForLoadedType.of(aClass));
        }
        catch (final ClassNotFoundException e) {
            return new Resolution.Illegal(name);
        }
    }
}
