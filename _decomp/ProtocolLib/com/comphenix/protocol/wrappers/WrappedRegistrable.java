// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.Map;
import com.comphenix.protocol.utility.MinecraftReflection;
import org.jetbrains.annotations.NotNull;

public final class WrappedRegistrable extends AbstractWrapper implements ClonableWrapper
{
    @NotNull
    private final Factory factory;
    
    private WrappedRegistrable(@NotNull final Factory factory, @NotNull final Object handle) {
        super(factory.registrableClass);
        this.factory = factory;
        this.setHandle(handle);
    }
    
    @NotNull
    public static WrappedRegistrable fromHandle(@NotNull final Factory factory, @NotNull final Object handle) {
        return new WrappedRegistrable(factory, handle);
    }
    
    @NotNull
    public static WrappedRegistrable fromHandle(@NotNull final Class<?> registrableClass, @NotNull final Object handle) {
        return fromHandle(Factory.getOrCreate(registrableClass), handle);
    }
    
    @NotNull
    public static WrappedRegistrable fromClassAndKey(@NotNull final Class<?> registrableClass, @NotNull final MinecraftKey key) {
        final Factory factory = Factory.getOrCreate(registrableClass);
        return fromHandle(factory, factory.getHandle(key));
    }
    
    @NotNull
    public static WrappedRegistrable fromClassAndKey(@NotNull final Class<?> registrableClass, @NotNull final String key) {
        return fromClassAndKey(registrableClass, new MinecraftKey(key));
    }
    
    @NotNull
    public static WrappedRegistrable blockEntityType(@NotNull final MinecraftKey key) {
        return fromClassAndKey(MinecraftReflection.getBlockEntityTypeClass(), key);
    }
    
    @NotNull
    public static WrappedRegistrable blockEntityType(@NotNull final String key) {
        return blockEntityType(new MinecraftKey(key));
    }
    
    public MinecraftKey getKey() {
        return this.factory.getKey(this.handle);
    }
    
    public void setKey(final MinecraftKey key) {
        this.setHandle(this.factory.getHandle(key));
    }
    
    @Override
    public WrappedRegistrable deepClone() {
        return fromHandle(this.factory, this.handle);
    }
    
    @Override
    public String toString() {
        return "WrappedRegistrable[handle=" + this.handle + "]";
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + this.getKey().hashCode();
        return result;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WrappedRegistrable)) {
            return false;
        }
        final WrappedRegistrable that = (WrappedRegistrable)o;
        return this.handle.equals(that.handle) || this.getKey() == that.getKey();
    }
    
    private static final class Factory
    {
        private static final Map<Class<?>, Factory> CACHE;
        @NotNull
        private final Class<?> registrableClass;
        @NotNull
        private final WrappedRegistry registry;
        
        private Factory(@NotNull final Class<?> registrableClass) {
            this.registrableClass = registrableClass;
            this.registry = WrappedRegistry.getRegistry(registrableClass);
        }
        
        @NotNull
        public static Factory getOrCreate(@NotNull final Class<?> registrableClass) {
            return Factory.CACHE.computeIfAbsent(registrableClass, Factory::new);
        }
        
        @NotNull
        public MinecraftKey getKey(@NotNull final Object handle) {
            return this.registry.getKey(handle);
        }
        
        @NotNull
        public Object getHandle(final MinecraftKey key) {
            return this.registry.get(key);
        }
        
        static {
            CACHE = new ConcurrentHashMap<Class<?>, Factory>();
        }
    }
}
