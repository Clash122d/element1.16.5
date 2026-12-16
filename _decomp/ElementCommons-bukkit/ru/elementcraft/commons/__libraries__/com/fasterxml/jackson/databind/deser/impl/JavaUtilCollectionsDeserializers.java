// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.TypeFactory;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.Converter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;

public abstract class JavaUtilCollectionsDeserializers
{
    private static final int TYPE_SINGLETON_SET = 1;
    private static final int TYPE_SINGLETON_LIST = 2;
    private static final int TYPE_SINGLETON_MAP = 3;
    private static final int TYPE_UNMODIFIABLE_SET = 4;
    private static final int TYPE_UNMODIFIABLE_LIST = 5;
    private static final int TYPE_UNMODIFIABLE_MAP = 6;
    private static final int TYPE_SYNC_SET = 7;
    private static final int TYPE_SYNC_COLLECTION = 8;
    private static final int TYPE_SYNC_LIST = 9;
    private static final int TYPE_SYNC_MAP = 10;
    public static final int TYPE_AS_LIST = 11;
    private static final String PREFIX_JAVA_UTIL_COLLECTIONS = "java.util.Collections$";
    private static final String PREFIX_JAVA_UTIL_ARRAYS = "java.util.Arrays$";
    private static final String PREFIX_JAVA_UTIL_IMMUTABLE_COLL = "java.util.ImmutableCollections$";
    
    public static JsonDeserializer<?> findForCollection(final DeserializationContext ctxt, final JavaType type) throws JsonMappingException {
        final String clsName = type.getRawClass().getName();
        if (!clsName.startsWith("java.util.")) {
            return null;
        }
        String localName = _findUtilCollectionsTypeName(clsName);
        if (localName != null) {
            JavaUtilCollectionsConverter conv = null;
            String name;
            if ((name = _findUnmodifiableTypeName(localName)) != null) {
                if (name.endsWith("Set")) {
                    conv = converter(4, type, Set.class);
                }
                else if (name.endsWith("List")) {
                    conv = converter(5, type, List.class);
                }
            }
            else if ((name = _findSingletonTypeName(localName)) != null) {
                if (name.endsWith("Set")) {
                    conv = converter(1, type, Set.class);
                }
                else if (name.endsWith("List")) {
                    conv = converter(2, type, List.class);
                }
            }
            else if ((name = _findSyncTypeName(localName)) != null) {
                if (name.endsWith("Set")) {
                    conv = converter(7, type, Set.class);
                }
                else if (name.endsWith("List")) {
                    conv = converter(9, type, List.class);
                }
                else if (name.endsWith("Collection")) {
                    conv = converter(8, type, Collection.class);
                }
            }
            return (conv == null) ? null : new StdDelegatingDeserializer<Object>(conv);
        }
        if ((localName = _findUtilArrayTypeName(clsName)) != null) {
            if (localName.contains("List")) {
                return new StdDelegatingDeserializer<Object>(converter(11, type, List.class));
            }
            return null;
        }
        else {
            if ((localName = _findUtilCollectionsImmutableTypeName(clsName)) == null) {
                return null;
            }
            if (localName.contains("List")) {
                return new StdDelegatingDeserializer<Object>(converter(11, type, List.class));
            }
            if (localName.contains("Set")) {
                return new StdDelegatingDeserializer<Object>(converter(4, type, Set.class));
            }
            return null;
        }
    }
    
    public static JsonDeserializer<?> findForMap(final DeserializationContext ctxt, final JavaType type) throws JsonMappingException {
        final String clsName = type.getRawClass().getName();
        JavaUtilCollectionsConverter conv = null;
        String localName;
        if ((localName = _findUtilCollectionsTypeName(clsName)) != null) {
            String name;
            if ((name = _findUnmodifiableTypeName(localName)) != null) {
                if (name.contains("Map")) {
                    conv = converter(6, type, Map.class);
                }
            }
            else if ((name = _findSingletonTypeName(localName)) != null) {
                if (name.contains("Map")) {
                    conv = converter(3, type, Map.class);
                }
            }
            else if ((name = _findSyncTypeName(localName)) != null && name.contains("Map")) {
                conv = converter(10, type, Map.class);
            }
        }
        else if ((localName = _findUtilCollectionsImmutableTypeName(clsName)) != null && localName.contains("Map")) {
            conv = converter(6, type, Map.class);
        }
        return (conv == null) ? null : new StdDelegatingDeserializer<Object>(conv);
    }
    
