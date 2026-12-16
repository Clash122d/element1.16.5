// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.platform.bukkit;

import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import dev.lone.LoneLibs.chat.Comp;
import com.google.gson.JsonElement;
import lonelibs.org.jetbrains.annotations.NotNull;
import java.lang.invoke.MethodHandle;
import com.google.gson.Gson;
import java.util.concurrent.atomic.AtomicReference;
import lonelibs.org.jetbrains.annotations.Nullable;
import lonelibs.org.jetbrains.annotations.ApiStatus;
import lonelibs.net.kyori.adventure.text.Component;
import lonelibs.net.kyori.adventure.text.serializer.ComponentSerializer;

@ApiStatus.Experimental
public final class MinecraftComponentSerializerPatched implements ComponentSerializer<Component, Component, Object>
{
    private static final MinecraftComponentSerializerPatched INSTANCE;
    @Nullable
    private static final Class<?> CLASS_JSON_DESERIALIZER;
    @Nullable
    private static final Class<?> CLASS_CHAT_COMPONENT;
    private static final AtomicReference<RuntimeException> INITIALIZATION_ERROR;
    private static final Gson MC_TEXT_GSON;
    private static final MethodHandle TEXT_SERIALIZER_DESERIALIZE;
    private static final MethodHandle TEXT_SERIALIZER_SERIALIZE;
    private static final MethodHandle TEXT_SERIALIZER_SERIALIZE_TREE;
    private static final boolean SUPPORTED;
    
    public static boolean isSupported() {
        return MinecraftComponentSerializerPatched.SUPPORTED;
    }
    
    @NotNull
    public static MinecraftComponentSerializerPatched get() {
        return MinecraftComponentSerializerPatched.INSTANCE;
    }
    
    @NotNull
    @Override
    public Component deserialize(@NotNull final Object input) {
        if (!MinecraftComponentSerializerPatched.SUPPORTED) {
            throw MinecraftComponentSerializerPatched.INITIALIZATION_ERROR.get();
        }
        try {
            JsonElement element;
            if (MinecraftComponentSerializerPatched.TEXT_SERIALIZER_SERIALIZE_TREE != null) {
                element = MinecraftComponentSerializerPatched.TEXT_SERIALIZER_SERIALIZE_TREE.invoke(input);
            }
            else {
                if (MinecraftComponentSerializerPatched.MC_TEXT_GSON == null) {
                    return ((ComponentSerializer<I, Component, String>)BukkitComponentSerializer.gson()).deserialize(MinecraftComponentSerializerPatched.TEXT_SERIALIZER_SERIALIZE.invoke(input));
                }
                element = MinecraftComponentSerializerPatched.MC_TEXT_GSON.toJsonTree(input);
            }
            return BukkitComponentSerializer.gson().serializer().fromJson(element, Component.class);
        }
        catch (final Throwable error) {
            throw new UnsupportedOperationException(error);
        }
    }
    
    @NotNull
    @Override
    public Object serialize(@NotNull final Component component) {
        if (!MinecraftComponentSerializerPatched.SUPPORTED) {
            throw MinecraftComponentSerializerPatched.INITIALIZATION_ERROR.get();
        }
        if (MinecraftComponentSerializerPatched.MC_TEXT_GSON != null) {
            final JsonElement json = Comp.componentToJsonTree(component);
            try {
                return MinecraftComponentSerializerPatched.MC_TEXT_GSON.fromJson(json, MinecraftComponentSerializerPatched.CLASS_CHAT_COMPONENT);
            }
            catch (final Throwable error) {
                throw new UnsupportedOperationException(error);
            }
        }
        try {
            return MinecraftComponentSerializerPatched.TEXT_SERIALIZER_DESERIALIZE.invoke((String)((ComponentSerializer<Component, O, String>)BukkitComponentSerializer.gson()).serialize(component));
        }
        catch (final Throwable error2) {
            throw new UnsupportedOperationException(error2);
        }
    }
    
