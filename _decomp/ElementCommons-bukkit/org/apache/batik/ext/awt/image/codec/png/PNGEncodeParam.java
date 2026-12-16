// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.png;

import org.apache.batik.ext.awt.image.codec.util.PropertyUtil;
import java.awt.image.SampleModel;
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.RenderedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import org.apache.batik.ext.awt.image.codec.util.ImageEncodeParam;

public abstract class PNGEncodeParam implements ImageEncodeParam
{
    public static final int INTENT_PERCEPTUAL = 0;
    public static final int INTENT_RELATIVE = 1;
    public static final int INTENT_SATURATION = 2;
    public static final int INTENT_ABSOLUTE = 3;
    public static final int PNG_FILTER_NONE = 0;
    public static final int PNG_FILTER_SUB = 1;
    public static final int PNG_FILTER_UP = 2;
    public static final int PNG_FILTER_AVERAGE = 3;
    public static final int PNG_FILTER_PAETH = 4;
    protected int bitDepth;
    protected boolean bitDepthSet;
    private boolean useInterlacing;
    private float[] chromaticity;
    private boolean chromaticitySet;
    private float gamma;
    private boolean gammaSet;
    private int[] paletteHistogram;
    private boolean paletteHistogramSet;
    private byte[] ICCProfileData;
    private boolean ICCProfileDataSet;
    private int[] physicalDimension;
    private boolean physicalDimensionSet;
    private PNGSuggestedPaletteEntry[] suggestedPalette;
    private boolean suggestedPaletteSet;
    private int[] significantBits;
    private boolean significantBitsSet;
    private int SRGBIntent;
    private boolean SRGBIntentSet;
    private String[] text;
    private boolean textSet;
    private Date modificationTime;
    private boolean modificationTimeSet;
    boolean transparencySet;
    private String[] zText;
    private boolean zTextSet;
    List chunkType;
    List chunkData;
    
    public PNGEncodeParam() {
        this.bitDepthSet = false;
        this.useInterlacing = false;
        this.chromaticity = null;
        this.chromaticitySet = false;
        this.gammaSet = false;
        this.paletteHistogram = null;
        this.paletteHistogramSet = false;
        this.ICCProfileData = null;
        this.ICCProfileDataSet = false;
        this.physicalDimension = null;
        this.physicalDimensionSet = false;
        this.suggestedPalette = null;
        this.suggestedPaletteSet = false;
        this.significantBits = null;
        this.significantBitsSet = false;
        this.SRGBIntentSet = false;
        this.text = null;
        this.textSet = false;
        this.modificationTimeSet = false;
        this.transparencySet = false;
        this.zText = null;
        this.zTextSet = false;
        this.chunkType = new ArrayList();
        this.chunkData = new ArrayList();
    }
    
    public static PNGEncodeParam getDefaultEncodeParam(final RenderedImage im) {
        final ColorModel colorModel = im.getColorModel();
        if (colorModel instanceof IndexColorModel) {
            return new Palette();
        }
        final SampleModel sampleModel = im.getSampleModel();
        final int numBands = sampleModel.getNumBands();
        if (numBands == 1 || numBands == 2) {
            return new Gray();
        }
        return new RGB();
    }
    
    public abstract void setBitDepth(final int p0);
    
    public int getBitDepth() {
        if (!this.bitDepthSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam11"));
        }
        return this.bitDepth;
    }
    
    public void unsetBitDepth() {
        this.bitDepthSet = false;
    }
    
    public void setInterlacing(final boolean useInterlacing) {
        this.useInterlacing = useInterlacing;
    }
    
    public boolean getInterlacing() {
        return this.useInterlacing;
    }
    
    public void unsetBackground() {
        throw new RuntimeException(PropertyUtil.getString("PNGEncodeParam23"));
    }
    
    public boolean isBackgroundSet() {
        throw new RuntimeException(PropertyUtil.getString("PNGEncodeParam24"));
    }
    
    public void setChromaticity(final float[] chromaticity) {
        if (chromaticity.length != 8) {
            throw new IllegalArgumentException();
        }
        this.chromaticity = chromaticity.clone();
        this.chromaticitySet = true;
    }
    
