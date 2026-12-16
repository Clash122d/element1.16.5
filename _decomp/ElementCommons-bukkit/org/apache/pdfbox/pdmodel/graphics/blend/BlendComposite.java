// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.blend;

import java.awt.color.ColorSpace;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.CompositeContext;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;
import java.awt.AlphaComposite;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.awt.Composite;

public final class BlendComposite implements Composite
{
    private static final Log LOG;
    private final BlendMode blendMode;
    private final float constantAlpha;
    
    public static Composite getInstance(final BlendMode blendMode, float constantAlpha) {
        if (constantAlpha < 0.0f) {
            BlendComposite.LOG.warn("using 0 instead of incorrect Alpha " + constantAlpha);
            constantAlpha = 0.0f;
        }
        else if (constantAlpha > 1.0f) {
            BlendComposite.LOG.warn("using 1 instead of incorrect Alpha " + constantAlpha);
            constantAlpha = 1.0f;
        }
        if (blendMode == BlendMode.NORMAL) {
            return AlphaComposite.getInstance(3, constantAlpha);
        }
        return new BlendComposite(blendMode, constantAlpha);
    }
    
    private BlendComposite(final BlendMode blendMode, final float constantAlpha) {
        this.blendMode = blendMode;
        this.constantAlpha = constantAlpha;
    }
    
    @Override
    public CompositeContext createContext(final ColorModel srcColorModel, final ColorModel dstColorModel, final RenderingHints hints) {
        return new BlendCompositeContext(srcColorModel, dstColorModel, hints);
    }
    
    static {
        LOG = LogFactory.getLog(BlendComposite.class);
    }
    
    class BlendCompositeContext implements CompositeContext
    {
        private final ColorModel srcColorModel;
        private final ColorModel dstColorModel;
        private final RenderingHints hints;
        
        BlendCompositeContext(final ColorModel srcColorModel, final ColorModel dstColorModel, final RenderingHints hints) {
            this.srcColorModel = srcColorModel;
            this.dstColorModel = dstColorModel;
            this.hints = hints;
        }
        
        @Override
        public void dispose() {
        }
        
