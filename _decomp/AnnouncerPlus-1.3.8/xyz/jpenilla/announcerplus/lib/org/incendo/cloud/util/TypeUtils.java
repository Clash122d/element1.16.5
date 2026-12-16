// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.lang.reflect.ParameterizedType;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import java.lang.reflect.Type;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
public final class TypeUtils
{
    private TypeUtils() {
    }
    
    public static String simpleName(final Type type) {
        final String simpleName = GenericTypeReflector.erase(type).getSimpleName();
        if (type instanceof ParameterizedType) {
            final String paramTypes = Arrays.stream(((ParameterizedType)type).getActualTypeArguments()).map((Function<? super Type, ?>)TypeUtils::simpleName).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
            return simpleName + '<' + paramTypes + '>';
        }
        return simpleName;
    }
}
