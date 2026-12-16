// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.Index;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.ScalarSerializer;

final class IndexSerializer<T> extends ScalarSerializer<T>
{
    private final Index<String, T> idx;
    
    IndexSerializer(@NotNull final TypeToken<T> type, @NotNull final Index<String, T> idx) {
        super(type);
        this.idx = idx;
    }
    
    @NotNull
    @Override
    public T deserialize(@NotNull final Type type, @NotNull final Object obj) throws SerializationException {
        final T value = this.idx.value(obj.toString());
        if (value == null) {
            throw new SerializationException("No value for key '" + obj + "' in index for type " + this.type());
        }
        return value;
    }
    
    public Object serialize(@NotNull final T item, @NotNull final Predicate<Class<?>> typeSupported) {
        return this.idx.key(item);
    }
}
