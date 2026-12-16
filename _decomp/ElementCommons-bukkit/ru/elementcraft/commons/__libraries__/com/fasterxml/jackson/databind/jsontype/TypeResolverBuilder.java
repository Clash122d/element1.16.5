// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationConfig;

public interface TypeResolverBuilder<T extends TypeResolverBuilder<T>>
{
    Class<?> getDefaultImpl();
    
    TypeSerializer buildTypeSerializer(final SerializationConfig p0, final JavaType p1, final Collection<NamedType> p2);
    
    TypeDeserializer buildTypeDeserializer(final DeserializationConfig p0, final JavaType p1, final Collection<NamedType> p2);
    
    T init(final JsonTypeInfo.Id p0, final TypeIdResolver p1);
    
    default T init(final JsonTypeInfo.Value settings, final TypeIdResolver res) {
        return this.init(settings.getIdType(), res);
    }
    
    T inclusion(final JsonTypeInfo.As p0);
    
    T typeProperty(final String p0);
    
    T defaultImpl(final Class<?> p0);
    
    T typeIdVisibility(final boolean p0);
    
    default T withDefaultImpl(final Class<?> defaultImpl) {
        return this.defaultImpl(defaultImpl);
    }
    
    default T withSettings(final JsonTypeInfo.Value typeInfo) {
        throw new IllegalStateException("TypeResolveBuilder implementation " + this.getClass().getName() + " must implement `withSettings()`");
    }
}
