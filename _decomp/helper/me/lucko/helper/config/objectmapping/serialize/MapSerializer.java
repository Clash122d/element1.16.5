// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import java.util.Set;
import java.util.Objects;
import java.util.Collection;
import java.util.HashSet;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.lang.reflect.Type;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import java.lang.reflect.ParameterizedType;
import java.util.LinkedHashMap;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import java.util.Map;

class MapSerializer implements TypeSerializer<Map<?, ?>>
{
    @Override
    public Map<?, ?> deserialize(final TypeToken<?> type, final ConfigurationNode node) throws ObjectMappingException {
        final Map<Object, Object> ret = new LinkedHashMap<Object, Object>();
        if (node.isMap()) {
            if (!(type.getType() instanceof ParameterizedType)) {
                throw new ObjectMappingException("Raw types are not supported for collections");
            }
            final TypeToken<?> key = (TypeToken<?>)type.resolveType((Type)Map.class.getTypeParameters()[0]);
            final TypeToken<?> value = (TypeToken<?>)type.resolveType((Type)Map.class.getTypeParameters()[1]);
            final TypeSerializer<?> keySerial = node.getOptions().getSerializers().get(key);
            final TypeSerializer<?> valueSerial = node.getOptions().getSerializers().get(value);
            if (keySerial == null) {
                throw new ObjectMappingException("No type serializer available for type " + key);
            }
            if (valueSerial == null) {
                throw new ObjectMappingException("No type serializer available for type " + value);
            }
            final ConfigurationNode keyNode = ConfigurationNode.root(node.getOptions());
            for (final Map.Entry<Object, ? extends ConfigurationNode> ent : node.getChildrenMap().entrySet()) {
                final Object keyValue = keySerial.deserialize(key, keyNode.setValue(ent.getKey()));
                final Object valueValue = valueSerial.deserialize(value, (ConfigurationNode)ent.getValue());
                if (keyValue != null) {
                    if (valueValue == null) {
                        continue;
                    }
                    ret.put(keyValue, valueValue);
                }
            }
        }
        return ret;
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final Map<?, ?> obj, final ConfigurationNode node) throws ObjectMappingException {
        if (!(type.getType() instanceof ParameterizedType)) {
            throw new ObjectMappingException("Raw types are not supported for collections");
        }
        final TypeToken<?> key = (TypeToken<?>)type.resolveType((Type)Map.class.getTypeParameters()[0]);
        final TypeToken<?> value = (TypeToken<?>)type.resolveType((Type)Map.class.getTypeParameters()[1]);
        final TypeSerializer keySerial = node.getOptions().getSerializers().get(key);
        final TypeSerializer valueSerial = node.getOptions().getSerializers().get(value);
        if (keySerial == null) {
            throw new ObjectMappingException("No type serializer available for type " + key);
        }
        if (valueSerial == null) {
            throw new ObjectMappingException("No type serializer available for type " + value);
        }
        if (obj == null || obj.isEmpty()) {
            node.setValue(ImmutableMap.of());
        }
        else {
            final Set<Object> unvisitedKeys = new HashSet<Object>(node.getChildrenMap().keySet());
            final ConfigurationNode keyNode = ConfigurationNode.root(node.getOptions());
            for (final Map.Entry<?, ?> ent : obj.entrySet()) {
                keySerial.serialize(key, ent.getKey(), keyNode);
                final Object keyObj = Objects.requireNonNull(keyNode.getValue(), "Key must not be null!");
                valueSerial.serialize(value, ent.getValue(), node.getNode(keyObj));
                unvisitedKeys.remove(keyObj);
            }
            for (final Object unusedChild : unvisitedKeys) {
                node.removeChild(unusedChild);
            }
        }
    }
}
