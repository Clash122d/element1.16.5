// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal;

import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import java.lang.reflect.WildcardType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Objects;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class RegistryReflection
{
    public static final Field REGISTRY_REGISTRY;
    public static final Method REGISTRY_GET;
    public static final Method REGISTRY_KEY;
    private static final Class<?> RESOURCE_LOCATION_CLASS;
    private static final Constructor<?> RESOURCE_LOCATION_CTR;
    
    private RegistryReflection() {
    }
    
    public static Object registryKey(final Object registry) {
        Objects.requireNonNull(RegistryReflection.REGISTRY_KEY, "REGISTRY_KEY");
        try {
            return RegistryReflection.REGISTRY_KEY.invoke(registry, new Object[0]);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Object get(final Object registry, final String resourceLocation) {
        Objects.requireNonNull(RegistryReflection.REGISTRY_GET, "REGISTRY_GET");
        try {
            return RegistryReflection.REGISTRY_GET.invoke(registry, createResourceLocation(resourceLocation));
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Object registryByName(final String name) {
        Objects.requireNonNull(RegistryReflection.REGISTRY_REGISTRY, "REGISTRY_REGISTRY");
        try {
            return get(RegistryReflection.REGISTRY_REGISTRY.get(null), name);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Object createResourceLocation(final String str) {
        try {
            return RegistryReflection.RESOURCE_LOCATION_CTR.newInstance(str);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    private static Field registryRegistryField(final Class<?> registryClass) {
        return Arrays.stream(registryClass.getDeclaredFields()).filter(it -> it.getType().equals(registryClass)).findFirst().orElseGet(() -> registryRegistryFieldFromBuiltInRegistries(registryClass));
    }
    
    private static Field registryRegistryFieldFromBuiltInRegistries(final Class<?> registryClass) {
        final Class<?> builtInRegistriesClass = CraftBukkitReflection.needMCClass("core.registries.BuiltInRegistries");
        return Arrays.stream(builtInRegistriesClass.getDeclaredFields()).filter(it -> {
            if (!it.getType().equals(registryClass) || !Modifier.isStatic(it.getModifiers())) {
                return false;
            }
            else {
                final Type genericType = it.getGenericType();
                if (!(genericType instanceof ParameterizedType)) {
                    return false;
                }
                else {
                    Type valueType;
                    for (valueType = ((ParameterizedType)genericType).getActualTypeArguments()[0]; valueType instanceof WildcardType; valueType = ((WildcardType)valueType).getUpperBounds()[0]) {}
                    return GenericTypeReflector.erase(valueType).equals(registryClass);
                }
            }
        }).findFirst().orElseThrow(() -> new IllegalStateException("Could not find Registry Registry field"));
    }
    
    static {
        RESOURCE_LOCATION_CLASS = CraftBukkitReflection.needNMSClassOrElse("MinecraftKey", "net.minecraft.resources.MinecraftKey", "net.minecraft.resources.ResourceLocation");
        RESOURCE_LOCATION_CTR = CraftBukkitReflection.needConstructor(RegistryReflection.RESOURCE_LOCATION_CLASS, String.class);
        if (CraftBukkitReflection.MAJOR_REVISION < 17) {
            REGISTRY_REGISTRY = null;
            REGISTRY_GET = null;
            REGISTRY_KEY = null;
        }
        else {
            final Class<?> registryClass = CraftBukkitReflection.firstNonNullOrThrow(() -> "Registry", CraftBukkitReflection.findMCClass("core.IRegistry"), CraftBukkitReflection.findMCClass("core.Registry"));
            (REGISTRY_REGISTRY = registryRegistryField(registryClass)).setAccessible(true);
            final Class<?> resourceLocationClass = CraftBukkitReflection.firstNonNullOrThrow(() -> "ResourceLocation class", CraftBukkitReflection.findMCClass("resources.ResourceLocation"), CraftBukkitReflection.findMCClass("resources.MinecraftKey"));
            REGISTRY_GET = Arrays.stream(registryClass.getDeclaredMethods()).filter(it -> it.getParameterCount() == 1 && it.getParameterTypes()[0].equals(resourceLocationClass) && it.getReturnType().equals(Object.class)).findFirst().orElseThrow(() -> new IllegalStateException("Could not find Registry#get(ResourceLocation)"));
            final Class<?> resourceKeyClass = CraftBukkitReflection.needMCClass("resources.ResourceKey");
            REGISTRY_KEY = Arrays.stream(registryClass.getDeclaredMethods()).filter(m -> m.getParameterCount() == 0 && m.getReturnType().equals(resourceKeyClass)).findFirst().orElse(null);
        }
    }
}
