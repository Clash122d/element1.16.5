// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.util;

import java.util.Arrays;
import java.util.Random;

public class HexColor
{
    public static final HexColor RED;
    public static final HexColor GREEN;
    public static final HexColor BLUE;
    public static final HexColor WHITE;
    public static final HexColor BLACK;
    public static final HexColor CYAN;
    public static final HexColor MAGENTA;
    public static final HexColor YELLOW;
    protected static final char[] VALUES;
    protected static final HexColor[] RGB;
    protected static final HexColor[] CMY;
    protected static final HexColor[] DEFAULTS;
    private final String hexcode;
    
    public HexColor() {
        this("000000");
    }
    
    public HexColor(final int r, final int g, final int b) {
        this.hexcode = this.fromRGB(r, g, b);
    }
    
    public HexColor(String hexcode) {
        hexcode = hexcode.toLowerCase();
        if (hexcode.startsWith("#")) {
            hexcode = hexcode.substring(1);
        }
        if (!hexcode.matches("[0-9a-f]{6}")) {
            hexcode = "000000";
        }
        this.hexcode = hexcode;
    }
    
    public HexColor(final Random rand) {
        this(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
    }
    
    public static HexColor[] values() {
        return HexColor.DEFAULTS;
    }
    
    public static HexColor[] rgb() {
        return HexColor.RGB;
    }
    
    public static HexColor[] cmy() {
        return HexColor.CMY;
    }
    
    private String fromRGB(int r, int g, int b) {
        if (r < 0) {
            r = 0;
        }
        else if (r > 255) {
            r = 255;
        }
        if (g < 0) {
            g = 0;
        }
        else if (g > 255) {
            g = 255;
        }
        if (b < 0) {
            b = 0;
        }
        else if (b > 255) {
            b = 255;
        }
        final int[] rgb = { r, g, b };
        final StringBuilder hex = new StringBuilder();
        for (int i = 0; i < 3; ++i) {
            final int first = (int)Math.floor(rgb[i] / 16);
            final int second = rgb[i] % 16;
            hex.append(HexColor.VALUES[first]);
            hex.append(HexColor.VALUES[second]);
        }
        return hex.toString();
    }
    
    public HexColor add(final HexColor color) {
        final int[] a = this.toRGB();
        final int[] b = color.toRGB();
        final int[] outcome = { 0, 0, 0 };
        for (int i = 0; i < 3; ++i) {
            final int newVal = Math.min(Math.max(0, a[i] + b[i]), 255);
            outcome[i] = newVal;
        }
        return new HexColor(outcome[0], outcome[1], outcome[2]);
    }
    
    public HexColor subtract(final HexColor color) {
        final int[] a = this.toRGB();
        final int[] b = color.toRGB();
        final int[] outcome = { 0, 0, 0 };
        for (int i = 0; i < 3; ++i) {
            final int newVal = Math.min(Math.max(0, a[i] - b[i]), 255);
            outcome[i] = newVal;
        }
        return new HexColor(outcome[0], outcome[1], outcome[2]);
    }
    
    public int[] toRGB() {
        final String red = this.hexcode.substring(0, 2);
        final String green = this.hexcode.substring(2, 4);
        final String blue = this.hexcode.substring(4, 6);
        final char[] reds = red.toCharArray();
        final char[] greens = green.toCharArray();
        final char[] blues = blue.toCharArray();
        final int redVal = Arrays.binarySearch(HexColor.VALUES, reds[0]) * 16 + Arrays.binarySearch(HexColor.VALUES, reds[1]);
        final int greenVal = Arrays.binarySearch(HexColor.VALUES, greens[0]) * 16 + Arrays.binarySearch(HexColor.VALUES, greens[1]);
        final int blueVal = Arrays.binarySearch(HexColor.VALUES, blues[0]) * 16 + Arrays.binarySearch(HexColor.VALUES, blues[1]);
        return new int[] { redVal, greenVal, blueVal };
    }
    
    public boolean matches(final HexColor color) {
        return this.hexcode.equalsIgnoreCase(color.getHexcode());
    }
    
    public String getHexcode() {
        return this.hexcode;
    }
    
    static {
        VALUES = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };
        RGB = new HexColor[] { HexColor.RED, HexColor.GREEN, HexColor.BLUE };
        CMY = new HexColor[] { HexColor.CYAN, HexColor.MAGENTA, HexColor.YELLOW };
        DEFAULTS = new HexColor[] { HexColor.RED, HexColor.GREEN, HexColor.BLUE, HexColor.CYAN, HexColor.MAGENTA, HexColor.YELLOW, HexColor.WHITE, HexColor.BLACK };
        RED = new HexColor("ff0000");
        GREEN = new HexColor("00ff00");
        BLUE = new HexColor("0000ff");
        WHITE = new HexColor("ffffff");
        BLACK = new HexColor();
        CYAN = HexColor.BLUE.add(HexColor.GREEN);
        MAGENTA = HexColor.RED.add(HexColor.BLUE);
        YELLOW = HexColor.RED.add(HexColor.GREEN);
    }
}
