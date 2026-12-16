// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;

public final class ImmutableCollectionsSerializers
{
    public static void addDefaultSerializers(final Kryo kryo) {
        if (Util.isClassAvailable("java.util.ImmutableCollections")) {
            JdkImmutableListSerializer.addDefaultSerializers(kryo);
            JdkImmutableMapSerializer.addDefaultSerializers(kryo);
            JdkImmutableSetSerializer.addDefaultSerializers(kryo);
        }
    }
    
    public static void registerSerializers(final Kryo kryo) {
        JdkImmutableListSerializer.registerSerializers(kryo);
        JdkImmutableMapSerializer.registerSerializers(kryo);
        JdkImmutableSetSerializer.registerSerializers(kryo);
    }
    
    public static final class JdkImmutableListSerializer extends CollectionSerializer<List<Object>>
    {
        private JdkImmutableListSerializer() {
            this.setElementsCanBeNull(false);
        }
        
        @Override
        protected List<Object> create(final Kryo kryo, final Input input, final Class<? extends List<Object>> type, final int size) {
            return new ArrayList<Object>(size);
        }
        
        @Override
        protected List<Object> createCopy(final Kryo kryo, final List<Object> original) {
            return new ArrayList<Object>(original.size());
        }
        
        @Override
        public List<Object> read(final Kryo kryo, final Input input, final Class<? extends List<Object>> type) {
            final List<Object> list = super.read(kryo, input, type);
            if (list == null) {
                return null;
            }
            return List.of(list.toArray());
        }
        
        @Override
        public List<Object> copy(final Kryo kryo, final List<Object> original) {
            final List<Object> copy = super.copy(kryo, original);
            return List.copyOf((Collection<?>)copy);
        }
        
        static void addDefaultSerializers(final Kryo kryo) {
            final JdkImmutableListSerializer serializer = new JdkImmutableListSerializer();
            kryo.addDefaultSerializer(List.of().getClass(), serializer);
            kryo.addDefaultSerializer(List.of(1).getClass(), serializer);
            kryo.addDefaultSerializer(List.of(1, 2, 3, 4).getClass(), serializer);
            kryo.addDefaultSerializer(List.of(1, 2, 3, 4).subList(0, 2).getClass(), serializer);
        }
        
        static void registerSerializers(final Kryo kryo) {
            final JdkImmutableListSerializer serializer = new JdkImmutableListSerializer();
            kryo.register(List.of().getClass(), serializer);
            kryo.register(List.of(1).getClass(), serializer);
            kryo.register(List.of(1, 2, 3, 4).getClass(), serializer);
            kryo.register(List.of(1, 2, 3, 4).subList(0, 2).getClass(), serializer);
        }
    }
    
    public static final class JdkImmutableMapSerializer extends MapSerializer<Map<Object, Object>>
    {
        private JdkImmutableMapSerializer() {
            this.setKeysCanBeNull(false);
            this.setValuesCanBeNull(false);
        }
        
        @Override
        protected Map<Object, Object> create(final Kryo kryo, final Input input, final Class<? extends Map<Object, Object>> type, final int size) {
            return new HashMap<Object, Object>();
        }
        
        @Override
        protected Map<Object, Object> createCopy(final Kryo kryo, final Map<Object, Object> original) {
            return new HashMap<Object, Object>();
        }
        
        @Override
        public Map<Object, Object> read(final Kryo kryo, final Input input, final Class<? extends Map<Object, Object>> type) {
            final Map<Object, Object> map = super.read(kryo, input, type);
            if (map == null) {
                return null;
            }
            return Map.copyOf((Map<?, ?>)map);
        }
        
        @Override
        public Map<Object, Object> copy(final Kryo kryo, final Map<Object, Object> original) {
            final Map<Object, Object> copy = super.copy(kryo, original);
            return Map.copyOf((Map<?, ?>)copy);
        }
        
        static void addDefaultSerializers(final Kryo kryo) {
            final JdkImmutableMapSerializer serializer = new JdkImmutableMapSerializer();
            kryo.addDefaultSerializer(Map.of().getClass(), serializer);
            kryo.addDefaultSerializer(Map.of(1, 2).getClass(), serializer);
            kryo.addDefaultSerializer(Map.of(1, 2, 3, 4).getClass(), serializer);
        }
        
        static void registerSerializers(final Kryo kryo) {
            final JdkImmutableMapSerializer serializer = new JdkImmutableMapSerializer();
            kryo.register(Map.of().getClass(), serializer);
            kryo.register(Map.of(1, 2).getClass(), serializer);
            kryo.register(Map.of(1, 2, 3, 4).getClass(), serializer);
        }
    }
    
    public static final class JdkImmutableSetSerializer extends CollectionSerializer<Set<Object>>
    {
        private JdkImmutableSetSerializer() {
            this.setElementsCanBeNull(false);
        }
        
        @Override
        protected Set<Object> create(final Kryo kryo, final Input input, final Class<? extends Set<Object>> type, final int size) {
            return new HashSet<Object>();
        }
        
        @Override
        protected Set<Object> createCopy(final Kryo kryo, final Set<Object> original) {
            return new HashSet<Object>();
        }
        
        @Override
        public Set<Object> read(final Kryo kryo, final Input input, final Class<? extends Set<Object>> type) {
            final Set<Object> set = super.read(kryo, input, type);
            if (set == null) {
                return null;
            }
            return Set.of(set.toArray());
        }
        
        @Override
        public Set<Object> copy(final Kryo kryo, final Set<Object> original) {
            final Set<Object> copy = super.copy(kryo, original);
            return Set.copyOf((Collection<?>)copy);
        }
        
        static void addDefaultSerializers(final Kryo kryo) {
            final JdkImmutableSetSerializer serializer = new JdkImmutableSetSerializer();
            kryo.addDefaultSerializer(Set.of().getClass(), serializer);
            kryo.addDefaultSerializer(Set.of(1).getClass(), serializer);
            kryo.addDefaultSerializer(Set.of(1, 2, 3, 4).getClass(), serializer);
        }
        
        static void registerSerializers(final Kryo kryo) {
            final JdkImmutableSetSerializer serializer = new JdkImmutableSetSerializer();
            kryo.register(Set.of().getClass(), serializer);
            kryo.register(Set.of(1).getClass(), serializer);
            kryo.register(Set.of(1, 2, 3, 4).getClass(), serializer);
        }
    }
}
