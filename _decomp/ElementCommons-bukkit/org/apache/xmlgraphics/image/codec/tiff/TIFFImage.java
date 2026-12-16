// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.tiff;

import java.awt.image.DataBuffer;
import java.awt.image.DataBufferInt;
import java.awt.image.DataBufferShort;
import java.awt.image.DataBufferUShort;
import java.awt.image.DataBufferByte;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.util.Map;
import java.awt.image.ColorModel;
import org.apache.xmlgraphics.image.rendered.CachableRed;
import java.util.HashMap;
import java.awt.image.ComponentColorModel;
import java.awt.color.ColorSpace;
import java.awt.image.IndexColorModel;
import java.awt.image.MultiPixelPackedSampleModel;
import java.awt.Rectangle;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.SampleModel;
import java.util.zip.DataFormatException;
import org.apache.xmlgraphics.image.codec.util.PropertyUtil;
import java.util.zip.Inflater;
import org.apache.xmlgraphics.image.codec.util.SeekableStream;
import org.apache.xmlgraphics.image.rendered.AbstractRed;

public class TIFFImage extends AbstractRed
{
    public static final int COMP_NONE = 1;
    public static final int COMP_FAX_G3_1D = 2;
    public static final int COMP_FAX_G3_2D = 3;
    public static final int COMP_FAX_G4_2D = 4;
    public static final int COMP_LZW = 5;
    public static final int COMP_JPEG_OLD = 6;
    public static final int COMP_JPEG_TTN2 = 7;
    public static final int COMP_PACKBITS = 32773;
    public static final int COMP_DEFLATE = 32946;
    private static final int TYPE_UNSUPPORTED = -1;
    private static final int TYPE_BILEVEL = 0;
    private static final int TYPE_GRAY_4BIT = 1;
    private static final int TYPE_GRAY = 2;
    private static final int TYPE_GRAY_ALPHA = 3;
    private static final int TYPE_PALETTE = 4;
    private static final int TYPE_RGB = 5;
    private static final int TYPE_RGB_ALPHA = 6;
    private static final int TYPE_YCBCR_SUB = 7;
    private static final int TYPE_GENERIC = 8;
    private static final int TIFF_JPEG_TABLES = 347;
    private static final int TIFF_YCBCR_SUBSAMPLING = 530;
    SeekableStream stream;
    int tileSize;
    int tilesX;
    int tilesY;
    long[] tileOffsets;
    long[] tileByteCounts;
    char[] colormap;
    int sampleSize;
    int compression;
    byte[] palette;
    int numBands;
    int chromaSubH;
    int chromaSubV;
    long tiffT4Options;
    long tiffT6Options;
    int fillOrder;
    int predictor;
    Inflater inflater;
    boolean isBigEndian;
    int imageType;
    boolean isWhiteZero;
    int dataType;
    boolean decodePaletteAsShorts;
    boolean tiled;
    private TIFFFaxDecoder decoder;
    private TIFFLZWDecoder lzwDecoder;
    