    public void setChromaticity(final float whitePointX, final float whitePointY, final float redX, final float redY, final float greenX, final float greenY, final float blueX, final float blueY) {
        final float[] chroma = { whitePointX, whitePointY, redX, redY, greenX, greenY, blueX, blueY };
        this.setChromaticity(chroma);
    }
    
    public float[] getChromaticity() {
        if (!this.chromaticitySet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam12"));
        }
        return this.chromaticity.clone();
    }
    
    public void unsetChromaticity() {
        this.chromaticity = null;
        this.chromaticitySet = false;
    }
    
    public boolean isChromaticitySet() {
        return this.chromaticitySet;
    }
    
    public void setGamma(final float gamma) {
        this.gamma = gamma;
        this.gammaSet = true;
    }
    
    public float getGamma() {
        if (!this.gammaSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam13"));
        }
        return this.gamma;
    }
    
    public void unsetGamma() {
        this.gammaSet = false;
    }
    
    public boolean isGammaSet() {
        return this.gammaSet;
    }
    
    public void setPaletteHistogram(final int[] paletteHistogram) {
        this.paletteHistogram = paletteHistogram.clone();
        this.paletteHistogramSet = true;
    }
    
    public int[] getPaletteHistogram() {
        if (!this.paletteHistogramSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam14"));
        }
        return this.paletteHistogram;
    }
    
    public void unsetPaletteHistogram() {
        this.paletteHistogram = null;
        this.paletteHistogramSet = false;
    }
    
    public boolean isPaletteHistogramSet() {
        return this.paletteHistogramSet;
    }
    
    public void setICCProfileData(final byte[] ICCProfileData) {
        this.ICCProfileData = ICCProfileData.clone();
        this.ICCProfileDataSet = true;
    }
    
    public byte[] getICCProfileData() {
        if (!this.ICCProfileDataSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam15"));
        }
        return this.ICCProfileData.clone();
    }
    
    public void unsetICCProfileData() {
        this.ICCProfileData = null;
        this.ICCProfileDataSet = false;
    }
    
    public boolean isICCProfileDataSet() {
        return this.ICCProfileDataSet;
    }
    
    public void setPhysicalDimension(final int[] physicalDimension) {
        this.physicalDimension = physicalDimension.clone();
        this.physicalDimensionSet = true;
    }
    
    public void setPhysicalDimension(final int xPixelsPerUnit, final int yPixelsPerUnit, final int unitSpecifier) {
        final int[] pd = { xPixelsPerUnit, yPixelsPerUnit, unitSpecifier };
        this.setPhysicalDimension(pd);
    }
    
    public int[] getPhysicalDimension() {
        if (!this.physicalDimensionSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam16"));
        }
        return this.physicalDimension.clone();
    }
    
    public void unsetPhysicalDimension() {
        this.physicalDimension = null;
        this.physicalDimensionSet = false;
    }
    
    public boolean isPhysicalDimensionSet() {
        return this.physicalDimensionSet;
    }
    
    public void setSuggestedPalette(final PNGSuggestedPaletteEntry[] palette) {
        this.suggestedPalette = palette.clone();
        this.suggestedPaletteSet = true;
    }
    
    public PNGSuggestedPaletteEntry[] getSuggestedPalette() {
        if (!this.suggestedPaletteSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam17"));
        }
        return this.suggestedPalette.clone();
    }
    
    public void unsetSuggestedPalette() {
        this.suggestedPalette = null;
        this.suggestedPaletteSet = false;
    }
    
    public boolean isSuggestedPaletteSet() {
        return this.suggestedPaletteSet;
    }
    
    public void setSignificantBits(final int[] significantBits) {
        this.significantBits = significantBits.clone();
        this.significantBitsSet = true;
    }
    
    public int[] getSignificantBits() {
        if (!this.significantBitsSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam18"));
        }
        return this.significantBits.clone();
    }
    
    public void unsetSignificantBits() {
        this.significantBits = null;
        this.significantBitsSet = false;
    }
    
    public boolean isSignificantBitsSet() {
        return this.significantBitsSet;
    }
    
    public void setSRGBIntent(final int SRGBIntent) {
        this.SRGBIntent = SRGBIntent;
        this.SRGBIntentSet = true;
    }
    
