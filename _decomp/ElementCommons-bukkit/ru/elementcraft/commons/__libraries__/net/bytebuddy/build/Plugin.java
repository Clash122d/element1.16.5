// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.build;

import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.CompletionService;
import java.util.jar.JarOutputStream;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.FileSystem;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.ZipEntry;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.FileInputStream;
import java.io.ByteArrayInputStream;
import java.util.NoSuchElementException;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import java.io.PrintStream;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.LoadedTypeInitializer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.TypeResolutionStrategy;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.StreamDrainer;
import java.util.jar.Manifest;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import java.util.concurrent.Callable;
import java.util.LinkedHashMap;
import java.util.Enumeration;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.inline.MethodNameTransformer;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.io.IOException;
import java.io.File;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;

public interface Plugin extends ElementMatcher<TypeDescription>, Closeable
{
    DynamicType.Builder<?> apply(final DynamicType.Builder<?> p0, final TypeDescription p1, final ClassFileLocator p2);
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class NoOp implements Plugin, Factory
    {
        public Plugin make() {
            return this;
        }
        
        public boolean matches(@MaybeNull final TypeDescription target) {
            return false;
        }
        
        public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
            throw new IllegalStateException("Cannot apply non-operational plugin");
        }
        
        public void close() {
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass());
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public abstract static class ForElementMatcher implements Plugin
    {
        private final ElementMatcher<? super TypeDescription> matcher;
        
        protected ForElementMatcher(final ElementMatcher<? super TypeDescription> matcher) {
            this.matcher = matcher;
        }
        
        public boolean matches(@MaybeNull final TypeDescription target) {
            return this.matcher.matches(target);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.matcher.equals(((ForElementMatcher)o).matcher));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.matcher.hashCode();
        }
    }
    
    public interface Factory
    {
        Plugin make();
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Simple implements Factory
        {
            private final Plugin plugin;
            
            public Simple(final Plugin plugin) {
                this.plugin = plugin;
            }
            
            public Plugin make() {
                return this.plugin;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.plugin.equals(((Simple)o).plugin));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.plugin.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class UsingReflection implements Factory
        {
            private final Class<? extends Plugin> type;
            private final List<ArgumentResolver> argumentResolvers;
            
            public UsingReflection(final Class<? extends Plugin> type) {
                this(type, Collections.emptyList());
            }
            
            protected UsingReflection(final Class<? extends Plugin> type, final List<ArgumentResolver> argumentResolvers) {
                this.type = type;
                this.argumentResolvers = argumentResolvers;
            }
            
            public UsingReflection with(final ArgumentResolver... argumentResolver) {
                return this.with(Arrays.asList(argumentResolver));
            }
            
            public UsingReflection with(final List<? extends ArgumentResolver> argumentResolvers) {
                return new UsingReflection(this.type, CompoundList.of(argumentResolvers, (List<? extends ArgumentResolver>)this.argumentResolvers));
            }
            
            public Plugin make() {
                Instantiator instantiator = new Instantiator.Unresolved(this.type);
                for (final Constructor<?> constructor : this.type.getConstructors()) {
                    Label_0208: {
                        if (!constructor.isSynthetic()) {
                            final List<Object> arguments = new ArrayList<Object>(constructor.getParameterTypes().length);
                            int index = 0;
                            for (final Class<?> type : constructor.getParameterTypes()) {
                                boolean resolved = false;
                                for (final ArgumentResolver argumentResolver : this.argumentResolvers) {
                                    final ArgumentResolver.Resolution resolution = argumentResolver.resolve(index, type);
                                    if (resolution.isResolved()) {
                                        arguments.add(resolution.getArgument());
                                        resolved = true;
                                        break;
                                    }
                                }
                                if (!resolved) {
                                    break Label_0208;
                                }
                                ++index;
                            }
                            instantiator = instantiator.replaceBy(new Instantiator.Resolved((Constructor<? extends Plugin>)constructor, arguments));
                        }
                    }
                }
                return instantiator.instantiate();
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((UsingReflection)o).type) && this.argumentResolvers.equals(((UsingReflection)o).argumentResolvers));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.argumentResolvers.hashCode();
            }
            
            public interface ArgumentResolver
            {
                Resolution resolve(final int p0, final Class<?> p1);
                
                public enum NoOp implements ArgumentResolver
                {
                    INSTANCE;
                    
                    public Resolution resolve(final int index, final Class<?> type) {
                        return Resolution.Unresolved.INSTANCE;
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForType<T> implements ArgumentResolver
                {
                    private final Class<? extends T> type;
                    private final T value;
                    
                    protected ForType(final Class<? extends T> type, final T value) {
                        this.type = type;
                        this.value = value;
                    }
                    
                    public static <S> ArgumentResolver of(final Class<? extends S> type, final S value) {
                        return new ForType<Object>(type, value);
                    }
                    
                    public Resolution resolve(final int index, final Class<?> type) {
                        return (type == this.type) ? new Resolution.Resolved(this.value) : Resolution.Unresolved.INSTANCE;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((ForType)o).type) && this.value.equals(((ForType)o).value));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.value.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForIndex implements ArgumentResolver
                {
                    private static final Map<Class<?>, Class<?>> WRAPPER_TYPES;
                    private final int index;
                    @MaybeNull
                    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                    private final Object value;
                    
                    public ForIndex(final int index, @MaybeNull final Object value) {
                        this.index = index;
                        this.value = value;
                    }
                    
                    public Resolution resolve(final int index, final Class<?> type) {
                        if (this.index != index) {
                            return Resolution.Unresolved.INSTANCE;
                        }
                        if (type.isPrimitive()) {
                            return ForIndex.WRAPPER_TYPES.get(type).isInstance(this.value) ? new Resolution.Resolved(this.value) : Resolution.Unresolved.INSTANCE;
                        }
                        return (this.value == null || type.isInstance(this.value)) ? new Resolution.Resolved(this.value) : Resolution.Unresolved.INSTANCE;
                    }
                    
                    static {
                        (WRAPPER_TYPES = new HashMap<Class<?>, Class<?>>()).put(Boolean.TYPE, Boolean.class);
                        ForIndex.WRAPPER_TYPES.put(Byte.TYPE, Byte.class);
                        ForIndex.WRAPPER_TYPES.put(Short.TYPE, Short.class);
                        ForIndex.WRAPPER_TYPES.put(Character.TYPE, Character.class);
                        ForIndex.WRAPPER_TYPES.put(Integer.TYPE, Integer.class);
                        ForIndex.WRAPPER_TYPES.put(Long.TYPE, Long.class);
                        ForIndex.WRAPPER_TYPES.put(Float.TYPE, Float.class);
                        ForIndex.WRAPPER_TYPES.put(Double.TYPE, Double.class);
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
                        if (this.index != ((ForIndex)o).index) {
                            return false;
                        }
                        final Object value = this.value;
                        final Object value2 = ((ForIndex)o).value;
                        final Object o3;
                        final Object o2 = o3 = value;
                        if (value2 != null) {
                            if (o3 != null) {
                                if (!o2.equals(value2)) {
                                    return false;
                                }
                                return true;
                            }
                        }
                        else if (o3 == null) {
                            return true;
                        }
                        return false;
                    }
                    
                    @Override
                    public int hashCode() {
                        final int n = (this.getClass().hashCode() * 31 + this.index) * 31;
                        final Object value = this.value;
                        if (value != null) {
                            final int n2 = n + value.hashCode();
                        }
                        return n;
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class WithDynamicType implements ArgumentResolver
                    {
                        private final int index;
                        @MaybeNull
                        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                        private final String value;
                        
                        public WithDynamicType(final int index, @MaybeNull final String value) {
                            this.index = index;
                            this.value = value;
                        }
                        
                        public Resolution resolve(final int index, Class<?> type) {
                            if (this.index != index) {
                                return Resolution.Unresolved.INSTANCE;
                            }
                            if (type == Character.TYPE || type == Character.class) {
                                return (this.value != null && this.value.length() == 1) ? new Resolution.Resolved(this.value.charAt(0)) : Resolution.Unresolved.INSTANCE;
                            }
                            if (type == String.class) {
                                return new Resolution.Resolved(this.value);
                            }
                            if (type.isPrimitive()) {
                                type = ForIndex.WRAPPER_TYPES.get(type);
                            }
                            try {
                                final Method valueOf = type.getMethod("valueOf", String.class);
                                Resolution instance;
                                if (Modifier.isStatic(valueOf.getModifiers()) && type.isAssignableFrom(valueOf.getReturnType())) {
                                    final Method method;
                                    final Object obj;
                                    final Object[] args;
                                    instance = new Resolution.Resolved(method.invoke(obj, args));
                                    method = valueOf;
                                    obj = null;
                                    args = new Object[] { this.value };
                                }
                                else {
                                    instance = Resolution.Unresolved.INSTANCE;
                                }
                                return instance;
                            }
                            catch (final IllegalAccessException exception) {
                                throw new IllegalStateException(exception);
                            }
                            catch (final InvocationTargetException exception2) {
                                throw new IllegalStateException(exception2.getTargetException());
                            }
                            catch (final NoSuchMethodException ignored) {
                                return Resolution.Unresolved.INSTANCE;
                            }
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
                            if (this.index != ((WithDynamicType)o).index) {
                                return false;
                            }
                            final String value = this.value;
                            final String value2 = ((WithDynamicType)o).value;
                            final String s2;
                            final String s = s2 = value;
                            if (value2 != null) {
                                if (s2 != null) {
                                    if (!s.equals(value2)) {
                                        return false;
                                    }
                                    return true;
                                }
                            }
                            else if (s2 == null) {
                                return true;
                            }
                            return false;
                        }
                        
                        @Override
                        public int hashCode() {
                            final int n = (this.getClass().hashCode() * 31 + this.index) * 31;
                            final String value = this.value;
                            if (value != null) {
                                final int n2 = n + value.hashCode();
                            }
                            return n;
                        }
                    }
                }
                
                public interface Resolution
                {
                    boolean isResolved();
                    
                    @MaybeNull
                    Object getArgument();
                    
                    public enum Unresolved implements Resolution
                    {
                        INSTANCE;
                        
                        public boolean isResolved() {
                            return false;
                        }
                        
                        public Object getArgument() {
                            throw new IllegalStateException("Cannot get the argument for an unresolved parameter");
                        }
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Resolved implements Resolution
                    {
                        @MaybeNull
                        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                        private final Object argument;
                        
                        public Resolved(@MaybeNull final Object argument) {
                            this.argument = argument;
                        }
                        
                        public boolean isResolved() {
                            return true;
                        }
                        
                        @MaybeNull
                        public Object getArgument() {
                            return this.argument;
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
                            final Object argument = this.argument;
                            final Object argument2 = ((Resolved)o).argument;
                            final Object o3;
                            final Object o2 = o3 = argument;
                            if (argument2 != null) {
                                if (o3 != null) {
                                    if (!o2.equals(argument2)) {
                                        return false;
                                    }
                                    return true;
                                }
                            }
                            else if (o3 == null) {
                                return true;
                            }
                            return false;
                        }
                        
                        @Override
                        public int hashCode() {
                            final int n = this.getClass().hashCode() * 31;
                            final Object argument = this.argument;
                            if (argument != null) {
                                final int n2 = n + argument.hashCode();
                            }
                            return n;
                        }
                    }
                }
            }
            
            @Documented
            @Target({ ElementType.CONSTRUCTOR })
            @Retention(RetentionPolicy.RUNTIME)
            public @interface Priority {
                public static final int DEFAULT = 0;
                
                int value();
            }
            
            protected interface Instantiator
            {
                Instantiator replaceBy(final Resolved p0);
                
                Plugin instantiate();
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Unresolved implements Instantiator
                {
                    private final Class<? extends Plugin> type;
                    
                    protected Unresolved(final Class<? extends Plugin> type) {
                        this.type = type;
                    }
                    
                    public Instantiator replaceBy(final Resolved instantiator) {
                        return instantiator;
                    }
                    
                    public Plugin instantiate() {
                        throw new IllegalStateException("No constructor resolvable for " + this.type);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.type.equals(((Unresolved)o).type));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.type.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Ambiguous implements Instantiator
                {
                    private final Constructor<?> left;
                    private final Constructor<?> right;
                    private final int priority;
                    private final int parameters;
                    
                    protected Ambiguous(final Constructor<?> left, final Constructor<?> right, final int priority, final int parameters) {
                        this.left = left;
                        this.right = right;
                        this.priority = priority;
                        this.parameters = parameters;
                    }
                    
                    public Instantiator replaceBy(final Resolved instantiator) {
                        final Priority priority = instantiator.getConstructor().getAnnotation(Priority.class);
                        if (((priority == null) ? 0 : priority.value()) > this.priority) {
                            return instantiator;
                        }
                        if (((priority == null) ? 0 : priority.value()) < this.priority) {
                            return this;
                        }
                        if (instantiator.getConstructor().getParameterTypes().length > this.parameters) {
                            return instantiator;
                        }
                        return this;
                    }
                    
                    public Plugin instantiate() {
                        throw new IllegalStateException("Ambiguous constructors " + this.left + " and " + this.right);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.priority == ((Ambiguous)o).priority && this.parameters == ((Ambiguous)o).parameters && this.left.equals(((Ambiguous)o).left) && this.right.equals(((Ambiguous)o).right));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.left.hashCode()) * 31 + this.right.hashCode()) * 31 + this.priority) * 31 + this.parameters;
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Resolved implements Instantiator
                {
                    private final Constructor<? extends Plugin> constructor;
                    private final List<?> arguments;
                    
                    protected Resolved(final Constructor<? extends Plugin> constructor, final List<?> arguments) {
                        this.constructor = constructor;
                        this.arguments = arguments;
                    }
                    
                    protected Constructor<? extends Plugin> getConstructor() {
                        return this.constructor;
                    }
                    
                    public Instantiator replaceBy(final Resolved instantiator) {
                        final Priority left = this.constructor.getAnnotation(Priority.class);
                        final Priority right = instantiator.getConstructor().getAnnotation(Priority.class);
                        final int leftPriority = (left == null) ? 0 : left.value();
                        final int rightPriority = (right == null) ? 0 : right.value();
                        if (leftPriority > rightPriority) {
                            return this;
                        }
                        if (leftPriority < rightPriority) {
                            return instantiator;
                        }
                        if (this.constructor.getParameterTypes().length > instantiator.getConstructor().getParameterTypes().length) {
                            return this;
                        }
                        if (this.constructor.getParameterTypes().length < instantiator.getConstructor().getParameterTypes().length) {
                            return instantiator;
                        }
                        return new Ambiguous(this.constructor, instantiator.getConstructor(), leftPriority, this.constructor.getParameterTypes().length);
                    }
                    
                    public Plugin instantiate() {
                        try {
                            return (Plugin)this.constructor.newInstance(this.arguments.toArray(new Object[0]));
                        }
                        catch (final InstantiationException exception) {
                            throw new IllegalStateException("Failed to instantiate plugin via " + this.constructor, exception);
                        }
                        catch (final IllegalAccessException exception2) {
                            throw new IllegalStateException("Failed to access " + this.constructor, exception2);
                        }
                        catch (final InvocationTargetException exception3) {
                            throw new IllegalStateException("Error during construction of" + this.constructor, exception3.getTargetException());
                        }
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.constructor.equals(((Resolved)o).constructor) && this.arguments.equals(((Resolved)o).arguments));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.constructor.hashCode()) * 31 + this.arguments.hashCode();
                    }
                }
            }
        }
    }
    
    public interface Engine
    {
        public static final String MODULE_INFO = "module-info.class";
        public static final String PACKAGE_INFO = "package-info.class";
        public static final String PLUGIN_FILE = "META-INF/net.bytebuddy/build.plugins";
        
        Engine with(final ByteBuddy p0);
        
        Engine with(final TypeStrategy p0);
        
        Engine with(final PoolStrategy p0);
        
        Engine with(final ClassFileLocator p0);
        
        Engine with(@MaybeNull final ClassFileVersion p0);
        
        Engine with(final Listener p0);
        
        Engine withoutErrorHandlers();
        
        Engine withErrorHandlers(final ErrorHandler... p0);
        
        Engine withErrorHandlers(final List<? extends ErrorHandler> p0);
        
        Engine withParallelTransformation(final int p0);
        
        Engine with(final Dispatcher.Factory p0);
        
        Engine ignore(final ElementMatcher<? super TypeDescription> p0);
        
        Summary apply(final File p0, final File p1, final Factory... p2) throws IOException;
        
        Summary apply(final File p0, final File p1, final List<? extends Factory> p2) throws IOException;
        
        Summary apply(final Source p0, final Target p1, final Factory... p2) throws IOException;
        
        Summary apply(final Source p0, final Target p1, final List<? extends Factory> p2) throws IOException;
        
        public static class Summary
        {
            private final List<TypeDescription> transformed;
            private final Map<TypeDescription, List<Throwable>> failed;
            private final List<String> unresolved;
            
            public Summary(final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) {
                this.transformed = transformed;
                this.failed = failed;
                this.unresolved = unresolved;
            }
            
            public List<TypeDescription> getTransformed() {
                return this.transformed;
            }
            
            public Map<TypeDescription, List<Throwable>> getFailed() {
                return this.failed;
            }
            
            public List<String> getUnresolved() {
                return this.unresolved;
            }
            
            @Override
            public int hashCode() {
                int result = this.transformed.hashCode();
                result = 31 * result + this.failed.hashCode();
                result = 31 * result + this.unresolved.hashCode();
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
                final Summary summary = (Summary)other;
                return this.transformed.equals(summary.transformed) && this.failed.equals(summary.failed) && this.unresolved.equals(summary.unresolved);
            }
        }
        
        public abstract static class AbstractBase implements Engine
        {
            public Engine withErrorHandlers(final ErrorHandler... errorHandler) {
                return this.withErrorHandlers(Arrays.asList(errorHandler));
            }
            
            public Engine withParallelTransformation(final int threads) {
                if (threads < 1) {
                    throw new IllegalArgumentException("Number of threads must be positive: " + threads);
                }
                return this.with(new Dispatcher.ForParallelTransformation.WithThrowawayExecutorService.Factory(threads));
            }
            
            public Summary apply(final File source, final File target, final Factory... factory) throws IOException {
                return this.apply(source, target, Arrays.asList(factory));
            }
            
            public Summary apply(final File source, final File target, final List<? extends Factory> factories) throws IOException {
                return this.apply(source.isDirectory() ? new Source.ForFolder(source) : new Source.ForJarFile(source), target.isDirectory() ? new Target.ForFolder(target) : new Target.ForJarFile(target), factories);
            }
            
            public Summary apply(final Source source, final Target target, final Factory... factory) throws IOException {
                return this.apply(source, target, Arrays.asList(factory));
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Default extends AbstractBase
        {
            private final ByteBuddy byteBuddy;
            private final TypeStrategy typeStrategy;
            private final PoolStrategy poolStrategy;
            private final ClassFileLocator classFileLocator;
            @MaybeNull
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            private final ClassFileVersion classFileVersion;
            private final Listener listener;
            private final ErrorHandler errorHandler;
            private final Dispatcher.Factory dispatcherFactory;
            private final Junction<? super TypeDescription> ignoredTypeMatcher;
            
            public Default() {
                this(new ByteBuddy());
            }
            
            public Default(final ByteBuddy byteBuddy) {
                this(byteBuddy, TypeStrategy.Default.REBASE);
            }
            
            protected Default(final ByteBuddy byteBuddy, final TypeStrategy typeStrategy) {
                this(byteBuddy, typeStrategy, PoolStrategy.Default.FAST, ClassFileLocator.NoOp.INSTANCE, null, Listener.NoOp.INSTANCE, new ErrorHandler.Compound(new ErrorHandler[] { ErrorHandler.Failing.FAIL_FAST, ErrorHandler.Enforcing.ALL_TYPES_RESOLVED, ErrorHandler.Enforcing.NO_LIVE_INITIALIZERS }), Dispatcher.ForSerialTransformation.Factory.INSTANCE, ElementMatchers.none());
            }
            
            protected Default(final ByteBuddy byteBuddy, final TypeStrategy typeStrategy, final PoolStrategy poolStrategy, final ClassFileLocator classFileLocator, @MaybeNull final ClassFileVersion classFileVersion, final Listener listener, final ErrorHandler errorHandler, final Dispatcher.Factory dispatcherFactory, final Junction<? super TypeDescription> ignoredTypeMatcher) {
                this.byteBuddy = byteBuddy;
                this.typeStrategy = typeStrategy;
                this.poolStrategy = poolStrategy;
                this.classFileLocator = classFileLocator;
                this.classFileVersion = classFileVersion;
                this.listener = listener;
                this.errorHandler = errorHandler;
                this.dispatcherFactory = dispatcherFactory;
                this.ignoredTypeMatcher = ignoredTypeMatcher;
            }
            
            public static Engine of(final EntryPoint entryPoint, final ClassFileVersion classFileVersion, final MethodNameTransformer methodNameTransformer) {
                return new Default(entryPoint.byteBuddy(classFileVersion), new TypeStrategy.ForEntryPoint(entryPoint, methodNameTransformer));
            }
            
            public static Set<String> scan(final ClassLoader classLoader) throws IOException {
                final Set<String> plugins = new HashSet<String>();
                final Enumeration<URL> enumeration = classLoader.getResources("META-INF/net.bytebuddy/build.plugins");
                while (enumeration.hasMoreElements()) {
                    final BufferedReader reader = new BufferedReader(new InputStreamReader(enumeration.nextElement().openStream(), "UTF-8"));
                    try {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            plugins.add(line);
                        }
                    }
                    finally {
                        reader.close();
                    }
                }
                return plugins;
            }
            
            public static void main(final String... argument) throws ClassNotFoundException, IOException {
                if (argument.length < 2) {
                    throw new IllegalArgumentException("Expected arguments: <source> <target> [<plugin>, ...]");
                }
                final List<Factory> factories = new ArrayList<Factory>(argument.length - 2);
                for (final String plugin : Arrays.asList(argument).subList(2, argument.length)) {
                    factories.add(new Factory.UsingReflection((Class<? extends Plugin>)Class.forName(plugin)));
                }
                new Default().apply(new File(argument[0]), new File(argument[1]), factories);
            }
            
            public Engine with(final ByteBuddy byteBuddy) {
                return new Default(byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.classFileVersion, this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
            }
            
            public Engine with(final TypeStrategy typeStrategy) {
                return new Default(this.byteBuddy, typeStrategy, this.poolStrategy, this.classFileLocator, this.classFileVersion, this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
            }
            
            public Engine with(final PoolStrategy poolStrategy) {
                return new Default(this.byteBuddy, this.typeStrategy, poolStrategy, this.classFileLocator, this.classFileVersion, this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
            }
            
            public Engine with(final ClassFileLocator classFileLocator) {
                return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, new ClassFileLocator.Compound(new ClassFileLocator[] { this.classFileLocator, classFileLocator }), this.classFileVersion, this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
            }
            
            public Engine with(@MaybeNull final ClassFileVersion classFileVersion) {
                return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, classFileVersion, this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
            }
            
            public Engine with(final Listener listener) {
                return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.classFileVersion, new Listener.Compound(new Listener[] { this.listener, listener }), this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher);
            }
            
            public Engine withoutErrorHandlers() {
                return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.classFileVersion, this.listener, Listener.NoOp.INSTANCE, this.dispatcherFactory, this.ignoredTypeMatcher);
            }
            
            public Engine withErrorHandlers(final List<? extends ErrorHandler> errorHandlers) {
                return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.classFileVersion, this.listener, new ErrorHandler.Compound(errorHandlers), this.dispatcherFactory, this.ignoredTypeMatcher);
            }
            
            public Engine with(final Dispatcher.Factory dispatcherFactory) {
                return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.classFileVersion, this.listener, this.errorHandler, dispatcherFactory, this.ignoredTypeMatcher);
            }
            
            public Engine ignore(final ElementMatcher<? super TypeDescription> matcher) {
                return new Default(this.byteBuddy, this.typeStrategy, this.poolStrategy, this.classFileLocator, this.classFileVersion, this.listener, this.errorHandler, this.dispatcherFactory, this.ignoredTypeMatcher.or(matcher));
            }
            
            public Summary apply(final Source source, final Target target, final List<? extends Factory> factories) throws IOException {
                final Listener listener = new Listener.Compound(new Listener[] { this.listener, new Listener.ForErrorHandler(this.errorHandler) });
                final List<TypeDescription> transformed = new ArrayList<TypeDescription>();
                final Map<TypeDescription, List<Throwable>> failed = new LinkedHashMap<TypeDescription, List<Throwable>>();
                final List<String> unresolved = new ArrayList<String>();
                Throwable rethrown = null;
                final List<Plugin> plugins = new ArrayList<Plugin>(factories.size());
                final List<WithInitialization> initializers = new ArrayList<WithInitialization>();
                final List<WithPreprocessor> preprocessors = new ArrayList<WithPreprocessor>();
                try {
                    for (final Factory factory : factories) {
                        final Plugin plugin = factory.make();
                        plugins.add(plugin);
                        if (plugin instanceof WithPreprocessor) {
                            preprocessors.add((WithPreprocessor)plugin);
                        }
                        if (plugin instanceof WithInitialization) {
                            initializers.add((WithInitialization)plugin);
                        }
                    }
                    final Source.Origin origin = source.read();
                    try {
                        final ClassFileLocator classFileLocator = new ClassFileLocator.Compound(new ClassFileLocator[] { origin.toClassFileLocator(this.classFileVersion), this.classFileLocator });
                        final TypePool typePool = this.poolStrategy.typePool(classFileLocator);
                        final Manifest manifest = origin.getManifest();
                        listener.onManifest(manifest);
                        final Target.Sink sink = target.write(manifest);
                        try {
                            for (final WithInitialization initializer : initializers) {
                                sink.store(initializer.initialize(classFileLocator));
                            }
                            final Dispatcher dispatcher = this.dispatcherFactory.make(sink, transformed, failed, unresolved);
                            try {
                                for (final Source.Element element : origin) {
                                    if (Thread.interrupted()) {
                                        Thread.currentThread().interrupt();
                                        throw new IllegalStateException("Thread interrupted during plugin engine application");
                                    }
                                    String name;
                                    for (name = element.getName(); name.startsWith("/"); name = name.substring(1)) {}
                                    if (name.endsWith(".class") && (!name.startsWith("META-INF") || name.startsWith("META-INF/versions/")) && !name.endsWith("package-info.class") && !name.endsWith("module-info.class")) {
                                        try {
                                            final ClassFileVersion classFileVersion = name.startsWith("META-INF/versions/") ? ClassFileVersion.ofJavaVersion(Integer.parseInt(name.substring("META-INF/versions/".length(), name.indexOf(47, "META-INF/versions/".length())))) : null;
                                            if (classFileVersion == null || (classFileVersion.isAtLeast(ClassFileVersion.JAVA_V8) && this.classFileVersion != null && this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V9) && classFileVersion.isAtMost(this.classFileVersion))) {
                                                final String typeName = name.substring(name.startsWith("META-INF/versions/") ? (name.indexOf(47, "META-INF/versions/".length()) + 1) : 0, name.length() - ".class".length()).replace('/', '.');
                                                dispatcher.accept(new Preprocessor(element, typeName, (ClassFileLocator)new SourceEntryPrependingClassFileLocator(typeName, element, classFileLocator), classFileVersion, typePool, listener, (List)plugins, (List)preprocessors), preprocessors.isEmpty());
                                            }
                                            else {
                                                listener.onResource(name);
                                                sink.retain(element);
                                            }
                                        }
                                        catch (final NumberFormatException ignored) {
                                            listener.onResource(name);
                                            sink.retain(element);
                                        }
                                    }
                                    else {
                                        if (name.equals("META-INF/MANIFEST.MF")) {
                                            continue;
                                        }
                                        listener.onResource(name);
                                        sink.retain(element);
                                    }
                                }
                                dispatcher.complete();
                            }
                            finally {
                                dispatcher.close();
                            }
                            if (!failed.isEmpty()) {
                                listener.onError(failed);
                            }
                        }
                        finally {
                            sink.close();
                        }
                    }
                    finally {
                        origin.close();
                    }
                }
                finally {
                    for (final Plugin plugin2 : plugins) {
                        try {
                            plugin2.close();
                        }
                        catch (final Throwable throwable) {
                            try {
                                listener.onError(plugin2, throwable);
                            }
                            catch (final Throwable chained) {
                                rethrown = ((rethrown == null) ? chained : rethrown);
                            }
                        }
                    }
                }
                if (rethrown == null) {
                    return new Summary(transformed, failed, unresolved);
                }
                if (rethrown instanceof IOException) {
                    throw (IOException)rethrown;
                }
                if (rethrown instanceof RuntimeException) {
                    throw (RuntimeException)rethrown;
                }
                throw new IllegalStateException(rethrown);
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
                if (!this.byteBuddy.equals(((Default)o).byteBuddy)) {
                    return false;
                }
                if (!this.typeStrategy.equals(((Default)o).typeStrategy)) {
                    return false;
                }
                if (!this.poolStrategy.equals(((Default)o).poolStrategy)) {
                    return false;
                }
                if (!this.classFileLocator.equals(((Default)o).classFileLocator)) {
                    return false;
                }
                final ClassFileVersion classFileVersion = this.classFileVersion;
                final ClassFileVersion classFileVersion2 = ((Default)o).classFileVersion;
                final ClassFileVersion classFileVersion4;
                final ClassFileVersion classFileVersion3 = classFileVersion4 = classFileVersion;
                if (classFileVersion2 != null) {
                    if (classFileVersion4 != null) {
                        if (!classFileVersion3.equals(classFileVersion2)) {
                            return false;
                        }
                        return this.listener.equals(((Default)o).listener) && this.errorHandler.equals(((Default)o).errorHandler) && this.dispatcherFactory.equals(((Default)o).dispatcherFactory) && this.ignoredTypeMatcher.equals(((Default)o).ignoredTypeMatcher);
                    }
                }
                else if (classFileVersion4 == null) {
                    return this.listener.equals(((Default)o).listener) && this.errorHandler.equals(((Default)o).errorHandler) && this.dispatcherFactory.equals(((Default)o).dispatcherFactory) && this.ignoredTypeMatcher.equals(((Default)o).ignoredTypeMatcher);
                }
                return false;
            }
            
            @Override
            public int hashCode() {
                final int n = ((((this.getClass().hashCode() * 31 + this.byteBuddy.hashCode()) * 31 + this.typeStrategy.hashCode()) * 31 + this.poolStrategy.hashCode()) * 31 + this.classFileLocator.hashCode()) * 31;
                final ClassFileVersion classFileVersion = this.classFileVersion;
                if (classFileVersion != null) {
                    final int n2 = n + classFileVersion.hashCode();
                }
                return (((n * 31 + this.listener.hashCode()) * 31 + this.errorHandler.hashCode()) * 31 + this.dispatcherFactory.hashCode()) * 31 + this.ignoredTypeMatcher.hashCode();
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class SourceEntryPrependingClassFileLocator implements ClassFileLocator
            {
                private final String name;
                private final Source.Element element;
                private final ClassFileLocator delegate;
                
                protected SourceEntryPrependingClassFileLocator(final String name, final Source.Element element, final ClassFileLocator delegate) {
                    this.name = name;
                    this.element = element;
                    this.delegate = delegate;
                }
                
                public Resolution locate(final String name) throws IOException {
                    if (name.endsWith(this.name)) {
                        final InputStream inputStream = this.element.getInputStream();
                        try {
                            return new Resolution.Explicit(StreamDrainer.DEFAULT.drain(inputStream));
                        }
                        finally {
                            inputStream.close();
                        }
                    }
                    return this.delegate.locate(name);
                }
                
                public void close() throws IOException {
                    this.delegate.close();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((SourceEntryPrependingClassFileLocator)o).name) && this.element.equals(((SourceEntryPrependingClassFileLocator)o).element) && this.delegate.equals(((SourceEntryPrependingClassFileLocator)o).delegate));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.element.hashCode()) * 31 + this.delegate.hashCode();
                }
            }
            
            private class Preprocessor implements Callable<Callable<? extends Dispatcher.Materializable>>
            {
                private final Source.Element element;
                private final String typeName;
                private final ClassFileLocator classFileLocator;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final ClassFileVersion classFileVersion;
                private final TypePool typePool;
                private final Listener listener;
                private final List<Plugin> plugins;
                private final List<WithPreprocessor> preprocessors;
                
                private Preprocessor(final Source.Element element, final String typeName, @MaybeNull final ClassFileLocator classFileLocator, final ClassFileVersion classFileVersion, final TypePool typePool, final Listener listener, final List<Plugin> plugins, final List<WithPreprocessor> preprocessors) {
                    this.element = element;
                    this.typeName = typeName;
                    this.classFileLocator = classFileLocator;
                    this.classFileVersion = classFileVersion;
                    this.typePool = typePool;
                    this.listener = listener;
                    this.plugins = plugins;
                    this.preprocessors = preprocessors;
                }
                
                public Callable<Dispatcher.Materializable> call() throws Exception {
                    this.listener.onDiscovery(this.typeName);
                    final TypePool.Resolution resolution = this.typePool.describe(this.typeName);
                    if (resolution.isResolved()) {
                        final TypeDescription typeDescription = resolution.resolve();
                        try {
                            if (!Default.this.ignoredTypeMatcher.matches(typeDescription)) {
                                for (final WithPreprocessor preprocessor : this.preprocessors) {
                                    preprocessor.onPreprocess(typeDescription, this.classFileLocator);
                                }
                                return new Resolved(this.classFileVersion, typeDescription);
                            }
                            return new Ignored(typeDescription);
                        }
                        catch (final Throwable throwable) {
                            this.listener.onComplete(typeDescription);
                            if (throwable instanceof Exception) {
                                throw (Exception)throwable;
                            }
                            if (throwable instanceof Error) {
                                throw (Error)throwable;
                            }
                            throw new IllegalStateException(throwable);
                        }
                    }
                    return new Unresolved();
                }
                
                private class Resolved implements Callable<Dispatcher.Materializable>
                {
                    @MaybeNull
                    private final ClassFileVersion classFileVersion;
                    private final TypeDescription typeDescription;
                    
                    private Resolved(final ClassFileVersion classFileVersion, final TypeDescription typeDescription) {
                        this.classFileVersion = classFileVersion;
                        this.typeDescription = typeDescription;
                    }
                    
                    public Dispatcher.Materializable call() {
                        final List<Plugin> applied = new ArrayList<Plugin>();
                        final List<Plugin> ignored = new ArrayList<Plugin>();
                        final List<Throwable> errored = new ArrayList<Throwable>();
                        try {
                            DynamicType.Builder<?> builder = Default.this.typeStrategy.builder(Default.this.byteBuddy, this.typeDescription, Preprocessor.this.classFileLocator);
                            for (final Plugin plugin : Preprocessor.this.plugins) {
                                try {
                                    if (plugin.matches(this.typeDescription)) {
                                        builder = plugin.apply(builder, this.typeDescription, Preprocessor.this.classFileLocator);
                                        Preprocessor.this.listener.onTransformation(this.typeDescription, plugin);
                                        applied.add(plugin);
                                    }
                                    else {
                                        Preprocessor.this.listener.onIgnored(this.typeDescription, plugin);
                                        ignored.add(plugin);
                                    }
                                }
                                catch (final Throwable throwable) {
                                    Preprocessor.this.listener.onError(this.typeDescription, plugin, throwable);
                                    errored.add(throwable);
                                }
                            }
                            if (!errored.isEmpty()) {
                                Preprocessor.this.listener.onError(this.typeDescription, errored);
                                return new Dispatcher.Materializable.ForFailedElement(Preprocessor.this.element, this.typeDescription, errored);
                            }
                            if (!applied.isEmpty()) {
                                try {
                                    final DynamicType dynamicType = builder.make(TypeResolutionStrategy.Disabled.INSTANCE, Preprocessor.this.typePool);
                                    Preprocessor.this.listener.onTransformation(this.typeDescription, applied);
                                    for (final Map.Entry<TypeDescription, LoadedTypeInitializer> entry : dynamicType.getLoadedTypeInitializers().entrySet()) {
                                        if (entry.getValue().isAlive()) {
                                            Preprocessor.this.listener.onLiveInitializer(this.typeDescription, entry.getKey());
                                        }
                                    }
                                    return new Dispatcher.Materializable.ForTransformedElement(this.classFileVersion, dynamicType);
                                }
                                catch (final Throwable throwable2) {
                                    errored.add(throwable2);
                                    Preprocessor.this.listener.onError(this.typeDescription, errored);
                                    return new Dispatcher.Materializable.ForFailedElement(Preprocessor.this.element, this.typeDescription, errored);
                                }
                            }
                            Preprocessor.this.listener.onIgnored(this.typeDescription, ignored);
                            return new Dispatcher.Materializable.ForRetainedElement(Preprocessor.this.element);
                        }
                        finally {
                            Preprocessor.this.listener.onComplete(this.typeDescription);
                        }
                    }
                }
                
                private class Ignored implements Callable<Dispatcher.Materializable>
                {
                    private final TypeDescription typeDescription;
                    
                    private Ignored(final TypeDescription typeDescription) {
                        this.typeDescription = typeDescription;
                    }
                    
                    public Dispatcher.Materializable call() {
                        try {
                            Preprocessor.this.listener.onIgnored(this.typeDescription, Preprocessor.this.plugins);
                        }
                        finally {
                            Preprocessor.this.listener.onComplete(this.typeDescription);
                        }
                        return new Dispatcher.Materializable.ForRetainedElement(Preprocessor.this.element);
                    }
                }
                
                private class Unresolved implements Callable<Dispatcher.Materializable>
                {
                    public Dispatcher.Materializable call() {
                        Preprocessor.this.listener.onUnresolved(Preprocessor.this.typeName);
                        return new Dispatcher.Materializable.ForUnresolvedElement(Preprocessor.this.element, Preprocessor.this.typeName);
                    }
                }
            }
        }
        
        public interface ErrorHandler
        {
            void onError(final TypeDescription p0, final Plugin p1, final Throwable p2);
            
            void onError(final TypeDescription p0, final List<Throwable> p1);
            
            void onError(final Map<TypeDescription, List<Throwable>> p0);
            
            void onError(final Plugin p0, final Throwable p1);
            
            void onLiveInitializer(final TypeDescription p0, final TypeDescription p1);
            
            void onUnresolved(final String p0);
            
            void onManifest(@MaybeNull final Manifest p0);
            
            void onResource(final String p0);
            
            public enum Failing implements ErrorHandler
            {
                FAIL_FAST {
                    public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                        throw new IllegalStateException("Failed to transform " + typeDescription + " using " + plugin, throwable);
                    }
                    
                    public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                        throw new IllegalStateException("Failed to transform " + typeDescription + ": " + throwables);
                    }
                    
                    public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                        throw new IllegalStateException("Failed to transform at least one type: " + throwables);
                    }
                }, 
                FAIL_AFTER_TYPE {
                    public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                    }
                    
                    public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                        throw new IllegalStateException("Failed to transform " + typeDescription + ": " + throwables);
                    }
                    
                    public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                        throw new IllegalStateException("Failed to transform at least one type: " + throwables);
                    }
                }, 
                FAIL_LAST {
                    public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                    }
                    
                    public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                    }
                    
                    public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                        throw new IllegalStateException("Failed to transform at least one type: " + throwables);
                    }
                };
                
                public void onError(final Plugin plugin, final Throwable throwable) {
                    throw new IllegalStateException("Failed to close plugin " + plugin, throwable);
                }
                
                public void onLiveInitializer(final TypeDescription typeDescription, final TypeDescription definingType) {
                }
                
                public void onUnresolved(final String typeName) {
                }
                
                public void onManifest(final Manifest manifest) {
                }
                
                public void onResource(final String name) {
                }
            }
            
            public enum Enforcing implements ErrorHandler
            {
                ALL_TYPES_RESOLVED {
                    @Override
                    public void onUnresolved(final String typeName) {
                        throw new IllegalStateException("Failed to resolve type description for " + typeName);
                    }
                }, 
                NO_LIVE_INITIALIZERS {
                    @Override
                    public void onLiveInitializer(final TypeDescription typeDescription, final TypeDescription initializedType) {
                        throw new IllegalStateException("Failed to instrument " + typeDescription + " due to live initializer for " + initializedType);
                    }
                }, 
                CLASS_FILES_ONLY {
                    @Override
                    public void onResource(final String name) {
                        throw new IllegalStateException("Discovered a resource when only class files were allowed: " + name);
                    }
                }, 
                MANIFEST_REQUIRED {
                    @Override
                    public void onManifest(@MaybeNull final Manifest manifest) {
                        if (manifest == null) {
                            throw new IllegalStateException("Required a manifest but no manifest was found");
                        }
                    }
                };
                
                public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                }
                
                public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                }
                
                public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                }
                
                public void onError(final Plugin plugin, final Throwable throwable) {
                }
                
                public void onLiveInitializer(final TypeDescription typeDescription, final TypeDescription definingType) {
                }
                
                public void onUnresolved(final String typeName) {
                }
                
                public void onManifest(@MaybeNull final Manifest manifest) {
                }
                
                public void onResource(final String name) {
                }
            }
            
            public static class Compound implements ErrorHandler
            {
                private final List<ErrorHandler> errorHandlers;
                
                public Compound(final ErrorHandler... errorHandler) {
                    this(Arrays.asList(errorHandler));
                }
                
                public Compound(final List<? extends ErrorHandler> errorHandlers) {
                    this.errorHandlers = new ArrayList<ErrorHandler>();
                    for (final ErrorHandler errorHandler : errorHandlers) {
                        if (errorHandler instanceof Compound) {
                            this.errorHandlers.addAll(((Compound)errorHandler).errorHandlers);
                        }
                        else {
                            if (errorHandler instanceof Listener.NoOp) {
                                continue;
                            }
                            this.errorHandlers.add(errorHandler);
                        }
                    }
                }
                
                public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                    for (final ErrorHandler errorHandler : this.errorHandlers) {
                        errorHandler.onError(typeDescription, plugin, throwable);
                    }
                }
                
                public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                    for (final ErrorHandler errorHandler : this.errorHandlers) {
                        errorHandler.onError(typeDescription, throwables);
                    }
                }
                
                public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                    for (final ErrorHandler errorHandler : this.errorHandlers) {
                        errorHandler.onError(throwables);
                    }
                }
                
                public void onError(final Plugin plugin, final Throwable throwable) {
                    for (final ErrorHandler errorHandler : this.errorHandlers) {
                        errorHandler.onError(plugin, throwable);
                    }
                }
                
                public void onLiveInitializer(final TypeDescription typeDescription, final TypeDescription definingType) {
                    for (final ErrorHandler errorHandler : this.errorHandlers) {
                        errorHandler.onLiveInitializer(typeDescription, definingType);
                    }
                }
                
                public void onUnresolved(final String typeName) {
                    for (final ErrorHandler errorHandler : this.errorHandlers) {
                        errorHandler.onUnresolved(typeName);
                    }
                }
                
                public void onManifest(@MaybeNull final Manifest manifest) {
                    for (final ErrorHandler errorHandler : this.errorHandlers) {
                        errorHandler.onManifest(manifest);
                    }
                }
                
                public void onResource(final String name) {
                    for (final ErrorHandler errorHandler : this.errorHandlers) {
                        errorHandler.onResource(name);
                    }
                }
            }
        }
        
        public interface Listener extends ErrorHandler
        {
            void onDiscovery(final String p0);
            
            void onTransformation(final TypeDescription p0, final Plugin p1);
            
            void onTransformation(final TypeDescription p0, final List<Plugin> p1);
            
            void onIgnored(final TypeDescription p0, final Plugin p1);
            
            void onIgnored(final TypeDescription p0, final List<Plugin> p1);
            
            void onComplete(final TypeDescription p0);
            
            public enum NoOp implements Listener
            {
                INSTANCE;
                
                public void onDiscovery(final String typeName) {
                }
                
                public void onTransformation(final TypeDescription typeDescription, final Plugin plugin) {
                }
                
                public void onTransformation(final TypeDescription typeDescription, final List<Plugin> plugins) {
                }
                
                public void onIgnored(final TypeDescription typeDescription, final Plugin plugin) {
                }
                
                public void onIgnored(final TypeDescription typeDescription, final List<Plugin> plugins) {
                }
                
                public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                }
                
                public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                }
                
                public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                }
                
                public void onError(final Plugin plugin, final Throwable throwable) {
                }
                
                public void onLiveInitializer(final TypeDescription typeDescription, final TypeDescription definingType) {
                }
                
                public void onComplete(final TypeDescription typeDescription) {
                }
                
                public void onUnresolved(final String typeName) {
                }
                
                public void onManifest(@MaybeNull final Manifest manifest) {
                }
                
                public void onResource(final String name) {
                }
            }
            
            public abstract static class Adapter implements Listener
            {
                public void onDiscovery(final String typeName) {
                }
                
                public void onTransformation(final TypeDescription typeDescription, final Plugin plugin) {
                }
                
                public void onTransformation(final TypeDescription typeDescription, final List<Plugin> plugins) {
                }
                
                public void onIgnored(final TypeDescription typeDescription, final Plugin plugin) {
                }
                
                public void onIgnored(final TypeDescription typeDescription, final List<Plugin> plugins) {
                }
                
                public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                }
                
                public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                }
                
                public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                }
                
                public void onError(final Plugin plugin, final Throwable throwable) {
                }
                
                public void onLiveInitializer(final TypeDescription typeDescription, final TypeDescription definingType) {
                }
                
                public void onComplete(final TypeDescription typeDescription) {
                }
                
                public void onUnresolved(final String typeName) {
                }
                
                public void onManifest(@MaybeNull final Manifest manifest) {
                }
                
                public void onResource(final String name) {
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class StreamWriting extends Adapter
            {
                protected static final String PREFIX = "[Byte Buddy]";
                private final PrintStream printStream;
                
                public StreamWriting(final PrintStream printStream) {
                    this.printStream = printStream;
                }
                
                public static StreamWriting toSystemOut() {
                    return new StreamWriting(System.out);
                }
                
                public static StreamWriting toSystemError() {
                    return new StreamWriting(System.err);
                }
                
                public Listener withTransformationsOnly() {
                    return new WithTransformationsOnly(this);
                }
                
                public Listener withErrorsOnly() {
                    return new WithErrorsOnly(this);
                }
                
                @Override
                public void onDiscovery(final String typeName) {
                    this.printStream.printf("[Byte Buddy] DISCOVERY %s", typeName);
                }
                
                @Override
                public void onTransformation(final TypeDescription typeDescription, final Plugin plugin) {
                    this.printStream.printf("[Byte Buddy] TRANSFORM %s for %s", typeDescription, plugin);
                }
                
                @Override
                public void onIgnored(final TypeDescription typeDescription, final Plugin plugin) {
                    this.printStream.printf("[Byte Buddy] IGNORE %s for %s", typeDescription, plugin);
                }
                
                @Override
                public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                    synchronized (this.printStream) {
                        this.printStream.printf("[Byte Buddy] ERROR %s for %s", typeDescription, plugin);
                        throwable.printStackTrace(this.printStream);
                    }
                }
                
                @Override
                public void onError(final Plugin plugin, final Throwable throwable) {
                    synchronized (this.printStream) {
                        this.printStream.printf("[Byte Buddy] ERROR %s", plugin);
                        throwable.printStackTrace(this.printStream);
                    }
                }
                
                @Override
                public void onUnresolved(final String typeName) {
                    this.printStream.printf("[Byte Buddy] UNRESOLVED %s", typeName);
                }
                
                @Override
                public void onLiveInitializer(final TypeDescription typeDescription, final TypeDescription definingType) {
                    this.printStream.printf("[Byte Buddy] LIVE %s on %s", typeDescription, definingType);
                }
                
                @Override
                public void onComplete(final TypeDescription typeDescription) {
                    this.printStream.printf("[Byte Buddy] COMPLETE %s", typeDescription);
                }
                
                @Override
                public void onManifest(@MaybeNull final Manifest manifest) {
                    this.printStream.printf("[Byte Buddy] MANIFEST %b", manifest != null);
                }
                
                @Override
                public void onResource(final String name) {
                    this.printStream.printf("[Byte Buddy] RESOURCE %s", name);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.printStream.equals(((StreamWriting)o).printStream));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.printStream.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class WithTransformationsOnly extends Adapter
            {
                private final Listener delegate;
                
                public WithTransformationsOnly(final Listener delegate) {
                    this.delegate = delegate;
                }
                
                @Override
                public void onTransformation(final TypeDescription typeDescription, final Plugin plugin) {
                    this.delegate.onTransformation(typeDescription, plugin);
                }
                
                @Override
                public void onTransformation(final TypeDescription typeDescription, final List<Plugin> plugins) {
                    this.delegate.onTransformation(typeDescription, plugins);
                }
                
                @Override
                public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                    this.delegate.onError(typeDescription, plugin, throwable);
                }
                
                @Override
                public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                    this.delegate.onError(typeDescription, throwables);
                }
                
                @Override
                public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                    this.delegate.onError(throwables);
                }
                
                @Override
                public void onError(final Plugin plugin, final Throwable throwable) {
                    this.delegate.onError(plugin, throwable);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((WithTransformationsOnly)o).delegate));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.delegate.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class WithErrorsOnly extends Adapter
            {
                private final Listener delegate;
                
                public WithErrorsOnly(final Listener delegate) {
                    this.delegate = delegate;
                }
                
                @Override
                public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                    this.delegate.onError(typeDescription, plugin, throwable);
                }
                
                @Override
                public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                    this.delegate.onError(typeDescription, throwables);
                }
                
                @Override
                public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                    this.delegate.onError(throwables);
                }
                
                @Override
                public void onError(final Plugin plugin, final Throwable throwable) {
                    this.delegate.onError(plugin, throwable);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((WithErrorsOnly)o).delegate));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.delegate.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForErrorHandler extends Adapter
            {
                private final ErrorHandler errorHandler;
                
                public ForErrorHandler(final ErrorHandler errorHandler) {
                    this.errorHandler = errorHandler;
                }
                
                @Override
                public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                    this.errorHandler.onError(typeDescription, plugin, throwable);
                }
                
                @Override
                public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                    this.errorHandler.onError(typeDescription, throwables);
                }
                
                @Override
                public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                    this.errorHandler.onError(throwables);
                }
                
                @Override
                public void onError(final Plugin plugin, final Throwable throwable) {
                    this.errorHandler.onError(plugin, throwable);
                }
                
                @Override
                public void onLiveInitializer(final TypeDescription typeDescription, final TypeDescription definingType) {
                    this.errorHandler.onLiveInitializer(typeDescription, definingType);
                }
                
                @Override
                public void onUnresolved(final String typeName) {
                    this.errorHandler.onUnresolved(typeName);
                }
                
                @Override
                public void onManifest(@MaybeNull final Manifest manifest) {
                    this.errorHandler.onManifest(manifest);
                }
                
                @Override
                public void onResource(final String name) {
                    this.errorHandler.onResource(name);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.errorHandler.equals(((ForErrorHandler)o).errorHandler));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.errorHandler.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Compound implements Listener
            {
                private final List<Listener> listeners;
                
                public Compound(final Listener... listener) {
                    this(Arrays.asList(listener));
                }
                
                public Compound(final List<? extends Listener> listeners) {
                    this.listeners = new ArrayList<Listener>();
                    for (final Listener listener : listeners) {
                        if (listener instanceof Compound) {
                            this.listeners.addAll(((Compound)listener).listeners);
                        }
                        else {
                            if (listener instanceof NoOp) {
                                continue;
                            }
                            this.listeners.add(listener);
                        }
                    }
                }
                
                public void onDiscovery(final String typeName) {
                    for (final Listener listener : this.listeners) {
                        listener.onDiscovery(typeName);
                    }
                }
                
                public void onTransformation(final TypeDescription typeDescription, final Plugin plugin) {
                    for (final Listener listener : this.listeners) {
                        listener.onTransformation(typeDescription, plugin);
                    }
                }
                
                public void onTransformation(final TypeDescription typeDescription, final List<Plugin> plugins) {
                    for (final Listener listener : this.listeners) {
                        listener.onTransformation(typeDescription, plugins);
                    }
                }
                
                public void onIgnored(final TypeDescription typeDescription, final Plugin plugin) {
                    for (final Listener listener : this.listeners) {
                        listener.onIgnored(typeDescription, plugin);
                    }
                }
                
                public void onIgnored(final TypeDescription typeDescription, final List<Plugin> plugins) {
                    for (final Listener listener : this.listeners) {
                        listener.onIgnored(typeDescription, plugins);
                    }
                }
                
                public void onError(final TypeDescription typeDescription, final Plugin plugin, final Throwable throwable) {
                    for (final Listener listener : this.listeners) {
                        listener.onError(typeDescription, plugin, throwable);
                    }
                }
                
                public void onError(final TypeDescription typeDescription, final List<Throwable> throwables) {
                    for (final Listener listener : this.listeners) {
                        listener.onError(typeDescription, throwables);
                    }
                }
                
                public void onError(final Map<TypeDescription, List<Throwable>> throwables) {
                    for (final Listener listener : this.listeners) {
                        listener.onError(throwables);
                    }
                }
                
                public void onError(final Plugin plugin, final Throwable throwable) {
                    for (final Listener listener : this.listeners) {
                        listener.onError(plugin, throwable);
                    }
                }
                
                public void onLiveInitializer(final TypeDescription typeDescription, final TypeDescription definingType) {
                    for (final Listener listener : this.listeners) {
                        listener.onLiveInitializer(typeDescription, definingType);
                    }
                }
                
                public void onComplete(final TypeDescription typeDescription) {
                    for (final Listener listener : this.listeners) {
                        listener.onComplete(typeDescription);
                    }
                }
                
                public void onUnresolved(final String typeName) {
                    for (final Listener listener : this.listeners) {
                        listener.onUnresolved(typeName);
                    }
                }
                
                public void onManifest(@MaybeNull final Manifest manifest) {
                    for (final Listener listener : this.listeners) {
                        listener.onManifest(manifest);
                    }
                }
                
                public void onResource(final String name) {
                    for (final Listener listener : this.listeners) {
                        listener.onResource(name);
                    }
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.listeners.equals(((Compound)o).listeners));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.listeners.hashCode();
                }
            }
        }
        
        public interface Source
        {
            Origin read() throws IOException;
            
            public interface Origin extends Iterable<Element>, Closeable
            {
                @AlwaysNull
                public static final Manifest NO_MANIFEST = null;
                
                @MaybeNull
                Manifest getManifest() throws IOException;
                
                ClassFileLocator toClassFileLocator(@MaybeNull final ClassFileVersion p0) throws IOException;
                
                public static class ForJarFile implements Origin
                {
                    private final JarFile file;
                    
                    public ForJarFile(final JarFile file) {
                        this.file = file;
                    }
                    
                    @MaybeNull
                    public Manifest getManifest() throws IOException {
                        return this.file.getManifest();
                    }
                    
                    public ClassFileLocator toClassFileLocator(@MaybeNull final ClassFileVersion classFileVersion) throws IOException {
                        return (classFileVersion == null) ? new ClassFileLocator.ForJarFile(this.file) : ClassFileLocator.ForJarFile.of(this.file, classFileVersion);
                    }
                    
                    public void close() throws IOException {
                        this.file.close();
                    }
                    
                    public Iterator<Element> iterator() {
                        return new JarFileIterator(this.file.entries());
                    }
                    
                    protected class JarFileIterator implements Iterator<Element>
                    {
                        private final Enumeration<JarEntry> enumeration;
                        
                        protected JarFileIterator(final Enumeration<JarEntry> enumeration) {
                            this.enumeration = enumeration;
                        }
                        
                        public boolean hasNext() {
                            return this.enumeration.hasMoreElements();
                        }
                        
                        public Element next() {
                            return new Element.ForJarEntry(ForJarFile.this.file, this.enumeration.nextElement());
                        }
                        
                        public void remove() {
                            throw new UnsupportedOperationException("remove");
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Filtering implements Origin
                {
                    private final Origin delegate;
                    private final ElementMatcher<Element> matcher;
                    private final boolean manifest;
                    
                    public Filtering(final Origin delegate, final ElementMatcher<Element> matcher) {
                        this(delegate, matcher, true);
                    }
                    
                    public Filtering(final Origin delegate, final ElementMatcher<Element> matcher, final boolean manifest) {
                        this.delegate = delegate;
                        this.matcher = matcher;
                        this.manifest = manifest;
                    }
                    
                    @MaybeNull
                    public Manifest getManifest() throws IOException {
                        return this.manifest ? this.delegate.getManifest() : Filtering.NO_MANIFEST;
                    }
                    
                    public ClassFileLocator toClassFileLocator(@MaybeNull final ClassFileVersion classFileVersion) throws IOException {
                        return this.delegate.toClassFileLocator(classFileVersion);
                    }
                    
                    public Iterator<Element> iterator() {
                        return new FilteringIterator((Iterator)this.delegate.iterator(), (ElementMatcher)this.matcher);
                    }
                    
                    public void close() throws IOException {
                        this.delegate.close();
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.manifest == ((Filtering)o).manifest && this.delegate.equals(((Filtering)o).delegate) && this.matcher.equals(((Filtering)o).matcher));
                    }
                    
                    @Override
                    public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.matcher.hashCode()) * 31 + (this.manifest ? 1 : 0);
                    }
                    
                    private static class FilteringIterator implements Iterator<Element>
                    {
                        private final Iterator<Element> iterator;
                        private final ElementMatcher<Element> matcher;
                        @MaybeNull
                        private Element current;
                        
                        private FilteringIterator(final Iterator<Element> iterator, final ElementMatcher<Element> matcher) {
                            this.iterator = iterator;
                            this.matcher = matcher;
                            while (iterator.hasNext()) {
                                final Element element = iterator.next();
                                if (matcher.matches(element)) {
                                    this.current = element;
                                    break;
                                }
                            }
                        }
                        
                        public boolean hasNext() {
                            return this.current != null;
                        }
                        
                        public Element next() {
                            if (this.current == null) {
                                throw new NoSuchElementException();
                            }
                            try {
                                return this.current;
                            }
                            finally {
                                this.current = null;
                                while (this.iterator.hasNext()) {
                                    final Element element = this.iterator.next();
                                    if (this.matcher.matches(element)) {
                                        this.current = element;
                                        break;
                                    }
                                }
                            }
                        }
                        
                        public void remove() {
                            this.iterator.remove();
                        }
                    }
                }
            }
            
            public enum Empty implements Source, Origin
            {
                INSTANCE;
                
                public Origin read() {
                    return this;
                }
                
                public ClassFileLocator toClassFileLocator(@MaybeNull final ClassFileVersion classFileVersion) {
                    return ClassFileLocator.NoOp.INSTANCE;
                }
                
                @MaybeNull
                public Manifest getManifest() {
                    return Empty.NO_MANIFEST;
                }
                
                public Iterator<Element> iterator() {
                    return Collections.emptySet().iterator();
                }
                
                public void close() {
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Compound implements Source
            {
                private final Collection<? extends Source> sources;
                
                public Compound(final Collection<? extends Source> sources) {
                    this.sources = sources;
                }
                
                public Source.Origin read() throws IOException {
                    if (this.sources.isEmpty()) {
                        return Empty.INSTANCE;
                    }
                    if (this.sources.size() == 1) {
                        return ((Source)this.sources.iterator().next()).read();
                    }
                    final List<Source.Origin> origins = new ArrayList<Source.Origin>(this.sources.size());
                    try {
                        for (final Source source : this.sources) {
                            origins.add(source.read());
                        }
                    }
                    catch (final IOException exception) {
                        for (final Source.Origin origin : origins) {
                            origin.close();
                        }
                        throw exception;
                    }
                    return new Origin(origins);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.sources.equals(((Compound)o).sources));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.sources.hashCode();
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class Origin implements Source.Origin
                {
                    private final List<Source.Origin> origins;
                    
                    protected Origin(final List<Source.Origin> origins) {
                        this.origins = origins;
                    }
                    
                    public Manifest getManifest() throws IOException {
                        for (final Source.Origin origin : this.origins) {
                            final Manifest manifest = origin.getManifest();
                            if (manifest != null) {
                                return manifest;
                            }
                        }
                        return Origin.NO_MANIFEST;
                    }
                    
                    public ClassFileLocator toClassFileLocator(@MaybeNull final ClassFileVersion classFileVersion) throws IOException {
                        final List<ClassFileLocator> classFileLocators = new ArrayList<ClassFileLocator>(this.origins.size());
                        for (final Source.Origin origin : this.origins) {
                            classFileLocators.add(origin.toClassFileLocator(classFileVersion));
                        }
                        return new ClassFileLocator.Compound(classFileLocators);
                    }
                    
                    public Iterator<Element> iterator() {
                        return new CompoundIterator(this.origins);
                    }
                    
                    public void close() throws IOException {
                        for (final Source.Origin origin : this.origins) {
                            origin.close();
                        }
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.origins.equals(((Origin)o).origins));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.origins.hashCode();
                    }
                    
                    protected static class CompoundIterator implements Iterator<Element>
                    {
                        @MaybeNull
                        private Iterator<? extends Element> current;
                        private final List<? extends Iterable<? extends Element>> backlog;
                        
                        protected CompoundIterator(final List<? extends Iterable<? extends Element>> iterables) {
                            this.backlog = iterables;
                            this.forward();
                        }
                        
                        public boolean hasNext() {
                            return this.current != null && this.current.hasNext();
                        }
                        
                        public Element next() {
                            try {
                                if (this.current != null) {
                                    return (Element)this.current.next();
                                }
                                throw new NoSuchElementException();
                            }
                            finally {
                                this.forward();
                            }
                        }
                        
                        private void forward() {
                            while ((this.current == null || !this.current.hasNext()) && !this.backlog.isEmpty()) {
                                this.current = ((Iterable)this.backlog.remove(0)).iterator();
                            }
                        }
                        
                        public void remove() {
                            throw new UnsupportedOperationException("remove");
                        }
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class InMemory implements Source, Origin
            {
                private final Map<String, byte[]> storage;
                
                public InMemory(final Map<String, byte[]> storage) {
                    this.storage = storage;
                }
                
                public static Source ofTypes(final Class<?>... type) {
                    return ofTypes(Arrays.asList(type));
                }
                
                public static Source ofTypes(final Collection<? extends Class<?>> types) {
                    return ofTypes(types, Collections.emptyMap());
                }
                
                public static Source ofTypes(final Collection<? extends Class<?>> types, final Map<ClassFileVersion, Collection<? extends Class<?>>> versionedTypes) {
                    final Map<ClassFileVersion, Map<TypeDescription, byte[]>> versionedBinaryRepresentations = new HashMap<ClassFileVersion, Map<TypeDescription, byte[]>>();
                    for (final Map.Entry<ClassFileVersion, Collection<? extends Class<?>>> entry : versionedTypes.entrySet()) {
                        final Map<TypeDescription, byte[]> binaryRepresentations = new HashMap<TypeDescription, byte[]>();
                        for (final Class<?> type : entry.getValue()) {
                            binaryRepresentations.put(TypeDescription.ForLoadedType.of(type), ClassFileLocator.ForClassLoader.read(type));
                        }
                        versionedBinaryRepresentations.put(entry.getKey(), binaryRepresentations);
                    }
                    final Map<TypeDescription, byte[]> binaryRepresentations2 = new HashMap<TypeDescription, byte[]>();
                    for (final Class<?> type2 : types) {
                        binaryRepresentations2.put(TypeDescription.ForLoadedType.of(type2), ClassFileLocator.ForClassLoader.read(type2));
                    }
                    return ofTypes(binaryRepresentations2, versionedBinaryRepresentations);
                }
                
                public static Source ofTypes(final Map<TypeDescription, byte[]> binaryRepresentations) {
                    return ofTypes(binaryRepresentations, Collections.emptyMap());
                }
                
                public static Source ofTypes(final Map<TypeDescription, byte[]> binaryRepresentations, final Map<ClassFileVersion, Map<TypeDescription, byte[]>> versionedBinaryRepresentations) {
                    final Map<String, byte[]> storage = new HashMap<String, byte[]>();
                    for (final Map.Entry<TypeDescription, byte[]> entry : binaryRepresentations.entrySet()) {
                        storage.put(entry.getKey().getInternalName() + ".class", entry.getValue());
                    }
                    for (final Map.Entry<ClassFileVersion, Map<TypeDescription, byte[]>> versioned : versionedBinaryRepresentations.entrySet()) {
                        for (final Map.Entry<TypeDescription, byte[]> entry2 : versioned.getValue().entrySet()) {
                            storage.put("META-INF/versions/" + versioned.getKey().getJavaVersion() + "/" + entry2.getKey().getInternalName() + ".class", entry2.getValue());
                        }
                    }
                    return new InMemory(storage);
                }
                
                public Origin read() {
                    return this;
                }
                
                public ClassFileLocator toClassFileLocator(@MaybeNull final ClassFileVersion classFileVersion) {
                    return ClassFileLocator.Simple.ofResources(this.storage);
                }
                
                @MaybeNull
                public Manifest getManifest() throws IOException {
                    final byte[] binaryRepresentation = this.storage.get("META-INF/MANIFEST.MF");
                    if (binaryRepresentation == null) {
                        return InMemory.NO_MANIFEST;
                    }
                    return new Manifest(new ByteArrayInputStream(binaryRepresentation));
                }
                
                public Iterator<Element> iterator() {
                    return new MapEntryIterator(this.storage.entrySet().iterator());
                }
                
                public void close() {
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.storage.equals(((InMemory)o).storage));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.storage.hashCode();
                }
                
                protected static class MapEntryIterator implements Iterator<Element>
                {
                    private final Iterator<Map.Entry<String, byte[]>> iterator;
                    
                    protected MapEntryIterator(final Iterator<Map.Entry<String, byte[]>> iterator) {
                        this.iterator = iterator;
                    }
                    
                    public boolean hasNext() {
                        return this.iterator.hasNext();
                    }
                    
                    public Element next() {
                        final Map.Entry<String, byte[]> entry = this.iterator.next();
                        return new Element.ForByteArray(entry.getKey(), entry.getValue());
                    }
                    
                    public void remove() {
                        throw new UnsupportedOperationException("remove");
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForFolder implements Source, Origin
            {
                private final File folder;
                
                public ForFolder(final File folder) {
                    this.folder = folder;
                }
                
                public Origin read() {
                    return this;
                }
                
                public ClassFileLocator toClassFileLocator(@MaybeNull final ClassFileVersion classFileVersion) throws IOException {
                    return (classFileVersion == null) ? new ClassFileLocator.ForFolder(this.folder) : ClassFileLocator.ForFolder.of(this.folder, classFileVersion);
                }
                
                @MaybeNull
                public Manifest getManifest() throws IOException {
                    final File file = new File(this.folder, "META-INF/MANIFEST.MF");
                    if (file.exists()) {
                        final InputStream inputStream = new FileInputStream(file);
                        try {
                            return new Manifest(inputStream);
                        }
                        finally {
                            inputStream.close();
                        }
                    }
                    return ForFolder.NO_MANIFEST;
                }
                
                public Iterator<Element> iterator() {
                    return new FolderIterator(this.folder);
                }
                
                public void close() {
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.folder.equals(((ForFolder)o).folder));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.folder.hashCode();
                }
                
                protected class FolderIterator implements Iterator<Element>
                {
                    private final List<File> files;
                    
                    protected FolderIterator(final File folder) {
                        this.files = new ArrayList<File>(Collections.singleton(folder));
                        do {
                            final File candidate = this.files.remove(this.files.size() - 1);
                            final File[] file = candidate.listFiles();
                            if (file != null) {
                                this.files.addAll(Arrays.asList(file));
                            }
                        } while (!this.files.isEmpty() && (this.files.get(this.files.size() - 1).isDirectory() || this.files.get(this.files.size() - 1).equals(new File(folder, "META-INF/MANIFEST.MF"))));
                    }
                    
                    public boolean hasNext() {
                        return !this.files.isEmpty();
                    }
                    
                    @SuppressFBWarnings(value = { "IT_NO_SUCH_ELEMENT" }, justification = "Exception is thrown by invoking removeFirst on an empty list.")
                    public Element next() {
                        try {
                            return new Element.ForFile(ForFolder.this.folder, this.files.remove(this.files.size() - 1));
                        }
                        finally {
                            while (!this.files.isEmpty() && (this.files.get(this.files.size() - 1).isDirectory() || this.files.get(this.files.size() - 1).equals(new File(ForFolder.this.folder, "META-INF/MANIFEST.MF")))) {
                                final File folder = this.files.remove(this.files.size() - 1);
                                final File[] file = folder.listFiles();
                                if (file != null) {
                                    this.files.addAll(Arrays.asList(file));
                                }
                            }
                        }
                    }
                    
                    public void remove() {
                        throw new UnsupportedOperationException("remove");
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForJarFile implements Source
            {
                private final File file;
                
                public ForJarFile(final File file) {
                    this.file = file;
                }
                
                public Origin read() throws IOException {
                    return new Origin.ForJarFile(new JarFile(this.file, false));
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.file.equals(((ForJarFile)o).file));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.file.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Filtering implements Source
            {
                private final Source delegate;
                private final ElementMatcher<Element> matcher;
                private final boolean manifest;
                
                public Filtering(final Source delegate, final ElementMatcher<Element> matcher) {
                    this(delegate, matcher, true);
                }
                
                public Filtering(final Source delegate, final ElementMatcher<Element> matcher, final boolean manifest) {
                    this.delegate = delegate;
                    this.matcher = matcher;
                    this.manifest = manifest;
                }
                
                public static Source dropMultiReleaseClassFilesAbove(final Source delegate, final ClassFileVersion classFileVersion) {
                    return new Filtering(delegate, new MultiReleaseVersionMatcher(classFileVersion), true);
                }
                
                public Origin read() throws IOException {
                    return new Origin.Filtering(this.delegate.read(), this.matcher, this.manifest);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.manifest == ((Filtering)o).manifest && this.delegate.equals(((Filtering)o).delegate) && this.matcher.equals(((Filtering)o).matcher));
                }
                
                @Override
                public int hashCode() {
                    return ((this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.matcher.hashCode()) * 31 + (this.manifest ? 1 : 0);
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class MultiReleaseVersionMatcher implements ElementMatcher<Element>
                {
                    private final ClassFileVersion classFileVersion;
                    
                    protected MultiReleaseVersionMatcher(final ClassFileVersion classFileVersion) {
                        this.classFileVersion = classFileVersion;
                    }
                    
                    public boolean matches(@MaybeNull final Element target) {
                        if (target == null) {
                            return true;
                        }
                        String name = target.getName();
                        if (name.startsWith("/")) {
                            name = name.substring(1);
                        }
                        if (name.startsWith("META-INF/versions/")) {
                            int version;
                            try {
                                version = Integer.parseInt(name.substring("META-INF/versions/".length(), name.indexOf(47, "META-INF/versions/".length())));
                            }
                            catch (final NumberFormatException ignored) {
                                return true;
                            }
                            return version <= this.classFileVersion.getJavaVersion();
                        }
                        return true;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.classFileVersion.equals(((MultiReleaseVersionMatcher)o).classFileVersion));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.classFileVersion.hashCode();
                    }
                }
            }
            
            public interface Element
            {
                String getName();
                
                InputStream getInputStream() throws IOException;
                
                @MaybeNull
                 <T> T resolveAs(final Class<T> p0);
                
                @HashCodeAndEqualsPlugin.Enhance
                @SuppressFBWarnings(value = { "EI_EXPOSE_REP2" }, justification = "The array is not modified by class contract.")
                public static class ForByteArray implements Element
                {
                    private final String name;
                    private final byte[] binaryRepresentation;
                    
                    public ForByteArray(final String name, final byte[] binaryRepresentation) {
                        this.name = name;
                        this.binaryRepresentation = binaryRepresentation;
                    }
                    
                    public String getName() {
                        return this.name;
                    }
                    
                    public InputStream getInputStream() {
                        return new ByteArrayInputStream(this.binaryRepresentation);
                    }
                    
                    @AlwaysNull
                    public <T> T resolveAs(final Class<T> type) {
                        return null;
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ForByteArray)o).name) && Arrays.equals(this.binaryRepresentation, ((ForByteArray)o).binaryRepresentation));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + Arrays.hashCode(this.binaryRepresentation);
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForFile implements Element
                {
                    private final File root;
                    private final File file;
                    
                    public ForFile(final File root, final File file) {
                        this.root = root;
                        this.file = file;
                    }
                    
                    public String getName() {
                        return this.root.getAbsoluteFile().toURI().relativize(this.file.getAbsoluteFile().toURI()).getPath();
                    }
                    
                    public InputStream getInputStream() throws IOException {
                        return new FileInputStream(this.file);
                    }
                    
                    @MaybeNull
                    public <T> T resolveAs(final Class<T> type) {
                        return (T)(File.class.isAssignableFrom(type) ? this.file : null);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.root.equals(((ForFile)o).root) && this.file.equals(((ForFile)o).file));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.root.hashCode()) * 31 + this.file.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class ForJarEntry implements Element
                {
                    private final JarFile file;
                    private final JarEntry entry;
                    
                    public ForJarEntry(final JarFile file, final JarEntry entry) {
                        this.file = file;
                        this.entry = entry;
                    }
                    
                    public String getName() {
                        return this.entry.getName();
                    }
                    
                    public InputStream getInputStream() throws IOException {
                        return this.file.getInputStream(this.entry);
                    }
                    
                    @MaybeNull
                    public <T> T resolveAs(final Class<T> type) {
                        return (T)(JarEntry.class.isAssignableFrom(type) ? this.entry : null);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.file.equals(((ForJarEntry)o).file) && this.entry.equals(((ForJarEntry)o).entry));
                    }
                    
                    @Override
                    public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.file.hashCode()) * 31 + this.entry.hashCode();
                    }
                }
            }
        }
        
        public interface Target
        {
            Sink write(@MaybeNull final Manifest p0) throws IOException;
            
            public enum Discarding implements Target, Sink
            {
                INSTANCE;
                
                public Sink write(@MaybeNull final Manifest manifest) {
                    return this;
                }
                
                public void store(final Map<TypeDescription, byte[]> binaryRepresentations) {
                }
                
                public void store(final ClassFileVersion classFileVersion, final Map<TypeDescription, byte[]> binaryRepresentations) throws IOException {
                }
                
                public void retain(final Source.Element element) {
                }
                
                public void close() {
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class InMemory implements Target, Sink
            {
                @HashCodeAndEqualsPlugin.Identity
                private final Map<String, byte[]> storage;
                
                public InMemory() {
                    this(new HashMap<String, byte[]>());
                }
                
                public InMemory(final Map<String, byte[]> storage) {
                    this.storage = storage;
                }
                
                public Sink write(@MaybeNull final Manifest manifest) throws IOException {
                    if (manifest != null) {
                        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                        try {
                            manifest.write(outputStream);
                        }
                        finally {
                            outputStream.close();
                        }
                        this.storage.put("META-INF/MANIFEST.MF", outputStream.toByteArray());
                    }
                    return this;
                }
                
                public void store(final Map<TypeDescription, byte[]> binaryRepresentations) {
                    for (final Map.Entry<TypeDescription, byte[]> entry : binaryRepresentations.entrySet()) {
                        this.storage.put(entry.getKey().getInternalName() + ".class", entry.getValue());
                    }
                }
                
                public void store(final ClassFileVersion classFileVersion, final Map<TypeDescription, byte[]> binaryRepresentations) throws IOException {
                    for (final Map.Entry<TypeDescription, byte[]> entry : binaryRepresentations.entrySet()) {
                        this.storage.put("META-INF/versions/" + classFileVersion.getJavaVersion() + "/" + entry.getKey().getInternalName() + ".class", entry.getValue());
                    }
                }
                
                public void retain(final Source.Element element) throws IOException {
                    final String name = element.getName();
                    if (!name.endsWith("/")) {
                        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                        try {
                            final InputStream inputStream = element.getInputStream();
                            try {
                                final byte[] buffer = new byte[1024];
                                int length;
                                while ((length = inputStream.read(buffer)) != -1) {
                                    outputStream.write(buffer, 0, length);
                                }
                            }
                            finally {
                                inputStream.close();
                            }
                        }
                        finally {
                            outputStream.close();
                        }
                        this.storage.put(element.getName(), outputStream.toByteArray());
                    }
                }
                
                public void close() {
                }
                
                public Map<String, byte[]> getStorage() {
                    return this.storage;
                }
                
                public Map<String, byte[]> toTypeMap() {
                    final Map<String, byte[]> binaryRepresentations = new HashMap<String, byte[]>();
                    for (final Map.Entry<String, byte[]> entry : this.storage.entrySet()) {
                        if (entry.getKey().endsWith(".class") && !entry.getKey().startsWith("META-INF/versions/")) {
                            binaryRepresentations.put(entry.getKey().substring(0, entry.getKey().length() - ".class".length()).replace('/', '.'), entry.getValue());
                        }
                    }
                    return binaryRepresentations;
                }
                
                public Map<String, byte[]> toTypeMap(final ClassFileVersion classFileVersion) {
                    final Map<String, byte[]> binaryRepresentations = new HashMap<String, byte[]>();
                    final Map<String, Integer> versions = new HashMap<String, Integer>();
                    for (final Map.Entry<String, byte[]> entry : this.storage.entrySet()) {
                        if (entry.getKey().endsWith(".class")) {
                            String suffix = null;
                            int version = 0;
                            Label_0216: {
                                if (entry.getKey().startsWith("META-INF/versions/")) {
                                    suffix = entry.getKey().substring(entry.getKey().indexOf(47, "META-INF/versions/".length()) + 1);
                                    try {
                                        final int candidate = Integer.parseInt(entry.getKey().substring("META-INF/versions/".length(), entry.getKey().indexOf(47, "META-INF/versions/".length())));
                                        if (candidate < 7 || candidate > classFileVersion.getJavaVersion()) {
                                            continue;
                                        }
                                        version = candidate;
                                        break Label_0216;
                                    }
                                    catch (final NumberFormatException ignored) {
                                        continue;
                                    }
                                }
                                suffix = entry.getKey();
                                version = 0;
                            }
                            final Integer current = versions.get(suffix);
                            if (current != null && current >= version) {
                                continue;
                            }
                            versions.put(suffix, version);
                            binaryRepresentations.put(suffix.substring(0, suffix.length() - ".class".length()).replace('/', '.'), entry.getValue());
                        }
                    }
                    return binaryRepresentations;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.storage == ((InMemory)o).storage);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + System.identityHashCode(this.storage);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForFolder implements Target, Sink
            {
                private final File folder;
                private final boolean link;
                
                public ForFolder(final File folder) {
                    this(folder, false);
                }
                
                public ForFolder(final File folder, final boolean link) {
                    this.folder = folder;
                    this.link = link;
                }
                
                private static void doStore(final File folder, final Map<TypeDescription, byte[]> binaryRepresentations) throws IOException {
                    for (final Map.Entry<TypeDescription, byte[]> entry : binaryRepresentations.entrySet()) {
                        final File target = new File(folder, entry.getKey().getInternalName() + ".class");
                        if (!target.getParentFile().isDirectory() && !target.getParentFile().mkdirs()) {
                            throw new IOException("Could not create directory: " + target.getParent());
                        }
                        final OutputStream outputStream = new FileOutputStream(target);
                        try {
                            outputStream.write(entry.getValue());
                        }
                        finally {
                            outputStream.close();
                        }
                    }
                }
                
                public Sink write(@MaybeNull final Manifest manifest) throws IOException {
                    if (manifest != null) {
                        final File target = new File(this.folder, "META-INF/MANIFEST.MF");
                        if (!target.getParentFile().isDirectory() && !target.getParentFile().mkdirs()) {
                            throw new IOException("Could not create directory: " + target.getParent());
                        }
                        final OutputStream outputStream = new FileOutputStream(target);
                        try {
                            manifest.write(outputStream);
                        }
                        finally {
                            outputStream.close();
                        }
                    }
                    return this;
                }
                
                public void store(final Map<TypeDescription, byte[]> binaryRepresentations) throws IOException {
                    doStore(this.folder, binaryRepresentations);
                }
                
                public void store(final ClassFileVersion classFileVersion, final Map<TypeDescription, byte[]> binaryRepresentations) throws IOException {
                    doStore(new File(this.folder, "META-INF/versions/" + classFileVersion.getJavaVersion()), binaryRepresentations);
                }
                
                public void retain(final Source.Element element) throws IOException {
                    final String name = element.getName();
                    if (!name.endsWith("/")) {
                        final File target = new File(this.folder, name);
                        final File resolved = element.resolveAs(File.class);
                        if (!target.getCanonicalPath().startsWith(this.folder.getCanonicalPath() + File.separatorChar)) {
                            throw new IllegalArgumentException(target + " is not a subdirectory of " + this.folder);
                        }
                        if (!target.getParentFile().isDirectory() && !target.getParentFile().mkdirs()) {
                            throw new IOException("Could not create directory: " + target.getParent());
                        }
                        if (resolved != null && !resolved.equals(target)) {
                            if (this.link) {
                                FileSystem.getInstance().link(resolved, target);
                            }
                            else {
                                FileSystem.getInstance().copy(resolved, target);
                            }
                        }
                        else if (!target.equals(resolved)) {
                            final InputStream inputStream = element.getInputStream();
                            try {
                                final OutputStream outputStream = new FileOutputStream(target);
                                try {
                                    final byte[] buffer = new byte[1024];
                                    int length;
                                    while ((length = inputStream.read(buffer)) != -1) {
                                        outputStream.write(buffer, 0, length);
                                    }
                                }
                                finally {
                                    outputStream.close();
                                }
                            }
                            finally {
                                inputStream.close();
                            }
                        }
                    }
                }
                
                public void close() {
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.link == ((ForFolder)o).link && this.folder.equals(((ForFolder)o).folder));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.folder.hashCode()) * 31 + (this.link ? 1 : 0);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForJarFile implements Target
            {
                private final File file;
                
                public ForJarFile(final File file) {
                    this.file = file;
                }
                
                public Sink write(@MaybeNull final Manifest manifest) throws IOException {
                    Sink.ForJarOutputStream forJarOutputStream;
                    if (manifest == null) {
                        final JarOutputStream outputStream;
                        forJarOutputStream = new Sink.ForJarOutputStream(outputStream);
                        outputStream = new JarOutputStream(new FileOutputStream(this.file));
                    }
                    else {
                        final JarOutputStream outputStream2;
                        forJarOutputStream = new Sink.ForJarOutputStream(outputStream2);
                        outputStream2 = new JarOutputStream(new FileOutputStream(this.file), manifest);
                    }
                    return forJarOutputStream;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.file.equals(((ForJarFile)o).file));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.file.hashCode();
                }
            }
            
            public interface Sink extends Closeable
            {
                void store(final Map<TypeDescription, byte[]> p0) throws IOException;
                
                void store(final ClassFileVersion p0, final Map<TypeDescription, byte[]> p1) throws IOException;
                
                void retain(final Source.Element p0) throws IOException;
                
                public static class ForJarOutputStream implements Sink
                {
                    private final JarOutputStream outputStream;
                    
                    public ForJarOutputStream(final JarOutputStream outputStream) {
                        this.outputStream = outputStream;
                    }
                    
                    public void store(final Map<TypeDescription, byte[]> binaryRepresentations) throws IOException {
                        for (final Map.Entry<TypeDescription, byte[]> entry : binaryRepresentations.entrySet()) {
                            this.outputStream.putNextEntry(new JarEntry(entry.getKey().getInternalName() + ".class"));
                            this.outputStream.write(entry.getValue());
                            this.outputStream.closeEntry();
                        }
                    }
                    
                    public void store(final ClassFileVersion classFileVersion, final Map<TypeDescription, byte[]> binaryRepresentations) throws IOException {
                        for (final Map.Entry<TypeDescription, byte[]> entry : binaryRepresentations.entrySet()) {
                            this.outputStream.putNextEntry(new JarEntry("META-INF/versions/" + classFileVersion.getJavaVersion() + "/" + entry.getKey().getInternalName() + ".class"));
                            this.outputStream.write(entry.getValue());
                            this.outputStream.closeEntry();
                        }
                    }
                    
                    public void retain(final Source.Element element) throws IOException {
                        final JarEntry entry = element.resolveAs(JarEntry.class);
                        this.outputStream.putNextEntry((entry == null) ? new JarEntry(element.getName()) : entry);
                        final InputStream inputStream = element.getInputStream();
                        try {
                            final byte[] buffer = new byte[1024];
                            int length;
                            while ((length = inputStream.read(buffer)) != -1) {
                                this.outputStream.write(buffer, 0, length);
                            }
                        }
                        finally {
                            inputStream.close();
                        }
                        this.outputStream.closeEntry();
                    }
                    
                    public void close() throws IOException {
                        this.outputStream.close();
                    }
                }
            }
        }
        
        public interface Dispatcher extends Closeable
        {
            void accept(final Callable<? extends Callable<? extends Materializable>> p0, final boolean p1) throws IOException;
            
            void complete() throws IOException;
            
            public static class ForSerialTransformation implements Dispatcher
            {
                private final Target.Sink sink;
                private final List<TypeDescription> transformed;
                private final Map<TypeDescription, List<Throwable>> failed;
                private final List<String> unresolved;
                private final List<Callable<? extends Materializable>> preprocessings;
                
                protected ForSerialTransformation(final Target.Sink sink, final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) {
                    this.sink = sink;
                    this.transformed = transformed;
                    this.failed = failed;
                    this.unresolved = unresolved;
                    this.preprocessings = new ArrayList<Callable<? extends Materializable>>();
                }
                
                public void accept(final Callable<? extends Callable<? extends Materializable>> work, final boolean eager) throws IOException {
                    try {
                        final Callable<? extends Materializable> preprocessed = (Callable<? extends Materializable>)work.call();
                        if (eager) {
                            ((Materializable)preprocessed.call()).materialize(this.sink, this.transformed, this.failed, this.unresolved);
                        }
                        else {
                            this.preprocessings.add(preprocessed);
                        }
                    }
                    catch (final Exception exception) {
                        if (exception instanceof IOException) {
                            throw (IOException)exception;
                        }
                        if (exception instanceof RuntimeException) {
                            throw (RuntimeException)exception;
                        }
                        throw new IllegalStateException(exception);
                    }
                }
                
                public void complete() throws IOException {
                    for (final Callable<? extends Materializable> preprocessing : this.preprocessings) {
                        if (Thread.interrupted()) {
                            Thread.currentThread().interrupt();
                            throw new IllegalStateException("Interrupted during plugin engine completion");
                        }
                        try {
                            ((Materializable)preprocessing.call()).materialize(this.sink, this.transformed, this.failed, this.unresolved);
                        }
                        catch (final Exception exception) {
                            if (exception instanceof IOException) {
                                throw (IOException)exception;
                            }
                            if (exception instanceof RuntimeException) {
                                throw (RuntimeException)exception;
                            }
                            throw new IllegalStateException(exception);
                        }
                    }
                }
                
                public void close() {
                }
                
                public enum Factory implements Dispatcher.Factory
                {
                    INSTANCE;
                    
                    public Dispatcher make(final Target.Sink sink, final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) {
                        return new ForSerialTransformation(sink, transformed, failed, unresolved);
                    }
                }
            }
            
            public static class ForParallelTransformation implements Dispatcher
            {
                private final Target.Sink sink;
                private final List<TypeDescription> transformed;
                private final Map<TypeDescription, List<Throwable>> failed;
                private final List<String> unresolved;
                private final CompletionService<Callable<Materializable>> preprocessings;
                private final CompletionService<Materializable> materializers;
                private int deferred;
                private final Set<Future<?>> futures;
                
                protected ForParallelTransformation(final Executor executor, final Target.Sink sink, final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) {
                    this.sink = sink;
                    this.transformed = transformed;
                    this.failed = failed;
                    this.unresolved = unresolved;
                    this.preprocessings = new ExecutorCompletionService<Callable<Materializable>>(executor);
                    this.materializers = new ExecutorCompletionService<Materializable>(executor);
                    this.futures = new HashSet<Future<?>>();
                }
                
                public void accept(final Callable<? extends Callable<? extends Materializable>> work, final boolean eager) {
                    if (eager) {
                        this.futures.add(this.materializers.submit((Callable<?>)new EagerWork(work)));
                    }
                    else {
                        ++this.deferred;
                        this.futures.add(this.preprocessings.submit((Callable<Callable<Materializable>>)work));
                    }
                }
                
                public void complete() throws IOException {
                    try {
                        final List<Callable<Materializable>> preprocessings = new ArrayList<Callable<Materializable>>(this.deferred);
                        while (this.deferred-- > 0) {
                            final Future<Callable<Materializable>> future = this.preprocessings.take();
                            this.futures.remove(future);
                            preprocessings.add(future.get());
                        }
                        for (final Callable<Materializable> preprocessing : preprocessings) {
                            this.futures.add(this.materializers.submit(preprocessing));
                        }
                        while (!this.futures.isEmpty()) {
                            final Future<Materializable> future2 = this.materializers.take();
                            this.futures.remove(future2);
                            future2.get().materialize(this.sink, this.transformed, this.failed, this.unresolved);
                        }
                    }
                    catch (final InterruptedException exception) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException(exception);
                    }
                    catch (final ExecutionException exception2) {
                        final Throwable cause = exception2.getCause();
                        if (cause instanceof IOException) {
                            throw (IOException)cause;
                        }
                        if (cause instanceof RuntimeException) {
                            throw (RuntimeException)cause;
                        }
                        if (cause instanceof Error) {
                            throw (Error)cause;
                        }
                        throw new IllegalStateException(cause);
                    }
                }
                
                public void close() {
                    for (final Future<?> future : this.futures) {
                        future.cancel(true);
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class WithThrowawayExecutorService extends ForParallelTransformation
                {
                    private final ExecutorService executorService;
                    
                    protected WithThrowawayExecutorService(final ExecutorService executorService, final Target.Sink sink, final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) {
                        super(executorService, sink, transformed, failed, unresolved);
                        this.executorService = executorService;
                    }
                    
                    @Override
                    public void close() {
                        try {
                            super.close();
                        }
                        finally {
                            this.executorService.shutdown();
                        }
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.executorService.equals(((WithThrowawayExecutorService)o).executorService));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.executorService.hashCode();
                    }
                    
                    @HashCodeAndEqualsPlugin.Enhance
                    public static class Factory implements Dispatcher.Factory
                    {
                        private final int threads;
                        
                        public Factory(final int threads) {
                            this.threads = threads;
                        }
                        
                        public Dispatcher make(final Target.Sink sink, final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) {
                            return new WithThrowawayExecutorService(Executors.newFixedThreadPool(this.threads), sink, transformed, failed, unresolved);
                        }
                        
                        @Override
                        public boolean equals(@MaybeNull final Object o) {
                            return this == o || (o != null && this.getClass() == o.getClass() && this.threads == ((Factory)o).threads);
                        }
                        
                        @Override
                        public int hashCode() {
                            return this.getClass().hashCode() * 31 + this.threads;
                        }
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                public static class Factory implements Dispatcher.Factory
                {
                    private final Executor executor;
                    
                    public Factory(final Executor executor) {
                        this.executor = executor;
                    }
                    
                    public Dispatcher make(final Target.Sink sink, final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) {
                        return new ForParallelTransformation(this.executor, sink, transformed, failed, unresolved);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.executor.equals(((Factory)o).executor));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.executor.hashCode();
                    }
                }
                
                @HashCodeAndEqualsPlugin.Enhance
                protected static class EagerWork implements Callable<Materializable>
                {
                    private final Callable<? extends Callable<? extends Materializable>> work;
                    
                    protected EagerWork(final Callable<? extends Callable<? extends Materializable>> work) {
                        this.work = work;
                    }
                    
                    public Materializable call() throws Exception {
                        return ((Callable)this.work.call()).call();
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object o) {
                        return this == o || (o != null && this.getClass() == o.getClass() && this.work.equals(((EagerWork)o).work));
                    }
                    
                    @Override
                    public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.work.hashCode();
                    }
                }
            }
            
            public interface Materializable
            {
                void materialize(final Target.Sink p0, final List<TypeDescription> p1, final Map<TypeDescription, List<Throwable>> p2, final List<String> p3) throws IOException;
                
                public static class ForTransformedElement implements Materializable
                {
                    @MaybeNull
                    private final ClassFileVersion classFileVersion;
                    private final DynamicType dynamicType;
                    
                    protected ForTransformedElement(@MaybeNull final ClassFileVersion classFileVersion, final DynamicType dynamicType) {
                        this.classFileVersion = classFileVersion;
                        this.dynamicType = dynamicType;
                    }
                    
                    public void materialize(final Target.Sink sink, final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) throws IOException {
                        if (this.classFileVersion == null) {
                            sink.store(this.dynamicType.getAllTypes());
                        }
                        else {
                            sink.store(this.classFileVersion, this.dynamicType.getAllTypes());
                        }
                        transformed.add(this.dynamicType.getTypeDescription());
                    }
                }
                
                public static class ForRetainedElement implements Materializable
                {
                    private final Source.Element element;
                    
                    protected ForRetainedElement(final Source.Element element) {
                        this.element = element;
                    }
                    
                    public void materialize(final Target.Sink sink, final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) throws IOException {
                        sink.retain(this.element);
                    }
                }
                
                public static class ForFailedElement implements Materializable
                {
                    private final Source.Element element;
                    private final TypeDescription typeDescription;
                    private final List<Throwable> errored;
                    
                    protected ForFailedElement(final Source.Element element, final TypeDescription typeDescription, final List<Throwable> errored) {
                        this.element = element;
                        this.typeDescription = typeDescription;
                        this.errored = errored;
                    }
                    
                    public void materialize(final Target.Sink sink, final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) throws IOException {
                        sink.retain(this.element);
                        failed.put(this.typeDescription, this.errored);
                    }
                }
                
                public static class ForUnresolvedElement implements Materializable
                {
                    private final Source.Element element;
                    private final String typeName;
                    
                    protected ForUnresolvedElement(final Source.Element element, final String typeName) {
                        this.element = element;
                        this.typeName = typeName;
                    }
                    
                    public void materialize(final Target.Sink sink, final List<TypeDescription> transformed, final Map<TypeDescription, List<Throwable>> failed, final List<String> unresolved) throws IOException {
                        sink.retain(this.element);
                        unresolved.add(this.typeName);
                    }
                }
            }
            
            public interface Factory
            {
                Dispatcher make(final Target.Sink p0, final List<TypeDescription> p1, final Map<TypeDescription, List<Throwable>> p2, final List<String> p3);
            }
        }
        
        public interface TypeStrategy
        {
            DynamicType.Builder<?> builder(final ByteBuddy p0, final TypeDescription p1, final ClassFileLocator p2);
            
            public enum Default implements TypeStrategy
            {
                REDEFINE {
                    public DynamicType.Builder<?> builder(final ByteBuddy byteBuddy, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
                        return byteBuddy.redefine(typeDescription, classFileLocator);
                    }
                }, 
                REBASE {
                    public DynamicType.Builder<?> builder(final ByteBuddy byteBuddy, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
                        return byteBuddy.rebase(typeDescription, classFileLocator);
                    }
                }, 
                DECORATE {
                    public DynamicType.Builder<?> builder(final ByteBuddy byteBuddy, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
                        return byteBuddy.decorate(typeDescription, classFileLocator);
                    }
                };
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForEntryPoint implements TypeStrategy
            {
                private final EntryPoint entryPoint;
                private final MethodNameTransformer methodNameTransformer;
                
                public ForEntryPoint(final EntryPoint entryPoint, final MethodNameTransformer methodNameTransformer) {
                    this.entryPoint = entryPoint;
                    this.methodNameTransformer = methodNameTransformer;
                }
                
                public DynamicType.Builder<?> builder(final ByteBuddy byteBuddy, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
                    return this.entryPoint.transform(typeDescription, byteBuddy, classFileLocator, this.methodNameTransformer);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.entryPoint.equals(((ForEntryPoint)o).entryPoint) && this.methodNameTransformer.equals(((ForEntryPoint)o).methodNameTransformer));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.entryPoint.hashCode()) * 31 + this.methodNameTransformer.hashCode();
                }
            }
        }
        
        public interface PoolStrategy
        {
            TypePool typePool(final ClassFileLocator p0);
            
            public enum Default implements PoolStrategy
            {
                FAST(TypePool.Default.ReaderMode.FAST), 
                EXTENDED(TypePool.Default.ReaderMode.EXTENDED);
                
                private final TypePool.Default.ReaderMode readerMode;
                
                private Default(final TypePool.Default.ReaderMode readerMode) {
                    this.readerMode = readerMode;
                }
                
                public TypePool typePool(final ClassFileLocator classFileLocator) {
                    return new TypePool.Default.WithLazyResolution(new TypePool.CacheProvider.Simple(), classFileLocator, this.readerMode, TypePool.ClassLoading.ofPlatformLoader());
                }
            }
            
            public enum Eager implements PoolStrategy
            {
                FAST(TypePool.Default.ReaderMode.FAST), 
                EXTENDED(TypePool.Default.ReaderMode.EXTENDED);
                
                private final TypePool.Default.ReaderMode readerMode;
                
                private Eager(final TypePool.Default.ReaderMode readerMode) {
                    this.readerMode = readerMode;
                }
                
                public TypePool typePool(final ClassFileLocator classFileLocator) {
                    return new TypePool.Default(new TypePool.CacheProvider.Simple(), classFileLocator, this.readerMode, TypePool.ClassLoading.ofPlatformLoader());
                }
            }
        }
    }
    
    public interface WithPreprocessor extends Plugin
    {
        void onPreprocess(final TypeDescription p0, final ClassFileLocator p1);
    }
    
    public interface WithInitialization extends Plugin
    {
        Map<TypeDescription, byte[]> initialize(final ClassFileLocator p0);
    }
}
