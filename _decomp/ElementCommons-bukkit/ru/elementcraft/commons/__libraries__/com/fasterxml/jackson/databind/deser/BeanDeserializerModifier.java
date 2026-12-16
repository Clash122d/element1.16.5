// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.KeyDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.MapLikeType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.MapType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.CollectionLikeType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.CollectionType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.ArrayType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.ReferenceType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanDescription;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import java.io.Serializable;

public abstract class BeanDeserializerModifier implements Serializable
{
    private static final long serialVersionUID = 1L;
    
    public List<BeanPropertyDefinition> updateProperties(final DeserializationConfig config, final BeanDescription beanDesc, final List<BeanPropertyDefinition> propDefs) {
        return propDefs;
    }
    
    public BeanDeserializerBuilder updateBuilder(final DeserializationConfig config, final BeanDescription beanDesc, final BeanDeserializerBuilder builder) {
        return builder;
    }
    
    public JsonDeserializer<?> modifyDeserializer(final DeserializationConfig config, final BeanDescription beanDesc, final JsonDeserializer<?> deserializer) {
        return deserializer;
    }
    
    public JsonDeserializer<?> modifyEnumDeserializer(final DeserializationConfig config, final JavaType type, final BeanDescription beanDesc, final JsonDeserializer<?> deserializer) {
        return deserializer;
    }
    
    public JsonDeserializer<?> modifyReferenceDeserializer(final DeserializationConfig config, final ReferenceType type, final BeanDescription beanDesc, final JsonDeserializer<?> deserializer) {
        return deserializer;
    }
    
    public JsonDeserializer<?> modifyArrayDeserializer(final DeserializationConfig config, final ArrayType valueType, final BeanDescription beanDesc, final JsonDeserializer<?> deserializer) {
        return deserializer;
    }
    
    public JsonDeserializer<?> modifyCollectionDeserializer(final DeserializationConfig config, final CollectionType type, final BeanDescription beanDesc, final JsonDeserializer<?> deserializer) {
        return deserializer;
    }
    
    public JsonDeserializer<?> modifyCollectionLikeDeserializer(final DeserializationConfig config, final CollectionLikeType type, final BeanDescription beanDesc, final JsonDeserializer<?> deserializer) {
        return deserializer;
    }
    
    public JsonDeserializer<?> modifyMapDeserializer(final DeserializationConfig config, final MapType type, final BeanDescription beanDesc, final JsonDeserializer<?> deserializer) {
        return deserializer;
    }
    
    public JsonDeserializer<?> modifyMapLikeDeserializer(final DeserializationConfig config, final MapLikeType type, final BeanDescription beanDesc, final JsonDeserializer<?> deserializer) {
        return deserializer;
    }
    
    public KeyDeserializer modifyKeyDeserializer(final DeserializationConfig config, final JavaType type, final KeyDeserializer deserializer) {
        return deserializer;
    }
}
