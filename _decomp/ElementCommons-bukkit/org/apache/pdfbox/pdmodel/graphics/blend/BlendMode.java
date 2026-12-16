// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.blend;

import java.util.HashMap;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import java.util.Map;

public abstract class BlendMode
{
    public static final SeparableBlendMode NORMAL;
    public static final SeparableBlendMode COMPATIBLE;
    public static final SeparableBlendMode MULTIPLY;
    public static final SeparableBlendMode SCREEN;
    public static final SeparableBlendMode OVERLAY;
    public static final SeparableBlendMode DARKEN;
    public static final SeparableBlendMode LIGHTEN;
    public static final SeparableBlendMode COLOR_DODGE;
    public static final SeparableBlendMode COLOR_BURN;
    public static final SeparableBlendMode HARD_LIGHT;
    public static final SeparableBlendMode SOFT_LIGHT;
    public static final SeparableBlendMode DIFFERENCE;
    public static final SeparableBlendMode EXCLUSION;
    public static final NonSeparableBlendMode HUE;
    public static final NonSeparableBlendMode SATURATION;
    public static final NonSeparableBlendMode COLOR;
    public static final NonSeparableBlendMode LUMINOSITY;
    private static final Map<COSName, BlendMode> BLEND_MODES;
    private static final Map<BlendMode, COSName> BLEND_MODE_NAMES;
    
    BlendMode() {
    }
    
    public static BlendMode getInstance(final COSBase cosBlendMode) {
        BlendMode result = null;
        if (cosBlendMode instanceof COSName) {
            result = BlendMode.BLEND_MODES.get(cosBlendMode);
        }
        else if (cosBlendMode instanceof COSArray) {
            final COSArray cosBlendModeArray = (COSArray)cosBlendMode;
            for (int i = 0; i < cosBlendModeArray.size(); ++i) {
                result = BlendMode.BLEND_MODES.get(cosBlendModeArray.getObject(i));
                if (result != null) {
                    break;
                }
            }
        }
        if (result != null) {
            return result;
        }
        return BlendMode.NORMAL;
    }
    
    public static COSName getCOSName(final BlendMode bm) {
        return BlendMode.BLEND_MODE_NAMES.get(bm);
    }
    
    private static int get255Value(final float val) {
        return (int)Math.floor((val >= 1.0) ? 255.0 : (val * 255.0));
    }
    
    private static void getSaturationRGB(final float[] srcValues, final float[] dstValues, final float[] result) {
        final int rd = get255Value(dstValues[0]);
        final int gd = get255Value(dstValues[1]);
        final int bd = get255Value(dstValues[2]);
        final int rs = get255Value(srcValues[0]);
        final int gs = get255Value(srcValues[1]);
        final int bs = get255Value(srcValues[2]);
        final int minb = Math.min(rd, Math.min(gd, bd));
        final int maxb = Math.max(rd, Math.max(gd, bd));
        if (minb == maxb) {
            result[0] = gd / 255.0f;
            result[1] = gd / 255.0f;
            result[2] = gd / 255.0f;
            return;
        }
        final int mins = Math.min(rs, Math.min(gs, bs));
        final int maxs = Math.max(rs, Math.max(gs, bs));
        int scale = (maxs - mins << 16) / (maxb - minb);
        final int y = rd * 77 + gd * 151 + bd * 28 + 128 >> 8;
        int r = y + ((rd - y) * scale + 32768 >> 16);
        int g = y + ((gd - y) * scale + 32768 >> 16);
        int b = y + ((bd - y) * scale + 32768 >> 16);
        if (((r | g | b) & 0x100) == 0x100) {
            final int min = Math.min(r, Math.min(g, b));
            final int max = Math.max(r, Math.max(g, b));
            int scalemin;
            if (min < 0) {
                scalemin = (y << 16) / (y - min);
            }
            else {
                scalemin = 65536;
            }
            int scalemax;
            if (max > 255) {
                scalemax = (255 - y << 16) / (max - y);
            }
            else {
                scalemax = 65536;
            }
            scale = Math.min(scalemin, scalemax);
            r = y + ((r - y) * scale + 32768 >> 16);
            g = y + ((g - y) * scale + 32768 >> 16);
            b = y + ((b - y) * scale + 32768 >> 16);
        }
        result[0] = r / 255.0f;
        result[1] = g / 255.0f;
        result[2] = b / 255.0f;
    }
    
