// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.TypeKey;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.LookupCache;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import java.io.Serializable;

public interface CacheProvider extends Serializable
{
    LookupCache<JavaType, JsonDeserializer<Object>> forDeserializerCache(final DeserializationConfig p0);
    
    LookupCache<TypeKey, JsonSerializer<Object>> forSerializerCache(final SerializationConfig p0);
    
    LookupCache<Object, JavaType> forTypeFactory();
}
