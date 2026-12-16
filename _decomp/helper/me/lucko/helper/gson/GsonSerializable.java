// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson;

import javax.annotation.Nullable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import com.google.gson.JsonElement;
import javax.annotation.Nonnull;

public interface GsonSerializable
{
    @Nonnull
    default <T extends GsonSerializable> T deserialize(@Nonnull final Class<T> clazz, @Nonnull final JsonElement element) {
        final Method deserializeMethod = getDeserializeMethod(clazz);
        if (deserializeMethod == null) {
            throw new IllegalStateException("Class does not have a deserialize method accessible.");
        }
        try {
            return (T)deserializeMethod.invoke(null, element);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Nonnull
    default GsonSerializable deserializeRaw(@Nonnull final Class<?> clazz, @Nonnull final JsonElement element) {
        final Class<? extends GsonSerializable> typeCastedClass = clazz.asSubclass(GsonSerializable.class);
        return deserialize(typeCastedClass, element);
    }
    
    @Nullable
    default Method getDeserializeMethod(@Nonnull final Class<?> clazz) {
        if (!GsonSerializable.class.isAssignableFrom(clazz)) {
            return null;
        }
        Method deserializeMethod;
        try {
            deserializeMethod = clazz.getDeclaredMethod("deserialize", JsonElement.class);
            deserializeMethod.setAccessible(true);
        }
        catch (final Exception e) {
            return null;
        }
        if (!Modifier.isStatic(deserializeMethod.getModifiers())) {
            return null;
        }
        return deserializeMethod;
    }
    
    @Nonnull
    JsonElement serialize();
}
