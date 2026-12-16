// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.core;

import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Iterator;
import javax.annotation.Nullable;
import java.util.Map;

public class TextFormatting
{
    public static final Map<String, TextFormatting> ALL;
    public static final Map<String, TextFormatting> COLORS;
    public static final Map<String, TextFormatting> FORMATTINGS;
    public static final char COLOR_CHAR = '§';
    public static final TextFormatting BLACK;
    public static final TextFormatting DARK_BLUE;
    public static final TextFormatting DARK_GREEN;
    public static final TextFormatting DARK_AQUA;
    public static final TextFormatting DARK_RED;
    public static final TextFormatting DARK_PURPLE;
    public static final TextFormatting GOLD;
    public static final TextFormatting GRAY;
    public static final TextFormatting DARK_GRAY;
    public static final TextFormatting BLUE;
    public static final TextFormatting GREEN;
    public static final TextFormatting AQUA;
    public static final TextFormatting RED;
    public static final TextFormatting LIGHT_PURPLE;
    public static final TextFormatting YELLOW;
    public static final TextFormatting WHITE;
    public static final TextFormatting OBFUSCATED;
    public static final TextFormatting BOLD;
    public static final TextFormatting STRIKETHROUGH;
    public static final TextFormatting UNDERLINE;
    public static final TextFormatting ITALIC;
    public static final TextFormatting RESET;
    private final Type type;
    private final int ordinal;
    private final String name;
    private final char code;
    private final int rgbValue;
    
    @Nullable
    public static TextFormatting getByOrdinal(final int ordinal) {
        return TextFormatting.ALL.values().stream().filter(formatting -> formatting.ordinal == ordinal).findFirst().orElse(null);
    }
    
    @Nullable
    public static TextFormatting getByName(final String name) {
        return TextFormatting.ALL.get(name.toLowerCase());
    }
    
    @Nullable
    public static TextFormatting getByCode(final char code) {
        for (final TextFormatting formatting : TextFormatting.ALL.values()) {
            if (formatting.getCode() == code) {
                return formatting;
            }
        }
        return null;
    }
    
    @Nullable
    public static TextFormatting parse(final String s) {
        if (s.startsWith("#")) {
            try {
                return new TextFormatting(Integer.parseInt(s.substring(1), 16));
            }
            catch (final NumberFormatException e) {
                return null;
            }
        }
        return getByName(s);
    }
    
    public static TextFormatting getClosestFormattingColor(final int rgb) {
        final int r = rgb >> 16 & 0xFF;
        final int g = rgb >> 8 & 0xFF;
        final int b = rgb & 0xFF;
        TextFormatting closest = null;
        int closestDistance = Integer.MAX_VALUE;
        for (final TextFormatting color : TextFormatting.COLORS.values()) {
            final int colorR = color.getRgbValue() >> 16 & 0xFF;
            final int colorG = color.getRgbValue() >> 8 & 0xFF;
            final int colorB = color.getRgbValue() & 0xFF;
            final int distance = (r - colorR) * (r - colorR) + (g - colorG) * (g - colorG) + (b - colorB) * (b - colorB);
            if (distance < closestDistance) {
                closest = color;
                closestDistance = distance;
            }
        }
        return closest;
    }
    
    private TextFormatting(final String name, final char code, final int rgbValue) {
        this.type = Type.COLOR;
        this.ordinal = TextFormatting.ALL.size();
        this.name = name;
        this.code = code;
        this.rgbValue = rgbValue;
        TextFormatting.ALL.put(name, this);
        TextFormatting.COLORS.put(name, this);
    }
    
    private TextFormatting(final String name, final char code) {
        this.type = Type.FORMATTING;
        this.ordinal = TextFormatting.ALL.size();
        this.name = name;
        this.code = code;
        this.rgbValue = -1;
        TextFormatting.ALL.put(name, this);
        TextFormatting.FORMATTINGS.put(name, this);
    }
    
    public TextFormatting(final int rgbValue) {
        this.type = Type.RGB;
        this.ordinal = -1;
        this.name = "RGB_COLOR";
        this.code = '\0';
        this.rgbValue = (rgbValue & 0xFFFFFF);
    }
    
    public boolean isColor() {
        return Type.COLOR.equals(this.type) || Type.RGB.equals(this.type);
    }
    
    public boolean isFormattingColor() {
        return Type.COLOR.equals(this.type);
    }
    
    public boolean isRGBColor() {
        return Type.RGB.equals(this.type);
    }
    
    public boolean isFormatting() {
        return Type.FORMATTING.equals(this.type);
    }
    
    public int getOrdinal() {
        return this.ordinal;
    }
    
    public String getName() {
        return this.name;
    }
    
    public char getCode() {
        return this.code;
    }
    
    public int getRgbValue() {
        return this.rgbValue;
    }
    
    public String toLegacy() {
        return String.valueOf('§') + this.code;
    }
    
    public String serialize() {
        if (Type.RGB.equals(this.type)) {
            return "#" + String.format("%06X", this.rgbValue);
        }
        return this.name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TextFormatting that = (TextFormatting)o;
        return this.code == that.code && this.rgbValue == that.rgbValue && this.type == that.type && Objects.equals(this.name, that.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.name, this.code, this.rgbValue);
    }
    
    @Override
    public String toString() {
        return "TextFormatting{type=" + this.type + ", name='" + this.name + '\'' + ", code=" + this.code + ", rgbValue=" + this.rgbValue + "}";
    }
    
    static {
        ALL = new LinkedHashMap<String, TextFormatting>();
        COLORS = new LinkedHashMap<String, TextFormatting>();
        FORMATTINGS = new LinkedHashMap<String, TextFormatting>();
        BLACK = new TextFormatting("black", '0', 0);
        DARK_BLUE = new TextFormatting("dark_blue", '1', 170);
        DARK_GREEN = new TextFormatting("dark_green", '2', 43520);
        DARK_AQUA = new TextFormatting("dark_aqua", '3', 43690);
        DARK_RED = new TextFormatting("dark_red", '4', 11141120);
        DARK_PURPLE = new TextFormatting("dark_purple", '5', 11141290);
        GOLD = new TextFormatting("gold", '6', 16755200);
        GRAY = new TextFormatting("gray", '7', 11184810);
        DARK_GRAY = new TextFormatting("dark_gray", '8', 5592405);
        BLUE = new TextFormatting("blue", '9', 5592575);
        GREEN = new TextFormatting("green", 'a', 5635925);
        AQUA = new TextFormatting("aqua", 'b', 5636095);
        RED = new TextFormatting("red", 'c', 16733525);
        LIGHT_PURPLE = new TextFormatting("light_purple", 'd', 16733695);
        YELLOW = new TextFormatting("yellow", 'e', 16777045);
        WHITE = new TextFormatting("white", 'f', 16777215);
        OBFUSCATED = new TextFormatting("obfuscated", 'k');
        BOLD = new TextFormatting("bold", 'l');
        STRIKETHROUGH = new TextFormatting("strikethrough", 'm');
        UNDERLINE = new TextFormatting("underline", 'n');
        ITALIC = new TextFormatting("italic", 'o');
        RESET = new TextFormatting("reset", 'r');
    }
    
    private enum Type
    {
        COLOR, 
        FORMATTING, 
        RGB;
    }
}
