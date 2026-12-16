// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.NamedTextColor;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.ScalarSerializer;

final class TextColorSerializer extends ScalarSerializer<TextColor>
{
    static final TextColorSerializer INSTANCE;
    
    private TextColorSerializer() {
        super(TextColor.class);
    }
    
    @Override
    public TextColor deserialize(@NotNull final Type type, @NotNull final Object obj) throws SerializationException {
        if (obj instanceof Number) {
            return TextColor.color(((Number)obj).intValue());
        }
        if (!(obj instanceof CharSequence)) {
            throw new SerializationException("Text colors must either be strings or integers");
        }
        final String value = obj.toString();
        TextColor result;
        if (value.startsWith("#")) {
            result = TextColor.fromHexString(value);
        }
        else {
            result = NamedTextColor.NAMES.value(value);
        }
        if (result == null) {
            throw new SerializationException("Could not convert '" + value + "' into a TextColor");
        }
        return result;
    }
    
    public Object serialize(@NotNull final TextColor item, @NotNull final Predicate<Class<?>> typeSupported) {
        if (item instanceof NamedTextColor) {
            return NamedTextColor.NAMES.key((NamedTextColor)item);
        }
        return item.asHexString();
    }
    
    static {
        INSTANCE = new TextColorSerializer();
    }
}
