// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.dispatcher;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;
import java.lang.reflect.Array;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.util.Iterator;
import java.io.FileOutputStream;
import java.io.File;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassWriter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege.GetSystemPropertyAction;
import java.lang.reflect.Constructor;
import java.util.Map;
import java.lang.reflect.Modifier;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.MethodComparator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.GraalImageCode;
import java.util.HashMap;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.lang.reflect.InvocationTargetException;
import java.security.Permission;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.Invoker;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.security.PrivilegedAction;

@HashCodeAndEqualsPlugin.Enhance
public class JavaDispatcher<T> implements PrivilegedAction<T>
{
    public static final String GENERATE_PROPERTY = "ru.elementcraft.commons.__libraries__.net.bytebuddy.generate";
    private static final boolean GENERATE;
    private static final DynamicClassLoader.Resolver RESOLVER;
    private static final Invoker INVOKER;
    private final Class<T> proxy;
    @MaybeNull
    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
    private final ClassLoader classLoader;
    private final boolean generate;
    private static final boolean ACCESS_CONTROLLER;
    
    protected JavaDispatcher(final Class<T> proxy, @MaybeNull final ClassLoader classLoader, final boolean generate) {
        this.proxy = proxy;
        this.classLoader = classLoader;
        this.generate = generate;
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (JavaDispatcher.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    public static <T> PrivilegedAction<T> of(final Class<T> type) {
        return of(type, null);
    }
    
    protected static <T> PrivilegedAction<T> of(final Class<T> type, @MaybeNull final ClassLoader classLoader) {
        return of(type, classLoader, JavaDispatcher.GENERATE);
    }
    
    protected static <T> PrivilegedAction<T> of(final Class<T> type, @MaybeNull final ClassLoader classLoader, final boolean generate) {
        if (!type.isInterface()) {
            throw new IllegalArgumentException("Expected an interface instead of " + type);
        }
        if (!type.isAnnotationPresent(Proxied.class)) {
            throw new IllegalArgumentException("Expected " + type.getName() + " to be annotated with " + Proxied.class.getName());
        }
        if (type.getAnnotation(Proxied.class).value().startsWith("java.security.")) {
            throw new IllegalArgumentException("Classes related to Java security cannot be proxied: " + type.getName());
        }
        return new JavaDispatcher<T>(type, classLoader, generate);
    }
    
    public T run() {
        try {
            final Object securityManager = System.class.getMethod("getSecurityManager", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
            if (securityManager != null) {
                Class.forName("java.lang.SecurityManager").getMethod("checkPermission", Permission.class).invoke(securityManager, new RuntimePermission("ru.elementcraft.commons.__libraries__.net.bytebuddy.createJavaDispatcher"));
            }
        }
        catch (final NoSuchMethodException ex) {}
        catch (final ClassNotFoundException ex2) {}
        catch (final InvocationTargetException exception) {
            final Throwable cause = exception.getTargetException();
            if (cause instanceof RuntimeException) {
                throw (RuntimeException)cause;
            }
            throw new IllegalStateException("Failed to assert access rights using security manager", cause);
        }
        catch (final IllegalAccessException exception2) {
            throw new IllegalStateException("Failed to access security manager", exception2);
        }
        final Map<Method, Dispatcher> dispatchers = this.generate ? new LinkedHashMap<Method, Dispatcher>() : new HashMap<Method, Dispatcher>();
        final boolean defaults = this.proxy.isAnnotationPresent(Defaults.class);
        final String name = this.proxy.getAnnotation(Proxied.class).value();
        Class<?> target;
        try {
            target = Class.forName(name, false, this.classLoader);
        }
        catch (final ClassNotFoundException exception3) {
            for (final Method method : this.generate ? GraalImageCode.getCurrent().sorted(this.proxy.getMethods(), MethodComparator.INSTANCE) : this.proxy.getMethods()) {
                if (method.getDeclaringClass() != Object.class) {
                    if (method.isAnnotationPresent(Instance.class)) {
                        if (method.getParameterTypes().length != 1 || method.getParameterTypes()[0].isPrimitive() || method.getParameterTypes()[0].isArray()) {
                            throw new IllegalStateException("Instance check requires a single regular-typed argument: " + method);
                        }
                        if (method.getReturnType() != Boolean.TYPE) {
                            throw new IllegalStateException("Instance check requires a boolean return type: " + method);
                        }
                        dispatchers.put(method, Dispatcher.ForDefaultValue.BOOLEAN);
                    }
                    else {
                        final Map<Method, Dispatcher> map = dispatchers;
                        final Method method2 = method;
                        Dispatcher of;
                        if (defaults || method.isAnnotationPresent(Defaults.class)) {
                            of = Dispatcher.ForDefaultValue.of(method.getReturnType());
                        }
                        else {
                            final StringBuilder sb;
                            of = new Dispatcher.ForUnresolvedMethod(sb.append("Type not available on current VM: ").append(exception3.getMessage()).toString());
                            sb = new StringBuilder();
                        }
                        map.put(method2, of);
                    }
                }
            }
            if (this.generate) {
                return (T)DynamicClassLoader.proxy(this.proxy, dispatchers);
            }
            return (T)Proxy.newProxyInstance(this.proxy.getClassLoader(), new Class[] { this.proxy }, new ProxiedInvocationHandler(name, dispatchers));
        }
        boolean generate = this.generate;
        for (final Method method : generate ? GraalImageCode.getCurrent().sorted(this.proxy.getMethods(), MethodComparator.INSTANCE) : this.proxy.getMethods()) {
            if (method.getDeclaringClass() != Object.class) {
                if (method.isAnnotationPresent(Instance.class)) {
                    if (method.getParameterTypes().length != 1 || !method.getParameterTypes()[0].isAssignableFrom(target)) {
                        throw new IllegalStateException("Instance check requires a single regular-typed argument: " + method);
                    }
                    if (method.getReturnType() != Boolean.TYPE) {
                        throw new IllegalStateException("Instance check requires a boolean return type: " + method);
                    }
                    dispatchers.put(method, new Dispatcher.ForInstanceCheck(target));
                }
                else if (method.isAnnotationPresent(Container.class)) {
                    if (method.getParameterTypes().length != 1 || method.getParameterTypes()[0] != Integer.TYPE) {
                        throw new IllegalStateException("Container creation requires a single int-typed argument: " + method);
                    }
                    if (!method.getReturnType().isArray() || !method.getReturnType().getComponentType().isAssignableFrom(target)) {
                        throw new IllegalStateException("Container creation requires an assignable array as return value: " + method);
                    }
                    dispatchers.put(method, new Dispatcher.ForContainerCreation(target));
                }
                else {
                    if (target.getName().equals("java.lang.invoke.MethodHandles") && method.getName().equals("lookup")) {
                        throw new UnsupportedOperationException("Cannot resolve Byte Buddy lookup via dispatcher");
                    }
                    try {
                        Class<?>[] parameterType = method.getParameterTypes();
                        int offset;
                        if (method.isAnnotationPresent(IsStatic.class) || method.isAnnotationPresent(IsConstructor.class)) {
                            offset = 0;
                        }
                        else {
                            offset = 1;
                            if (parameterType.length == 0) {
                                throw new IllegalStateException("Expected self type: " + method);
                            }
                            if (!parameterType[0].isAssignableFrom(target)) {
                                throw new IllegalStateException("Cannot assign self type: " + target + " on " + method);
                            }
                            final Class<?>[] adjusted = new Class[parameterType.length - 1];
                            System.arraycopy(parameterType, 1, adjusted, 0, adjusted.length);
                            parameterType = adjusted;
                        }
                        final Annotation[][] parameterAnnotation = method.getParameterAnnotations();
                        for (int index = 0; index < parameterType.length; ++index) {
                            final Annotation[] array3 = parameterAnnotation[index + offset];
                            final int length3 = array3.length;
                            int k = 0;
                            while (k < length3) {
                                final Annotation annotation = array3[k];
                                if (annotation instanceof Proxied) {
                                    int arity = 0;
                                    while (parameterType[index].isArray()) {
                                        ++arity;
                                        parameterType[index] = parameterType[index].getComponentType();
                                    }
                                    if (arity > 0) {
                                        if (parameterType[index].isPrimitive()) {
                                            throw new IllegalStateException("Primitive values are not supposed to be proxied: " + index + " of " + method);
                                        }
                                        if (!parameterType[index].isAssignableFrom(Class.forName(((Proxied)annotation).value(), false, this.classLoader))) {
                                            throw new IllegalStateException("Cannot resolve to component type: " + ((Proxied)annotation).value() + " at " + index + " of " + method);
                                        }
                                        final StringBuilder stringBuilder = new StringBuilder();
                                        while (arity-- > 0) {
                                            stringBuilder.append('[');
                                        }
                                        parameterType[index] = Class.forName(stringBuilder.append('L').append(((Proxied)annotation).value()).append(';').toString(), false, this.classLoader);
                                        break;
                                    }
                                    else {
                                        final Class<?> resolved = Class.forName(((Proxied)annotation).value(), false, this.classLoader);
                                        if (!parameterType[index].isAssignableFrom(resolved)) {
                                            throw new IllegalStateException("Cannot resolve to type: " + resolved.getName() + " at " + index + " of " + method);
                                        }
                                        parameterType[index] = resolved;
                                        break;
                                    }
                                }
                                else {
                                    ++k;
                                }
                            }
                        }
                        if (method.isAnnotationPresent(IsConstructor.class)) {
                            final Constructor<?> resolved2 = target.getConstructor(parameterType);
                            if (!method.getReturnType().isAssignableFrom(target)) {
                                throw new IllegalStateException("Cannot assign " + resolved2.getDeclaringClass().getName() + " to " + method);
                            }
                            if ((resolved2.getModifiers() & 0x1) == 0x0 || (target.getModifiers() & 0x1) == 0x0) {
                                resolved2.setAccessible(true);
                                generate = false;
                            }
                            dispatchers.put(method, new Dispatcher.ForConstructor(resolved2));
                        }
                        else {
                            final Proxied proxied = method.getAnnotation(Proxied.class);
                            final Method resolved3 = target.getMethod((proxied == null) ? method.getName() : proxied.value(), parameterType);
                            if (!method.getReturnType().isAssignableFrom(resolved3.getReturnType())) {
                                throw new IllegalStateException("Cannot assign " + resolved3.getReturnType().getName() + " to " + method);
                            }
                            for (final Class<?> type : resolved3.getExceptionTypes()) {
                                Label_1829: {
                                    if (!RuntimeException.class.isAssignableFrom(type)) {
                                        if (!Error.class.isAssignableFrom(type)) {
                                            for (final Class<?> exception4 : method.getExceptionTypes()) {
                                                if (exception4.isAssignableFrom(type)) {
                                                    break Label_1829;
                                                }
                                            }
                                            throw new IllegalStateException("Resolved method for " + method + " throws undeclared checked exception " + type.getName());
                                        }
                                    }
                                }
                            }
                            if ((resolved3.getModifiers() & 0x1) == 0x0 || (resolved3.getDeclaringClass().getModifiers() & 0x1) == 0x0) {
                                resolved3.setAccessible(true);
                                generate = false;
                            }
                            if (Modifier.isStatic(resolved3.getModifiers())) {
                                if (!method.isAnnotationPresent(IsStatic.class)) {
                                    throw new IllegalStateException("Resolved method for " + method + " was expected to be static: " + resolved3);
                                }
                                dispatchers.put(method, new Dispatcher.ForStaticMethod(resolved3));
                            }
                            else {
                                if (method.isAnnotationPresent(IsStatic.class)) {
                                    throw new IllegalStateException("Resolved method for " + method + " was expected to be virtual: " + resolved3);
                                }
                                dispatchers.put(method, new Dispatcher.ForNonStaticMethod(resolved3));
                            }
                        }
                    }
                    catch (final ClassNotFoundException exception5) {
                        final Map<Method, Dispatcher> map2 = dispatchers;
                        final Method method3 = method;
                        Dispatcher of2;
                        if (defaults || method.isAnnotationPresent(Defaults.class)) {
                            of2 = Dispatcher.ForDefaultValue.of(method.getReturnType());
                        }
                        else {
                            final StringBuilder sb2;
                            of2 = new Dispatcher.ForUnresolvedMethod(sb2.append("Class not available on current VM: ").append(exception5.getMessage()).toString());
                            sb2 = new StringBuilder();
                        }
                        map2.put(method3, of2);
                    }
                    catch (final NoSuchMethodException exception6) {
                        final Map<Method, Dispatcher> map3 = dispatchers;
                        final Method method4 = method;
                        Dispatcher of3;
                        if (defaults || method.isAnnotationPresent(Defaults.class)) {
                            of3 = Dispatcher.ForDefaultValue.of(method.getReturnType());
                        }
                        else {
                            final StringBuilder sb3;
                            of3 = new Dispatcher.ForUnresolvedMethod(sb3.append("Method not available on current VM: ").append(exception6.getMessage()).toString());
                            sb3 = new StringBuilder();
                        }
                        map3.put(method4, of3);
                    }
                    catch (final Throwable throwable) {
                        dispatchers.put(method, new Dispatcher.ForUnresolvedMethod("Unexpected error: " + throwable.getMessage()));
                    }
                }
            }
        }
        if (generate) {
            return (T)DynamicClassLoader.proxy(this.proxy, dispatchers);
        }
        return (T)Proxy.newProxyInstance(this.proxy.getClassLoader(), new Class[] { this.proxy }, new ProxiedInvocationHandler(target.getName(), dispatchers));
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
        GENERATE = Boolean.parseBoolean(doPrivileged((PrivilegedAction<String>)new GetSystemPropertyAction("ru.elementcraft.commons.__libraries__.net.bytebuddy.generate")));
        RESOLVER = doPrivileged((PrivilegedAction<DynamicClassLoader.Resolver>)DynamicClassLoader.Resolver.CreationAction.INSTANCE);
        INVOKER = doPrivileged((PrivilegedAction<Invoker>)new InvokerCreationAction());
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
        if (this.generate != ((JavaDispatcher)o).generate) {
            return false;
        }
        if (!this.proxy.equals(((JavaDispatcher)o).proxy)) {
            return false;
        }
        final ClassLoader classLoader = this.classLoader;
        final ClassLoader classLoader2 = ((JavaDispatcher)o).classLoader;
        final ClassLoader classLoader4;
        final ClassLoader classLoader3 = classLoader4 = classLoader;
        if (classLoader2 != null) {
            if (classLoader4 != null) {
                if (!classLoader3.equals(classLoader2)) {
                    return false;
                }
                return true;
            }
        }
        else if (classLoader4 == null) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        final int n = (this.getClass().hashCode() * 31 + this.proxy.hashCode()) * 31;
        final ClassLoader classLoader = this.classLoader;
        if (classLoader != null) {
            final int n2 = n + classLoader.hashCode();
        }
        return n * 31 + (this.generate ? 1 : 0);
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    private static class InvokerCreationAction implements PrivilegedAction<Invoker>
    {
        public Invoker run() {
            return DynamicClassLoader.invoker();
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
    private static class DirectInvoker implements Invoker
    {
        public Object newInstance(final Constructor<?> constructor, final Object[] argument) throws InstantiationException, IllegalAccessException, InvocationTargetException {
            return constructor.newInstance(argument);
        }
        
        public Object invoke(final Method method, @MaybeNull final Object instance, @MaybeNull final Object[] argument) throws IllegalAccessException, InvocationTargetException {
            return method.invoke(instance, argument);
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
    protected static class ProxiedInvocationHandler implements InvocationHandler
    {
        private static final Object[] NO_ARGUMENTS;
        private final String name;
        private final Map<Method, Dispatcher> targets;
        
        protected ProxiedInvocationHandler(final String name, final Map<Method, Dispatcher> targets) {
            this.name = name;
            this.targets = targets;
        }
        
        @MaybeNull
        public Object invoke(final Object proxy, final Method method, @MaybeNull final Object[] argument) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                if (method.getName().equals("hashCode")) {
                    return this.hashCode();
                }
                if (method.getName().equals("equals")) {
                    return argument[0] != null && Proxy.isProxyClass(argument[0].getClass()) && Proxy.getInvocationHandler(argument[0]).equals(this);
                }
                if (method.getName().equals("toString")) {
                    return "Call proxy for " + this.name;
                }
                throw new IllegalStateException("Unexpected object method: " + method);
            }
            else {
                final Dispatcher dispatcher = this.targets.get(method);
                try {
                    try {
                        if (dispatcher == null) {
                            throw new IllegalStateException("No proxy target found for " + method);
                        }
                        return dispatcher.invoke((argument == null) ? ProxiedInvocationHandler.NO_ARGUMENTS : argument);
                    }
                    catch (final InvocationTargetException exception) {
                        throw exception.getTargetException();
                    }
                }
                catch (final RuntimeException exception2) {
                    throw exception2;
                }
                catch (final Error error) {
                    throw error;
                }
                catch (final Throwable throwable) {
                    for (final Class<?> type : method.getExceptionTypes()) {
                        if (type.isInstance(throwable)) {
                            throw throwable;
                        }
                    }
                    throw new IllegalStateException("Failed to invoke proxy for " + method, throwable);
                }
            }
        }
        
        static {
            NO_ARGUMENTS = new Object[0];
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ProxiedInvocationHandler)o).name) && this.targets.equals(((ProxiedInvocationHandler)o).targets));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.targets.hashCode();
        }
    }
    
    protected static class DynamicClassLoader extends ClassLoader
    {
        @MaybeNull
        private static final String DUMP_FOLDER;
        private static final Class<?>[] NO_PARAMETER;
        private static final Object[] NO_ARGUMENT;
        
        protected DynamicClassLoader(final Class<?> target) {
            super(target.getClassLoader());
            JavaDispatcher.RESOLVER.accept(this, target);
        }
        
        @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION", "DP_CREATE_CLASSLOADER_INSIDE_DO_PRIVILEGED" }, justification = "Expected internal invocation.")
        protected static Object proxy(final Class<?> proxy, final Map<Method, Dispatcher> dispatchers) {
            final ClassWriter classWriter = new ClassWriter(0);
            classWriter.visit(ClassFileVersion.JAVA_V5.getMinorMajorVersion(), 1, Type.getInternalName(proxy) + "$Proxy", null, Type.getInternalName(Object.class), new String[] { Type.getInternalName(proxy) });
            for (final Map.Entry<Method, Dispatcher> entry : dispatchers.entrySet()) {
                final Class<?>[] exceptionType = entry.getKey().getExceptionTypes();
                final String[] exceptionTypeName = new String[exceptionType.length];
                for (int index = 0; index < exceptionType.length; ++index) {
                    exceptionTypeName[index] = Type.getInternalName(exceptionType[index]);
                }
                final MethodVisitor methodVisitor = classWriter.visitMethod(1, entry.getKey().getName(), Type.getMethodDescriptor(entry.getKey()), null, exceptionTypeName);
                methodVisitor.visitCode();
                int offset = ((entry.getKey().getModifiers() & 0x8) == 0x0) ? 1 : 0;
                for (final Class<?> type : entry.getKey().getParameterTypes()) {
                    offset += Type.getType(type).getSize();
                }
                methodVisitor.visitMaxs(entry.getValue().apply(methodVisitor, entry.getKey()), offset);
                methodVisitor.visitEnd();
            }
            final MethodVisitor methodVisitor2 = classWriter.visitMethod(1, "<init>", Type.getMethodDescriptor(Type.VOID_TYPE, new Type[0]), null, null);
            methodVisitor2.visitCode();
            methodVisitor2.visitVarInsn(25, 0);
            methodVisitor2.visitMethodInsn(183, Type.getInternalName(Object.class), "<init>", Type.getMethodDescriptor(Type.VOID_TYPE, new Type[0]), false);
            methodVisitor2.visitInsn(177);
            methodVisitor2.visitMaxs(1, 1);
            methodVisitor2.visitEnd();
            classWriter.visitEnd();
            final byte[] binaryRepresentation = classWriter.toByteArray();
            if (DynamicClassLoader.DUMP_FOLDER != null) {
                try {
                    final OutputStream outputStream = new FileOutputStream(new File(DynamicClassLoader.DUMP_FOLDER, proxy.getName() + "$Proxy.class"));
                    try {
                        outputStream.write(binaryRepresentation);
                    }
                    finally {
                        outputStream.close();
                    }
                }
                catch (final Throwable t) {}
            }
            try {
                return new DynamicClassLoader(proxy).defineClass(proxy.getName() + "$Proxy", binaryRepresentation, 0, binaryRepresentation.length, JavaDispatcher.class.getProtectionDomain()).getConstructor(DynamicClassLoader.NO_PARAMETER).newInstance(DynamicClassLoader.NO_ARGUMENT);
            }
            catch (final Exception exception) {
                throw new IllegalStateException("Failed to create proxy for " + proxy.getName(), exception);
            }
        }
        
        @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION", "DP_CREATE_CLASSLOADER_INSIDE_DO_PRIVILEGED" }, justification = "Expected internal invocation.")
        protected static Invoker invoker() {
            final ClassWriter classWriter = new ClassWriter(0);
            classWriter.visit(ClassFileVersion.JAVA_V5.getMinorMajorVersion(), 1, Type.getInternalName(Invoker.class) + "$Dispatcher", null, Type.getInternalName(Object.class), new String[] { Type.getInternalName(Invoker.class) });
            for (final Method method : GraalImageCode.getCurrent().sorted(Invoker.class.getMethods(), MethodComparator.INSTANCE)) {
                final Class<?>[] exceptionType = method.getExceptionTypes();
                final String[] exceptionTypeName = new String[exceptionType.length];
                for (int index = 0; index < exceptionType.length; ++index) {
                    exceptionTypeName[index] = Type.getInternalName(exceptionType[index]);
                }
                final MethodVisitor methodVisitor = classWriter.visitMethod(1, method.getName(), Type.getMethodDescriptor(method), null, exceptionTypeName);
                methodVisitor.visitCode();
                int offset = 1;
                final Type[] parameter = new Type[method.getParameterTypes().length - 1];
                for (int index2 = 0; index2 < method.getParameterTypes().length; ++index2) {
                    final Type type = Type.getType(method.getParameterTypes()[index2]);
                    if (index2 > 0) {
                        parameter[index2 - 1] = type;
                    }
                    methodVisitor.visitVarInsn(type.getOpcode(21), offset);
                    offset += type.getSize();
                }
                methodVisitor.visitMethodInsn(182, Type.getInternalName(method.getParameterTypes()[0]), method.getName(), Type.getMethodDescriptor(Type.getReturnType(method), parameter), false);
                methodVisitor.visitInsn(Type.getReturnType(method).getOpcode(172));
                methodVisitor.visitMaxs(Math.max(offset - 1, Type.getReturnType(method).getSize()), offset);
                methodVisitor.visitEnd();
            }
            final MethodVisitor methodVisitor2 = classWriter.visitMethod(1, "<init>", Type.getMethodDescriptor(Type.VOID_TYPE, new Type[0]), null, null);
            methodVisitor2.visitCode();
            methodVisitor2.visitVarInsn(25, 0);
            methodVisitor2.visitMethodInsn(183, Type.getInternalName(Object.class), "<init>", Type.getMethodDescriptor(Type.VOID_TYPE, new Type[0]), false);
            methodVisitor2.visitInsn(177);
            methodVisitor2.visitMaxs(1, 1);
            methodVisitor2.visitEnd();
            classWriter.visitEnd();
            final byte[] binaryRepresentation = classWriter.toByteArray();
            try {
                final String dumpFolder = System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.dump");
                if (dumpFolder != null) {
                    final OutputStream outputStream = new FileOutputStream(new File(dumpFolder, Invoker.class.getName() + "$Dispatcher.class"));
                    try {
                        outputStream.write(binaryRepresentation);
                    }
                    finally {
                        outputStream.close();
                    }
                }
            }
            catch (final Throwable t) {}
            try {
                return (Invoker)new DynamicClassLoader(Invoker.class).defineClass(Invoker.class.getName() + "$Dispatcher", binaryRepresentation, 0, binaryRepresentation.length, JavaDispatcher.class.getProtectionDomain()).getConstructor(DynamicClassLoader.NO_PARAMETER).newInstance(DynamicClassLoader.NO_ARGUMENT);
            }
            catch (final UnsupportedOperationException ignored) {
                return new DirectInvoker();
            }
            catch (final Exception exception) {
                throw new IllegalStateException("Failed to create invoker for " + Invoker.class.getName(), exception);
            }
        }
        
        static {
            NO_PARAMETER = new Class[0];
            NO_ARGUMENT = new Object[0];
            String dumpFolder;
            try {
                dumpFolder = (String)doPrivileged((PrivilegedAction<Object>)new GetSystemPropertyAction("ru.elementcraft.commons.__libraries__.net.bytebuddy.dump"));
            }
            catch (final Throwable ignored) {
                dumpFolder = null;
            }
            DUMP_FOLDER = dumpFolder;
        }
        
        protected interface Resolver
        {
            void accept(@MaybeNull final ClassLoader p0, final Class<?> p1);
            
            public enum CreationAction implements PrivilegedAction<Resolver>
            {
                INSTANCE;
                
                @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should not be rethrown but trigger a fallback.")
                public Resolver run() {
                    try {
                        final Class<?> module = Class.forName("java.lang.Module", false, null);
                        return new ForModuleSystem(Class.class.getMethod("getModule", (Class<?>[])new Class[0]), module.getMethod("isExported", String.class), module.getMethod("addExports", String.class, module), ClassLoader.class.getMethod("getUnnamedModule", (Class<?>[])new Class[0]));
                    }
                    catch (final Exception ignored) {
                        return NoOp.INSTANCE;
                    }
                }
            }
            
            public enum NoOp implements Resolver
            {
                INSTANCE;
                
                public void accept(@MaybeNull final ClassLoader classLoader, final Class<?> target) {
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForModuleSystem implements Resolver
            {
                private final Method getModule;
                private final Method isExported;
                private final Method addExports;
                private final Method getUnnamedModule;
                
                protected ForModuleSystem(final Method getModule, final Method isExported, final Method addExports, final Method getUnnamedModule) {
                    this.getModule = getModule;
                    this.isExported = isExported;
                    this.addExports = addExports;
                    this.getUnnamedModule = getUnnamedModule;
                }
                
                @SuppressFBWarnings(value = { "REC_CATCH_EXCEPTION" }, justification = "Exception should always be wrapped for clarity.")
                public void accept(@MaybeNull final ClassLoader classLoader, final Class<?> target) {
                    final Package location = target.getPackage();
                    if (location != null) {
                        try {
                            final Object module = this.getModule.invoke(target, new Object[0]);
                            if (!(boolean)this.isExported.invoke(module, location.getName())) {
                                this.addExports.invoke(module, location.getName(), this.getUnnamedModule.invoke(classLoader, new Object[0]));
                            }
                        }
                        catch (final Exception exception) {
                            throw new IllegalStateException("Failed to adjust module graph for dispatcher", exception);
                        }
                    }
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.getModule.equals(((ForModuleSystem)o).getModule) && this.isExported.equals(((ForModuleSystem)o).isExported) && this.addExports.equals(((ForModuleSystem)o).addExports) && this.getUnnamedModule.equals(((ForModuleSystem)o).getUnnamedModule));
                }
                
                @Override
                public int hashCode() {
                    return (((this.getClass().hashCode() * 31 + this.getModule.hashCode()) * 31 + this.isExported.hashCode()) * 31 + this.addExports.hashCode()) * 31 + this.getUnnamedModule.hashCode();
                }
            }
        }
    }
    
    protected interface Dispatcher
    {
        @MaybeNull
        Object invoke(final Object[] p0) throws Throwable;
        
        int apply(final MethodVisitor p0, final Method p1);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForInstanceCheck implements Dispatcher
        {
            private final Class<?> target;
            
            protected ForInstanceCheck(final Class<?> target) {
                this.target = target;
            }
            
            public Object invoke(final Object[] argument) {
                return this.target.isInstance(argument[0]);
            }
            
            public int apply(final MethodVisitor methodVisitor, final Method method) {
                methodVisitor.visitVarInsn(25, 1);
                methodVisitor.visitTypeInsn(193, Type.getInternalName(this.target));
                methodVisitor.visitInsn(172);
                return 1;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((ForInstanceCheck)o).target));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.target.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForContainerCreation implements Dispatcher
        {
            private final Class<?> target;
            
            protected ForContainerCreation(final Class<?> target) {
                this.target = target;
            }
            
            public Object invoke(final Object[] argument) {
                return Array.newInstance(this.target, (int)argument[0]);
            }
            
            public int apply(final MethodVisitor methodVisitor, final Method method) {
                methodVisitor.visitVarInsn(21, 1);
                methodVisitor.visitTypeInsn(189, Type.getInternalName(this.target));
                methodVisitor.visitInsn(176);
                return 1;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((ForContainerCreation)o).target));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.target.hashCode();
            }
        }
        
        public enum ForDefaultValue implements Dispatcher
        {
            VOID((Object)null, 0, 177, 0), 
            BOOLEAN((Object)false, 3, 172, 1), 
            BOOLEAN_REVERSE((Object)true, 4, 172, 1), 
            BYTE((Object)0, 3, 172, 1), 
            SHORT((Object)0, 3, 172, 1), 
            CHARACTER((Object)'\0', 3, 172, 1), 
            INTEGER((Object)0, 3, 172, 1), 
            LONG((Object)0L, 9, 173, 2), 
            FLOAT((Object)0.0f, 11, 174, 1), 
            DOUBLE((Object)0.0, 14, 175, 2), 
            REFERENCE((Object)null, 1, 176, 1);
            
            @MaybeNull
            private final Object value;
            private final int load;
            private final int returned;
            private final int size;
            
            private ForDefaultValue(final Object value, final int load, final int returned, final int size) {
                this.value = value;
                this.load = load;
                this.returned = returned;
                this.size = size;
            }
            
            protected static Dispatcher of(final Class<?> type) {
                if (type == Void.TYPE) {
                    return ForDefaultValue.VOID;
                }
                if (type == Boolean.TYPE) {
                    return ForDefaultValue.BOOLEAN;
                }
                if (type == Byte.TYPE) {
                    return ForDefaultValue.BYTE;
                }
                if (type == Short.TYPE) {
                    return ForDefaultValue.SHORT;
                }
                if (type == Character.TYPE) {
                    return ForDefaultValue.CHARACTER;
                }
                if (type == Integer.TYPE) {
                    return ForDefaultValue.INTEGER;
                }
                if (type == Long.TYPE) {
                    return ForDefaultValue.LONG;
                }
                if (type == Float.TYPE) {
                    return ForDefaultValue.FLOAT;
                }
                if (type == Double.TYPE) {
                    return ForDefaultValue.DOUBLE;
                }
                if (!type.isArray()) {
                    return ForDefaultValue.REFERENCE;
                }
                if (type.getComponentType() == Boolean.TYPE) {
                    return OfPrimitiveArray.BOOLEAN;
                }
                if (type.getComponentType() == Byte.TYPE) {
                    return OfPrimitiveArray.BYTE;
                }
                if (type.getComponentType() == Short.TYPE) {
                    return OfPrimitiveArray.SHORT;
                }
                if (type.getComponentType() == Character.TYPE) {
                    return OfPrimitiveArray.CHARACTER;
                }
                if (type.getComponentType() == Integer.TYPE) {
                    return OfPrimitiveArray.INTEGER;
                }
                if (type.getComponentType() == Long.TYPE) {
                    return OfPrimitiveArray.LONG;
                }
                if (type.getComponentType() == Float.TYPE) {
                    return OfPrimitiveArray.FLOAT;
                }
                if (type.getComponentType() == Double.TYPE) {
                    return OfPrimitiveArray.DOUBLE;
                }
                return OfNonPrimitiveArray.of(type.getComponentType());
            }
            
            @MaybeNull
            public Object invoke(final Object[] argument) {
                return this.value;
            }
            
            public int apply(final MethodVisitor methodVisitor, final Method method) {
                if (this.load != 0) {
                    methodVisitor.visitInsn(this.load);
                }
                methodVisitor.visitInsn(this.returned);
                return this.size;
            }
            
            protected enum OfPrimitiveArray implements Dispatcher
            {
                BOOLEAN((Object)new boolean[0], 4), 
                BYTE((Object)new byte[0], 8), 
                SHORT((Object)new short[0], 9), 
                CHARACTER((Object)new char[0], 5), 
                INTEGER((Object)new int[0], 10), 
                LONG((Object)new long[0], 11), 
                FLOAT((Object)new float[0], 6), 
                DOUBLE((Object)new double[0], 7);
                
                private final Object value;
                private final int operand;
                
                private OfPrimitiveArray(final Object value, final int operand) {
                    this.value = value;
                    this.operand = operand;
                }
                
                public Object invoke(final Object[] argument) {
                    return this.value;
                }
                
                public int apply(final MethodVisitor methodVisitor, final Method method) {
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitIntInsn(188, this.operand);
                    methodVisitor.visitInsn(176);
                    return 1;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            protected static class OfNonPrimitiveArray implements Dispatcher
            {
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
                private final Object value;
                private final Class<?> componentType;
                
                protected OfNonPrimitiveArray(final Object value, final Class<?> componentType) {
                    this.value = value;
                    this.componentType = componentType;
                }
                
                protected static Dispatcher of(final Class<?> componentType) {
                    return new OfNonPrimitiveArray(Array.newInstance(componentType, 0), componentType);
                }
                
                public Object invoke(final Object[] argument) {
                    return this.value;
                }
                
                public int apply(final MethodVisitor methodVisitor, final Method method) {
                    methodVisitor.visitInsn(3);
                    methodVisitor.visitTypeInsn(189, Type.getInternalName(this.componentType));
                    methodVisitor.visitInsn(176);
                    return 1;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.componentType.equals(((OfNonPrimitiveArray)o).componentType));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.componentType.hashCode();
                }
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForConstructor implements Dispatcher
        {
            private final Constructor<?> constructor;
            
            protected ForConstructor(final Constructor<?> constructor) {
                this.constructor = constructor;
            }
            
            public Object invoke(final Object[] argument) throws Throwable {
                return JavaDispatcher.INVOKER.newInstance(this.constructor, argument);
            }
            
            public int apply(final MethodVisitor methodVisitor, final Method method) {
                final Class<?>[] source = method.getParameterTypes();
                final Class<?>[] target = this.constructor.getParameterTypes();
                methodVisitor.visitTypeInsn(187, Type.getInternalName(this.constructor.getDeclaringClass()));
                methodVisitor.visitInsn(89);
                int offset = 1;
                for (int index = 0; index < source.length; ++index) {
                    final Type type = Type.getType(source[index]);
                    methodVisitor.visitVarInsn(type.getOpcode(21), offset);
                    if (source[index] != target[index]) {
                        methodVisitor.visitTypeInsn(192, Type.getInternalName(target[index]));
                    }
                    offset += type.getSize();
                }
                methodVisitor.visitMethodInsn(183, Type.getInternalName(this.constructor.getDeclaringClass()), "<init>", Type.getConstructorDescriptor(this.constructor), false);
                methodVisitor.visitInsn(176);
                return offset + 1;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.constructor.equals(((ForConstructor)o).constructor));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.constructor.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForStaticMethod implements Dispatcher
        {
            private final Method method;
            
            protected ForStaticMethod(final Method method) {
                this.method = method;
            }
            
            @MaybeNull
            public Object invoke(final Object[] argument) throws Throwable {
                return JavaDispatcher.INVOKER.invoke(this.method, null, argument);
            }
            
            public int apply(final MethodVisitor methodVisitor, final Method method) {
                final Class<?>[] source = method.getParameterTypes();
                final Class<?>[] target = this.method.getParameterTypes();
                int offset = 1;
                for (int index = 0; index < source.length; ++index) {
                    final Type type = Type.getType(source[index]);
                    methodVisitor.visitVarInsn(type.getOpcode(21), offset);
                    if (source[index] != target[index]) {
                        methodVisitor.visitTypeInsn(192, Type.getInternalName(target[index]));
                    }
                    offset += type.getSize();
                }
                methodVisitor.visitMethodInsn(184, Type.getInternalName(this.method.getDeclaringClass()), this.method.getName(), Type.getMethodDescriptor(this.method), this.method.getDeclaringClass().isInterface());
                methodVisitor.visitInsn(Type.getReturnType(this.method).getOpcode(172));
                return Math.max(offset - 1, Type.getReturnType(this.method).getSize());
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.method.equals(((ForStaticMethod)o).method));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.method.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForNonStaticMethod implements Dispatcher
        {
            private static final Object[] NO_ARGUMENTS;
            private final Method method;
            
            protected ForNonStaticMethod(final Method method) {
                this.method = method;
            }
            
            public Object invoke(final Object[] argument) throws Throwable {
                Object[] reduced;
                if (argument.length == 1) {
                    reduced = ForNonStaticMethod.NO_ARGUMENTS;
                }
                else {
                    reduced = new Object[argument.length - 1];
                    System.arraycopy(argument, 1, reduced, 0, reduced.length);
                }
                return JavaDispatcher.INVOKER.invoke(this.method, argument[0], reduced);
            }
            
            public int apply(final MethodVisitor methodVisitor, final Method method) {
                final Class<?>[] source = method.getParameterTypes();
                final Class<?>[] target = this.method.getParameterTypes();
                int offset = 1;
                for (int index = 0; index < source.length; ++index) {
                    final Type type = Type.getType(source[index]);
                    methodVisitor.visitVarInsn(type.getOpcode(21), offset);
                    if (source[index] != ((index == 0) ? this.method.getDeclaringClass() : target[index - 1])) {
                        methodVisitor.visitTypeInsn(192, Type.getInternalName((index == 0) ? this.method.getDeclaringClass() : target[index - 1]));
                    }
                    offset += type.getSize();
                }
                methodVisitor.visitMethodInsn(this.method.getDeclaringClass().isInterface() ? 185 : 182, Type.getInternalName(this.method.getDeclaringClass()), this.method.getName(), Type.getMethodDescriptor(this.method), this.method.getDeclaringClass().isInterface());
                methodVisitor.visitInsn(Type.getReturnType(this.method).getOpcode(172));
                return Math.max(offset - 1, Type.getReturnType(this.method).getSize());
            }
            
            static {
                NO_ARGUMENTS = new Object[0];
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.method.equals(((ForNonStaticMethod)o).method));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.method.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForUnresolvedMethod implements Dispatcher
        {
            private final String message;
            
            protected ForUnresolvedMethod(final String message) {
                this.message = message;
            }
            
            public Object invoke(final Object[] argument) throws Throwable {
                throw new IllegalStateException("Could not invoke proxy: " + this.message);
            }
            
            public int apply(final MethodVisitor methodVisitor, final Method method) {
                methodVisitor.visitTypeInsn(187, Type.getInternalName(IllegalStateException.class));
                methodVisitor.visitInsn(89);
                methodVisitor.visitLdcInsn(this.message);
                methodVisitor.visitMethodInsn(183, Type.getInternalName(IllegalStateException.class), "<init>", Type.getMethodDescriptor(Type.VOID_TYPE, Type.getType(String.class)), false);
                methodVisitor.visitInsn(191);
                return 3;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.message.equals(((ForUnresolvedMethod)o).message));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.message.hashCode();
            }
        }
    }
    
    @Documented
    @Target({ ElementType.TYPE, ElementType.METHOD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Defaults {
    }
    
    @Documented
    @Target({ ElementType.METHOD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Container {
    }
    
    @Documented
    @Target({ ElementType.METHOD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Instance {
    }
    
    @Documented
    @Target({ ElementType.METHOD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface IsConstructor {
    }
    
    @Documented
    @Target({ ElementType.METHOD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface IsStatic {
    }
    
    @Documented
    @Target({ ElementType.TYPE, ElementType.METHOD, ElementType.PARAMETER })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Proxied {
        String value();
    }
}
