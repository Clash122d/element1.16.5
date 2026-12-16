// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.agent.builder;

import java.lang.reflect.InvocationTargetException;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodCall;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import java.lang.instrument.IllegalClassFormatException;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.lang.instrument.Instrumentation;
import java.util.Iterator;
import java.security.ProtectionDomain;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaModule;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.lang.instrument.ClassFileTransformer;

public interface ResettableClassFileTransformer extends ClassFileTransformer
{
    Iterator<AgentBuilder.Transformer> iterator(final TypeDescription p0, @MaybeNull final ClassLoader p1, @MaybeNull final JavaModule p2, @MaybeNull final Class<?> p3, @MaybeNull final ProtectionDomain p4);
    
    boolean reset(final Instrumentation p0, final AgentBuilder.RedefinitionStrategy p1);
    
    boolean reset(final Instrumentation p0, final AgentBuilder.RedefinitionStrategy p1, final AgentBuilder.RedefinitionStrategy.BatchAllocator p2);
    
    boolean reset(final Instrumentation p0, final AgentBuilder.RedefinitionStrategy p1, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy p2);
    
    boolean reset(final Instrumentation p0, final AgentBuilder.RedefinitionStrategy p1, final AgentBuilder.RedefinitionStrategy.BatchAllocator p2, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy p3);
    
    boolean reset(final Instrumentation p0, final AgentBuilder.RedefinitionStrategy p1, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy p2, final AgentBuilder.RedefinitionStrategy.Listener p3);
    
    boolean reset(final Instrumentation p0, final AgentBuilder.RedefinitionStrategy p1, final AgentBuilder.RedefinitionStrategy.BatchAllocator p2, final AgentBuilder.RedefinitionStrategy.Listener p3);
    
    boolean reset(final Instrumentation p0, final AgentBuilder.RedefinitionStrategy p1, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy p2, final AgentBuilder.RedefinitionStrategy.BatchAllocator p3, final AgentBuilder.RedefinitionStrategy.Listener p4);
    
    boolean reset(final Instrumentation p0, final ResettableClassFileTransformer p1, final AgentBuilder.RedefinitionStrategy p2, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy p3, final AgentBuilder.RedefinitionStrategy.BatchAllocator p4, final AgentBuilder.RedefinitionStrategy.Listener p5);
    
    public abstract static class AbstractBase implements ResettableClassFileTransformer
    {
        public boolean reset(final Instrumentation instrumentation, final AgentBuilder.RedefinitionStrategy redefinitionStrategy) {
            return this.reset(instrumentation, redefinitionStrategy, AgentBuilder.RedefinitionStrategy.BatchAllocator.ForTotal.INSTANCE);
        }
        
        public boolean reset(final Instrumentation instrumentation, final AgentBuilder.RedefinitionStrategy redefinitionStrategy, final AgentBuilder.RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator) {
            return this.reset(instrumentation, redefinitionStrategy, redefinitionBatchAllocator, AgentBuilder.RedefinitionStrategy.Listener.NoOp.INSTANCE);
        }
        
        public boolean reset(final Instrumentation instrumentation, final AgentBuilder.RedefinitionStrategy redefinitionStrategy, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy) {
            return this.reset(instrumentation, redefinitionStrategy, redefinitionDiscoveryStrategy, AgentBuilder.RedefinitionStrategy.Listener.NoOp.INSTANCE);
        }
        
        public boolean reset(final Instrumentation instrumentation, final AgentBuilder.RedefinitionStrategy redefinitionStrategy, final AgentBuilder.RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy) {
            return this.reset(instrumentation, redefinitionStrategy, redefinitionDiscoveryStrategy, redefinitionBatchAllocator, AgentBuilder.RedefinitionStrategy.Listener.NoOp.INSTANCE);
        }
        
        public boolean reset(final Instrumentation instrumentation, final AgentBuilder.RedefinitionStrategy redefinitionStrategy, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy, final AgentBuilder.RedefinitionStrategy.Listener redefinitionListener) {
            return this.reset(instrumentation, redefinitionStrategy, redefinitionDiscoveryStrategy, AgentBuilder.RedefinitionStrategy.BatchAllocator.ForTotal.INSTANCE, redefinitionListener);
        }
        
