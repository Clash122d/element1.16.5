// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer;

import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import java.util.function.Supplier;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.core.TextFormatting;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;

public class LegacyStringDeserializer
{
    public static ATextComponent parse(final String s, final boolean unknownWhite) {
        return parse(s, '§', unknownWhite);
    }
    
    public static ATextComponent parse(final String s, final char colorChar, final boolean unknownWhite) {
        return parse(s, colorChar, c -> {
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
    
    public static ATextComponent parse(final String s, final char colorChar, final Function<Character, TextFormatting> formattingResolver) {
        return parse(s, colorChar, Style::new, formattingResolver);
    }
    
    public static ATextComponent parse(final String s, final char colorChar, final Supplier<Style> styleSupplier, final Function<Character, TextFormatting> formattingResolver) {
        final char[] chars = s.toCharArray();
        Style style = styleSupplier.get();
        StringBuilder currentPart = new StringBuilder();
        final ATextComponent out = new StringComponent("");
        for (int i = 0; i < chars.length; ++i) {
            final char c = chars[i];
            if (c == colorChar) {
                if (i + 1 < chars.length) {
                    final char format = chars[++i];
                    final TextFormatting formatting = formattingResolver.apply(format);
                    if (formatting != null) {
                        if (currentPart.length() != 0) {
                            out.append(new StringComponent(currentPart.toString()).setStyle(style.copy()));
                            currentPart = new StringBuilder();
                            if (formatting.isColor() || TextFormatting.RESET.equals(formatting)) {
                                style = styleSupplier.get();
                            }
                        }
                        style.setFormatting(formatting);
                    }
                }
            }
            else {
                currentPart.append(c);
            }
        }
        if (currentPart.length() != 0) {
            out.append(new StringComponent(currentPart.toString()).setStyle(style));
        }
        if (out.getSiblings().size() == 1) {
            return out.getSiblings().get(0);
        }
        return out;
    }
}
