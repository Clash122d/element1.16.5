// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.TAB;

public enum EnumChatFormat
{
    BLACK(0, '0', 0), 
    DARK_BLUE(1, '1', 170), 
    DARK_GREEN(2, '2', 43520), 
    DARK_AQUA(3, '3', 43690), 
    DARK_RED(4, '4', 11141120), 
    DARK_PURPLE(5, '5', 11141290), 
    GOLD(6, '6', 16755200), 
    GRAY(7, '7', 11184810), 
    DARK_GRAY(8, '8', 5592405), 
    BLUE(9, '9', 5592575), 
    GREEN(10, 'a', 5635925), 
    AQUA(11, 'b', 5636095), 
    RED(12, 'c', 16733525), 
    LIGHT_PURPLE(13, 'd', 16733695), 
    YELLOW(14, 'e', 16777045), 
    WHITE(15, 'f', 16777215), 
    OBFUSCATED(16, 'k'), 
    BOLD(17, 'l'), 
    STRIKETHROUGH(18, 'm'), 
    UNDERLINE(19, 'n'), 
    ITALIC(20, 'o'), 
    RESET(21, 'r');
    
    private int networkId;
    private char character;
    private int red;
    private int green;
    private int blue;
    
    private EnumChatFormat(final int networkId, final char character, final int hexColor) {
        this(networkId, character);
        this.red = (hexColor >> 16 & 0xFF);
        this.green = (hexColor >> 8 & 0xFF);
        this.blue = (hexColor & 0xFF);
    }
    
    private EnumChatFormat(final int networkId, final char character) {
        this.networkId = networkId;
        this.character = character;
    }
    
    public int getNetworkId() {
        return this.networkId;
    }
    
    public int getRed() {
        return this.red;
    }
    
    public int getGreen() {
        return this.green;
    }
    
    public int getBlue() {
        return this.blue;
    }
    
    public static EnumChatFormat getByChar(final char c) {
        for (final EnumChatFormat format : values()) {
            if (format.character == c) {
                return format;
            }
        }
        return null;
    }
    
    public static EnumChatFormat lastColorsOf(final String string) {
        if (string == null || string.length() == 0) {
            return EnumChatFormat.WHITE;
        }
        final String last = TAB.getInstance().getPlaceholderManager().getLastColors(IChatBaseComponent.fromColoredText(string).toLegacyText());
        if (last != null && last.length() > 0) {
            final char c = last.toCharArray()[1];
            for (final EnumChatFormat e : values()) {
                if (e.character == c) {
                    return e;
                }
            }
        }
        return EnumChatFormat.WHITE;
    }
    
    public String getFormat() {
        return "§" + this.character;
    }
    
    public static EnumChatFormat fromRGBExact(final int red, final int green, final int blue) {
        for (final EnumChatFormat format : values()) {
            if (format.red == red && format.green == green && format.blue == blue) {
                return format;
            }
        }
        return null;
    }
}