    private static void getLuminosityRGB(final float[] srcValues, final float[] dstValues, final float[] result) {
        final int rd = get255Value(dstValues[0]);
        final int gd = get255Value(dstValues[1]);
        final int bd = get255Value(dstValues[2]);
        final int rs = get255Value(srcValues[0]);
        final int gs = get255Value(srcValues[1]);
        final int bs = get255Value(srcValues[2]);
        final int delta = (rs - rd) * 77 + (gs - gd) * 151 + (bs - bd) * 28 + 128 >> 8;
        int r = rd + delta;
        int g = gd + delta;
        int b = bd + delta;
        if (((r | g | b) & 0x100) == 0x100) {
            final int y = rs * 77 + gs * 151 + bs * 28 + 128 >> 8;
            int scale;
            if (delta > 0) {
                final int max = Math.max(r, Math.max(g, b));
                scale = ((max == y) ? 0 : ((255 - y << 16) / (max - y)));
            }
            else {
                final int min = Math.min(r, Math.min(g, b));
                scale = ((y == min) ? 0 : ((y << 16) / (y - min)));
            }
            r = y + ((r - y) * scale + 32768 >> 16);
            g = y + ((g - y) * scale + 32768 >> 16);
            b = y + ((b - y) * scale + 32768 >> 16);
        }
        result[0] = r / 255.0f;
        result[1] = g / 255.0f;
        result[2] = b / 255.0f;
    }
    
    private static Map<COSName, BlendMode> createBlendModeMap() {
        final Map<COSName, BlendMode> map = new HashMap<COSName, BlendMode>(13);
        map.put(COSName.NORMAL, BlendMode.NORMAL);
        map.put(COSName.COMPATIBLE, BlendMode.NORMAL);
        map.put(COSName.MULTIPLY, BlendMode.MULTIPLY);
        map.put(COSName.SCREEN, BlendMode.SCREEN);
        map.put(COSName.OVERLAY, BlendMode.OVERLAY);
        map.put(COSName.DARKEN, BlendMode.DARKEN);
        map.put(COSName.LIGHTEN, BlendMode.LIGHTEN);
        map.put(COSName.COLOR_DODGE, BlendMode.COLOR_DODGE);
        map.put(COSName.COLOR_BURN, BlendMode.COLOR_BURN);
        map.put(COSName.HARD_LIGHT, BlendMode.HARD_LIGHT);
        map.put(COSName.SOFT_LIGHT, BlendMode.SOFT_LIGHT);
        map.put(COSName.DIFFERENCE, BlendMode.DIFFERENCE);
        map.put(COSName.EXCLUSION, BlendMode.EXCLUSION);
        map.put(COSName.HUE, BlendMode.HUE);
        map.put(COSName.SATURATION, BlendMode.SATURATION);
        map.put(COSName.LUMINOSITY, BlendMode.LUMINOSITY);
        map.put(COSName.COLOR, BlendMode.COLOR);
        return map;
    }
    
    private static Map<BlendMode, COSName> createBlendModeNamesMap() {
        final Map<BlendMode, COSName> map = new HashMap<BlendMode, COSName>(13);
        map.put(BlendMode.NORMAL, COSName.NORMAL);
        map.put(BlendMode.COMPATIBLE, COSName.NORMAL);
        map.put(BlendMode.MULTIPLY, COSName.MULTIPLY);
        map.put(BlendMode.SCREEN, COSName.SCREEN);
        map.put(BlendMode.OVERLAY, COSName.OVERLAY);
        map.put(BlendMode.DARKEN, COSName.DARKEN);
        map.put(BlendMode.LIGHTEN, COSName.LIGHTEN);
        map.put(BlendMode.COLOR_DODGE, COSName.COLOR_DODGE);
        map.put(BlendMode.COLOR_BURN, COSName.COLOR_BURN);
        map.put(BlendMode.HARD_LIGHT, COSName.HARD_LIGHT);
        map.put(BlendMode.SOFT_LIGHT, COSName.SOFT_LIGHT);
        map.put(BlendMode.DIFFERENCE, COSName.DIFFERENCE);
        map.put(BlendMode.EXCLUSION, COSName.EXCLUSION);
        map.put(BlendMode.HUE, COSName.HUE);
        map.put(BlendMode.SATURATION, COSName.SATURATION);
        map.put(BlendMode.LUMINOSITY, COSName.LUMINOSITY);
        map.put(BlendMode.COLOR, COSName.COLOR);
        return map;
    }
    