        public boolean reset(final Instrumentation instrumentation, final AgentBuilder.RedefinitionStrategy redefinitionStrategy, final AgentBuilder.RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator, final AgentBuilder.RedefinitionStrategy.Listener redefinitionListener) {
            return this.reset(instrumentation, redefinitionStrategy, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy.SinglePass.INSTANCE, redefinitionBatchAllocator, redefinitionListener);
        }
        
        public boolean reset(final Instrumentation instrumentation, final AgentBuilder.RedefinitionStrategy redefinitionStrategy, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy, final AgentBuilder.RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator, final AgentBuilder.RedefinitionStrategy.Listener redefinitionListener) {
            return this.reset(instrumentation, this, redefinitionStrategy, redefinitionDiscoveryStrategy, redefinitionBatchAllocator, redefinitionListener);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public abstract static class WithDelegation extends AbstractBase
    {
        protected final ResettableClassFileTransformer classFileTransformer;
        
        protected WithDelegation(final ResettableClassFileTransformer classFileTransformer) {
            this.classFileTransformer = classFileTransformer;
        }
        
        public Iterator<AgentBuilder.Transformer> iterator(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
            return this.classFileTransformer.iterator(typeDescription, classLoader, module, classBeingRedefined, protectionDomain);
        }
        
        public boolean reset(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final AgentBuilder.RedefinitionStrategy redefinitionStrategy, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy, final AgentBuilder.RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator, final AgentBuilder.RedefinitionStrategy.Listener redefinitionListener) {
            return this.classFileTransformer.reset(instrumentation, classFileTransformer, redefinitionStrategy, redefinitionDiscoveryStrategy, redefinitionBatchAllocator, redefinitionListener);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.classFileTransformer.equals(((WithDelegation)o).classFileTransformer));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classFileTransformer.hashCode();
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        protected static class Substitutable extends AbstractBase implements ResettableClassFileTransformer.Substitutable
        {
            private static final Factory DISPATCHER;
            protected volatile ResettableClassFileTransformer classFileTransformer;
            private static final boolean ACCESS_CONTROLLER;
            
            protected Substitutable(final ResettableClassFileTransformer classFileTransformer) {
                this.classFileTransformer = classFileTransformer;
            }
            
            @AccessControllerPlugin.Enhance
            private static <T> T doPrivileged(final PrivilegedAction<T> action) {
                if (Substitutable.ACCESS_CONTROLLER) {
                    return AccessController.doPrivileged(action);
                }
                return action.run();
            }
            
            public static ResettableClassFileTransformer.Substitutable of(final ResettableClassFileTransformer classFileTransformer) {
                return Substitutable.DISPATCHER.make(classFileTransformer);
            }
            
            public void substitute(ResettableClassFileTransformer classFileTransformer) {
                while (classFileTransformer instanceof ResettableClassFileTransformer.Substitutable) {
                    classFileTransformer = ((ResettableClassFileTransformer.Substitutable)classFileTransformer).unwrap();
                }
                this.classFileTransformer = classFileTransformer;
            }
            
            public ResettableClassFileTransformer unwrap() {
                return this.classFileTransformer;
            }
            
            public Iterator<AgentBuilder.Transformer> iterator(final TypeDescription typeDescription, @MaybeNull final ClassLoader classLoader, @MaybeNull final JavaModule module, @MaybeNull final Class<?> classBeingRedefined, @MaybeNull final ProtectionDomain protectionDomain) {
                return this.classFileTransformer.iterator(typeDescription, classLoader, module, classBeingRedefined, protectionDomain);
            }
            
            public boolean reset(final Instrumentation instrumentation, final ResettableClassFileTransformer classFileTransformer, final AgentBuilder.RedefinitionStrategy redefinitionStrategy, final AgentBuilder.RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy, final AgentBuilder.RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator, final AgentBuilder.RedefinitionStrategy.Listener redefinitionListener) {
                return this.classFileTransformer.reset(instrumentation, classFileTransformer, redefinitionStrategy, redefinitionDiscoveryStrategy, redefinitionBatchAllocator, redefinitionListener);
            }
            
            public byte[] transform(final ClassLoader classLoader, final String internalName, final Class<?> classBeingRedefined, final ProtectionDomain protectionDomain, final byte[] binaryRepresentation) throws IllegalClassFormatException {
                return this.classFileTransformer.transform(classLoader, internalName, classBeingRedefined, protectionDomain, binaryRepresentation);
            }
            
            static {
                try {
                    Class.forName("java.security.AccessController", false, null);
                    ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
                }
                catch (final ClassNotFoundException ex) {
                    ACCESS_CONTROLLER = false;
                }
                catch (final SecurityException ex2) {
                    ACCESS_CONTROLLER = true;
                }
                DISPATCHER = doPrivileged((PrivilegedAction<Factory>)Factory.CreationAction.INSTANCE);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.classFileTransformer.equals(((Substitutable)o).classFileTransformer));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.classFileTransformer.hashCode();
            }
            
            interface Factory
            {
                ResettableClassFileTransformer.Substitutable make(final ResettableClassFileTransformer p0);
                
                public enum CreationAction implements PrivilegedAction<Factory>
                {
                    INSTANCE;
                    
                    @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
                    public Factory run() {
                        try {
                            return new ForJava9CapableVm((Constructor<? extends ResettableClassFileTransformer.Substitutable>)new ByteBuddy().with(TypeValidation.DISABLED).subclass(Substitutable.class).name(Substitutable.class.getName() + "$ByteBuddy$ModuleSupport").method(ElementMatchers.named("transform").and((ElementMatcher<? super Object>)ElementMatchers.takesArgument(0, JavaType.MODULE.load()))).intercept(MethodCall.invoke(ClassFileTransformer.class.getDeclaredMethod("transform", JavaType.MODULE.load(), ClassLoader.class, String.class, Class.class, ProtectionDomain.class, byte[].class)).onField("classFileTransformer").withAllArguments()).make().load(Substitutable.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER_PERSISTENT.with(Substitutable.class.getProtectionDomain())).getLoaded().getDeclaredConstructor(ResettableClassFileTransformer.class));
                        }
                        catch (final Exception ignored) {
                            return ForLegacyVm.INSTANCE;
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForJava9CapableVm implements Factory
                {
                    private final Constructor<? extends ResettableClassFileTransformer.Substitutable> substitutable;
                    
                    protected ForJava9CapableVm(final Constructor<? extends ResettableClassFileTransformer.Substitutable> substitutable) {
                        this.substitutable = substitutable;
                    }
                    
                    public ResettableClassFileTransformer.Substitutable make(final ResettableClassFileTransformer classFileTransformer) {
                        try {
                            return (ResettableClassFileTransformer.Substitutable)this.substitutable.newInstance(classFileTransformer);
                        }
                        catch (final IllegalAccessException exception) {
                            throw new IllegalStateException("Cannot access " + this.substitutable, exception);
                        }
                        catch (final InstantiationException exception2) {
                            throw new IllegalStateException("Cannot instantiate " + this.substitutable.getDeclaringClass(), exception2);
                        }
                        catch (final InvocationTargetException exception3) {
                            throw new IllegalStateException("Cannot invoke " + this.substitutable, exception3.getTargetException());
                        }
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.substitutable.equals(((ForJava9CapableVm)o).substitutable));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.substitutable.hashCode();
                    }
                }
                
                public enum ForLegacyVm implements Factory
                {
                    INSTANCE;
                    
                    public ResettableClassFileTransformer.Substitutable make(final ResettableClassFileTransformer classFileTransformer) {
                        return new Substitutable(classFileTransformer);
                    }
                }
            }
        }
    }
    
    public interface Substitutable extends ResettableClassFileTransformer
    {
        void substitute(final ResettableClassFileTransformer p0);
        
        ResettableClassFileTransformer unwrap();
    }
}
