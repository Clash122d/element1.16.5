// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic;

import java.lang.reflect.InvocationTargetException;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaModule;
import java.util.Map;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassInjector;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.Removal;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.NullConstant;
import java.util.List;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.TextConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer;
import java.lang.ref.Reference;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.lang.ref.ReferenceQueue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class NexusAccessor
{
    private static final Dispatcher DISPATCHER;
    @MaybeNull
    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
    private final ReferenceQueue<? super ClassLoader> referenceQueue;
    private static final boolean ACCESS_CONTROLLER;
    
    public NexusAccessor() {
        this(null);
    }
    
    public NexusAccessor(@MaybeNull final ReferenceQueue<? super ClassLoader> referenceQueue) {
        this.referenceQueue = referenceQueue;
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (NexusAccessor.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    public static boolean isAlive() {
        return NexusAccessor.DISPATCHER.isAlive();
    }
    
    public static void clean(final Reference<? extends ClassLoader> reference) {
        NexusAccessor.DISPATCHER.clean(reference);
    }
    
    public void register(final String name, @MaybeNull final ClassLoader classLoader, final int identification, final LoadedTypeInitializer loadedTypeInitializer) {
        if (loadedTypeInitializer.isAlive()) {
            NexusAccessor.DISPATCHER.register(name, classLoader, this.referenceQueue, identification, loadedTypeInitializer);
        }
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
        DISPATCHER = doPrivileged((PrivilegedAction<Dispatcher>)Dispatcher.CreationAction.INSTANCE);
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (this.getClass() != o.getClass()) {
            return false;
        }
        final ReferenceQueue<? super ClassLoader> referenceQueue = this.referenceQueue;
        final ReferenceQueue<? super ClassLoader> referenceQueue2 = ((NexusAccessor)o).referenceQueue;
        final ReferenceQueue<? super ClassLoader> referenceQueue4;
        final ReferenceQueue<? super ClassLoader> referenceQueue3 = referenceQueue4 = referenceQueue;
        if (referenceQueue2 != null) {
            if (referenceQueue4 != null) {
                if (!referenceQueue3.equals(referenceQueue2)) {
                    return false;
                }
                return true;
            }
        }
        else if (referenceQueue4 == null) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        final int n = this.getClass().hashCode() * 31;
        final ReferenceQueue<? super ClassLoader> referenceQueue = this.referenceQueue;
        if (referenceQueue != null) {
            final int n2 = n + referenceQueue.hashCode();
        }
        return n;
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class InitializationAppender implements ByteCodeAppender
    {
        private final int identification;
        
        public InitializationAppender(final int identification) {
            this.identification = identification;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            try {
                return new Simple(new StackManipulation[] { new StackManipulation.Compound(new StackManipulation[] { MethodInvocation.invoke(new MethodDescription.ForLoadedMethod(ClassLoader.class.getMethod("getSystemClassLoader", (Class<?>[])new Class[0]))), new TextConstant(Nexus.class.getName()), MethodInvocation.invoke(new MethodDescription.ForLoadedMethod(ClassLoader.class.getMethod("loadClass", String.class))), new TextConstant("initialize"), ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Class.class)).withValues(Arrays.asList(ClassConstant.of(TypeDescription.ForLoadedType.of(Class.class)), ClassConstant.of(TypeDescription.ForLoadedType.of(Integer.TYPE)))), MethodInvocation.invoke(new MethodDescription.ForLoadedMethod(Class.class.getMethod("getMethod", String.class, Class[].class))), NullConstant.INSTANCE, ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)).withValues(Arrays.asList(ClassConstant.of(instrumentedMethod.getDeclaringType().asErasure()), new StackManipulation.Compound(new StackManipulation[] { IntegerConstant.forValue(this.identification), MethodInvocation.invoke(new MethodDescription.ForLoadedMethod(Integer.class.getMethod("valueOf", Integer.TYPE))) }))), MethodInvocation.invoke(new MethodDescription.ForLoadedMethod(Method.class.getMethod("invoke", Object.class, Object[].class))), Removal.SINGLE }) }).apply(methodVisitor, implementationContext, instrumentedMethod);
            }
            catch (final NoSuchMethodException exception) {
                throw new IllegalStateException("Cannot locate method", exception);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.identification == ((InitializationAppender)o).identification);
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.identification;
        }
    }
    
    protected interface Dispatcher
    {
        boolean isAlive();
        
        void clean(final Reference<? extends ClassLoader> p0);
        
        void register(final String p0, @MaybeNull final ClassLoader p1, @MaybeNull final ReferenceQueue<? super ClassLoader> p2, final int p3, final LoadedTypeInitializer p4);
        
        public enum CreationAction implements PrivilegedAction<Dispatcher>
        {
            INSTANCE;
            
            @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
            public Dispatcher run() {
                if (Boolean.getBoolean("ru.elementcraft.commons.__libraries__.net.bytebuddy.nexus.disabled")) {
                    return new Unavailable("Nexus injection was explicitly disabled");
                }
                try {
                    final Class<?> nexusType = new ClassInjector.UsingReflection(ClassLoader.getSystemClassLoader(), ClassLoadingStrategy.NO_PROTECTION_DOMAIN).inject(Collections.singletonMap(TypeDescription.ForLoadedType.of(Nexus.class), ClassFileLocator.ForClassLoader.read(Nexus.class))).get(TypeDescription.ForLoadedType.of(Nexus.class));
                    return new Available(nexusType.getMethod("register", String.class, ClassLoader.class, ReferenceQueue.class, Integer.TYPE, Object.class), nexusType.getMethod("clean", Reference.class));
                }
                catch (final Exception exception) {
                    Class<?> nexusType;
                    try {
                        nexusType = ClassLoader.getSystemClassLoader().loadClass(Nexus.class.getName());
                    }
                    catch (final Exception ignored) {
                        return new Unavailable(exception.toString());
                    }
                    try {
                        final JavaModule source = JavaModule.ofType(NexusAccessor.class);
                        final JavaModule target = JavaModule.ofType(nexusType);
                        if (source != null && !source.canRead(target)) {
                            final Class<?> module = Class.forName("java.lang.Module");
                            module.getMethod("addReads", module).invoke(source.unwrap(), target.unwrap());
                        }
                        return new Available(nexusType.getMethod("register", String.class, ClassLoader.class, ReferenceQueue.class, Integer.TYPE, Object.class), nexusType.getMethod("clean", Reference.class));
                    }
                    catch (final Exception exception) {
                        return new Unavailable(exception.toString());
                    }
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Available implements Dispatcher
        {
            private final Method register;
            private final Method clean;
            
            protected Available(final Method register, final Method clean) {
                this.register = register;
                this.clean = clean;
            }
            
            public boolean isAlive() {
                return true;
            }
            
            public void clean(final Reference<? extends ClassLoader> reference) {
                try {
                    this.clean.invoke(null, reference);
                }
                catch (final IllegalAccessException exception) {
                    throw new IllegalStateException(exception);
                }
                catch (final InvocationTargetException exception2) {
                    throw new IllegalStateException(exception2.getTargetException());
                }
            }
            
            public void register(final String name, @MaybeNull final ClassLoader classLoader, @MaybeNull final ReferenceQueue<? super ClassLoader> referenceQueue, final int identification, final LoadedTypeInitializer loadedTypeInitializer) {
                try {
                    this.register.invoke(null, name, classLoader, referenceQueue, identification, loadedTypeInitializer);
                }
                catch (final IllegalAccessException exception) {
                    throw new IllegalStateException(exception);
                }
                catch (final InvocationTargetException exception2) {
                    throw new IllegalStateException(exception2.getTargetException());
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.register.equals(((Available)o).register) && this.clean.equals(((Available)o).clean));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.register.hashCode()) * 31 + this.clean.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Unavailable implements Dispatcher
        {
            private final String message;
            
            protected Unavailable(final String message) {
                this.message = message;
            }
            
            public boolean isAlive() {
                return false;
            }
            
            public void clean(final Reference<? extends ClassLoader> reference) {
                throw new UnsupportedOperationException("Could not initialize Nexus accessor: " + this.message);
            }
            
            public void register(final String name, @MaybeNull final ClassLoader classLoader, @MaybeNull final ReferenceQueue<? super ClassLoader> referenceQueue, final int identification, final LoadedTypeInitializer loadedTypeInitializer) {
                throw new UnsupportedOperationException("Could not initialize Nexus accessor: " + this.message);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.message.equals(((Unavailable)o).message));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.message.hashCode();
            }
        }
    }
}