    static {
        INSTANCE = new MinecraftComponentSerializerPatched();
        CLASS_JSON_DESERIALIZER = MinecraftReflection.findClass("com.goo".concat("gle.gson.JsonDeserializer"));
        CLASS_CHAT_COMPONENT = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("IChatBaseComponent"), MinecraftReflection.findMcClassName("network.chat.IChatBaseComponent"), MinecraftReflection.findMcClassName("network.chat.Component"));
        INITIALIZATION_ERROR = new AtomicReference<RuntimeException>(new UnsupportedOperationException());
        Gson gson = null;
        MethodHandle textSerializerDeserialize = null;
        MethodHandle textSerializerSerialize = null;
        MethodHandle textSerializerSerializeTree = null;
        try {
            if (MinecraftComponentSerializerPatched.CLASS_CHAT_COMPONENT != null) {
                final Class<?> chatSerializerClass = Arrays.stream(MinecraftComponentSerializerPatched.CLASS_CHAT_COMPONENT.getClasses()).filter(c -> {
                    if (MinecraftComponentSerializerPatched.CLASS_JSON_DESERIALIZER != null) {
                        return MinecraftComponentSerializerPatched.CLASS_JSON_DESERIALIZER.isAssignableFrom(c);
                    }
                    else {
                        c.getInterfaces();
                        final Class[] array;
                        final int length = array.length;
                        int i = 0;
                        while (i < length) {
                            final Class<?> itf = array[i];
                            if (itf.getSimpleName().equals("JsonDeserializer")) {
                                return true;
                            }
                            else {
                                ++i;
                            }
                        }
                        return false;
                    }
                }).findAny().orElse(MinecraftReflection.findNmsClass("ChatSerializer"));
                if (chatSerializerClass != null) {
                    final Field gsonField = Arrays.stream(chatSerializerClass.getDeclaredFields()).filter(m -> Modifier.isStatic(m.getModifiers())).filter(m -> m.getType().equals(Gson.class)).findFirst().orElse(null);
                    if (gsonField != null) {
                        gsonField.setAccessible(true);
                        if (gsonField.get(null) instanceof Gson) {
                            gson = (Gson)gsonField.get(null);
                        }
                    }
                }
                final List<Class<?>> candidates = new ArrayList<Class<?>>();
                if (chatSerializerClass != null) {
                    candidates.add(chatSerializerClass);
                }
                candidates.addAll(Arrays.asList(MinecraftComponentSerializerPatched.CLASS_CHAT_COMPONENT.getClasses()));
                for (final Class<?> serializerClass : candidates) {
                    final Method[] declaredMethods = serializerClass.getDeclaredMethods();
                    final Method deserialize = Arrays.stream(declaredMethods).filter(m -> Modifier.isStatic(m.getModifiers())).filter(m -> MinecraftComponentSerializerPatched.CLASS_CHAT_COMPONENT.isAssignableFrom(m.getReturnType())).filter(m -> m.getParameterCount() == 1 && m.getParameterTypes()[0].equals(String.class)).min(Comparator.comparing((Function<? super Method, ? extends Comparable>)Method::getName)).orElse(null);
                    final Method serialize = Arrays.stream(declaredMethods).filter(m -> Modifier.isStatic(m.getModifiers())).filter(m -> m.getReturnType().equals(String.class)).filter(m -> m.getParameterCount() == 1 && MinecraftComponentSerializerPatched.CLASS_CHAT_COMPONENT.isAssignableFrom(m.getParameterTypes()[0])).findFirst().orElse(null);
                    final Method serializeTree = Arrays.stream(declaredMethods).filter(m -> Modifier.isStatic(m.getModifiers())).filter(m -> m.getReturnType().equals(JsonElement.class)).filter(m -> m.getParameterCount() == 1 && MinecraftComponentSerializerPatched.CLASS_CHAT_COMPONENT.isAssignableFrom(m.getParameterTypes()[0])).findFirst().orElse(null);
                    if (deserialize != null) {
                        textSerializerDeserialize = MinecraftReflection.lookup().unreflect(deserialize);
                    }
                    if (serialize != null) {
                        textSerializerSerialize = MinecraftReflection.lookup().unreflect(serialize);
                    }
                    if (serializeTree != null) {
                        textSerializerSerializeTree = MinecraftReflection.lookup().unreflect(serializeTree);
                    }
                }
            }
        }
        catch (final Throwable error) {
            MinecraftComponentSerializerPatched.INITIALIZATION_ERROR.set(new UnsupportedOperationException("Error occurred during initialization", error));
        }
        MC_TEXT_GSON = gson;
        TEXT_SERIALIZER_DESERIALIZE = textSerializerDeserialize;
        TEXT_SERIALIZER_SERIALIZE = textSerializerSerialize;
        TEXT_SERIALIZER_SERIALIZE_TREE = textSerializerSerializeTree;
        SUPPORTED = (MinecraftComponentSerializerPatched.MC_TEXT_GSON != null || (MinecraftComponentSerializerPatched.TEXT_SERIALIZER_DESERIALIZE != null && MinecraftComponentSerializerPatched.TEXT_SERIALIZER_SERIALIZE != null));
    }
}