    static {
        NORMAL = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                return srcValue;
            }
        };
        COMPATIBLE = BlendMode.NORMAL;
        MULTIPLY = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                return srcValue * dstValue;
            }
        };
        SCREEN = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                return srcValue + dstValue - srcValue * dstValue;
            }
        };
        OVERLAY = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                return (dstValue <= 0.5) ? (2.0f * dstValue * srcValue) : (2.0f * (srcValue + dstValue - srcValue * dstValue) - 1.0f);
            }
        };
        DARKEN = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                return Math.min(srcValue, dstValue);
            }
        };
        LIGHTEN = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                return Math.max(srcValue, dstValue);
            }
        };
        COLOR_DODGE = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                if (dstValue == 0.0f) {
                    return 0.0f;
                }
                if (dstValue >= 1.0f - srcValue) {
                    return 1.0f;
                }
                return dstValue / (1.0f - srcValue);
            }
        };
        COLOR_BURN = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                if (dstValue == 1.0f) {
                    return 1.0f;
                }
                if (1.0f - dstValue >= srcValue) {
                    return 0.0f;
                }
                return 1.0f - (1.0f - dstValue) / srcValue;
            }
        };
        HARD_LIGHT = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                return (srcValue <= 0.5) ? (2.0f * dstValue * srcValue) : (2.0f * (srcValue + dstValue - srcValue * dstValue) - 1.0f);
            }
        };
        SOFT_LIGHT = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                if (srcValue <= 0.5) {
                    return dstValue - (1.0f - 2.0f * srcValue) * dstValue * (1.0f - dstValue);
                }
                final float d = (dstValue <= 0.25) ? (((16.0f * dstValue - 12.0f) * dstValue + 4.0f) * dstValue) : ((float)Math.sqrt(dstValue));
                return dstValue + (2.0f * srcValue - 1.0f) * (d - dstValue);
            }
        };
        DIFFERENCE = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                return Math.abs(dstValue - srcValue);
            }
        };
        EXCLUSION = new SeparableBlendMode() {
            @Override
            public float blendChannel(final float srcValue, final float dstValue) {
                return dstValue + srcValue - 2.0f * dstValue * srcValue;
            }
        };
        HUE = new NonSeparableBlendMode() {
            @Override
            public void blend(final float[] srcValues, final float[] dstValues, final float[] result) {
                final float[] temp = new float[3];
                getSaturationRGB(dstValues, srcValues, temp);
                getLuminosityRGB(dstValues, temp, result);
            }
        };
        SATURATION = new NonSeparableBlendMode() {
            @Override
            public void blend(final float[] srcValues, final float[] dstValues, final float[] result) {
                getSaturationRGB(srcValues, dstValues, result);
            }
        };
        COLOR = new NonSeparableBlendMode() {
            @Override
            public void blend(final float[] srcValues, final float[] dstValues, final float[] result) {
                getLuminosityRGB(dstValues, srcValues, result);
            }
        };
        LUMINOSITY = new NonSeparableBlendMode() {
            @Override
            public void blend(final float[] srcValues, final float[] dstValues, final float[] result) {
                getLuminosityRGB(srcValues, dstValues, result);
            }
        };
        BLEND_MODES = createBlendModeMap();
        BLEND_MODE_NAMES = createBlendModeNamesMap();
    }
}