    public int getSRGBIntent() {
        if (!this.SRGBIntentSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam19"));
        }
        return this.SRGBIntent;
    }
    
    public void unsetSRGBIntent() {
        this.SRGBIntentSet = false;
    }
    
    public boolean isSRGBIntentSet() {
        return this.SRGBIntentSet;
    }
    
    public void setText(final String[] text) {
        this.text = text;
        this.textSet = true;
    }
    
    public String[] getText() {
        if (!this.textSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam20"));
        }
        return this.text;
    }
    
    public void unsetText() {
        this.text = null;
        this.textSet = false;
    }
    
    public boolean isTextSet() {
        return this.textSet;
    }
    
    public void setModificationTime(final Date modificationTime) {
        this.modificationTime = modificationTime;
        this.modificationTimeSet = true;
    }
    
    public Date getModificationTime() {
        if (!this.modificationTimeSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam21"));
        }
        return this.modificationTime;
    }
    
    public void unsetModificationTime() {
        this.modificationTime = null;
        this.modificationTimeSet = false;
    }
    
    public boolean isModificationTimeSet() {
        return this.modificationTimeSet;
    }
    
    public void unsetTransparency() {
        this.transparencySet = false;
    }
    
    public boolean isTransparencySet() {
        return this.transparencySet;
    }
    
    public void setCompressedText(final String[] text) {
        this.zText = text;
        this.zTextSet = true;
    }
    
    public String[] getCompressedText() {
        if (!this.zTextSet) {
            throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam22"));
        }
        return this.zText;
    }
    
    public void unsetCompressedText() {
        this.zText = null;
        this.zTextSet = false;
    }
    
    public boolean isCompressedTextSet() {
        return this.zTextSet;
    }
    
    public synchronized void addPrivateChunk(final String type, final byte[] data) {
        this.chunkType.add(type);
        this.chunkData.add(data.clone());
    }
    
    public synchronized int getNumPrivateChunks() {
        return this.chunkType.size();
    }
    
    public synchronized String getPrivateChunkType(final int index) {
        return this.chunkType.get(index);
    }
    
    public synchronized byte[] getPrivateChunkData(final int index) {
        return this.chunkData.get(index);
    }
    
    public synchronized void removeUnsafeToCopyPrivateChunks() {
        final List newChunkType = new ArrayList();
        final List newChunkData = new ArrayList();
        for (int len = this.getNumPrivateChunks(), i = 0; i < len; ++i) {
            final String type = this.getPrivateChunkType(i);
            final char lastChar = type.charAt(3);
            if (lastChar >= 'a' && lastChar <= 'z') {
                newChunkType.add(type);
                newChunkData.add(this.getPrivateChunkData(i));
            }
        }
        this.chunkType = newChunkType;
        this.chunkData = newChunkData;
    }
    
    public synchronized void removeAllPrivateChunks() {
        this.chunkType = new ArrayList();
        this.chunkData = new ArrayList();
    }
    
    private static final int abs(final int x) {
        return (x < 0) ? (-x) : x;
    }
    
    public static final int paethPredictor(final int a, final int b, final int c) {
        final int p = a + b - c;
        final int pa = abs(p - a);
        final int pb = abs(p - b);
        final int pc = abs(p - c);
        if (pa <= pb && pa <= pc) {
            return a;
        }
        if (pb <= pc) {
            return b;
        }
        return c;
    }
    
