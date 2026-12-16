// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal;

import java.util.Arrays;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.lang.reflect.Field;
import com.google.common.base.Suppliers;
import java.util.Map;
import java.util.function.Supplier;
import com.mojang.brigadier.arguments.ArgumentType;
import org.bukkit.NamespacedKey;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class MinecraftArgumentTypes
{
    private static final ArgumentTypeGetter ARGUMENT_TYPE_GETTER;
    
    private MinecraftArgumentTypes() {
    }
    
    public static Class<? extends ArgumentType<?>> getClassByKey(final NamespacedKey key) throws IllegalArgumentException {
        return MinecraftArgumentTypes.ARGUMENT_TYPE_GETTER.getClassByKey(key);
    }
    
    static {
        if (CraftBukkitReflection.classExists("org.bukkit.entity.Warden")) {
            ARGUMENT_TYPE_GETTER = new ArgumentTypeGetterImpl();
        }
        else {
            ARGUMENT_TYPE_GETTER = new LegacyArgumentTypeGetter();
        }
    }
    
    private static final class ArgumentTypeGetterImpl implements ArgumentTypeGetter
    {
        private final Supplier<Object> argumentRegistry;
        private final Map<?, ?> byClassMap;
        
        private ArgumentTypeGetterImpl() {
            this.argumentRegistry = (Supplier<Object>)Suppliers.memoize(() -> RegistryReflection.registryByName("command_argument_type"));
            try {
                final Field declaredField = CraftBukkitReflection.needMCClass("commands.synchronization.ArgumentTypeInfos").getDeclaredFields()[0];
                declaredField.setAccessible(true);
                this.byClassMap = (Map)declaredField.get(null);
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
        
        @Override
        public Class<? extends ArgumentType<?>> getClassByKey(final NamespacedKey key) throws IllegalArgumentException {
            final Object argTypeInfo = RegistryReflection.get(this.argumentRegistry.get(), key.getNamespace() + ":" + key.getKey());
            for (final Map.Entry<?, ?> entry : this.byClassMap.entrySet()) {
                if (entry.getValue() == argTypeInfo) {
                    return (Class)entry.getKey();
                }
            }
            throw new IllegalArgumentException(key.toString());
        }
    }
    
    private static final class LegacyArgumentTypeGetter implements ArgumentTypeGetter
    {
        private static final Constructor<?> MINECRAFT_KEY_CONSTRUCTOR;
        private static final Method ARGUMENT_REGISTRY_GET_BY_KEY_METHOD;
        private static final Field BY_CLASS_MAP_FIELD;
        
        @Override
        public Class<? extends ArgumentType<?>> getClassByKey(final NamespacedKey key) throws IllegalArgumentException {
            try {
                final Object minecraftKey = LegacyArgumentTypeGetter.MINECRAFT_KEY_CONSTRUCTOR.newInstance(key.getNamespace(), key.getKey());
                final Object entry = LegacyArgumentTypeGetter.ARGUMENT_REGISTRY_GET_BY_KEY_METHOD.invoke(null, minecraftKey);
                if (entry == null) {
                    throw new IllegalArgumentException(key.toString());
                }
                final Map<Class<?>, Object> map = (Map<Class<?>, Object>)LegacyArgumentTypeGetter.BY_CLASS_MAP_FIELD.get(null);
                for (final Map.Entry<Class<?>, Object> mapEntry : map.entrySet()) {
                    if (mapEntry.getValue() == entry) {
                        return mapEntry.getKey();
                    }
                }
                throw new IllegalArgumentException(key.toString());
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
        
        static {
            try {
                Class<?> minecraftKey;
                Class<?> argumentRegistry;
                if (CraftBukkitReflection.findMCClass("resources.ResourceLocation") != null) {
                    minecraftKey = CraftBukkitReflection.needMCClass("resources.ResourceLocation");
                    argumentRegistry = CraftBukkitReflection.needMCClass("commands.synchronization.ArgumentTypes");
                }
                else {
                    minecraftKey = CraftBukkitReflection.needNMSClassOrElse("MinecraftKey", "net.minecraft.resources.MinecraftKey");
                    argumentRegistry = CraftBukkitReflection.needNMSClassOrElse("ArgumentRegistry", "net.minecraft.commands.synchronization.ArgumentRegistry");
                }
                (MINECRAFT_KEY_CONSTRUCTOR = minecraftKey.getConstructor(String.class, String.class)).setAccessible(true);
                (ARGUMENT_REGISTRY_GET_BY_KEY_METHOD = Arrays.stream(argumentRegistry.getDeclaredMethods()).filter(method -> method.getParameterCount() == 1).filter(method -> minecraftKey.equals(method.getParameterTypes()[0])).findFirst().orElseThrow((Supplier<? extends Throwable>)NoSuchMethodException::new)).setAccessible(true);
                (BY_CLASS_MAP_FIELD = Arrays.stream(argumentRegistry.getDeclaredFields()).filter(field -> Modifier.isStatic(field.getModifiers())).filter(field -> field.getType().equals(Map.class)).filter(field -> {
                    final ParameterizedType parameterizedType = (ParameterizedType)field.getGenericType();
                    final Type param = parameterizedType.getActualTypeArguments()[0];
                    return param instanceof ParameterizedType && ((ParameterizedType)param).getRawType().equals(Class.class);
                }).findFirst().orElseThrow((Supplier<? extends Throwable>)NoSuchFieldException::new)).setAccessible(true);
            }
            catch (final ReflectiveOperationException e) {
                throw new ExceptionInInitializerError(e);
            }
        }
    }
    
    private interface ArgumentTypeGetter
    {
        Class<? extends ArgumentType<?>> getClassByKey(final NamespacedKey key) throws IllegalArgumentException;
    }
}
