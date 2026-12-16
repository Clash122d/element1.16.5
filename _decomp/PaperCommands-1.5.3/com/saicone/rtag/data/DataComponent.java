// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.data;

import org.jetbrains.annotations.Contract;
import java.util.Map;
import java.util.Set;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import com.saicone.rtag.util.ServerInstance;
import java.lang.invoke.MethodHandle;
import com.saicone.rtag.util.EasyLookup;
import java.util.Optional;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public class DataComponent
{
    private static final Class<?> COMPONENT_HOLDER;
    private static final Class<?> COMPONENT_MAP;
    private static final Class<?> COMPONENT_MAP_PATCH;
    private static final Class<?> COMPONENT_PATCH;
    
    DataComponent() {
    }
    
    public static Object get(final Object component, final Object type) throws IllegalArgumentException {
        if (DataComponent.COMPONENT_HOLDER.isInstance(component)) {
            return Holder.get(component, type);
        }
        if (DataComponent.COMPONENT_MAP.isInstance(component)) {
            return Map.get(component, type);
        }
        if (DataComponent.COMPONENT_PATCH.isInstance(component)) {
            return Patch.get(component, type).orElse(null);
        }
        throw new IllegalArgumentException("The object type " + component.getClass().getName() + " is not supported");
    }
    
    public static Optional<Object> getOptional(final Object component, final Object type) throws IllegalArgumentException {
        if (DataComponent.COMPONENT_HOLDER.isInstance(component)) {
            return Optional.of(Holder.get(component, type));
        }
        if (DataComponent.COMPONENT_MAP.isInstance(component)) {
            return Optional.of(Map.get(component, type));
        }
        if (DataComponent.COMPONENT_PATCH.isInstance(component)) {
            return Patch.get(component, type);
        }
        throw new IllegalArgumentException("The object type " + component.getClass().getName() + " is not supported");
    }
    
    static {
        COMPONENT_HOLDER = EasyLookup.classById("DataComponentHolder");
        COMPONENT_MAP = EasyLookup.classById("DataComponentMap");
        COMPONENT_MAP_PATCH = EasyLookup.classById("PatchedDataComponentMap");
        COMPONENT_PATCH = EasyLookup.classById("DataComponentPatch");
    }
    
    @ApiStatus.Experimental
    public static class Holder
    {
        private static final MethodHandle GET_COMPONENTS;
        private static final MethodHandle GET;
        private static final MethodHandle HAS;
        
        Holder() {
        }
        
        public static Object getComponents(final Object holder) {
            try {
                return Holder.GET_COMPONENTS.invoke(holder);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot get component map from component holder", t);
            }
        }
        
        public static Object get(final Object holder, final Object type) {
            try {
                return Holder.GET.invoke(holder, type);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot get component type from component holder", t);
            }
        }
        
        public static boolean has(final Object holder, final Object type) {
            try {
                return Holder.HAS.invoke(holder, type);
            }
            catch (final Throwable t) {
                throw new RuntimeException(t);
            }
        }
        
        static {
            MethodHandle method$getComponents = null;
            MethodHandle method$get = null;
            MethodHandle method$has = null;
            if (ServerInstance.Release.COMPONENT) {
                String getComponents = "a";
                String get = "a";
                String has = "b";
                if (ServerInstance.Type.MOJANG_MAPPED) {
                    getComponents = "getComponents";
                    get = "get";
                    has = "has";
                }
                try {
                    method$getComponents = EasyLookup.method(DataComponent.COMPONENT_HOLDER, getComponents, DataComponent.COMPONENT_MAP, new Object[0]);
                    method$get = EasyLookup.method(DataComponent.COMPONENT_HOLDER, get, Object.class, "DataComponentType");
                    method$has = EasyLookup.method(DataComponent.COMPONENT_HOLDER, has, Boolean.TYPE, "DataComponentType");
                }
                catch (final NoSuchMethodException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
            GET_COMPONENTS = method$getComponents;
            GET = method$get;
            HAS = method$has;
        }
    }
    
    @ApiStatus.Experimental
    public static class Map
    {
        public static final Object EMPTY;
        private static final MethodHandle GET_MAP;
        private static final MethodHandle GET;
        private static final MethodHandle KEY_SET;
        private static final MethodHandle BUILDER;
        private static final MethodHandle BUILDER_MAP;
        private static final MethodHandle BUILDER_BUILD;
        
        Map() {
        }
        
        public static Builder<Object> builder() {
            try {
                final Object build = Map.BUILDER.invoke();
                return new Builder<Object>(build, Map.BUILDER_MAP.invoke(build)) {
                    @Override
                    public Object build() {
                        try {
                            return Map.BUILDER_BUILD.invoke(build);
                        }
                        catch (final Throwable t) {
                            throw new RuntimeException("Cannot build component map from builder", t);
                        }
                    }
                };
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot create component map builder", t);
            }
        }
        
        public static int size(final Object map) {
            return keySet(map).size();
        }
        
        public static boolean isEmpty(final Object map) {
            return keySet(map).isEmpty();
        }
        
        public static Object get(final Object map, final Object type) {
            try {
                return Map.GET.invoke(map, type);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot get component type from component map", t);
            }
        }
        
        public static boolean has(final Object map, final Object type) {
            return get(map, type) != null;
        }
        
        public static Reference2ObjectMap<Object, Object> getValue(final Object map) {
            try {
                return (Reference2ObjectMap<Object, Object>)Map.GET_MAP.invoke(map);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot get map field from component map", t);
            }
        }
        
        public static Set<Object> keySet(final Object map) {
            try {
                return Map.KEY_SET.invoke(map);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot get keySet from component map", t);
            }
        }
        
        static {
            Object const$empty = null;
            MethodHandle get$map = null;
            MethodHandle get$builder$map = null;
            MethodHandle method$get = null;
            MethodHandle method$keySet = null;
            MethodHandle method$builder = null;
            MethodHandle method$builder$build = null;
            if (ServerInstance.Release.COMPONENT) {
                String empty = "a";
                String map = "c";
                String get = "a";
                String keySet = "b";
                String builder = "a";
                String builder$map = "a";
                String builder$build = "a";
                if (ServerInstance.Type.MOJANG_MAPPED) {
                    empty = "EMPTY";
                    map = "map";
                    get = "get";
                    keySet = "keySet";
                    builder = "builder";
                    builder$map = "map";
                    builder$build = "build";
                }
                try {
                    const$empty = DataComponent.COMPONENT_MAP.getDeclaredField(empty).get(null);
                    get$map = EasyLookup.unreflectGetter("DataComponentMap.SimpleMap", map);
                    get$builder$map = EasyLookup.unreflectSetter("DataComponentMap.Builder", builder$map);
                    method$get = EasyLookup.method(DataComponent.COMPONENT_MAP, get, Object.class, "DataComponentType");
                    method$keySet = EasyLookup.method(DataComponent.COMPONENT_MAP, keySet, Set.class, new Object[0]);
                    method$builder = EasyLookup.staticMethod(DataComponent.COMPONENT_MAP, builder, "DataComponentMap.Builder", new Object[0]);
                    method$builder$build = EasyLookup.method("DataComponentMap.Builder", builder$build, DataComponent.COMPONENT_MAP, new Object[0]);
                }
                catch (final NoSuchMethodException | IllegalAccessException | NoSuchFieldException e) {
                    e.printStackTrace();
                }
            }
            EMPTY = const$empty;
            GET_MAP = get$map;
            BUILDER_MAP = get$builder$map;
            GET = method$get;
            KEY_SET = method$keySet;
            BUILDER = method$builder;
            BUILDER_BUILD = method$builder$build;
        }
    }
    
    @ApiStatus.Experimental
    public static class MapPatch
    {
        private static final MethodHandle SET_MAP_FIELD;
        private static final MethodHandle GET_MAP_FIELD;
        private static final MethodHandle SET;
        private static final MethodHandle REMOVE;
        
        MapPatch() {
        }
        
        public static Reference2ObjectMap<Object, Object> getValue(final Object map) {
            try {
                return (Reference2ObjectMap<Object, Object>)MapPatch.GET_MAP_FIELD.invoke(map);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot get map field from component map", t);
            }
        }
        
        public static Object set(final Object map, final Object type, final Object value) {
            try {
                return MapPatch.SET.invoke(map, type, value);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot set component type value to component map", t);
            }
        }
        
        public static void setValue(final Object map, final Reference2ObjectMap<Object, Object> value) {
            try {
                MapPatch.SET_MAP_FIELD.invoke(map, (Reference2ObjectMap)value);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot set map field to component map", t);
            }
        }
        
        public static Object remove(final Object map, final Object type) {
            try {
                return MapPatch.REMOVE.invoke(map, type);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot remove component type value from component map", t);
            }
        }
        
        static {
            MethodHandle get$map = null;
            MethodHandle set$map = null;
            MethodHandle method$set = null;
            MethodHandle method$remove = null;
            if (ServerInstance.Release.COMPONENT) {
                String map = "d";
                String set = "b";
                String remove = "d";
                if (ServerInstance.Type.MOJANG_MAPPED) {
                    map = "patch";
                    set = "set";
                    remove = "remove";
                }
                try {
                    get$map = EasyLookup.unreflectGetter(DataComponent.COMPONENT_MAP_PATCH, map);
                    set$map = EasyLookup.unreflectSetter(DataComponent.COMPONENT_MAP_PATCH, map);
                    method$set = EasyLookup.method(DataComponent.COMPONENT_MAP_PATCH, set, Object.class, "DataComponentType", Object.class);
                    method$remove = EasyLookup.method(DataComponent.COMPONENT_MAP_PATCH, remove, Object.class, "DataComponentType");
                }
                catch (final NoSuchMethodException | IllegalAccessException | NoSuchFieldException e) {
                    e.printStackTrace();
                }
            }
            SET_MAP_FIELD = set$map;
            GET_MAP_FIELD = get$map;
            SET = method$set;
            REMOVE = method$remove;
        }
    }
    
    @ApiStatus.Experimental
    public static class Patch
    {
        public static final Object EMPTY;
        private static final MethodHandle SET_MAP_FIELD;
        private static final MethodHandle GET_MAP_FIELD;
        private static final MethodHandle BUILDER;
        private static final MethodHandle BUILDER_MAP;
        private static final MethodHandle BUILDER_BUILD;
        
        Patch() {
        }
        
        public static Builder<Optional<?>> builder() {
            try {
                final Object build = Patch.BUILDER.invoke();
                return new Builder<Optional<?>>(build, Patch.BUILDER_MAP.invoke(build)) {
                    @Override
                    public Builder<Optional<?>> remove(final Object type) {
                        this.getMap().put(type, (Object)Optional.empty());
                        return this;
                    }
                    
                    @Override
                    public Object build() {
                        try {
                            return Patch.BUILDER_BUILD.invoke(build);
                        }
                        catch (final Throwable t) {
                            throw new RuntimeException("Cannot build component patch from builder", t);
                        }
                    }
                };
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot create component patch builder", t);
            }
        }
        
        public static Optional<Object> get(final Object patch, final Object type) {
            return (Optional)getValue(patch).get(type);
        }
        
        public static Reference2ObjectMap<Object, Optional<?>> getValue(final Object patch) {
            try {
                return (Reference2ObjectMap<Object, Optional<?>>)Patch.GET_MAP_FIELD.invoke(patch);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot get map field from component patch", t);
            }
        }
        
        public static Set<java.util.Map.Entry<Object, Optional<?>>> entrySet(final Object patch) {
            return (Set<java.util.Map.Entry<Object, Optional<?>>>)getValue(patch).entrySet();
        }
        
        public static int size(final Object patch) {
            return getValue(patch).size();
        }
        
        public static boolean isEmpty(final Object patch) {
            return getValue(patch).isEmpty();
        }
        
        public static void setValue(final Object patch, final Reference2ObjectMap<Object, Optional<?>> value) {
            try {
                Patch.SET_MAP_FIELD.invoke(patch, (Reference2ObjectMap)value);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot set map field to component patch", t);
            }
        }
        
        static {
            Object const$empty = null;
            MethodHandle get$map = null;
            MethodHandle get$builder$map = null;
            MethodHandle set$map = null;
            MethodHandle method$builder = null;
            MethodHandle method$builder$build = null;
            if (ServerInstance.Release.COMPONENT) {
                String empty = "a";
                String map = "d";
                String builder = "a";
                String builder$map = "a";
                String builder$build = "a";
                if (ServerInstance.Type.MOJANG_MAPPED) {
                    empty = "EMPTY";
                    map = "map";
                    builder = "builder";
                    builder$map = "map";
                    builder$build = "build";
                }
                try {
                    const$empty = DataComponent.COMPONENT_PATCH.getDeclaredField(empty).get(null);
                    get$map = EasyLookup.unreflectGetter(DataComponent.COMPONENT_PATCH, map);
                    set$map = EasyLookup.unreflectSetter(DataComponent.COMPONENT_PATCH, map);
                    get$builder$map = EasyLookup.unreflectGetter("DataComponentPatch.Builder", builder$map);
                    method$builder = EasyLookup.staticMethod(DataComponent.COMPONENT_PATCH, builder, "DataComponentPatch.Builder", new Object[0]);
                    method$builder$build = EasyLookup.method("DataComponentPatch.Builder", builder$build, DataComponent.COMPONENT_PATCH, new Object[0]);
                }
                catch (final NoSuchMethodException | IllegalAccessException | NoSuchFieldException e) {
                    e.printStackTrace();
                }
            }
            EMPTY = const$empty;
            SET_MAP_FIELD = set$map;
            GET_MAP_FIELD = get$map;
            BUILDER = method$builder;
            BUILDER_MAP = get$builder$map;
            BUILDER_BUILD = method$builder$build;
        }
    }
    
    @ApiStatus.Experimental
    public static class Builder<V>
    {
        private final Object builder;
        private final Reference2ObjectMap<Object, V> map;
        
        public Builder(final Object builder, final Reference2ObjectMap<Object, V> map) {
            this.builder = builder;
            this.map = map;
        }
        
        public Object getBuilder() {
            return this.builder;
        }
        
        public Reference2ObjectMap<Object, V> getMap() {
            return this.map;
        }
        
        public boolean has(final Object type) {
            return this.map.containsKey(type);
        }
        
        public V get(final Object type) {
            return (V)this.map.get(type);
        }
        
        @Contract("_, _ -> this")
        public Builder<V> set(final Object type, final V value) {
            this.map.put(type, (Object)value);
            return this;
        }
        
        @Contract("_ -> this")
        public Builder<V> remove(final Object type) {
            this.map.remove(type);
            return this;
        }
        
        public Object build() {
            throw new RuntimeException("Object build not supported");
        }
    }
}
