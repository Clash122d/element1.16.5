// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.transformation;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.NodePath;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.TypeToken;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurateException;

@FunctionalInterface
public interface TransformAction
{
    default TransformAction remove() {
        return (path, value) -> {
            value.raw(null);
            return null;
        };
    }
    
    default TransformAction rename(final Object newKey) {
        return (path, value) -> {
            final Object[] arr = path.array();
            if (arr.length == 0) {
                throw new ConfigurateException(value, "The root node cannot be renamed!");
            }
            else {
                arr[arr.length - 1] = newKey;
                return arr;
            }
        };
    }
    
    default <V> TransformAction set(final TypeToken<V> type, final V value) {
        return (path, node) -> {
            node.set(type, value);
            return null;
        };
    }
    
    default <V> TransformAction set(final TypeToken<V> type, final Supplier<V> valueSupplier) {
        return (path, value) -> {
            value.set(type, valueSupplier.get());
            return null;
        };
    }
    
    default <V> TransformAction set(final Class<V> type, final Supplier<V> valueSupplier) {
        return (path, value) -> {
            value.set(type, valueSupplier.get());
            return null;
        };
    }
    
    Object[] visitPath(final NodePath path, final ConfigurationNode value) throws ConfigurateException;
}
