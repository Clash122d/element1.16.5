// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.bungeecord;

import ru.elementcraft.commons.__libraries__.com.google.gson.internal.Excluder;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.gson.TypeAdapterFactory;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.GsonBuilder;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.lang.reflect.Field;
import org.jetbrains.annotations.NotNull;

final class GsonInjections
{
    private GsonInjections() {
    }
    
    public static Field field(@NotNull final Class<?> klass, @NotNull final String name) throws NoSuchFieldException {
        final Field field = klass.getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }
    
    public static boolean injectGson(@NotNull final Gson existing, @NotNull final Consumer<GsonBuilder> accepter) {
        try {
            final Field factoriesField = field(Gson.class, "factories");
            final Field builderFactoriesField = field(GsonBuilder.class, "factories");
            final Field builderHierarchyFactoriesField = field(GsonBuilder.class, "hierarchyFactories");
            final GsonBuilder builder = new GsonBuilder();
            accepter.accept(builder);
            final List<TypeAdapterFactory> existingFactories = (List<TypeAdapterFactory>)factoriesField.get(existing);
            final List<TypeAdapterFactory> newFactories = new ArrayList<TypeAdapterFactory>();
            newFactories.addAll((Collection<? extends TypeAdapterFactory>)builderFactoriesField.get(builder));
            Collections.reverse(newFactories);
            newFactories.addAll((Collection<? extends TypeAdapterFactory>)builderHierarchyFactoriesField.get(builder));
            final List<TypeAdapterFactory> modifiedFactories = new ArrayList<TypeAdapterFactory>(existingFactories);
            final int index = findExcluderIndex(modifiedFactories);
            Collections.reverse(newFactories);
            for (final TypeAdapterFactory newFactory : newFactories) {
                modifiedFactories.add(index, newFactory);
            }
            factoriesField.set(existing, modifiedFactories);
            return true;
        }
        catch (final NoSuchFieldException | IllegalAccessException ex) {
            return false;
        }
    }
    
    private static int findExcluderIndex(@NotNull final List<TypeAdapterFactory> factories) {
        for (int i = 0, size = factories.size(); i < size; ++i) {
            final TypeAdapterFactory factory = factories.get(i);
            if (factory instanceof Excluder) {
                return i + 1;
            }
        }
        return 0;
    }
}
