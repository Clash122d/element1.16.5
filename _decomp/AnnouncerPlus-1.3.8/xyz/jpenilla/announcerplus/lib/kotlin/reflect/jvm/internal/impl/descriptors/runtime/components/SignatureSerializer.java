// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.ArrayIteratorKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;

final class SignatureSerializer
{
    @NotNull
    public static final SignatureSerializer INSTANCE;
    
    private SignatureSerializer() {
    }
    
    @NotNull
    public final String methodDesc(@NotNull final Method method) {
        Intrinsics.checkNotNullParameter(method, "method");
        final StringBuilder sb = new StringBuilder();
        sb.append("(");
        final Iterator<Class<?>> iterator = ArrayIteratorKt.iterator(method.getParameterTypes());
        while (iterator.hasNext()) {
            final Class parameterType = iterator.next();
            final StringBuilder sb2 = sb;
            Intrinsics.checkNotNull(parameterType);
            sb2.append(ReflectClassUtilKt.getDesc(parameterType));
        }
        sb.append(")");
        final StringBuilder sb3 = sb;
        final Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        sb3.append(ReflectClassUtilKt.getDesc(returnType));
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @NotNull
    public final String constructorDesc(@NotNull final Constructor<?> constructor) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        final StringBuilder sb = new StringBuilder();
        sb.append("(");
        final Iterator<Class> iterator = ArrayIteratorKt.iterator(constructor.getParameterTypes());
        while (iterator.hasNext()) {
            final Class parameterType = iterator.next();
            final StringBuilder sb2 = sb;
            Intrinsics.checkNotNull(parameterType);
            sb2.append(ReflectClassUtilKt.getDesc(parameterType));
        }
        sb.append(")V");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @NotNull
    public final String fieldDesc(@NotNull final Field field) {
        Intrinsics.checkNotNullParameter(field, "field");
        final Class<?> type = field.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return ReflectClassUtilKt.getDesc(type);
    }
    
    static {
        INSTANCE = new SignatureSerializer();
    }
}
