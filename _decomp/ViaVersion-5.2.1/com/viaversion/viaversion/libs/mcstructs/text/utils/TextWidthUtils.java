// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.utils;

import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import java.io.InputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;

public class TextWidthUtils
{
    private static float[] charWidths;
    
    private static void loadCharWidths() {
        if (TextWidthUtils.charWidths == null) {
            final InputStream is = TextUtils.class.getResourceAsStream("/mcstructs/text/charwidths.bin");
            if (is == null) {
                throw new IllegalStateException("Could not find charwidths.bin");
            }
            try (final GZIPInputStream gis = new GZIPInputStream(is)) {
                TextWidthUtils.charWidths = new float[gis.read() << 24 | gis.read() << 16 | gis.read() << 8 | gis.read()];
                for (int i = 0; i < TextWidthUtils.charWidths.length; ++i) {
                    TextWidthUtils.charWidths[i] = (float)gis.read();
                }
            }
            catch (final IOException e) {
                throw new RuntimeException("Failed to read char widths", e);
            }
        }
    }
    
    public static float[] getCharWidths() {
        loadCharWidths();
        return TextWidthUtils.charWidths;
    }
    
    public static float getCharWidth(final char c, final float boldOffset, final boolean bold) {
        loadCharWidths();
        if (c > TextWidthUtils.charWidths.length) {
            return 0.0f;
        }
        return TextWidthUtils.charWidths[c] + (bold ? boldOffset : 0.0f);
    }
    
    public static float getComponentWidth(final ATextComponent component) {
        loadCharWidths();
        return getComponentWidth(component, TextWidthUtils.charWidths, 1.0f);
    }
    
    public static float getComponentWidth(final ATextComponent component, final float[] widths) {
        return getComponentWidth(component, widths, 1.0f);
    }
    
    public static float getComponentWidth(final ATextComponent component, final float[] widths, final float boldOffset) {
        final float[] width = { 0.0f };
        component.forEach(comp -> {
            final char[] charArray;
            final char[] chars = charArray = comp.asSingleString().toCharArray();
            int i = 0;
            for (int length = charArray.length; i < length; ++i) {
                final char c = charArray[i];
                final int n;
                width[n] += ((c >= widths.length) ? 0.0f : widths[c]);
            }
            if (comp.getStyle().isBold()) {
                final int n2;
                width[n2] += boldOffset * chars.length;
            }
            return;
        });
        return width[0];
    }
    
    static {
        TextWidthUtils.charWidths = null;
    }
}
