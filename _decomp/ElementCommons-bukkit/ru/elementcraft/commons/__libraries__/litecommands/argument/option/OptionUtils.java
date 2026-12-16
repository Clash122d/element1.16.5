// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.option;

import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.lang.reflect.Parameter;

final class OptionUtils
{
    static Option<Class<?>> extractOptionType(final Parameter parameter) {
        final Type parameterizedType = parameter.getParameterizedType();
        if (!(parameterizedType instanceof ParameterizedType)) {
            return Option.none();
        }
        final ParameterizedType parameterized = (ParameterizedType)parameterizedType;
        final Type[] arguments = parameterized.getActualTypeArguments();
        if (arguments.length == 0) {
            return Option.none();
        }
        final Type type = arguments[0];
        if (!(type instanceof Class)) {
            return Option.none();
        }
        return (Option<Class<?>>)Option.of(type);
    }
}
