// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.data;

import java.util.Iterator;
import java.lang.reflect.Method;
import com.mojang.serialization.JsonOps;
import java.lang.reflect.InvocationTargetException;
import com.saicone.rtag.util.ServerInstance;
import java.util.HashMap;
import com.saicone.rtag.util.EasyLookup;
import com.mojang.serialization.DataResult;
import com.saicone.rtag.Rtag;
import com.saicone.rtag.tag.TagBase;
import java.util.Optional;
import java.util.Collections;
import com.google.gson.JsonElement;
import java.lang.invoke.MethodHandle;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Codec;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public class ComponentType
{
    private static final Class<?> COMPONENT_TYPE;
    private static final Class<?> REGISTRY_OPS_TYPE;
    private static final Class<?> ERROR_TYPE;
    private static final Map<String, Object> TYPES;
    private static final Map<String, Codec<Object>> CODECS;
    @ApiStatus.Experimental
    public static final DynamicOps<Object> NBT_OPS;
    @ApiStatus.Experimental
    public static final DynamicOps<Object> JAVA_OPS;
    private static final MethodHandle CREATE;
    private static final MethodHandle RESULT;
    private static final MethodHandle CODEC;
    private static DynamicOps<Object> REGISTRY_NBT_OPS;
    private static DynamicOps<JsonElement> REGISTRY_JSON_OPS;
    private static DynamicOps<Object> REGISTRY_JAVA_OPS;
    
    ComponentType() {
    }
    
    public static Object of(final Object type) {
        if (ComponentType.COMPONENT_TYPE.isInstance(type)) {
            return type;
        }
        return of(String.valueOf(type));
    }
    
    public static Object of(final String name) {
        return ComponentType.TYPES.get(key(name));
    }
    
    public static Map<String, Object> all() {
        return Collections.unmodifiableMap((Map<? extends String, ?>)ComponentType.TYPES);
    }
    
    public static Codec<Object> codec(final Object type) {
        if (ComponentType.COMPONENT_TYPE.isInstance(type)) {
            try {
                return (Codec<Object>)ComponentType.CODEC.invoke(type);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot get codec from component type", t);
            }
        }
        return codec(String.valueOf(type));
    }
    
    public static Codec<Object> codec(final String name) {
        return ComponentType.CODECS.get(key(name));
    }
    
    public static String key(final String name) {
        if (name.startsWith("minecraft:") || name.contains(":")) {
            return name;
        }
        return "minecraft:" + name;
    }
    
    public static boolean isType(final Object object) {
        return ComponentType.COMPONENT_TYPE.isInstance(object);
    }
    
    public static boolean exists(final String name) {
        return ComponentType.TYPES.containsKey(key(name));
    }
    
    public static Optional<Object> parse(final Object type, final Object object) {
        if (TagBase.isTag(object)) {
            return parseNbt(type, object);
        }
        if (object instanceof JsonElement) {
            return parseJson(type, (JsonElement)object);
        }
        return parseJava(type, object);
    }
    
    public static <T> Optional<Object> parse(final Object type, final DynamicOps<T> dynamicOps, final T object) {
        final Codec<Object> codec = codec(type);
        if (codec == null) {
            return Optional.empty();
        }
        try {
            DynamicOps<T> registryOps;
            if (ComponentType.REGISTRY_OPS_TYPE.isInstance(dynamicOps)) {
                registryOps = dynamicOps;
            }
            else {
                registryOps = (DynamicOps<T>)ComponentType.CREATE.invoke((DynamicOps)dynamicOps, Rtag.getMinecraftRegistry());
            }
            final DataResult<Object> dataResult = (DataResult<Object>)codec.parse((DynamicOps)registryOps, (Object)object);
            if (ComponentType.ERROR_TYPE.isInstance(dataResult)) {
                throw new IllegalArgumentException("" + dataResult);
            }
            return ComponentType.RESULT.invoke((DataResult)dataResult);
        }
        catch (final Throwable t) {
            throw new RuntimeException("Cannot parse component" + ((type instanceof String) ? (" '" + type) : ""), t);
        }
    }
    
    public static Optional<Object> parseNbt(final Object type, final Object nbt) {
        return parse(type, ComponentType.REGISTRY_NBT_OPS, nbt);
    }
    
    public static Optional<Object> parseJson(final Object type, final JsonElement json) {
        return parse(type, ComponentType.REGISTRY_JSON_OPS, json);
    }
    
    public static Optional<Object> parseJava(final Object type, final Object object) {
        return parse(type, ComponentType.REGISTRY_JAVA_OPS, object);
    }
    
    public static <T> Optional<T> encode(final Object type, final DynamicOps<T> dynamicOps, final Object component) {
        if (component == null) {
            return Optional.empty();
        }
        final Codec<Object> codec = codec(type);
        if (codec == null) {
            return Optional.empty();
        }
        try {
            DynamicOps<T> registryOps;
            if (ComponentType.REGISTRY_OPS_TYPE.isInstance(dynamicOps)) {
                registryOps = dynamicOps;
            }
            else {
                registryOps = (DynamicOps<T>)ComponentType.CREATE.invoke((DynamicOps)dynamicOps, Rtag.getMinecraftRegistry());
            }
            final DataResult<T> dataResult = (DataResult<T>)codec.encodeStart((DynamicOps)registryOps, component);
            if (ComponentType.ERROR_TYPE.isInstance(dataResult)) {
                throw new IllegalArgumentException("" + dataResult);
            }
            return ComponentType.RESULT.invoke((DataResult)dataResult);
        }
        catch (final Throwable t) {
            throw new RuntimeException("Cannot encode component" + ((type instanceof String) ? (" '" + type) : ""), t);
        }
    }
    
    public static Optional<Object> encodeNbt(final Object type, final Object component) {
        return encode(type, ComponentType.REGISTRY_NBT_OPS, component);
    }
    
    public static Optional<JsonElement> encodeJson(final Object type, final Object component) {
        return encode(type, ComponentType.REGISTRY_JSON_OPS, component);
    }
    
    public static Optional<Object> encodeJava(final Object type, final Object component) {
        return encode(type, ComponentType.REGISTRY_JAVA_OPS, component);
    }
    
    static {
        COMPONENT_TYPE = EasyLookup.classById("DataComponentType");
        REGISTRY_OPS_TYPE = EasyLookup.classById("RegistryOps");
        TYPES = new HashMap<String, Object>();
        CODECS = new HashMap<String, Codec<Object>>();
        Class<?> class$Error = null;
        DynamicOps<Object> nbtOps = null;
        DynamicOps<Object> javaOps = null;
        MethodHandle method$create = null;
        MethodHandle method$result = null;
        MethodHandle method$codec = null;
        if (ServerInstance.Release.COMPONENT) {
            try {
                EasyLookup.addNMSClass("core.RegistryMaterials", "MappedRegistry");
                EasyLookup.addNMSClass("core.Holder");
                String nbtOps$instance = "a";
                String registry$create = "a";
                String registry$components = "as";
                String registry$map = "f";
                String resource$key = "a";
                String holder$value = "a";
                String codec = "b";
                if (ServerInstance.Type.MOJANG_MAPPED) {
                    nbtOps$instance = "INSTANCE";
                    registry$create = "create";
                    registry$components = "DATA_COMPONENT_TYPE";
                    registry$map = "byLocation";
                    resource$key = "getPath";
                    holder$value = "value";
                    codec = "codec";
                }
                else if (ServerInstance.VERSION >= 21.02f) {
                    registry$components = "ao";
                    registry$map = "e";
                }
                else if (ServerInstance.MAJOR_VERSION >= 21) {
                    registry$components = "aq";
                }
                class$Error = EasyLookup.addClass("com.mojang.serialization.DataResult$Error");
                nbtOps = (DynamicOps<Object>)EasyLookup.classById("DynamicOpsNBT").getDeclaredField(nbtOps$instance).get(null);
                javaOps = (DynamicOps<Object>)Class.forName("com.mojang.serialization.JavaOps").getDeclaredField("INSTANCE").get(null);
                method$create = EasyLookup.staticMethod("RegistryOps", registry$create, "RegistryOps", DynamicOps.class, "HolderLookup.Provider");
                final Object componentsRegistry = EasyLookup.classById("BuiltInRegistries").getDeclaredField(registry$components).get(null);
                final Map<Object, Object> componentsMap = (Map<Object, Object>)EasyLookup.field("RegistryMaterials", registry$map).get(componentsRegistry);
                final Method keyMethod = EasyLookup.classById("MinecraftKey").getDeclaredMethod(resource$key, (Class<?>[])new Class[0]);
                final Method valueMethod = EasyLookup.classById("Holder").getDeclaredMethod(holder$value, (Class<?>[])new Class[0]);
                final Method codecMethod = EasyLookup.classById("DataComponentType").getDeclaredMethod(codec, (Class<?>[])new Class[0]);
                method$result = EasyLookup.unreflectMethod(DataResult.class.getDeclaredMethod("result", (Class<?>[])new Class[0]));
                method$codec = EasyLookup.unreflectMethod(codecMethod);
                for (final Map.Entry<Object, Object> entry : componentsMap.entrySet()) {
                    if (entry.getValue() == null) {
                        continue;
                    }
                    final String key = (String)keyMethod.invoke(entry.getKey(), new Object[0]);
                    final Object value = valueMethod.invoke(entry.getValue(), new Object[0]);
                    ComponentType.TYPES.put(key(key), value);
                    final Codec<Object> valueCodec = (Codec<Object>)codecMethod.invoke(value, new Object[0]);
                    if (valueCodec == null) {
                        continue;
                    }
                    ComponentType.CODECS.put(key(key), valueCodec);
                }
            }
            catch (final NoSuchFieldException | ClassNotFoundException | InvocationTargetException | IllegalAccessException | NoSuchMethodException e) {
                e.printStackTrace();
            }
        }
        ERROR_TYPE = class$Error;
        NBT_OPS = nbtOps;
        JAVA_OPS = javaOps;
        CREATE = method$create;
        RESULT = method$result;
        CODEC = method$codec;
        try {
            ComponentType.REGISTRY_NBT_OPS = (DynamicOps<Object>)ComponentType.CREATE.invoke((DynamicOps)ComponentType.NBT_OPS, Rtag.getMinecraftRegistry());
            ComponentType.REGISTRY_JSON_OPS = (DynamicOps<JsonElement>)ComponentType.CREATE.invoke(JsonOps.INSTANCE, Rtag.getMinecraftRegistry());
            ComponentType.REGISTRY_JAVA_OPS = (DynamicOps<Object>)ComponentType.CREATE.invoke((DynamicOps)ComponentType.JAVA_OPS, Rtag.getMinecraftRegistry());
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
    }
}
