// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSNumber;
import java.awt.image.ColorModel;
import java.util.Hashtable;
import java.awt.image.IndexColorModel;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.awt.Point;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;

public final class PDIndexed extends PDSpecialColorSpace
{
    private final PDColor initialColor;
    private PDColorSpace baseColorSpace;
    private byte[] lookupData;
    private float[][] colorTable;
    private int actualMaxIndex;
    private int[][] rgbColorTable;
    
    public PDIndexed() {
        this.initialColor = new PDColor(new float[] { 0.0f }, this);
        this.baseColorSpace = null;
        (this.array = new COSArray()).add(COSName.INDEXED);
        this.array.add(COSName.DEVICERGB);
        this.array.add(COSInteger.get(255L));
        this.array.add(COSNull.NULL);
    }
    
    public PDIndexed(final COSArray indexedArray) throws IOException {
        this(indexedArray, null);
    }
    
    public PDIndexed(final COSArray indexedArray, final PDResources resources) throws IOException {
        this.initialColor = new PDColor(new float[] { 0.0f }, this);
        this.baseColorSpace = null;
        this.array = indexedArray;
        this.baseColorSpace = PDColorSpace.create(this.array.get(1), resources);
        this.readColorTable();
        this.initRgbColorTable();
    }
    
    @Override
    public String getName() {
        return COSName.INDEXED.getName();
    }
    
    @Override
    public int getNumberOfComponents() {
        return 1;
    }
    
    @Override
    public float[] getDefaultDecode(final int bitsPerComponent) {
        return new float[] { 0.0f, (float)Math.pow(2.0, bitsPerComponent) - 1.0f };
    }
    
    @Override
    public PDColor getInitialColor() {
        return this.initialColor;
    }
    
    private void initRgbColorTable() throws IOException {
        final int numBaseComponents = this.baseColorSpace.getNumberOfComponents();
        WritableRaster baseRaster;
        try {
            baseRaster = Raster.createBandedRaster(0, this.actualMaxIndex + 1, 1, numBaseComponents, new Point(0, 0));
        }
        catch (final IllegalArgumentException ex) {
            throw new IOException(ex);
        }
        final int[] base = new int[numBaseComponents];
        for (int i = 0, n = this.actualMaxIndex; i <= n; ++i) {
            for (int c = 0; c < numBaseComponents; ++c) {
                base[c] = (int)(this.colorTable[i][c] * 255.0f);
            }
            baseRaster.setPixel(i, 0, base);
        }
        final BufferedImage rgbImage = this.baseColorSpace.toRGBImage(baseRaster);
        final WritableRaster rgbRaster = rgbImage.getRaster();
        this.rgbColorTable = new int[this.actualMaxIndex + 1][3];
        final int[] nil = null;
        for (int j = 0, n2 = this.actualMaxIndex; j <= n2; ++j) {
            this.rgbColorTable[j] = rgbRaster.getPixel(j, 0, nil);
        }
    }
    
    @Override
    public float[] toRGB(final float[] value) {
        if (value.length > 1) {
            throw new IllegalArgumentException("Indexed color spaces must have one color value");
        }
        int index = Math.round(value[0]);
        index = Math.max(index, 0);
        index = Math.min(index, this.actualMaxIndex);
        final int[] rgb = this.rgbColorTable[index];
        return new float[] { rgb[0] / 255.0f, rgb[1] / 255.0f, rgb[2] / 255.0f };
    }
    
    @Override
    public BufferedImage toRGBImage(final WritableRaster raster) throws IOException {
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        final BufferedImage rgbImage = new BufferedImage(width, height, 1);
        final WritableRaster rgbRaster = rgbImage.getRaster();
        final int[] src = { 0 };
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                raster.getPixel(x, y, src);
                final int index = Math.min(src[0], this.actualMaxIndex);
                rgbRaster.setPixel(x, y, this.rgbColorTable[index]);
            }
        }
        return rgbImage;
    }
    
    @Override
    public BufferedImage toRawImage(final WritableRaster raster) {
        if (this.baseColorSpace instanceof PDICCBased && ((PDICCBased)this.baseColorSpace).isSRGB()) {
            final byte[] r = new byte[this.colorTable.length];
            final byte[] g = new byte[this.colorTable.length];
            final byte[] b = new byte[this.colorTable.length];
            for (int i = 0; i < this.colorTable.length; ++i) {
                r[i] = (byte)((int)(this.colorTable[i][0] * 255.0f) & 0xFF);
                g[i] = (byte)((int)(this.colorTable[i][1] * 255.0f) & 0xFF);
                b[i] = (byte)((int)(this.colorTable[i][2] * 255.0f) & 0xFF);
            }
            final ColorModel colorModel = new IndexColorModel(8, this.colorTable.length, r, g, b);
            return new BufferedImage(colorModel, raster, false, null);
        }
        return null;
    }
    
    public PDColorSpace getBaseColorSpace() {
        return this.baseColorSpace;
    }
    
    private int getHival() {
        return ((COSNumber)this.array.getObject(2)).intValue();
    }
    
    private void readLookupData() throws IOException {
        if (this.lookupData == null) {
            final COSBase lookupTable = this.array.getObject(3);
            if (lookupTable instanceof COSString) {
                this.lookupData = ((COSString)lookupTable).getBytes();
            }
            else if (lookupTable instanceof COSStream) {
                this.lookupData = new PDStream((COSStream)lookupTable).toByteArray();
            }
            else {
                if (lookupTable != null) {
                    throw new IOException("Error: Unknown type for lookup table " + lookupTable);
                }
                this.lookupData = new byte[0];
            }
        }
    }
    
    private void readColorTable() throws IOException {
        this.readLookupData();
        int maxIndex = Math.min(this.getHival(), 255);
        final int numComponents = this.baseColorSpace.getNumberOfComponents();
        if (this.lookupData.length / numComponents < maxIndex + 1) {
            maxIndex = this.lookupData.length / numComponents - 1;
        }
        this.actualMaxIndex = maxIndex;
        this.colorTable = new float[maxIndex + 1][numComponents];
        int i = 0;
        int offset = 0;
        while (i <= maxIndex) {
            for (int c = 0; c < numComponents; ++c) {
                this.colorTable[i][c] = (this.lookupData[offset] & 0xFF) / 255.0f;
                ++offset;
            }
            ++i;
        }
    }
    
    public void setBaseColorSpace(final PDColorSpace base) {
        this.array.set(1, base.getCOSObject());
        this.baseColorSpace = base;
    }
    
    public void setHighValue(final int high) {
        this.array.set(2, high);
    }
    
    @Override
    public String toString() {
        return "Indexed{base:" + this.baseColorSpace + " hival:" + this.getHival() + " lookup:(" + this.colorTable.length + " entries)}";
    }
}