        @Override
        public void compose(final Raster src, final Raster dstIn, final WritableRaster dstOut) {
            final int x0 = src.getMinX();
            final int y0 = src.getMinY();
            final int width = Math.min(Math.min(src.getWidth(), dstIn.getWidth()), dstOut.getWidth());
            final int height = Math.min(Math.min(src.getHeight(), dstIn.getHeight()), dstOut.getHeight());
            final int x2 = x0 + width;
            final int y2 = y0 + height;
            final int dstInXShift = dstIn.getMinX() - x0;
            final int dstInYShift = dstIn.getMinY() - y0;
            final int dstOutXShift = dstOut.getMinX() - x0;
            final int dstOutYShift = dstOut.getMinY() - y0;
            final ColorSpace srcColorSpace = this.srcColorModel.getColorSpace();
            final int numSrcColorComponents = this.srcColorModel.getNumColorComponents();
            final int numSrcComponents = src.getNumBands();
            final boolean srcHasAlpha = numSrcComponents > numSrcColorComponents;
            final ColorSpace dstColorSpace = this.dstColorModel.getColorSpace();
            final int numDstColorComponents = this.dstColorModel.getNumColorComponents();
            final int numDstComponents = dstIn.getNumBands();
            final boolean dstHasAlpha = numDstComponents > numDstColorComponents;
            final int srcColorSpaceType = srcColorSpace.getType();
            final int dstColorSpaceType = dstColorSpace.getType();
            final boolean subtractive = dstColorSpaceType != 5 && dstColorSpaceType != 6;
            final boolean blendModeIsSeparable = BlendComposite.this.blendMode instanceof SeparableBlendMode;
            final SeparableBlendMode separableBlendMode = blendModeIsSeparable ? ((SeparableBlendMode)BlendComposite.this.blendMode) : null;
            final NonSeparableBlendMode nonSeparableBlendMode = blendModeIsSeparable ? null : ((NonSeparableBlendMode)BlendComposite.this.blendMode);
            final boolean needsColorConversion = !srcColorSpace.equals(dstColorSpace);
            Object srcPixel = null;
            Object dstPixel = null;
            float[] srcComponents = new float[numSrcComponents];
            float[] dstComponents = null;
            final float[] srcColor = new float[numSrcColorComponents];
            final float[] rgbResult = (float[])(blendModeIsSeparable ? null : new float[dstHasAlpha ? 4 : 3]);
            for (int y3 = y0; y3 < y2; ++y3) {
                for (int x3 = x0; x3 < x2; ++x3) {
                    srcPixel = src.getDataElements(x3, y3, srcPixel);
                    dstPixel = dstIn.getDataElements(dstInXShift + x3, dstInYShift + y3, dstPixel);
                    srcComponents = this.srcColorModel.getNormalizedComponents(srcPixel, srcComponents, 0);
                    dstComponents = this.dstColorModel.getNormalizedComponents(dstPixel, dstComponents, 0);
                    float srcAlpha = srcHasAlpha ? srcComponents[numSrcColorComponents] : 1.0f;
                    final float dstAlpha = dstHasAlpha ? dstComponents[numDstColorComponents] : 1.0f;
                    srcAlpha *= BlendComposite.this.constantAlpha;
                    final float resultAlpha = dstAlpha + srcAlpha - srcAlpha * dstAlpha;
                    final float srcAlphaRatio = (resultAlpha > 0.0f) ? (srcAlpha / resultAlpha) : 0.0f;
                    if (separableBlendMode != null) {
                        System.arraycopy(srcComponents, 0, srcColor, 0, numSrcColorComponents);
                        float[] srcConverted;
                        if (needsColorConversion) {
                            final float[] cieXYZ = srcColorSpace.toCIEXYZ(srcColor);
                            srcConverted = dstColorSpace.fromCIEXYZ(cieXYZ);
                        }
                        else {
                            srcConverted = srcColor;
                        }
                        for (int k = 0; k < numDstColorComponents; ++k) {
                            float srcValue = srcConverted[k];
                            float dstValue = dstComponents[k];
                            if (subtractive) {
                                srcValue = 1.0f - srcValue;
                                dstValue = 1.0f - dstValue;
                            }
                            float value = separableBlendMode.blendChannel(srcValue, dstValue);
                            value = srcValue + dstAlpha * (value - srcValue);
                            value = dstValue + srcAlphaRatio * (value - dstValue);
                            if (subtractive) {
                                value = 1.0f - value;
                            }
                            dstComponents[k] = value;
                        }
                    }
                    else {
                        float[] srcConverted;
                        if (srcColorSpaceType == 5) {
                            srcConverted = srcComponents;
                        }
                        else {
                            srcConverted = srcColorSpace.toRGB(srcComponents);
                        }
                        float[] dstConverted;
                        if (dstColorSpaceType == 5) {
                            dstConverted = dstComponents;
                        }
                        else {
                            dstConverted = dstColorSpace.toRGB(dstComponents);
                        }
                        nonSeparableBlendMode.blend(srcConverted, dstConverted, rgbResult);
                        for (int k = 0; k < 3; ++k) {
                            final float srcValue = srcConverted[k];
                            final float dstValue = dstConverted[k];
                            float value = rgbResult[k];
                            value = Math.max(Math.min(value, 1.0f), 0.0f);
                            value = srcValue + dstAlpha * (value - srcValue);
                            value = dstValue + srcAlphaRatio * (value - dstValue);
                            rgbResult[k] = value;
                        }
                        if (dstColorSpaceType == 5) {
                            System.arraycopy(rgbResult, 0, dstComponents, 0, dstComponents.length);
                        }
                        else {
                            final float[] temp = dstColorSpace.fromRGB(rgbResult);
                            System.arraycopy(temp, 0, dstComponents, 0, Math.min(dstComponents.length, temp.length));
                        }
                    }
                    if (dstHasAlpha) {
                        dstComponents[numDstColorComponents] = resultAlpha;
                    }
                    dstPixel = this.dstColorModel.getDataElements(dstComponents, 0, dstPixel);
                    dstOut.setDataElements(dstOutXShift + x3, dstOutYShift + y3, dstPixel);
                }
            }
        }
    }
}
