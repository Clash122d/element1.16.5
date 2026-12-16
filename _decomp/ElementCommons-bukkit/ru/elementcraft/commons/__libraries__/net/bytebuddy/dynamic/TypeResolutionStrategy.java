// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.Random;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeInitializer;

public interface TypeResolutionStrategy
{
    Resolved resolve();
    
    public enum Passive implements TypeResolutionStrategy, Resolved
    {
        INSTANCE;
        
        public Resolved resolve() {
            return this;
        }
        
        public TypeInitializer injectedInto(final TypeInitializer typeInitializer) {
            return typeInitializer;
        }
        
        public <S extends ClassLoader> Map<TypeDescription, Class<?>> initialize(final DynamicType dynamicType, @MaybeNull final S classLoader, final ClassLoadingStrategy<? super S> classLoadingStrategy) {
            final Map<TypeDescription, Class<?>> types = classLoadingStrategy.load(classLoader, dynamicType.getAllTypes());
            for (final Map.Entry<TypeDescription, LoadedTypeInitializer> entry : dynamicType.getLoadedTypeInitializers().entrySet()) {
                entry.getValue().onLoad(types.get(entry.getKey()));
            }
            return new HashMap<TypeDescription, Class<?>>(types);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Active implements TypeResolutionStrategy
    {
        private final NexusAccessor nexusAccessor;
        
        public Active() {
            this(new NexusAccessor());
        }
        
        public Active(final NexusAccessor nexusAccessor) {
            this.nexusAccessor = nexusAccessor;
        }
        
        @SuppressFBWarnings(value = { "DMI_RANDOM_USED_ONLY_ONCE" }, justification = "Avoids thread-contention.")
        public TypeResolutionStrategy.Resolved resolve() {
            return new Resolved(this.nexusAccessor, new Random().nextInt());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.nexusAccessor.equals(((Active)o).nexusAccessor));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.nexusAccessor.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Resolved implements TypeResolutionStrategy.Resolved
        {
            private final NexusAccessor nexusAccessor;
            private final int identification;
            
            protected Resolved(final NexusAccessor nexusAccessor, final int identification) {
                this.nexusAccessor = nexusAccessor;
                this.identification = identification;
            }
            
            public TypeInitializer injectedInto(final TypeInitializer typeInitializer) {
                return typeInitializer.expandWith(new NexusAccessor.InitializationAppender(this.identification));
            }
            
            public <S extends ClassLoader> Map<TypeDescription, Class<?>> initialize(final DynamicType dynamicType, @MaybeNull final S classLoader, final ClassLoadingStrategy<? super S> classLoadingStrategy) {
                final Map<TypeDescription, LoadedTypeInitializer> loadedTypeInitializers = new HashMap<TypeDescription, LoadedTypeInitializer>(dynamicType.getLoadedTypeInitializers());
                final TypeDescription instrumentedType = dynamicType.getTypeDescription();
                final Map<TypeDescription, Class<?>> types = classLoadingStrategy.load(classLoader, dynamicType.getAllTypes());
                this.nexusAccessor.register(instrumentedType.getName(), types.get(instrumentedType).getClassLoader(), this.identification, loadedTypeInitializers.remove(instrumentedType));
                for (final Map.Entry<TypeDescription, LoadedTypeInitializer> entry : loadedTypeInitializers.entrySet()) {
                    entry.getValue().onLoad(types.get(entry.getKey()));
                }
                return types;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.identification == ((Resolved)o).identification && this.nexusAccessor.equals(((Resolved)o).nexusAccessor));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.nexusAccessor.hashCode()) * 31 + this.identification;
            }
        }
    }
    
    public enum Lazy implements TypeResolutionStrategy, Resolved
    {
        INSTANCE;
        
        public Resolved resolve() {
            return this;
        }
        
        public TypeInitializer injectedInto(final TypeInitializer typeInitializer) {
            return typeInitializer;
        }
        
        public <S extends ClassLoader> Map<TypeDescription, Class<?>> initialize(final DynamicType dynamicType, @MaybeNull final S classLoader, final ClassLoadingStrategy<? super S> classLoadingStrategy) {
            return classLoadingStrategy.load(classLoader, dynamicType.getAllTypes());
        }
    }
    
    public enum Disabled implements TypeResolutionStrategy, Resolved
    {
        INSTANCE;
        
        public Resolved resolve() {
            return this;
        }
        
        public TypeInitializer injectedInto(final TypeInitializer typeInitializer) {
            return typeInitializer;
        }
        
        public <S extends ClassLoader> Map<TypeDescription, Class<?>> initialize(final DynamicType dynamicType, @MaybeNull final S classLoader, final ClassLoadingStrategy<? super S> classLoadingStrategy) {
            throw new IllegalStateException("Cannot initialize a dynamic type for a disabled type resolution strategy");
        }
    }
    
    public interface Resolved
    {
        TypeInitializer injectedInto(final TypeInitializer p0);
        
         <S extends ClassLoader> Map<TypeDescription, Class<?>> initialize(final DynamicType p0, @MaybeNull final S p1, final ClassLoadingStrategy<? super S> p2);
    }
}
