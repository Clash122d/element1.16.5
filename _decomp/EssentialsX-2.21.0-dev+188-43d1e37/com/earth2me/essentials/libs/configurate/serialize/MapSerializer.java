// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.serialize;

import com.earth2me.essentials.libs.configurate.ScopedConfigurationNode;
import com.earth2me.essentials.libs.configurate.ConfigurationOptions;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import com.earth2me.essentials.libs.configurate.BasicConfigurationNode;
import java.lang.reflect.AnnotatedParameterizedType;
import java.util.LinkedHashMap;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.lang.reflect.AnnotatedType;
import com.earth2me.essentials.libs.geantyref.TypeToken;
import java.util.Map;

final class MapSerializer implements TypeSerializer.Annotated<Map<?, ?>>
{
    static final TypeToken<Map<?, ?>> TYPE;
    
    @Override
    public Map<?, ?> deserialize(final AnnotatedType type, final ConfigurationNode node) throws SerializationException {
        final Map<Object, Object> ret = new LinkedHashMap<Object, Object>();
        if (node.isMap()) {
            if (!(type instanceof AnnotatedParameterizedType)) {
                throw new SerializationException(type, "Raw types are not supported for collections");
            }
            final AnnotatedParameterizedType param = (AnnotatedParameterizedType)type;
            final AnnotatedType[] typeArgs = param.getAnnotatedActualTypeArguments();
            if (typeArgs.length != 2) {
                throw new SerializationException(type, "Map expected two type arguments!");
            }
            final AnnotatedType key = typeArgs[0];
            final AnnotatedType value = typeArgs[1];
            final TypeSerializer<?> keySerial = node.options().serializers().get(key);
            final TypeSerializer<?> valueSerial = node.options().serializers().get(value);
            if (keySerial == null) {
                throw new SerializationException(type, "No type serializer available for key type " + key);
            }
            if (valueSerial == null) {
                throw new SerializationException(type, "No type serializer available for value type " + value);
            }
            final BasicConfigurationNode keyNode = BasicConfigurationNode.root(node.options());
            for (final Map.Entry<Object, ? extends ConfigurationNode> ent : node.childrenMap().entrySet()) {
                ret.put(Objects.requireNonNull(keySerial.deserialize(key, ((ScopedConfigurationNode<ConfigurationNode>)keyNode).set(ent.getKey())), "key"), Objects.requireNonNull(valueSerial.deserialize(value, (ConfigurationNode)ent.getValue()), "value"));
            }
        }
        return ret;
    }
    
    @Override
    public void serialize(final AnnotatedType type, final Map<?, ?> obj, final ConfigurationNode node) throws SerializationException {
        if (!(type instanceof AnnotatedParameterizedType)) {
            throw new SerializationException(type, "Raw types are not supported for collections");
        }
        final AnnotatedParameterizedType param = (AnnotatedParameterizedType)type;
        final AnnotatedType[] typeArgs = param.getAnnotatedActualTypeArguments();
        if (typeArgs.length != 2) {
            throw new SerializationException(type, "Map expected two type arguments!");
        }
        final AnnotatedType key = typeArgs[0];
        final AnnotatedType value = typeArgs[1];
        final TypeSerializer keySerial = node.options().serializers().get(key);
        final TypeSerializer valueSerial = node.options().serializers().get(value);
        if (keySerial == null) {
            throw new SerializationException(type, "No type serializer available for key type " + key);
        }
        if (valueSerial == null) {
            throw new SerializationException(type, "No type serializer available for value type " + value);
        }
        if (obj == null || obj.isEmpty()) {
            node.set(Collections.emptyMap());
        }
        else {
            Set<Object> unvisitedKeys;
            if (node.empty()) {
                node.raw(Collections.emptyMap());
                unvisitedKeys = Collections.emptySet();
            }
            else {
                unvisitedKeys = new HashSet<Object>(node.childrenMap().keySet());
            }
            final BasicConfigurationNode keyNode = BasicConfigurationNode.root(node.options());
            for (final Map.Entry<?, ?> ent : obj.entrySet()) {
                keySerial.serialize(key, ent.getKey(), keyNode);
                final Object keyObj = Objects.requireNonNull(keyNode.raw(), "Key must not be null!");
                final ConfigurationNode child = node.node(keyObj);
                try {
                    valueSerial.serialize(value, ent.getValue(), child);
                }
                catch (final SerializationException ex) {
                    final SerializationException ex2 = ex;
                    final ConfigurationNode obj2 = child;
                    Objects.requireNonNull(obj2);
                    ex2.initPath(obj2::path);
                }
                finally {
                    unvisitedKeys.remove(keyObj);
                }
            }
            for (final Object unusedChild : unvisitedKeys) {
                node.removeChild(unusedChild);
            }
        }
    }
    
    @Override
    public Map<?, ?> emptyValue(final AnnotatedType specificType, final ConfigurationOptions options) {
        return new LinkedHashMap<Object, Object>();
    }
    
    static {
        TYPE = new TypeToken<Map<?, ?>>() {};
    }
}
