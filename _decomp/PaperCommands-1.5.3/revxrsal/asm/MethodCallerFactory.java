// 
// Decompiled by Procyon v0.6.0
// 

package revxrsal.asm;

import java.util.Arrays;
import org.jetbrains.annotations.Nullable;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Parameter;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.commons.GeneratorAdapter;
import org.objectweb.asm.ClassWriter;
import revxrsal.asm.define.Definer;
import java.lang.reflect.Modifier;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.objectweb.asm.commons.Method;
import org.objectweb.asm.Type;
import java.util.concurrent.atomic.AtomicInteger;

final class MethodCallerFactory
{
    private static final AtomicInteger IDS;
    private static final Type OBJECT_TYPE;
    private static final String OBJECT;
    private static final String[] INTERFACES;
    private static final Method CONSTRUCTOR;
    private static final Method INVOKE;
    private static final List<String> STRIPPED_CLASS_NAMES;
    
    private MethodCallerFactory() {
    }
    
    public static MethodCaller createFor(@NotNull final java.lang.reflect.Method method) {
        return createFor(method, method.getDeclaringClass().getClassLoader());
    }
    
    public static MethodCaller createFor(@NotNull final java.lang.reflect.Method method, @NotNull final ClassLoader loader) {
        Objects.requireNonNull(method, "method cannot be null!");
        Objects.requireNonNull(loader, "class loader cannot be null!");
        final boolean isStatic = Modifier.isStatic(method.getModifiers());
        if (Modifier.isPrivate(method.getModifiers()) || (Definer.isPackagePrivate(method) && !Definer.supportsPackagePrivate())) {
            return getReflectionCaller(method, isStatic);
        }
        final ClassWriter writer = new ClassWriter(2);
        final String internalClassName = getCallerName(method);
        final String className = internalClassName.replace('/', '.');
        final Type declaringClass = Type.getType(method.getDeclaringClass());
        writer.visit(52, 17, internalClassName, null, MethodCallerFactory.OBJECT, MethodCallerFactory.INTERFACES);
        GeneratorAdapter gen = new GeneratorAdapter(1, MethodCallerFactory.CONSTRUCTOR, null, null, writer);
        gen.loadThis();
        gen.invokeConstructor(MethodCallerFactory.OBJECT_TYPE, MethodCallerFactory.CONSTRUCTOR);
        gen.returnValue();
        gen.endMethod();
        gen = new GeneratorAdapter(1, MethodCallerFactory.INVOKE, null, null, writer);
        if (!isStatic) {
            gen.loadArg(0);
            gen.checkCast(declaringClass);
        }
        int index = 0;
        for (final Parameter parameter : method.getParameters()) {
            gen.loadArg(1);
            gen.push(index++);
            gen.arrayLoad(MethodCallerFactory.OBJECT_TYPE);
            if (parameter.getType().isPrimitive()) {
                gen.unbox(Type.getType(parameter.getType()));
            }
            else {
                gen.checkCast(Type.getType(parameter.getType()));
            }
        }
        if (isStatic) {
            gen.invokeStatic(declaringClass, Method.getMethod(method));
        }
        else {
            gen.invokeVirtual(declaringClass, Method.getMethod(method));
        }
        if (method.getReturnType() == Void.TYPE) {
            gen.push((String)null);
        }
        else if (method.getReturnType().isPrimitive()) {
            gen.box(Type.getType(method.getReturnType()));
        }
        gen.returnValue();
        gen.endMethod();
        writer.visitEnd();
        final byte[] bytes = writer.toByteArray();
        try {
            final MethodCaller caller = (MethodCaller)Definer.defineClass(loader, className, bytes).asSubclass(MethodCaller.class).newInstance();
            final int paramCount = method.getParameterCount();
            return wrap(isStatic, paramCount, className, caller);
        }
        catch (final InstantiationException | IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }
    
    @NotNull
    private static MethodCaller getReflectionCaller(final java.lang.reflect.Method method, final boolean isStatic) {
        try {
            method.setAccessible(true);
            final MethodHandle handle = MethodHandles.lookup().unreflect(method);
            return wrap(isStatic, method.getParameterCount(), null, (instance, arguments) -> {
                try {
                    final ArrayList<Object> argumentsList = new ArrayList<Object>();
                    if (!isStatic) {
                        argumentsList.add(instance);
                    }
                    Collections.addAll(argumentsList, arguments);
                    return handle.invokeWithArguments(argumentsList);
                }
                catch (final InvocationTargetException e2) {
                    sneakyThrow(e2.getCause());
                    return null;
                }
                catch (final Throwable e3) {
                    sneakyThrow(e3);
                    return null;
                }
            });
        }
        catch (final Exception e) {
            sneakyThrow(e);
            return null;
        }
    }
    
    private static MethodCaller wrap(final boolean isStatic, final int paramCount, final String className, final MethodCaller caller) {
        return (instance, arguments) -> {
            try {
                if (instance == null && !isStatic) {
                    throw new IllegalStateException("This method is not static, and no instance was provided!");
                }
                else if (arguments.length != paramCount) {
                    throw new IllegalStateException("Invalid argument type: " + arguments.length + ". Expected " + paramCount);
                }
                else {
                    return caller.call(instance, arguments);
                }
            }
            catch (final Throwable throwable) {
                sanitizeStackTrace(className, throwable);
                sneakyThrow(throwable);
                return null;
            }
        };
    }
    
    private static void sanitizeStackTrace(@Nullable final String className, @NotNull final Throwable throwable) {
        if (throwable.getCause() != null) {
            sanitizeStackTrace(className, throwable.getCause());
        }
        final List<StackTraceElement> trace = new ArrayList<StackTraceElement>();
        Collections.addAll(trace, throwable.getStackTrace());
        trace.removeIf(element -> element.getClassName().equals(className) || MethodCallerFactory.STRIPPED_CLASS_NAMES.contains(element.getClassName()));
        throwable.setStackTrace(trace.toArray(new StackTraceElement[0]));
    }
    
    private static <E extends Throwable> void sneakyThrow(final Throwable e) throws E, Throwable {
        throw e;
    }
    
    @NotNull
    private static String getCallerName(@NotNull final java.lang.reflect.Method method) {
        return (method.getDeclaringClass().getName() + "MethodCaller" + MethodCallerFactory.IDS.getAndIncrement()).replace('.', '/');
    }
    
    static {
        IDS = new AtomicInteger();
        OBJECT_TYPE = Type.getType(Object.class);
        OBJECT = MethodCallerFactory.OBJECT_TYPE.getInternalName();
        INTERFACES = new String[] { Type.getInternalName(MethodCaller.class) };
        CONSTRUCTOR = new Method("<init>", "()V");
        INVOKE = new Method("call", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;");
        STRIPPED_CLASS_NAMES = Arrays.asList(MethodCallerFactory.class.getName(), MethodCaller.class.getName());
    }
}