    public int filterRow(final byte[] currRow, final byte[] prevRow, final byte[][] scratchRows, final int bytesPerRow, final int bytesPerPixel) {
        final int[] badness = { 0, 0, 0, 0, 0 };
        for (int i = bytesPerPixel; i < bytesPerRow + bytesPerPixel; ++i) {
            final int curr = currRow[i] & 0xFF;
            final int left = currRow[i - bytesPerPixel] & 0xFF;
            final int up = prevRow[i] & 0xFF;
            final int upleft = prevRow[i - bytesPerPixel] & 0xFF;
            final int[] array = badness;
            final int n = 0;
            array[n] += curr;
            int diff = curr - left;
            scratchRows[1][i] = (byte)diff;
            final int[] array2 = badness;
            final int n2 = 1;
            array2[n2] += ((diff > 0) ? diff : (-diff));
            diff = curr - up;
            scratchRows[2][i] = (byte)diff;
            final int[] array3 = badness;
            final int n3 = 2;
            array3[n3] += ((diff >= 0) ? diff : (-diff));
            diff = curr - (left + up >> 1);
            scratchRows[3][i] = (byte)diff;
            final int[] array4 = badness;
            final int n4 = 3;
            array4[n4] += ((diff >= 0) ? diff : (-diff));
            int pa = up - upleft;
            int pb = left - upleft;
            if (pa < 0) {
                if (pb < 0) {
                    if (pa >= pb) {
                        diff = curr - left;
                    }
                    else {
                        diff = curr - up;
                    }
                }
                else {
                    final int pc = pa + pb;
                    pa = -pa;
                    if (pa <= pb) {
                        if (pa <= pc) {
                            diff = curr - left;
                        }
                        else {
                            diff = curr - upleft;
                        }
                    }
                    else if (pb <= -pc) {
                        diff = curr - up;
                    }
                    else {
                        diff = curr - upleft;
                    }
                }
            }
            else if (pb < 0) {
                pb = -pb;
                if (pa <= pb) {
                    final int pc = pb - pa;
                    if (pa <= pc) {
                        diff = curr - left;
                    }
                    else if (pb == pc) {
                        diff = curr - up;
                    }
                    else {
                        diff = curr - upleft;
                    }
                }
                else {
                    final int pc = pa - pb;
                    if (pb <= pc) {
                        diff = curr - up;
                    }
                    else {
                        diff = curr - upleft;
                    }
                }
            }
            else if (pa <= pb) {
                diff = curr - left;
            }
            else {
                diff = curr - up;
            }
            scratchRows[4][i] = (byte)diff;
            final int[] array5 = badness;
            final int n5 = 4;
            array5[n5] += ((diff >= 0) ? diff : (-diff));
        }
        int filterType = 0;
        int minBadness = badness[0];
        for (int j = 1; j < 5; ++j) {
            if (badness[j] < minBadness) {
                minBadness = badness[j];
                filterType = j;
            }
        }
        if (filterType == 0) {
            System.arraycopy(currRow, bytesPerPixel, scratchRows[0], bytesPerPixel, bytesPerRow);
        }
        return filterType;
    }
    
    public static class Palette extends PNGEncodeParam
    {
        private boolean backgroundSet;
        private int[] palette;
        private boolean paletteSet;
        private int backgroundPaletteIndex;
        private int[] transparency;
        
        public Palette() {
            this.backgroundSet = false;
            this.palette = null;
            this.paletteSet = false;
        }
        
        @Override
        public void unsetBackground() {
            this.backgroundSet = false;
        }
        
        @Override
        public boolean isBackgroundSet() {
            return this.backgroundSet;
        }
        
        @Override
        public void setBitDepth(final int bitDepth) {
            if (bitDepth != 1 && bitDepth != 2 && bitDepth != 4 && bitDepth != 8) {
                throw new IllegalArgumentException(PropertyUtil.getString("PNGEncodeParam2"));
            }
            this.bitDepth = bitDepth;
            this.bitDepthSet = true;
        }
        
        public void setPalette(final int[] rgb) {
            if (rgb.length < 3 || rgb.length > 768) {
                throw new IllegalArgumentException(PropertyUtil.getString("PNGEncodeParam0"));
            }
            if (rgb.length % 3 != 0) {
                throw new IllegalArgumentException(PropertyUtil.getString("PNGEncodeParam1"));
            }
            this.palette = rgb.clone();
            this.paletteSet = true;
        }
        
        public int[] getPalette() {
            if (!this.paletteSet) {
                throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam3"));
            }
            return this.palette.clone();
        }
        
        public void unsetPalette() {
            this.palette = null;
            this.paletteSet = false;
        }
        
        public boolean isPaletteSet() {
            return this.paletteSet;
        }
        
        public void setBackgroundPaletteIndex(final int index) {
            this.backgroundPaletteIndex = index;
            this.backgroundSet = true;
        }
        
