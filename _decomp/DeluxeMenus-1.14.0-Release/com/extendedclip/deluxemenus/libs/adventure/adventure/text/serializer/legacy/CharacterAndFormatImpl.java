// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.legacy;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import com.extendedclip.deluxemenus.libs.adventure.examination.Examinable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.internal.Internals;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.TextFormat;

final class CharacterAndFormatImpl implements CharacterAndFormat
{
    private final char character;
    private final TextFormat format;
    
    CharacterAndFormatImpl(final char character, @NotNull final TextFormat format) {
        this.character = character;
        this.format = Objects.requireNonNull(format, "format");
    }
    
    @Override
    public char character() {
        return this.character;
    }
    
    @NotNull
    @Override
    public TextFormat format() {
        return this.format;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CharacterAndFormatImpl)) {
            return false;
        }
        final CharacterAndFormatImpl that = (CharacterAndFormatImpl)other;
        return this.character == that.character && this.format.equals(that.format);
    }
    
    @Override
    public int hashCode() {
        int result = this.character;
        result = 31 * result + this.format.hashCode();
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return Internals.toString(this);
    }
    
    static final class Defaults
    {
        static final List<CharacterAndFormat> DEFAULTS;
        
        private Defaults() {
        }
        
        static List<CharacterAndFormat> createDefaults() {
            final List<CharacterAndFormat> formats = new ArrayList<CharacterAndFormat>(22);
            formats.add(CharacterAndFormat.BLACK);
            formats.add(CharacterAndFormat.DARK_BLUE);
            formats.add(CharacterAndFormat.DARK_GREEN);
            formats.add(CharacterAndFormat.DARK_AQUA);
            formats.add(CharacterAndFormat.DARK_RED);
            formats.add(CharacterAndFormat.DARK_PURPLE);
            formats.add(CharacterAndFormat.GOLD);
            formats.add(CharacterAndFormat.GRAY);
            formats.add(CharacterAndFormat.DARK_GRAY);
            formats.add(CharacterAndFormat.BLUE);
            formats.add(CharacterAndFormat.GREEN);
            formats.add(CharacterAndFormat.AQUA);
            formats.add(CharacterAndFormat.RED);
            formats.add(CharacterAndFormat.LIGHT_PURPLE);
            formats.add(CharacterAndFormat.YELLOW);
            formats.add(CharacterAndFormat.WHITE);
            formats.add(CharacterAndFormat.OBFUSCATED);
            formats.add(CharacterAndFormat.BOLD);
            formats.add(CharacterAndFormat.STRIKETHROUGH);
            formats.add(CharacterAndFormat.UNDERLINED);
            formats.add(CharacterAndFormat.ITALIC);
            formats.add(CharacterAndFormat.RESET);
            return Collections.unmodifiableList((List<? extends CharacterAndFormat>)formats);
        }
        
        static {
            DEFAULTS = createDefaults();
        }
    }
}
