// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import java.util.function.Predicate;
import java.time.format.DateTimeParseException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import java.time.Duration;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.ScalarSerializer;

final class DurationSerializer extends ScalarSerializer<Duration>
{
    static final DurationSerializer INSTANCE;
    
    private DurationSerializer() {
        super(Duration.class);
    }
    
    @Override
    public Duration deserialize(@NotNull final Type type, @NotNull final Object obj) throws SerializationException {
        if (obj instanceof CharSequence) {
            String value = obj.toString();
            if (!value.startsWith("P") && !value.startsWith("p")) {
                value = "P" + value;
            }
            try {
                return Duration.parse(value);
            }
            catch (final DateTimeParseException ex) {
                throw new SerializationException(ex);
            }
        }
        throw new SerializationException("Value was not of appropriate type");
    }
    
    public Object serialize(@NotNull final Duration item, @NotNull final Predicate<Class<?>> typeSupported) {
        return item.toString();
    }
    
    static {
        INSTANCE = new DurationSerializer();
    }
}
