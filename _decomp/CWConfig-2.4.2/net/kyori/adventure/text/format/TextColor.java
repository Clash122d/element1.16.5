// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.format;

import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.util.HSVLike;
import net.kyori.adventure.util.RGBLike;
import net.kyori.examination.Examinable;

public interface TextColor extends Comparable<TextColor>, Examinable, RGBLike, StyleBuilderApplicable, TextFormat
{
    default TextColor color(final int value) {
        final int truncatedValue = value & 0xFFFFFF;
        final NamedTextColor named = NamedTextColor.ofExact(truncatedValue);
        return (named != null) ? named : new TextColorImpl(truncatedValue);
    }
    
    default TextColor color(final RGBLike rgb) {
        return color(rgb.red(), rgb.green(), rgb.blue());
    }
    
    default TextColor color(final HSVLike hsv) {
        final float s = hsv.s();
        final float v = hsv.v();
        if (s == 0.0f) {
            return color(v, v, v);
        }
        final float h = hsv.h() * 6.0f;
        final int i = (int)Math.floor(h);
        final float f = h - i;
        final float p = v * (1.0f - s);
        final float q = v * (1.0f - s * f);
        final float t = v * (1.0f - s * (1.0f - f));
        if (i == 0) {
            return color(v, t, p);
        }
        if (i == 1) {
            return color(q, v, p);
        }
        if (i == 2) {
            return color(p, v, t);
        }
        if (i == 3) {
            return color(p, q, v);
        }
        if (i == 4) {
            return color(t, p, v);
        }
        return color(v, p, q);
    }
    
    default TextColor color(final int r, final int g, final int b) {
        return color((r & 0xFF) << 16 | (g & 0xFF) << 8 | (b & 0xFF));
    }
    
    default TextColor color(final float r, final float g, final float b) {
        return color((int)(r * 255.0f), (int)(g * 255.0f), (int)(b * 255.0f));
    }
    
    default TextColor fromHexString(final String string) {
        if (string.startsWith("#")) {
            try {
                final int hex = Integer.parseInt(string.substring(1), 16);
                return color(hex);
            }
            catch (final NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
    
    default TextColor fromCSSHexString(final String string) {
        if (!string.startsWith("#")) {
            return null;
        }
        final String hexString = string.substring(1);
        if (hexString.length() != 3 && hexString.length() != 6) {
            return null;
        }
        int hex;
        try {
            hex = Integer.parseInt(hexString, 16);
        }
        catch (final NumberFormatException e) {
            return null;
        }
        if (hexString.length() == 6) {
            return color(hex);
        }
        final int red = (hex & 0xF00) >> 8 | (hex & 0xF00) >> 4;
        final int green = (hex & 0xF0) >> 4 | (hex & 0xF0);
        final int blue = (hex & 0xF) << 4 | (hex & 0xF);
        return color(red, green, blue);
    }
    
    int value();
    
    default String asHexString() {
        return String.format("#%06x", this.value());
    }
    
    default int red() {
        return this.value() >> 16 & 0xFF;
    }
    
    default int green() {
        return this.value() >> 8 & 0xFF;
    }
    
    default int blue() {
        return this.value() & 0xFF;
    }
    
    default void styleApply(final Style.Builder style) {
        style.color(this);
    }
    
    default int compareTo(final TextColor that) {
        return Integer.compare(this.value(), that.value());
    }
    
    default Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("value", this.asHexString()));
    }
}
