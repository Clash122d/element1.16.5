// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils.dithering;

import java.util.Iterator;
import java.util.Set;
import java.util.LinkedHashSet;
import org.bukkit.map.MapPalette;
import java.awt.Color;
import java.awt.image.BufferedImage;

public class FloydSteinbergDithering
{
    private static final C3[] PALETTE;
    
    private static C3 findClosestPaletteColor(final C3 c) {
        C3 closest = FloydSteinbergDithering.PALETTE[0];
        for (final C3 n : FloydSteinbergDithering.PALETTE) {
            if (n.diff(c) < closest.diff(c)) {
                closest = n;
            }
        }
        return closest;
    }
    
    private static int clampColor(final int c) {
        return Math.max(0, Math.min(255, c));
    }
    
    public static byte[] floydSteinbergDithering(final BufferedImage img) {
        final int w = img.getWidth();
        final int h = img.getHeight();
        final C3[][] d = new C3[h][w];
        for (int y = 0; y < h; ++y) {
            for (int x = 0; x < w; ++x) {
                d[y][x] = new C3(new Color(img.getRGB(x, y), true));
            }
        }
        final byte[] result = new byte[w * h];
        for (int y2 = 0; y2 < h; ++y2) {
            for (int x2 = 0; x2 < w; ++x2) {
                final C3 oldColor = d[y2][x2];
                if (oldColor.isTransparent()) {
                    result[y2 * w + x2] = 0;
                }
                else {
                    final C3 newColor = findClosestPaletteColor(oldColor);
                    result[y2 * w + x2] = MapPalette.matchColor(clampColor(newColor.r), clampColor(newColor.g), clampColor(newColor.b));
                    final C3 err = oldColor.sub(newColor);
                    if (x2 + 1 < w) {
                        d[y2][x2 + 1] = d[y2][x2 + 1].add(err.mul(0.4375));
                    }
                    if (x2 - 1 >= 0 && y2 + 1 < h) {
                        d[y2 + 1][x2 - 1] = d[y2 + 1][x2 - 1].add(err.mul(0.1875));
                    }
                    if (y2 + 1 < h) {
                        d[y2 + 1][x2] = d[y2 + 1][x2].add(err.mul(0.3125));
                    }
                    if (x2 + 1 < w && y2 + 1 < h) {
                        d[y2 + 1][x2 + 1] = d[y2 + 1][x2 + 1].add(err.mul(0.0625));
                    }
                }
            }
        }
        return result;
    }
    
    static {
        final Set<Byte> bytes = new LinkedHashSet<Byte>();
        for (int i = 0; i < 16777216; ++i) {
            bytes.add(MapPalette.matchColor(new Color(i)));
        }
        final Set<C3> values = new LinkedHashSet<C3>();
        for (final byte b : bytes) {
            values.add(new C3(MapPalette.getColor(b)));
        }
        PALETTE = values.toArray(new C3[0]);
    }
    
    static class C3
    {
        private final int r;
        private final int g;
        private final int b;
        private final boolean transparent;
        
        public C3(final Color color) {
            this(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha() < 128);
        }
        
        public C3(final int r, final int g, final int b) {
            this(r, g, b, false);
        }
        
        public C3(final int r, final int g, final int b, final boolean transparent) {
            this.r = r;
            this.g = g;
            this.b = b;
            this.transparent = transparent;
        }
        
        public C3 add(final C3 o) {
            return new C3(this.r + o.r, this.g + o.g, this.b + o.b, this.transparent);
        }
        
        public int diff(final C3 o) {
            final int rDiff = o.r - this.r;
            final int gDiff = o.g - this.g;
            final int bDiff = o.b - this.b;
            return rDiff * rDiff + gDiff * gDiff + bDiff * bDiff;
        }
        
        public C3 mul(final double d) {
            return new C3((int)(d * this.r), (int)(d * this.g), (int)(d * this.b), this.transparent);
        }
        
        public C3 sub(final C3 o) {
            return new C3(this.r - o.r, this.g - o.g, this.b - o.b, this.transparent);
        }
        
        public boolean isTransparent() {
            return this.transparent;
        }
    }
}
