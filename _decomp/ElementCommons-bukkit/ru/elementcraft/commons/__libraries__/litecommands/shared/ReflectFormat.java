// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.shared;

import java.lang.annotation.Annotation;
import java.lang.reflect.Parameter;
import java.lang.reflect.Modifier;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.panda_std.function.ThrowingSupplier;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;

public final class ReflectFormat
{
    private static final String METHOD = "%s#%s";
    private static final String METHOD_WITH_PARAM = "%s#%s(%s)";
    private static final String METHOD_WITH_ALL = "%s %s %s(%s)";
    
    private ReflectFormat() {
    }
    
    public static String singleClass(final Class<?> clazz) {
        return clazz.getSimpleName();
    }
    
    public static String docksShortExecutable(final Executable executable) {
        return String.format("%s#%s", singleClass(executable.getDeclaringClass()), executable.getName());
    }
    
    public static String docsExecutable(final Executable executable) {
        return String.format("%s#%s(%s)", singleClass(executable.getDeclaringClass()), (executable instanceof Constructor) ? executable.getDeclaringClass().getSimpleName() : executable.getName(), parameters(executable));
    }
    
    public static String method(final Method method) {
        return String.format("%s %s %s(%s)", modifier(method), singleClass(method.getReturnType()), method.getName(), parameters(method));
    }
    
    public static String method(final ThrowingSupplier<Method, ReflectiveOperationException> supplier) {
        try {
            return method(supplier.get());
        }
        catch (final ReflectiveOperationException argumentException) {
            throw new IllegalArgumentException(argumentException);
        }
    }
    
    public static String parameters(final Executable executable) {
        return Arrays.stream(executable.getParameters()).map(param -> {
            final String annotations = Arrays.stream(param.getAnnotations()).map(annotation -> "@" + annotation.annotationType().getSimpleName()).collect((Collector<? super Object, ?, String>)Collectors.joining(" "));
            final String type = param.getType().getSimpleName();
            final String name = param.getName();
            String s;
            if (annotations.isEmpty()) {
                s = type + " " + name;
            }
            else {
                s = annotations + " " + type + " " + name;
            }
            return s;
        }).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
    }
    
    public static String modifier(final Method method) {
        return Modifier.toString(method.getModifiers());
    }
}
