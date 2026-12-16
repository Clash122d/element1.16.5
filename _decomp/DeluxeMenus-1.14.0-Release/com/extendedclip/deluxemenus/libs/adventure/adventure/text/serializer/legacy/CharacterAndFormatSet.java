// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.legacy;

import java.util.Collections;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.TextColor;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.format.TextFormat;
import java.util.List;

final class CharacterAndFormatSet
{
    static final CharacterAndFormatSet DEFAULT;
    final List<TextFormat> formats;
    final List<TextColor> colors;
    final String characters;
    
    static CharacterAndFormatSet of(final List<CharacterAndFormat> pairs) {
        final int size = pairs.size();
        final List<TextColor> colors = new ArrayList<TextColor>();
        final List<TextFormat> formats = new ArrayList<TextFormat>(size);
        final StringBuilder characters = new StringBuilder(size);
        for (int i = 0; i < size; ++i) {
            final CharacterAndFormat pair = pairs.get(i);
            characters.append(pair.character());
            final TextFormat format = pair.format();
            formats.add(format);
            if (format instanceof TextColor) {
                colors.add((TextColor)format);
            }
        }
        if (formats.size() != characters.length()) {
            throw new IllegalStateException("formats length differs from characters length");
        }
        return new CharacterAndFormatSet(Collections.unmodifiableList((List<? extends TextFormat>)formats), Collections.unmodifiableList((List<? extends TextColor>)colors), characters.toString());
    }
    
    CharacterAndFormatSet(final List<TextFormat> formats, final List<TextColor> colors, final String characters) {
        this.formats = formats;
        this.colors = colors;
        this.characters = characters;
    }
    
    static {
        DEFAULT = of(CharacterAndFormat.defaults());
    }
}