    private void inflate(final byte[] deflated, final byte[] inflated) {
        this.inflater.setInput(deflated);
        try {
            this.inflater.inflate(inflated);
        }
        catch (final DataFormatException dfe) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImage17") + ": " + dfe.getMessage());
        }
        this.inflater.reset();
    }
    
    private static SampleModel createPixelInterleavedSampleModel(final int dataType, final int tileWidth, final int tileHeight, final int bands) {
        final int[] bandOffsets = new int[bands];
        for (int i = 0; i < bands; ++i) {
            bandOffsets[i] = i;
        }
        return new PixelInterleavedSampleModel(dataType, tileWidth, tileHeight, bands, tileWidth * bands, bandOffsets);
    }
    
    private long[] getFieldAsLongs(final TIFFField field) {
        long[] value = null;
        if (field.getType() == 3) {
            final char[] charValue = field.getAsChars();
            value = new long[charValue.length];
            for (int i = 0; i < charValue.length; ++i) {
                value[i] = (charValue[i] & '\uffff');
            }
        }
        else {
            if (field.getType() != 4) {
                throw new RuntimeException(PropertyUtil.getString("TIFFImage18") + ": " + field.getType());
            }
            value = field.getAsLongs();
        }
        return value;
    }
    
    public TIFFImage(final SeekableStream stream, TIFFDecodeParam param, final int directory) throws IOException {
        this.stream = stream;
        if (param == null) {
            param = new TIFFDecodeParam();
        }
        this.decodePaletteAsShorts = param.getDecodePaletteAsShorts();
        final TIFFDirectory dir = (param.getIFDOffset() == null) ? new TIFFDirectory(stream, directory) : new TIFFDirectory(stream, param.getIFDOffset(), directory);
        final TIFFField sfield = dir.getField(277);
        final int samplesPerPixel = (sfield == null) ? 1 : ((int)sfield.getAsLong(0));
        final TIFFField planarConfigurationField = dir.getField(284);
        final char[] planarConfiguration = (planarConfigurationField == null) ? new char[] { '\u0001' } : planarConfigurationField.getAsChars();
        if (planarConfiguration[0] != '\u0001' && samplesPerPixel != 1) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImage0"));
        }
        final TIFFField bitsField = dir.getField(258);
        char[] bitsPerSample = null;
        if (bitsField != null) {
            bitsPerSample = bitsField.getAsChars();
        }
        else {
            bitsPerSample = new char[] { '\u0001' };
            for (int i = 1; i < bitsPerSample.length; ++i) {
                if (bitsPerSample[i] != bitsPerSample[0]) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFImage1"));
                }
            }
        }
        this.sampleSize = bitsPerSample[0];
        final TIFFField sampleFormatField = dir.getField(339);
        char[] sampleFormat = null;
        if (sampleFormatField != null) {
            sampleFormat = sampleFormatField.getAsChars();
            for (int l = 1; l < sampleFormat.length; ++l) {
                if (sampleFormat[l] != sampleFormat[0]) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFImage2"));
                }
            }
        }
        else {
            sampleFormat = new char[] { '\u0001' };
        }
        boolean isValidDataFormat = false;
        switch (this.sampleSize) {
            case 1:
            case 4:
            case 8: {
                if (sampleFormat[0] != '\u0003') {
                    this.dataType = 0;
                    isValidDataFormat = true;
                    break;
                }
                break;
            }
            case 16: {
                if (sampleFormat[0] != '\u0003') {
                    this.dataType = ((sampleFormat[0] == '\u0002') ? 2 : 1);
                    isValidDataFormat = true;
                    break;
                }
                break;
            }
            case 32: {
                if (sampleFormat[0] == '\u0003') {
                    isValidDataFormat = false;
                    break;
                }
                this.dataType = 3;
                isValidDataFormat = true;
                break;
            }
        }
        if (!isValidDataFormat) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImage3"));
        }
        final TIFFField compField = dir.getField(259);
        this.compression = ((compField == null) ? 1 : compField.getAsInt(0));
        final TIFFField photometricTypeField = dir.getField(262);
        int photometricType;
        if (photometricTypeField == null) {
            photometricType = 0;
        }
        else {
            photometricType = photometricTypeField.getAsInt(0);
        }
        this.imageType = -1;
        switch (photometricType) {
            case 0: {
                this.isWhiteZero = true;
            }
            case 1: {
                if (this.sampleSize == 1 && samplesPerPixel == 1) {
                    this.imageType = 0;
                    break;
                }
                if (this.sampleSize == 4 && samplesPerPixel == 1) {
                    this.imageType = 1;
                    break;
                }
                if (this.sampleSize % 8 != 0) {
                    break;
                }
                if (samplesPerPixel == 1) {
                    this.imageType = 2;
                    break;
                }
                if (samplesPerPixel == 2) {
                    this.imageType = 3;
                    break;
                }
                this.imageType = 8;
                break;
            }
            case 2: {
                if (this.sampleSize % 8 != 0) {
                    break;
                }
                if (samplesPerPixel == 3) {
                    this.imageType = 5;
                    break;
                }
                if (samplesPerPixel == 4) {
                    this.imageType = 6;
                    break;
                }
                this.imageType = 8;
                break;
            }
            case 3: {
                if (samplesPerPixel == 1 && (this.sampleSize == 4 || this.sampleSize == 8 || this.sampleSize == 16)) {
                    this.imageType = 4;
                    break;
                }
                break;
            }
            case 4: {
                if (this.sampleSize == 1 && samplesPerPixel == 1) {
                    this.imageType = 0;
                    break;
                }
                break;
            }
            default: {
                if (this.sampleSize % 8 == 0) {
                    this.imageType = 8;
                    break;
                }
                break;
            }
        }
        if (this.imageType == -1) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImage4") + ": " + this.imageType);
        }
        final Rectangle bounds = new Rectangle(0, 0, (int)dir.getFieldAsLong(256), (int)dir.getFieldAsLong(257));
        this.numBands = samplesPerPixel;
        final TIFFField efield = dir.getField(338);
        final int extraSamples = (efield == null) ? 0 : ((int)efield.getAsLong(0));
        int tileWidth;
        int tileHeight;
        if (dir.getField(324) != null) {
            this.tiled = true;
            tileWidth = (int)dir.getFieldAsLong(322);
            tileHeight = (int)dir.getFieldAsLong(323);
            this.tileOffsets = dir.getField(324).getAsLongs();
            this.tileByteCounts = this.getFieldAsLongs(dir.getField(325));
        }
        else {
            this.tiled = false;
            tileWidth = ((dir.getField(322) != null) ? ((int)dir.getFieldAsLong(322)) : bounds.width);
            final TIFFField field = dir.getField(278);
            if (field == null) {
                tileHeight = ((dir.getField(323) != null) ? ((int)dir.getFieldAsLong(323)) : bounds.height);
            }
            else {
                final long j = field.getAsLong(0);
                long infinity = 1L;
                infinity = (infinity << 32) - 1L;
                if (j == infinity) {
                    tileHeight = bounds.height;
                }
                else {
                    tileHeight = (int)j;
                }
            }
            final TIFFField tileOffsetsField = dir.getField(273);
            if (tileOffsetsField == null) {
                throw new RuntimeException(PropertyUtil.getString("TIFFImage5"));
            }
            this.tileOffsets = this.getFieldAsLongs(tileOffsetsField);
            final TIFFField tileByteCountsField = dir.getField(279);
            if (tileByteCountsField == null) {
                throw new RuntimeException(PropertyUtil.getString("TIFFImage6"));
            }
            this.tileByteCounts = this.getFieldAsLongs(tileByteCountsField);
        }
        this.tilesX = (bounds.width + tileWidth - 1) / tileWidth;
        this.tilesY = (bounds.height + tileHeight - 1) / tileHeight;
        this.tileSize = tileWidth * tileHeight * this.numBands;
        this.isBigEndian = dir.isBigEndian();
        final TIFFField fillOrderField = dir.getField(266);
        if (fillOrderField != null) {
            this.fillOrder = fillOrderField.getAsInt(0);
        }
        else {
            this.fillOrder = 1;
        }
        switch (this.compression) {
            case 1:
            case 32773: {
                break;
            }
            case 32946: {
                this.inflater = new Inflater();
                break;
            }
            case 2:
            case 3:
            case 4: {
                if (this.sampleSize != 1) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFImage7"));
                }
                if (this.compression == 3) {
                    final TIFFField t4OptionsField = dir.getField(292);
                    if (t4OptionsField != null) {
                        this.tiffT4Options = t4OptionsField.getAsLong(0);
                    }
                    else {
                        this.tiffT4Options = 0L;
                    }
                }
                if (this.compression == 4) {
                    final TIFFField t6OptionsField = dir.getField(293);
                    if (t6OptionsField != null) {
                        this.tiffT6Options = t6OptionsField.getAsLong(0);
                    }
                    else {
                        this.tiffT6Options = 0L;
                    }
                }
                this.decoder = new TIFFFaxDecoder(this.fillOrder, tileWidth, tileHeight);
                break;
            }
            case 5: {
                final TIFFField predictorField = dir.getField(317);
                if (predictorField == null) {
                    this.predictor = 1;
                }
                else {
                    this.predictor = predictorField.getAsInt(0);
                    if (this.predictor != 1 && this.predictor != 2) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFImage8"));
                    }
                    if (this.predictor == 2 && this.sampleSize != 8) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFImage9"));
                    }
                }
                this.lzwDecoder = new TIFFLZWDecoder(tileWidth, this.predictor, samplesPerPixel);
                break;
            }
            case 6: {
                throw new RuntimeException(PropertyUtil.getString("TIFFImage15"));
            }
            default: {
                throw new RuntimeException(PropertyUtil.getString("TIFFImage10") + ": " + this.compression);
            }
        }
        ColorModel colorModel = null;
        SampleModel sampleModel = null;
        switch (this.imageType) {
            case 0:
            case 1: {
                sampleModel = new MultiPixelPackedSampleModel(this.dataType, tileWidth, tileHeight, this.sampleSize);
                if (this.imageType == 0) {
                    final byte[] map = { (byte)(this.isWhiteZero ? 255 : 0), (byte)(this.isWhiteZero ? 0 : 255) };
                    colorModel = new IndexColorModel(1, 2, map, map, map);
                    break;
                }
                final byte[] map = new byte[16];
                if (this.isWhiteZero) {
                    for (int k = 0; k < map.length; ++k) {
                        map[k] = (byte)(255 - 16 * k);
                    }
                }
                else {
                    for (int k = 0; k < map.length; ++k) {
                        map[k] = (byte)(16 * k);
                    }
                }
                colorModel = new IndexColorModel(4, 16, map, map, map);
                break;
            }
            case 2:
            case 3:
            case 5:
            case 6: {
                final int[] reverseOffsets = new int[this.numBands];
                for (int k = 0; k < this.numBands; ++k) {
                    reverseOffsets[k] = this.numBands - 1 - k;
                }
                sampleModel = new PixelInterleavedSampleModel(this.dataType, tileWidth, tileHeight, this.numBands, this.numBands * tileWidth, reverseOffsets);
                if (this.imageType == 2) {
                    colorModel = new ComponentColorModel(ColorSpace.getInstance(1003), new int[] { this.sampleSize }, false, false, 1, this.dataType);
                    break;
                }
                if (this.imageType == 5) {
                    colorModel = new ComponentColorModel(ColorSpace.getInstance(1000), new int[] { this.sampleSize, this.sampleSize, this.sampleSize }, false, false, 1, this.dataType);
                    break;
                }
                int transparency = 1;
                if (extraSamples == 1) {
                    transparency = 3;
                }
                else if (extraSamples == 2) {
                    transparency = 2;
                }
                colorModel = this.createAlphaComponentColorModel(this.dataType, this.numBands, extraSamples == 1, transparency);
                break;
            }
            case 7:
            case 8: {
                final int[] bandOffsets = new int[this.numBands];
                for (int m = 0; m < this.numBands; ++m) {
                    bandOffsets[m] = m;
                }
                sampleModel = new PixelInterleavedSampleModel(this.dataType, tileWidth, tileHeight, this.numBands, this.numBands * tileWidth, bandOffsets);
                colorModel = null;
                break;
            }
            case 4: {
                final TIFFField cfield = dir.getField(320);
                if (cfield == null) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFImage11"));
                }
                this.colormap = cfield.getAsChars();
                if (this.decodePaletteAsShorts) {
                    this.numBands = 3;
                    if (this.dataType == 0) {
                        this.dataType = 1;
                    }
                    sampleModel = createPixelInterleavedSampleModel(this.dataType, tileWidth, tileHeight, this.numBands);
                    colorModel = new ComponentColorModel(ColorSpace.getInstance(1000), new int[] { 16, 16, 16 }, false, false, 1, this.dataType);
                    break;
                }
                this.numBands = 1;
                if (this.sampleSize == 4) {
                    sampleModel = new MultiPixelPackedSampleModel(0, tileWidth, tileHeight, this.sampleSize);
                }
                else if (this.sampleSize == 8) {
                    sampleModel = createPixelInterleavedSampleModel(0, tileWidth, tileHeight, this.numBands);
                }
                else if (this.sampleSize == 16) {
                    this.dataType = 1;
                    sampleModel = createPixelInterleavedSampleModel(1, tileWidth, tileHeight, this.numBands);
                }
                final int bandLength = this.colormap.length / 3;
                final byte[] r = new byte[bandLength];
                final byte[] g = new byte[bandLength];
                final byte[] b = new byte[bandLength];
                final int gIndex = bandLength;
                final int bIndex = bandLength * 2;
                if (this.dataType == 2) {
                    for (int i2 = 0; i2 < bandLength; ++i2) {
                        r[i2] = param.decodeSigned16BitsTo8Bits((short)this.colormap[i2]);
                        g[i2] = param.decodeSigned16BitsTo8Bits((short)this.colormap[gIndex + i2]);
                        b[i2] = param.decodeSigned16BitsTo8Bits((short)this.colormap[bIndex + i2]);
                    }
                }
                else {
                    for (int i2 = 0; i2 < bandLength; ++i2) {
                        r[i2] = param.decode16BitsTo8Bits(this.colormap[i2] & '\uffff');
                        g[i2] = param.decode16BitsTo8Bits(this.colormap[gIndex + i2] & '\uffff');
                        b[i2] = param.decode16BitsTo8Bits(this.colormap[bIndex + i2] & '\uffff');
                    }
                }
                colorModel = new IndexColorModel(this.sampleSize, bandLength, r, g, b);
                break;
            }
            default: {
                throw new RuntimeException(PropertyUtil.getString("TIFFImage4") + ": " + this.imageType);
            }
        }
        final Map properties = new HashMap();
        properties.put("tiff_directory", dir);
        this.init((CachableRed)null, bounds, colorModel, sampleModel, 0, 0, properties);
    }
    
    public TIFFDirectory getPrivateIFD(final long offset) throws IOException {
        return new TIFFDirectory(this.stream, offset, 0);
    }
    
    @Override
    public WritableRaster copyData(final WritableRaster wr) {
        this.copyToRaster(wr);
        return wr;
    }
    
    @Override
    public synchronized Raster getTile(final int tileX, final int tileY) {
        if (tileX < 0 || tileX >= this.tilesX || tileY < 0 || tileY >= this.tilesY) {
            throw new IllegalArgumentException(PropertyUtil.getString("TIFFImage12"));
        }
        byte[] bdata = null;
        short[] sdata = null;
        int[] idata = null;
        final SampleModel sampleModel = this.getSampleModel();
        final WritableRaster tile = this.makeTile(tileX, tileY);
        final DataBuffer buffer = tile.getDataBuffer();
        final int dataType = sampleModel.getDataType();
        if (dataType == 0) {
            bdata = ((DataBufferByte)buffer).getData();
        }
        else if (dataType == 1) {
            sdata = ((DataBufferUShort)buffer).getData();
        }
        else if (dataType == 2) {
            sdata = ((DataBufferShort)buffer).getData();
        }
        else if (dataType == 3) {
            idata = ((DataBufferInt)buffer).getData();
        }
        long saveOffset = 0L;
        try {
            saveOffset = this.stream.getFilePointer();
            this.stream.seek(this.tileOffsets[tileY * this.tilesX + tileX]);
        }
        catch (final IOException ioe) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe.getMessage());
        }
        final int byteCount = (int)this.tileByteCounts[tileY * this.tilesX + tileX];
        Rectangle newRect;
        if (!this.tiled) {
            newRect = tile.getBounds();
        }
        else {
            newRect = new Rectangle(tile.getMinX(), tile.getMinY(), this.tileWidth, this.tileHeight);
        }
        final int unitsInThisTile = newRect.width * newRect.height * this.numBands;
        byte[] data = (byte[])((this.compression != 1 || this.imageType == 4) ? new byte[byteCount] : null);
        if (this.imageType == 0) {
            try {
                if (this.compression == 32773) {
                    this.stream.readFully(data, 0, byteCount);
                    int bytesInThisTile;
                    if (newRect.width % 8 == 0) {
                        bytesInThisTile = newRect.width / 8 * newRect.height;
                    }
                    else {
                        bytesInThisTile = (newRect.width / 8 + 1) * newRect.height;
                    }
                    this.decodePackbits(data, bytesInThisTile, bdata);
                }
                else if (this.compression == 5) {
                    this.stream.readFully(data, 0, byteCount);
                    this.lzwDecoder.decode(data, bdata, newRect.height);
                }
                else if (this.compression == 2) {
                    this.stream.readFully(data, 0, byteCount);
                    this.decoder.decode1D(bdata, data, 0, newRect.height);
                }
                else if (this.compression == 3) {
                    this.stream.readFully(data, 0, byteCount);
                    this.decoder.decode2D(bdata, data, 0, newRect.height, this.tiffT4Options);
                }
                else if (this.compression == 4) {
                    this.stream.readFully(data, 0, byteCount);
                    this.decoder.decodeT6(bdata, data, 0, newRect.height, this.tiffT6Options);
                }
                else if (this.compression == 32946) {
                    this.stream.readFully(data, 0, byteCount);
                    this.inflate(data, bdata);
                }
                else if (this.compression == 1) {
                    this.stream.readFully(bdata, 0, byteCount);
                }
                this.stream.seek(saveOffset);
                return tile;
            }
            catch (final IOException ioe2) {
                throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe2.getMessage());
            }
        }
        if (this.imageType == 4) {
            if (this.sampleSize == 16) {
                if (this.decodePaletteAsShorts) {
                    short[] tempData = null;
                    final int unitsBeforeLookup = unitsInThisTile / 3;
                    final int entries = unitsBeforeLookup * 2;
                    try {
                        if (this.compression == 32773) {
                            this.stream.readFully(data, 0, byteCount);
                            final byte[] byteArray = new byte[entries];
                            this.decodePackbits(data, entries, byteArray);
                            tempData = new short[unitsBeforeLookup];
                            this.interpretBytesAsShorts(byteArray, tempData, unitsBeforeLookup);
                        }
                        else if (this.compression == 5) {
                            this.stream.readFully(data, 0, byteCount);
                            final byte[] byteArray = new byte[entries];
                            this.lzwDecoder.decode(data, byteArray, newRect.height);
                            tempData = new short[unitsBeforeLookup];
                            this.interpretBytesAsShorts(byteArray, tempData, unitsBeforeLookup);
                        }
                        else if (this.compression == 32946) {
                            this.stream.readFully(data, 0, byteCount);
                            final byte[] byteArray = new byte[entries];
                            this.inflate(data, byteArray);
                            tempData = new short[unitsBeforeLookup];
                            this.interpretBytesAsShorts(byteArray, tempData, unitsBeforeLookup);
                        }
                        else if (this.compression == 1) {
                            tempData = new short[byteCount / 2];
                            this.readShorts(byteCount / 2, tempData);
                        }
                        this.stream.seek(saveOffset);
                    }
                    catch (final IOException ioe3) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe3.getMessage());
                    }
                    if (dataType == 1) {
                        int count = 0;
                        final int len = this.colormap.length / 3;
                        final int len2 = len * 2;
                        for (int i = 0; i < unitsBeforeLookup; ++i) {
                            final int lookup = tempData[i] & 0xFFFF;
                            int cmapValue = this.colormap[lookup + len2];
                            sdata[count++] = (short)(cmapValue & 0xFFFF);
                            cmapValue = this.colormap[lookup + len];
                            sdata[count++] = (short)(cmapValue & 0xFFFF);
                            cmapValue = this.colormap[lookup];
                            sdata[count++] = (short)(cmapValue & 0xFFFF);
                        }
                    }
                    else if (dataType == 2) {
                        int count = 0;
                        final int len = this.colormap.length / 3;
                        final int len2 = len * 2;
                        for (int i = 0; i < unitsBeforeLookup; ++i) {
                            final int lookup = tempData[i] & 0xFFFF;
                            int cmapValue = this.colormap[lookup + len2];
                            sdata[count++] = (short)cmapValue;
                            cmapValue = this.colormap[lookup + len];
                            sdata[count++] = (short)cmapValue;
                            cmapValue = this.colormap[lookup];
                            sdata[count++] = (short)cmapValue;
                        }
                    }
                    return tile;
                }
                try {
                    if (this.compression == 32773) {
                        this.stream.readFully(data, 0, byteCount);
                        final int bytesInThisTile = unitsInThisTile * 2;
                        final byte[] byteArray2 = new byte[bytesInThisTile];
                        this.decodePackbits(data, bytesInThisTile, byteArray2);
                        this.interpretBytesAsShorts(byteArray2, sdata, unitsInThisTile);
                    }
                    else if (this.compression == 5) {
                        this.stream.readFully(data, 0, byteCount);
                        final byte[] byteArray3 = new byte[unitsInThisTile * 2];
                        this.lzwDecoder.decode(data, byteArray3, newRect.height);
                        this.interpretBytesAsShorts(byteArray3, sdata, unitsInThisTile);
                    }
                    else if (this.compression == 32946) {
                        this.stream.readFully(data, 0, byteCount);
                        final byte[] byteArray3 = new byte[unitsInThisTile * 2];
                        this.inflate(data, byteArray3);
                        this.interpretBytesAsShorts(byteArray3, sdata, unitsInThisTile);
                    }
                    else if (this.compression == 1) {
                        this.readShorts(byteCount / 2, sdata);
                    }
                    this.stream.seek(saveOffset);
                    return tile;
                }
                catch (final IOException ioe2) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe2.getMessage());
                }
            }
            if (this.sampleSize == 8) {
                if (this.decodePaletteAsShorts) {
                    byte[] tempData2 = null;
                    final int unitsBeforeLookup = unitsInThisTile / 3;
                    try {
                        if (this.compression == 32773) {
                            this.stream.readFully(data, 0, byteCount);
                            tempData2 = new byte[unitsBeforeLookup];
                            this.decodePackbits(data, unitsBeforeLookup, tempData2);
                        }
                        else if (this.compression == 5) {
                            this.stream.readFully(data, 0, byteCount);
                            tempData2 = new byte[unitsBeforeLookup];
                            this.lzwDecoder.decode(data, tempData2, newRect.height);
                        }
                        else if (this.compression == 32946) {
                            this.stream.readFully(data, 0, byteCount);
                            tempData2 = new byte[unitsBeforeLookup];
                            this.inflate(data, tempData2);
                        }
                        else {
                            if (this.compression != 1) {
                                throw new RuntimeException(PropertyUtil.getString("IFFImage10") + ": " + this.compression);
                            }
                            tempData2 = new byte[byteCount];
                            this.stream.readFully(tempData2, 0, byteCount);
                        }
                        this.stream.seek(saveOffset);
                    }
                    catch (final IOException ioe4) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe4.getMessage());
                    }
                    int count2 = 0;
                    final int len3 = this.colormap.length / 3;
                    final int len4 = len3 * 2;
                    for (int j = 0; j < unitsBeforeLookup; ++j) {
                        final int lookup2 = tempData2[j] & 0xFF;
                        int cmapValue2 = this.colormap[lookup2 + len4];
                        sdata[count2++] = (short)(cmapValue2 & 0xFFFF);
                        cmapValue2 = this.colormap[lookup2 + len3];
                        sdata[count2++] = (short)(cmapValue2 & 0xFFFF);
                        cmapValue2 = this.colormap[lookup2];
                        sdata[count2++] = (short)(cmapValue2 & 0xFFFF);
                    }
                    return tile;
                }
                try {
                    if (this.compression == 32773) {
                        this.stream.readFully(data, 0, byteCount);
                        this.decodePackbits(data, unitsInThisTile, bdata);
                    }
                    else if (this.compression == 5) {
                        this.stream.readFully(data, 0, byteCount);
                        this.lzwDecoder.decode(data, bdata, newRect.height);
                    }
                    else if (this.compression == 32946) {
                        this.stream.readFully(data, 0, byteCount);
                        this.inflate(data, bdata);
                    }
                    else {
                        if (this.compression != 1) {
                            throw new RuntimeException(PropertyUtil.getString("TIFFImage10") + ": " + this.compression);
                        }
                        this.stream.readFully(bdata, 0, byteCount);
                    }
                    this.stream.seek(saveOffset);
                    return tile;
                }
                catch (final IOException ioe2) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe2.getMessage());
                }
            }
            if (this.sampleSize == 4) {
                final int padding = (newRect.width % 2 != 0) ? 1 : 0;
                final int bytesPostDecoding = (newRect.width / 2 + padding) * newRect.height;
                if (this.decodePaletteAsShorts) {
                    byte[] tempData3 = null;
                    try {
                        this.stream.readFully(data, 0, byteCount);
                        this.stream.seek(saveOffset);
                    }
                    catch (final IOException ioe3) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe3.getMessage());
                    }
                    if (this.compression == 32773) {
                        tempData3 = new byte[bytesPostDecoding];
                        this.decodePackbits(data, bytesPostDecoding, tempData3);
                    }
                    else if (this.compression == 5) {
                        tempData3 = new byte[bytesPostDecoding];
                        this.lzwDecoder.decode(data, tempData3, newRect.height);
                    }
                    else if (this.compression == 32946) {
                        tempData3 = new byte[bytesPostDecoding];
                        this.inflate(data, tempData3);
                    }
                    else if (this.compression == 1) {
                        tempData3 = data;
                    }
                    final int bytes = unitsInThisTile / 3;
                    data = new byte[bytes];
                    int srcCount = 0;
                    int dstCount = 0;
                    for (int k = 0; k < newRect.height; ++k) {
                        for (int j = 0; j < newRect.width / 2; ++j) {
                            data[dstCount++] = (byte)((tempData3[srcCount] & 0xF0) >> 4);
                            data[dstCount++] = (byte)(tempData3[srcCount++] & 0xF);
                        }
                        if (padding == 1) {
                            data[dstCount++] = (byte)((tempData3[srcCount++] & 0xF0) >> 4);
                        }
                    }
                    final int len = this.colormap.length / 3;
                    final int len2 = len * 2;
                    int count3 = 0;
                    for (int l = 0; l < bytes; ++l) {
                        final int lookup3 = data[l] & 0xFF;
                        int cmapValue3 = this.colormap[lookup3 + len2];
                        sdata[count3++] = (short)(cmapValue3 & 0xFFFF);
                        cmapValue3 = this.colormap[lookup3 + len];
                        sdata[count3++] = (short)(cmapValue3 & 0xFFFF);
                        cmapValue3 = this.colormap[lookup3];
                        sdata[count3++] = (short)(cmapValue3 & 0xFFFF);
                    }
                }
                else {
                    try {
                        if (this.compression == 32773) {
                            this.stream.readFully(data, 0, byteCount);
                            this.decodePackbits(data, bytesPostDecoding, bdata);
                        }
                        else if (this.compression == 5) {
                            this.stream.readFully(data, 0, byteCount);
                            this.lzwDecoder.decode(data, bdata, newRect.height);
                        }
                        else if (this.compression == 32946) {
                            this.stream.readFully(data, 0, byteCount);
                            this.inflate(data, bdata);
                        }
                        else if (this.compression == 1) {
                            this.stream.readFully(bdata, 0, byteCount);
                        }
                        this.stream.seek(saveOffset);
                    }
                    catch (final IOException ioe4) {
                        throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe4.getMessage());
                    }
                }
            }
        }
        else {
            if (this.imageType == 1) {
                try {
                    if (this.compression == 32773) {
                        this.stream.readFully(data, 0, byteCount);
                        int bytesInThisTile;
                        if (newRect.width % 8 == 0) {
                            bytesInThisTile = newRect.width / 2 * newRect.height;
                        }
                        else {
                            bytesInThisTile = (newRect.width / 2 + 1) * newRect.height;
                        }
                        this.decodePackbits(data, bytesInThisTile, bdata);
                    }
                    else if (this.compression == 5) {
                        this.stream.readFully(data, 0, byteCount);
                        this.lzwDecoder.decode(data, bdata, newRect.height);
                    }
                    else if (this.compression == 32946) {
                        this.stream.readFully(data, 0, byteCount);
                        this.inflate(data, bdata);
                    }
                    else {
                        this.stream.readFully(bdata, 0, byteCount);
                    }
                    this.stream.seek(saveOffset);
                    return tile;
                }
                catch (final IOException ioe2) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe2.getMessage());
                }
            }
            try {
                if (this.sampleSize == 8) {
                    if (this.compression == 1) {
                        this.stream.readFully(bdata, 0, byteCount);
                    }
                    else if (this.compression == 5) {
                        this.stream.readFully(data, 0, byteCount);
                        this.lzwDecoder.decode(data, bdata, newRect.height);
                    }
                    else if (this.compression == 32773) {
                        this.stream.readFully(data, 0, byteCount);
                        this.decodePackbits(data, unitsInThisTile, bdata);
                    }
                    else {
                        if (this.compression != 32946) {
                            throw new RuntimeException(PropertyUtil.getString("TIFFImage10") + ": " + this.compression);
                        }
                        this.stream.readFully(data, 0, byteCount);
                        this.inflate(data, bdata);
                    }
                }
                else if (this.sampleSize == 16) {
                    if (this.compression == 1) {
                        this.readShorts(byteCount / 2, sdata);
                    }
                    else if (this.compression == 5) {
                        this.stream.readFully(data, 0, byteCount);
                        final byte[] byteArray3 = new byte[unitsInThisTile * 2];
                        this.lzwDecoder.decode(data, byteArray3, newRect.height);
                        this.interpretBytesAsShorts(byteArray3, sdata, unitsInThisTile);
                    }
                    else if (this.compression == 32773) {
                        this.stream.readFully(data, 0, byteCount);
                        final int bytesInThisTile = unitsInThisTile * 2;
                        final byte[] byteArray2 = new byte[bytesInThisTile];
                        this.decodePackbits(data, bytesInThisTile, byteArray2);
                        this.interpretBytesAsShorts(byteArray2, sdata, unitsInThisTile);
                    }
                    else if (this.compression == 32946) {
                        this.stream.readFully(data, 0, byteCount);
                        final byte[] byteArray3 = new byte[unitsInThisTile * 2];
                        this.inflate(data, byteArray3);
                        this.interpretBytesAsShorts(byteArray3, sdata, unitsInThisTile);
                    }
                }
                else if (this.sampleSize == 32 && dataType == 3) {
                    if (this.compression == 1) {
                        this.readInts(byteCount / 4, idata);
                    }
                    else if (this.compression == 5) {
                        this.stream.readFully(data, 0, byteCount);
                        final byte[] byteArray3 = new byte[unitsInThisTile * 4];
                        this.lzwDecoder.decode(data, byteArray3, newRect.height);
                        this.interpretBytesAsInts(byteArray3, idata, unitsInThisTile);
                    }
                    else if (this.compression == 32773) {
                        this.stream.readFully(data, 0, byteCount);
                        final int bytesInThisTile = unitsInThisTile * 4;
                        final byte[] byteArray2 = new byte[bytesInThisTile];
                        this.decodePackbits(data, bytesInThisTile, byteArray2);
                        this.interpretBytesAsInts(byteArray2, idata, unitsInThisTile);
                    }
                    else if (this.compression == 32946) {
                        this.stream.readFully(data, 0, byteCount);
                        final byte[] byteArray3 = new byte[unitsInThisTile * 4];
                        this.inflate(data, byteArray3);
                        this.interpretBytesAsInts(byteArray3, idata, unitsInThisTile);
                    }
                }
                this.stream.seek(saveOffset);
            }
            catch (final IOException ioe2) {
                throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe2.getMessage());
            }
            switch (this.imageType) {
                case 2:
                case 3: {
                    if (!this.isWhiteZero) {
                        break;
                    }
                    if (dataType == 0 && !(this.getColorModel() instanceof IndexColorModel)) {
                        for (int m = 0; m < bdata.length; m += this.numBands) {
                            bdata[m] = (byte)(255 - bdata[m]);
                        }
                        break;
                    }
                    if (dataType == 1) {
                        final int ushortMax = 65535;
                        for (int l2 = 0; l2 < sdata.length; l2 += this.numBands) {
                            sdata[l2] = (short)(ushortMax - sdata[l2]);
                        }
                        break;
                    }
                    if (dataType == 2) {
                        for (int m = 0; m < sdata.length; m += this.numBands) {
                            sdata[m] ^= -1;
                        }
                        break;
                    }
                    if (dataType == 3) {
                        final long uintMax = 4294967295L;
                        for (int l3 = 0; l3 < idata.length; l3 += this.numBands) {
                            idata[l3] = (int)(uintMax - idata[l3]);
                        }
                        break;
                    }
                    break;
                }
                case 5: {
                    if (this.sampleSize == 8 && this.compression != 7) {
                        for (int i2 = 0; i2 < unitsInThisTile; i2 += 3) {
                            final byte bswap = bdata[i2];
                            bdata[i2] = bdata[i2 + 2];
                            bdata[i2 + 2] = bswap;
                        }
                        break;
                    }
                    if (this.sampleSize == 16) {
                        for (int i2 = 0; i2 < unitsInThisTile; i2 += 3) {
                            final short sswap = sdata[i2];
                            sdata[i2] = sdata[i2 + 2];
                            sdata[i2 + 2] = sswap;
                        }
                        break;
                    }
                    if (this.sampleSize == 32 && dataType == 3) {
                        for (int i2 = 0; i2 < unitsInThisTile; i2 += 3) {
                            final int iswap = idata[i2];
                            idata[i2] = idata[i2 + 2];
                            idata[i2 + 2] = iswap;
                        }
                        break;
                    }
                    break;
                }
                case 6: {
                    if (this.sampleSize == 8) {
                        for (int i2 = 0; i2 < unitsInThisTile; i2 += 4) {
                            byte bswap = bdata[i2];
                            bdata[i2] = bdata[i2 + 3];
                            bdata[i2 + 3] = bswap;
                            bswap = bdata[i2 + 1];
                            bdata[i2 + 1] = bdata[i2 + 2];
                            bdata[i2 + 2] = bswap;
                        }
                        break;
                    }
                    if (this.sampleSize == 16) {
                        for (int i2 = 0; i2 < unitsInThisTile; i2 += 4) {
                            short sswap = sdata[i2];
                            sdata[i2] = sdata[i2 + 3];
                            sdata[i2 + 3] = sswap;
                            sswap = sdata[i2 + 1];
                            sdata[i2 + 1] = sdata[i2 + 2];
                            sdata[i2 + 2] = sswap;
                        }
                        break;
                    }
                    if (this.sampleSize == 32 && dataType == 3) {
                        for (int i2 = 0; i2 < unitsInThisTile; i2 += 4) {
                            int iswap = idata[i2];
                            idata[i2] = idata[i2 + 3];
                            idata[i2 + 3] = iswap;
                            iswap = idata[i2 + 1];
                            idata[i2 + 1] = idata[i2 + 2];
                            idata[i2 + 2] = iswap;
                        }
                        break;
                    }
                    break;
                }
                case 7: {
                    final int pixelsPerDataUnit = this.chromaSubH * this.chromaSubV;
                    final int numH = newRect.width / this.chromaSubH;
                    final int numV = newRect.height / this.chromaSubV;
                    final byte[] tempData4 = new byte[numH * numV * (pixelsPerDataUnit + 2)];
                    System.arraycopy(bdata, 0, tempData4, 0, tempData4.length);
                    final int samplesPerDataUnit = pixelsPerDataUnit * 3;
                    final int[] pixels = new int[samplesPerDataUnit];
                    int bOffset = 0;
                    final int offsetCb = pixelsPerDataUnit;
                    final int offsetCr = offsetCb + 1;
                    int y = newRect.y;
                    for (int j2 = 0; j2 < numV; ++j2) {
                        int x = newRect.x;
                        for (int i3 = 0; i3 < numH; ++i3) {
                            for (int cb = tempData4[bOffset + offsetCb], cr = tempData4[bOffset + offsetCr], k2 = 0; k2 < samplesPerDataUnit; pixels[k2++] = tempData4[bOffset++], pixels[k2++] = cb, pixels[k2++] = cr) {}
                            bOffset += 2;
                            tile.setPixels(x, y, this.chromaSubH, this.chromaSubV, pixels);
                            x += this.chromaSubH;
                        }
                        y += this.chromaSubV;
                    }
                    break;
                }
            }
        }
        return tile;
    }
    
    private void readShorts(final int shortCount, final short[] shortArray) {
        final int byteCount = 2 * shortCount;
        final byte[] byteArray = new byte[byteCount];
        try {
            this.stream.readFully(byteArray, 0, byteCount);
        }
        catch (final IOException ioe) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe.getMessage());
        }
        this.interpretBytesAsShorts(byteArray, shortArray, shortCount);
    }
    
    private void readInts(final int intCount, final int[] intArray) {
        final int byteCount = 4 * intCount;
        final byte[] byteArray = new byte[byteCount];
        try {
            this.stream.readFully(byteArray, 0, byteCount);
        }
        catch (final IOException ioe) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImage13") + ": " + ioe.getMessage());
        }
        this.interpretBytesAsInts(byteArray, intArray, intCount);
    }
    
    private void interpretBytesAsShorts(final byte[] byteArray, final short[] shortArray, final int shortCount) {
        int j = 0;
        if (this.isBigEndian) {
            for (int i = 0; i < shortCount; ++i) {
                final int firstByte = byteArray[j++] & 0xFF;
                final int secondByte = byteArray[j++] & 0xFF;
                shortArray[i] = (short)((firstByte << 8) + secondByte);
            }
        }
        else {
            for (int i = 0; i < shortCount; ++i) {
                final int firstByte = byteArray[j++] & 0xFF;
                final int secondByte = byteArray[j++] & 0xFF;
                shortArray[i] = (short)((secondByte << 8) + firstByte);
            }
        }
    }
    
    private void interpretBytesAsInts(final byte[] byteArray, final int[] intArray, final int intCount) {
        int j = 0;
        if (this.isBigEndian) {
            for (int i = 0; i < intCount; ++i) {
                intArray[i] = ((byteArray[j++] & 0xFF) << 24 | (byteArray[j++] & 0xFF) << 16 | (byteArray[j++] & 0xFF) << 8 | (byteArray[j++] & 0xFF));
            }
        }
        else {
            for (int i = 0; i < intCount; ++i) {
                intArray[i] = ((byteArray[j++] & 0xFF) | (byteArray[j++] & 0xFF) << 8 | (byteArray[j++] & 0xFF) << 16 | (byteArray[j++] & 0xFF) << 24);
            }
        }
    }
    
    private byte[] decodePackbits(final byte[] data, final int arraySize, byte[] dst) {
        if (dst == null) {
            dst = new byte[arraySize];
        }
        int srcCount = 0;
        int dstCount = 0;
        try {
            while (dstCount < arraySize) {
                final byte b = data[srcCount++];
                if (b >= 0 && b <= 127) {
                    for (int i = 0; i < b + 1; ++i) {
                        dst[dstCount++] = data[srcCount++];
                    }
                }
                else if (b <= -1 && b >= -127) {
                    final byte repeat = data[srcCount++];
                    for (int i = 0; i < -b + 1; ++i) {
                        dst[dstCount++] = repeat;
                    }
                }
                else {
                    ++srcCount;
                }
            }
        }
        catch (final ArrayIndexOutOfBoundsException ae) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImage14") + ": " + ae.getMessage());
        }
        return dst;
    }
    
    private ComponentColorModel createAlphaComponentColorModel(final int dataType, final int numBands, final boolean isAlphaPremultiplied, final int transparency) {
        ComponentColorModel ccm = null;
        int[] rgbBits = null;
        ColorSpace cs = null;
        switch (numBands) {
            case 2: {
                cs = ColorSpace.getInstance(1003);
                break;
            }
            case 4: {
                cs = ColorSpace.getInstance(1000);
                break;
            }
            default: {
                throw new IllegalArgumentException(PropertyUtil.getString("TIFFImage19") + ": " + numBands);
            }
        }
        int componentSize = 0;
        switch (dataType) {
            case 0: {
                componentSize = 8;
                break;
            }
            case 1:
            case 2: {
                componentSize = 16;
                break;
            }
            case 3: {
                componentSize = 32;
                break;
            }
            default: {
                throw new IllegalArgumentException(PropertyUtil.getString("TIFFImage20") + ": " + dataType);
            }
        }
        rgbBits = new int[numBands];
        for (int i = 0; i < numBands; ++i) {
            rgbBits[i] = componentSize;
        }
        ccm = new ComponentColorModel(cs, rgbBits, true, isAlphaPremultiplied, transparency, dataType);
        return ccm;
    }
}
