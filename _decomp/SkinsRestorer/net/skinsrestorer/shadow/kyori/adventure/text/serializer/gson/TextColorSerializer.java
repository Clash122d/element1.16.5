// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.serializer.gson;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.google.gson.stream.JsonReader;
import java.util.Locale;
import java.io.IOException;
import net.skinsrestorer.shadow.kyori.adventure.text.format.NamedTextColor;
import net.skinsrestorer.shadow.google.gson.stream.JsonWriter;
import net.skinsrestorer.shadow.kyori.adventure.text.format.TextColor;
import net.skinsrestorer.shadow.google.gson.TypeAdapter;

final class TextColorSerializer extends TypeAdapter<TextColor>
{
    static final TypeAdapter<TextColor> INSTANCE;
    static final TypeAdapter<TextColor> DOWNSAMPLE_COLOR;
    private final boolean downsampleColor;
    
    private TextColorSerializer(final boolean downsampleColor) {
        this.downsampleColor = downsampleColor;
    }
    
    @Override
    public void write(final JsonWriter out, final TextColor value) throws IOException {
        if (value instanceof NamedTextColor) {
            out.value(NamedTextColor.NAMES.key((NamedTextColor)value));
        }
        else if (this.downsampleColor) {
            out.value(NamedTextColor.NAMES.key(NamedTextColor.nearestTo(value)));
        }
        else {
            out.value(asUpperCaseHexString(value));
        }
    }
    
    private static String asUpperCaseHexString(final TextColor color) {
        return String.format(Locale.ROOT, "%c%06X", '#', color.value());
    }
    
    @Nullable
    @Override
    public TextColor read(final JsonReader in) throws IOException {
        final TextColor color = fromString(in.nextString());
        if (color == null) {
            return null;
        }
        return this.downsampleColor ? NamedTextColor.nearestTo(color) : color;
    }
    
    @Nullable
    static TextColor fromString(@NotNull final String value) {
        if (value.startsWith("#")) {
            return TextColor.fromHexString(value);
        }
        return NamedTextColor.NAMES.value(value);
    }
    
    static {
        INSTANCE = new TextColorSerializer(false).nullSafe();
        DOWNSAMPLE_COLOR = new TextColorSerializer(true).nullSafe();
    }
}