        public int getBackgroundPaletteIndex() {
            if (!this.backgroundSet) {
                throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam4"));
            }
            return this.backgroundPaletteIndex;
        }
        
        public void setPaletteTransparency(final byte[] alpha) {
            this.transparency = new int[alpha.length];
            for (int i = 0; i < alpha.length; ++i) {
                this.transparency[i] = (alpha[i] & 0xFF);
            }
            this.transparencySet = true;
        }
        
        public byte[] getPaletteTransparency() {
            if (!this.transparencySet) {
                throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam5"));
            }
            final byte[] alpha = new byte[this.transparency.length];
            for (int i = 0; i < alpha.length; ++i) {
                alpha[i] = (byte)this.transparency[i];
            }
            return alpha;
        }
    }
    
    public static class Gray extends PNGEncodeParam
    {
        private boolean backgroundSet;
        private int backgroundPaletteGray;
        private int[] transparency;
        private int bitShift;
        private boolean bitShiftSet;
        
        public Gray() {
            this.backgroundSet = false;
            this.bitShiftSet = false;
        }
        
        @Override
        public void unsetBackground() {
            this.backgroundSet = false;
        }
        
        @Override
        public boolean isBackgroundSet() {
            return this.backgroundSet;
        }
        
        @Override
        public void setBitDepth(final int bitDepth) {
            if (bitDepth != 1 && bitDepth != 2 && bitDepth != 4 && bitDepth != 8 && bitDepth != 16) {
                throw new IllegalArgumentException();
            }
            this.bitDepth = bitDepth;
            this.bitDepthSet = true;
        }
        
        public void setBackgroundGray(final int gray) {
            this.backgroundPaletteGray = gray;
            this.backgroundSet = true;
        }
        
        public int getBackgroundGray() {
            if (!this.backgroundSet) {
                throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam6"));
            }
            return this.backgroundPaletteGray;
        }
        
        public void setTransparentGray(final int transparentGray) {
            (this.transparency = new int[1])[0] = transparentGray;
            this.transparencySet = true;
        }
        
        public int getTransparentGray() {
            if (!this.transparencySet) {
                throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam7"));
            }
            final int gray = this.transparency[0];
            return gray;
        }
        
        public void setBitShift(final int bitShift) {
            if (bitShift < 0) {
                throw new RuntimeException();
            }
            this.bitShift = bitShift;
            this.bitShiftSet = true;
        }
        
        public int getBitShift() {
            if (!this.bitShiftSet) {
                throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam8"));
            }
            return this.bitShift;
        }
        
        public void unsetBitShift() {
            this.bitShiftSet = false;
        }
        
        public boolean isBitShiftSet() {
            return this.bitShiftSet;
        }
        
        public boolean isBitDepthSet() {
            return this.bitDepthSet;
        }
    }
    
    public static class RGB extends PNGEncodeParam
    {
        private boolean backgroundSet;
        private int[] backgroundRGB;
        private int[] transparency;
        
        public RGB() {
            this.backgroundSet = false;
        }
        
        @Override
        public void unsetBackground() {
            this.backgroundSet = false;
        }
        
        @Override
        public boolean isBackgroundSet() {
            return this.backgroundSet;
        }
        
        @Override
        public void setBitDepth(final int bitDepth) {
            if (bitDepth != 8 && bitDepth != 16) {
                throw new RuntimeException();
            }
            this.bitDepth = bitDepth;
            this.bitDepthSet = true;
        }
        
        public void setBackgroundRGB(final int[] rgb) {
            if (rgb.length != 3) {
                throw new RuntimeException();
            }
            this.backgroundRGB = rgb;
            this.backgroundSet = true;
        }
        
        public int[] getBackgroundRGB() {
            if (!this.backgroundSet) {
                throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam9"));
            }
            return this.backgroundRGB;
        }
        
        public void setTransparentRGB(final int[] transparentRGB) {
            this.transparency = transparentRGB.clone();
            this.transparencySet = true;
        }
        
        public int[] getTransparentRGB() {
            if (!this.transparencySet) {
                throw new IllegalStateException(PropertyUtil.getString("PNGEncodeParam10"));
            }
            return this.transparency.clone();
        }
    }
}
