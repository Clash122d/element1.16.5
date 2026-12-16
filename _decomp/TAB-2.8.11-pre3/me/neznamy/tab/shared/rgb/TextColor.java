// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.rgb;

import me.neznamy.tab.shared.packets.EnumChatFormat;

public class TextColor
{
    private int red;
    private int green;
    private int blue;
    private EnumChatFormat legacyColor;
    
    public TextColor(final String hexCode) {
        final int hexColor = Integer.parseInt(hexCode, 16);
        this.red = (hexColor >> 16 & 0xFF);
        this.green = (hexColor >> 8 & 0xFF);
        this.blue = (hexColor & 0xFF);
        this.loadClosestColor();
    }
    
    public TextColor(final EnumChatFormat legacyColor) {
        this.red = legacyColor.getRed();
        this.green = legacyColor.getGreen();
        this.blue = legacyColor.getBlue();
        this.legacyColor = legacyColor;
    }
    
    public TextColor(final int red, final int green, final int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.loadClosestColor();
    }
    
    public TextColor(final int red, final int green, final int blue, final EnumChatFormat legacyColor) {
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.legacyColor = legacyColor;
    }
    
    private void loadClosestColor() {
        double minDist = 9999.0;
        this.legacyColor = EnumChatFormat.WHITE;
        for (final EnumChatFormat color : EnumChatFormat.values()) {
            final int rDiff = (int)Math.pow(color.getRed() - this.red, 2.0);
            final int gDiff = (int)Math.pow(color.getGreen() - this.green, 2.0);
            final int bDiff = (int)Math.pow(color.getBlue() - this.blue, 2.0);
            final double dist = Math.sqrt(rDiff + gDiff + bDiff);
            if (dist < minDist) {
                minDist = dist;
                this.legacyColor = color;
            }
        }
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
    
    public EnumChatFormat getLegacyColor() {
        return this.legacyColor;
    }
    
    public String toString(final boolean rgbClient) {
        if (!rgbClient) {
            return this.legacyColor.toString().toLowerCase();
        }
        final EnumChatFormat legacyEquivalent = EnumChatFormat.fromRGBExact(this.red, this.green, this.blue);
        if (legacyEquivalent != null) {
            return legacyEquivalent.toString().toLowerCase();
        }
        return "#" + this.toHexString();
    }
    
    public String toHexString() {
        String s;
        for (s = Integer.toHexString((this.red << 16) + (this.green << 8) + this.blue); s.length() < 6; s = "0" + s) {}
        return s;
    }
    
    public static TextColor fromString(final String string) {
        if (string == null) {
            return null;
        }
        if (string.startsWith("#")) {
            return new TextColor(string.substring(1));
        }
        return new TextColor(EnumChatFormat.valueOf(string.toUpperCase()));
    }
}
