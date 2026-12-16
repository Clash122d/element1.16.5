// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.utils;

import java.util.Objects;
import java.util.Iterator;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.core.TextFormatting;

public class LegacyStringUtils
{
    public static LegacyStyle getStyleAt(final String s, final int position, final boolean unknownWhite) {
        return getStyleAt(s, position, c -> {
            final TextFormatting formatting = TextFormatting.getByCode(c);
            if (formatting == null) {
                if (unknownWhite) {
                    return TextFormatting.WHITE;
                }
                else {
                    return null;
                }
            }
            else {
                return formatting;
            }
        });
    }
    
    public static LegacyStyle getStyleAt(final String s, final int position, final Function<Character, TextFormatting> formattingResolver) {
        final char[] chars = s.toCharArray();
        final LegacyStyle legacyStyle = new LegacyStyle();
        for (int i = 0; i < Math.min(chars.length, position); ++i) {
            final char c = chars[i];
            if (c == '§' && i + 1 < chars.length) {
                final char code = chars[++i];
                final TextFormatting formatting = formattingResolver.apply(code);
                if (formatting != null) {
                    if (TextFormatting.RESET.equals(formatting)) {
                        legacyStyle.setColor(null);
                        legacyStyle.getStyles().clear();
                    }
                    else if (formatting.isColor()) {
                        legacyStyle.setColor(formatting);
                        legacyStyle.getStyles().clear();
                    }
                    else {
                        legacyStyle.getStyles().add(formatting);
                    }
                }
            }
        }
        return legacyStyle;
    }
    
    public static String[] split(final String s, final String split, final boolean unknownWhite) {
        return split(s, split, c -> {
            final TextFormatting formatting = TextFormatting.getByCode(c);
            if (formatting == null) {
                if (unknownWhite) {
                    return TextFormatting.WHITE;
                }
                else {
                    return null;
                }
            }
            else {
                return formatting;
            }
        });
    }
    
    public static String[] split(final String s, final String split, final Function<Character, TextFormatting> formattingResolver) {
        final String[] parts = s.split(Pattern.quote(split));
        for (int i = 1; i < parts.length; ++i) {
            final String prev = parts[i - 1];
            final LegacyStyle style = getStyleAt(prev, prev.length(), formattingResolver);
            parts[i] = style.toLegacy() + parts[i];
        }
        return parts;
    }
    
    public static class LegacyStyle
    {
        private TextFormatting color;
        private final Set<TextFormatting> styles;
        
        private LegacyStyle() {
            this.color = null;
            this.styles = new HashSet<TextFormatting>();
        }
        
        public void setColor(@Nullable final TextFormatting color) {
            this.color = color;
        }
        
        @Nullable
        public TextFormatting getColor() {
            return this.color;
        }
        
        @Nonnull
        public Set<TextFormatting> getStyles() {
            return this.styles;
        }
        
        public String toLegacy() {
            final StringBuilder out = new StringBuilder();
            if (this.color != null) {
                out.append(this.color.toLegacy());
            }
            for (final TextFormatting style : this.styles) {
                out.append(style.toLegacy());
            }
            return out.toString();
        }
        
        @Override
        public String toString() {
            return "LegacyStyle{color=" + this.color + ", styles=" + this.styles + '}';
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final LegacyStyle that = (LegacyStyle)o;
            return Objects.equals(this.color, that.color) && Objects.equals(this.styles, that.styles);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.color, this.styles);
        }
    }
}