    static JavaUtilCollectionsConverter converter(final int kind, final JavaType concreteType, final Class<?> rawSuper) {
        return new JavaUtilCollectionsConverter(kind, concreteType.findSuperType(rawSuper));
    }
    
    private static String _findUtilArrayTypeName(final String clsName) {
        if (clsName.startsWith("java.util.Arrays$")) {
            return clsName.substring("java.util.Arrays$".length());
        }
        return null;
    }
    
    private static String _findUtilCollectionsTypeName(final String clsName) {
        if (clsName.startsWith("java.util.Collections$")) {
            return clsName.substring("java.util.Collections$".length());
        }
        return null;
    }
    
    private static String _findUtilCollectionsImmutableTypeName(final String clsName) {
        if (clsName.startsWith("java.util.ImmutableCollections$")) {
            return clsName.substring("java.util.ImmutableCollections$".length());
        }
        return null;
    }
    
    private static String _findSingletonTypeName(final String localName) {
        return localName.startsWith("Singleton") ? localName.substring(9) : null;
    }
    
    private static String _findSyncTypeName(final String localName) {
        return localName.startsWith("Synchronized") ? localName.substring(12) : null;
    }
    
    private static String _findUnmodifiableTypeName(final String localName) {
        return localName.startsWith("Unmodifiable") ? localName.substring(12) : null;
    }
    
    private static class JavaUtilCollectionsConverter implements Converter<Object, Object>
    {
        private final JavaType _inputType;
        private final int _kind;
        
        JavaUtilCollectionsConverter(final int kind, final JavaType inputType) {
            this._inputType = inputType;
            this._kind = kind;
        }
        
        @Override
        public Object convert(final Object value) {
            if (value == null) {
                return null;
            }
            switch (this._kind) {
                case 1: {
                    final Set<?> set = (Set<?>)value;
                    this._checkSingleton(set.size());
                    return Collections.singleton(set.iterator().next());
                }
                case 2: {
                    final List<?> list = (List<?>)value;
                    this._checkSingleton(list.size());
                    return Collections.singletonList(list.get(0));
                }
                case 3: {
                    final Map<?, ?> map = (Map<?, ?>)value;
                    this._checkSingleton(map.size());
                    final Map.Entry<?, ?> entry = map.entrySet().iterator().next();
                    return Collections.singletonMap(entry.getKey(), entry.getValue());
                }
                case 4: {
                    return Collections.unmodifiableSet((Set<?>)value);
                }
                case 5: {
                    return Collections.unmodifiableList((List<?>)value);
                }
                case 6: {
                    return Collections.unmodifiableMap((Map<?, ?>)value);
                }
                case 7: {
                    return Collections.synchronizedSet((Set<Object>)value);
                }
                case 9: {
                    return Collections.synchronizedList((List<Object>)value);
                }
                case 8: {
                    return Collections.synchronizedCollection((Collection<Object>)value);
                }
                case 10: {
                    return Collections.synchronizedMap((Map<Object, Object>)value);
                }
                default: {
                    return value;
                }
            }
        }
        
        @Override
        public JavaType getInputType(final TypeFactory typeFactory) {
            return this._inputType;
        }
        
        @Override
        public JavaType getOutputType(final TypeFactory typeFactory) {
            return this._inputType;
        }
        
        private void _checkSingleton(final int size) {
            if (size != 1) {
                throw new IllegalArgumentException("Can not deserialize Singleton container from " + size + " entries");
            }
        }
    }
}
