// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.InvalidKeyException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.CoercionFailedException;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.ScalarSerializer;

final class KeySerializer extends ScalarSerializer<Key>
{
    static final KeySerializer INSTANCE;
    
    private KeySerializer() {
        super(Key.class);
    }
    
    @NotNull
    @Override
    public Key deserialize(@NotNull final Type type, @NotNull final Object obj) throws SerializationException {
        if (!(obj instanceof CharSequence)) {
            throw new CoercionFailedException(obj, "string");
        }
        try {
            return Key.key(obj.toString());
        }
        catch (final InvalidKeyException ex) {
            throw new SerializationException(ex);
        }
    }
    
    @NotNull
    public Object serialize(@NotNull final Key item, @NotNull final Predicate<Class<?>> typeSupported) {
        return item.asString();
    }
    
    static {
        INSTANCE = new KeySerializer();
    }
}
