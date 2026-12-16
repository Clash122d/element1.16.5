// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.KeyDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.MapLikeType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.MapType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.CollectionLikeType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.CollectionType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.ArrayType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.ReferenceType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanDescription;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AbstractTypeResolver;

public abstract class DeserializerFactory
{
    protected static final Deserializers[] NO_DESERIALIZERS;
    
    public abstract DeserializerFactory withAdditionalDeserializers(final Deserializers p0);
    
    public abstract DeserializerFactory withAdditionalKeyDeserializers(final KeyDeserializers p0);
    
    public abstract DeserializerFactory withDeserializerModifier(final BeanDeserializerModifier p0);
    
    public abstract DeserializerFactory withAbstractTypeResolver(final AbstractTypeResolver p0);
    
    public abstract DeserializerFactory withValueInstantiators(final ValueInstantiators p0);
    
    public abstract JavaType mapAbstractType(final DeserializationConfig p0, final JavaType p1) throws JsonMappingException;
    
    public abstract ValueInstantiator findValueInstantiator(final DeserializationContext p0, final BeanDescription p1) throws JsonMappingException;
    
    public abstract JsonDeserializer<Object> createBeanDeserializer(final DeserializationContext p0, final JavaType p1, final BeanDescription p2) throws JsonMappingException;
    
    public abstract JsonDeserializer<Object> createBuilderBasedDeserializer(final DeserializationContext p0, final JavaType p1, final BeanDescription p2, final Class<?> p3) throws JsonMappingException;
    
    public abstract JsonDeserializer<?> createEnumDeserializer(final DeserializationContext p0, final JavaType p1, final BeanDescription p2) throws JsonMappingException;
    
    public abstract JsonDeserializer<?> createReferenceDeserializer(final DeserializationContext p0, final ReferenceType p1, final BeanDescription p2) throws JsonMappingException;
    
    public abstract JsonDeserializer<?> createTreeDeserializer(final DeserializationConfig p0, final JavaType p1, final BeanDescription p2) throws JsonMappingException;
    
    public abstract JsonDeserializer<?> createArrayDeserializer(final DeserializationContext p0, final ArrayType p1, final BeanDescription p2) throws JsonMappingException;
    
    public abstract JsonDeserializer<?> createCollectionDeserializer(final DeserializationContext p0, final CollectionType p1, final BeanDescription p2) throws JsonMappingException;
    
    public abstract JsonDeserializer<?> createCollectionLikeDeserializer(final DeserializationContext p0, final CollectionLikeType p1, final BeanDescription p2) throws JsonMappingException;
    
    public abstract JsonDeserializer<?> createMapDeserializer(final DeserializationContext p0, final MapType p1, final BeanDescription p2) throws JsonMappingException;
    
    public abstract JsonDeserializer<?> createMapLikeDeserializer(final DeserializationContext p0, final MapLikeType p1, final BeanDescription p2) throws JsonMappingException;
    
    public abstract KeyDeserializer createKeyDeserializer(final DeserializationContext p0, final JavaType p1) throws JsonMappingException;
    
    public abstract TypeDeserializer findTypeDeserializer(final DeserializationConfig p0, final JavaType p1) throws JsonMappingException;
    
    public abstract boolean hasExplicitDeserializerFor(final DeserializationConfig p0, final Class<?> p1);
    
    static {
        NO_DESERIALIZERS = new Deserializers[0];
    }
}
