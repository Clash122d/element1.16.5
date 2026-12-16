// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped.converter;

import java.lang.reflect.Type;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigMappingException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.TypeInfo;

class ConverterHelper
{
    static TypeInfo<?> getSingleGenericType(final TypeInfo<?> typeInfo) throws ConfigMappingException {
        final Type[] typeArguments = typeInfo.getTypeArguments();
        if (typeArguments == null || typeArguments.length == 0) {
            throw new ConfigMappingException("declaration omits generic type");
        }
        if (typeArguments.length != 1) {
            throw new ConfigMappingException("declaration has more than 1 generic type");
        }
        try {
            return TypeInfo.of(typeArguments[0]);
        }
        catch (final ReflectiveOperationException e) {
            throw new ConfigMappingException("error while getting type info of generic type " + typeArguments[0], e);
        }
    }
}
