// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.png;

import java.awt.color.ColorSpace;
import org.apache.batik.ext.awt.image.GraphicsUtil;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferUShort;
import java.awt.image.Raster;
import java.awt.image.DataBufferByte;
import java.awt.Point;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.awt.Color;
import java.awt.image.ColorModel;
import java.awt.image.SampleModel;
import org.apache.batik.ext.awt.image.rendered.CachableRed;
import java.awt.image.IndexColorModel;
import java.util.zip.InflaterInputStream;
import java.util.zip.Inflater;
import java.util.Enumeration;
import java.io.SequenceInputStream;
import java.util.Collection;
import java.util.Collections;
import java.io.ByteArrayInputStream;
import org.apache.batik.ext.awt.image.codec.util.PropertyUtil;
import java.io.BufferedInputStream;
import java.util.HashMap;
import java.util.ArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.awt.image.ComponentColorModel;
import java.util.Map;
import java.awt.Rectangle;
import java.awt.image.WritableRaster;
import java.io.DataInputStream;
import java.util.List;
import org.apache.batik.ext.awt.image.rendered.AbstractRed;

public class PNGRed extends AbstractRed
{
    public static final int PNG_COLOR_GRAY = 0;
    public static final int PNG_COLOR_RGB = 2;
    public static final int PNG_COLOR_PALETTE = 3;
    public static final int PNG_COLOR_GRAY_ALPHA = 4;
    public static final int PNG_COLOR_RGB_ALPHA = 6;
    private static final String[] colorTypeNames;
    public static final int PNG_FILTER_NONE = 0;
    public static final int PNG_FILTER_SUB = 1;
    public static final int PNG_FILTER_UP = 2;
    public static final int PNG_FILTER_AVERAGE = 3;
    public static final int PNG_FILTER_PAETH = 4;
    private int[][] bandOffsets;
    private int bitDepth;
    private int colorType;
    private int compressionMethod;
    private int filterMethod;
    private int interlaceMethod;
    private int paletteEntries;
    private byte[] redPalette;
    private byte[] greenPalette;
    private byte[] bluePalette;
    private byte[] alphaPalette;
    private int bkgdRed;
    private int bkgdGreen;
    private int bkgdBlue;
    private int grayTransparentAlpha;
    private int redTransparentAlpha;
    private int greenTransparentAlpha;
    private int blueTransparentAlpha;
    private int maxOpacity;
    private int[] significantBits;
    private boolean suppressAlpha;
    private boolean expandPalette;
    private boolean output8BitGray;
    private boolean outputHasAlphaPalette;
    private boolean performGammaCorrection;
    private boolean expandGrayAlpha;
    private boolean generateEncodeParam;
    private PNGDecodeParam decodeParam;
    private PNGEncodeParam encodeParam;
    private boolean emitProperties;
    private float fileGamma;
    private float userExponent;
    private float displayExponent;
    private float[] chromaticity;
    private int sRGBRenderingIntent;
    private int postProcess;
    private static final int POST_NONE = 0;
    private static final int POST_GAMMA = 1;
    private static final int POST_GRAY_LUT = 2;
    private static final int POST_GRAY_LUT_ADD_TRANS = 3;
    private static final int POST_PALETTE_TO_RGB = 4;
    private static final int POST_PALETTE_TO_RGBA = 5;
    private static final int POST_ADD_GRAY_TRANS = 6;
    private static final int POST_ADD_RGB_TRANS = 7;
    private static final int POST_REMOVE_GRAY_TRANS = 8;
    private static final int POST_REMOVE_RGB_TRANS = 9;
    private static final int POST_EXP_MASK = 16;
    private static final int POST_GRAY_ALPHA_EXP = 16;
    private static final int POST_GAMMA_EXP = 17;
    private static final int POST_GRAY_LUT_ADD_TRANS_EXP = 19;
    private static final int POST_ADD_GRAY_TRANS_EXP = 22;
    private List streamVec;
    private DataInputStream dataStream;
    private int bytesPerPixel;
    private int inputBands;
    private int outputBands;
    private int chunkIndex;
    private List textKeys;
    private List textStrings;
    private List ztextKeys;
    private List ztextStrings;
    private WritableRaster theTile;
    private Rectangle bounds;
    private Map properties;
    private int[] gammaLut;
    private final byte[][] expandBits;
    private int[] grayLut;
    private static final int[] GrayBits8;
    private static final ComponentColorModel colorModelGray8;
    private static final int[] GrayAlphaBits8;
    private static final ComponentColorModel colorModelGrayAlpha8;
    private static final int[] GrayBits16;
    private static final ComponentColorModel colorModelGray16;
    private static final int[] GrayAlphaBits16;
    private static final ComponentColorModel colorModelGrayAlpha16;
    private static final int[] GrayBits32;
    private static final ComponentColorModel colorModelGray32;
    private static final int[] GrayAlphaBits32;
    private static final ComponentColorModel colorModelGrayAlpha32;
    private static final int[] RGBBits8;
    private static final ComponentColorModel colorModelRGB8;
    private static final int[] RGBABits8;
    private static final ComponentColorModel colorModelRGBA8;
    private static final int[] RGBBits16;
    private static final ComponentColorModel colorModelRGB16;
    private static final int[] RGBABits16;
    private static final ComponentColorModel colorModelRGBA16;
    private static final int[] RGBBits32;
    private static final ComponentColorModel colorModelRGB32;
    private static final int[] RGBABits32;
    private static final ComponentColorModel colorModelRGBA32;
    
    private void initGammaLut(final int bits) {
        final double exp = this.userExponent / (double)(this.fileGamma * this.displayExponent);
        final int numSamples = 1 << bits;
        final int maxOutSample = (bits == 16) ? 65535 : 255;
        this.gammaLut = new int[numSamples];
        for (int i = 0; i < numSamples; ++i) {
            final double gbright = i / (double)(numSamples - 1);
            final double gamma = Math.pow(gbright, exp);
            int igamma = (int)(gamma * maxOutSample + 0.5);
            if (igamma > maxOutSample) {
                igamma = maxOutSample;
            }
            this.gammaLut[i] = igamma;
        }
    }
    
    private void initGrayLut(final int bits) {
        final int len = 1 << bits;
        this.grayLut = new int[len];
        if (this.performGammaCorrection) {
            System.arraycopy(this.gammaLut, 0, this.grayLut, 0, len);
        }
        else {
            for (int i = 0; i < len; ++i) {
                this.grayLut[i] = this.expandBits[bits][i];
            }
        }
    }
    
    public PNGRed(final InputStream stream) throws IOException {
        this(stream, null);
    }
    
    public PNGRed(InputStream stream, PNGDecodeParam decodeParam) throws IOException {
        this.bandOffsets = new int[][] { null, { 0 }, { 0, 1 }, { 0, 1, 2 }, { 0, 1, 2, 3 } };
        this.significantBits = null;
        this.suppressAlpha = false;
        this.expandPalette = false;
        this.output8BitGray = false;
        this.outputHasAlphaPalette = false;
        this.performGammaCorrection = false;
        this.expandGrayAlpha = false;
        this.generateEncodeParam = false;
        this.decodeParam = null;
        this.encodeParam = null;
        this.emitProperties = true;
        this.fileGamma = 0.45455f;
        this.userExponent = 1.0f;
        this.displayExponent = 2.2f;
        this.chromaticity = null;
        this.sRGBRenderingIntent = -1;
        this.postProcess = 0;
        this.streamVec = new ArrayList();
        this.chunkIndex = 0;
        this.textKeys = new ArrayList();
        this.textStrings = new ArrayList();
        this.ztextKeys = new ArrayList();
        this.ztextStrings = new ArrayList();
        this.properties = new HashMap();
        this.gammaLut = null;
        this.expandBits = new byte[][] { null, { 0, -1 }, { 0, 85, -86, -1 }, null, { 0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1 } };
        this.grayLut = null;
        if (!stream.markSupported()) {
            stream = new BufferedInputStream(stream);
        }
        final DataInputStream distream = new DataInputStream(stream);
        if (decodeParam == null) {
            decodeParam = new PNGDecodeParam();
        }
        this.decodeParam = decodeParam;
        this.suppressAlpha = decodeParam.getSuppressAlpha();
        this.expandPalette = decodeParam.getExpandPalette();
        this.output8BitGray = decodeParam.getOutput8BitGray();
        this.expandGrayAlpha = decodeParam.getExpandGrayAlpha();
        if (decodeParam.getPerformGammaCorrection()) {
            this.userExponent = decodeParam.getUserExponent();
            this.displayExponent = decodeParam.getDisplayExponent();
            this.performGammaCorrection = true;
            this.output8BitGray = true;
        }
        this.generateEncodeParam = decodeParam.getGenerateEncodeParam();
        if (this.emitProperties) {
            this.properties.put("file_type", "PNG v. 1.0");
        }
        Label_0596: {
            try {
                final long magic = distream.readLong();
                if (magic != -8552249625308161526L) {
                    final String msg = PropertyUtil.getString("PNGImageDecoder0");
                    throw new RuntimeException(msg);
                }
                break Label_0596;
            }
            catch (final Exception e) {
                e.printStackTrace();
                final String msg2 = PropertyUtil.getString("PNGImageDecoder1");
                throw new RuntimeException(msg2);
            }
            try {
                while (true) {
                    final String chunkType = getChunkType(distream);
                    if (chunkType.equals("IHDR")) {
                        final PNGChunk chunk = readChunk(distream);
                        this.parse_IHDR_chunk(chunk);
                    }
                    else if (chunkType.equals("PLTE")) {
                        final PNGChunk chunk = readChunk(distream);
                        this.parse_PLTE_chunk(chunk);
                    }
                    else if (chunkType.equals("IDAT")) {
                        final PNGChunk chunk = readChunk(distream);
                        this.streamVec.add(new ByteArrayInputStream(chunk.getData()));
                    }
                    else {
                        if (chunkType.equals("IEND")) {
                            break;
                        }
                        if (chunkType.equals("bKGD")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_bKGD_chunk(chunk);
                        }
                        else if (chunkType.equals("cHRM")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_cHRM_chunk(chunk);
                        }
                        else if (chunkType.equals("gAMA")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_gAMA_chunk(chunk);
                        }
                        else if (chunkType.equals("hIST")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_hIST_chunk(chunk);
                        }
                        else if (chunkType.equals("iCCP")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_iCCP_chunk(chunk);
                        }
                        else if (chunkType.equals("pHYs")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_pHYs_chunk(chunk);
                        }
                        else if (chunkType.equals("sBIT")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_sBIT_chunk(chunk);
                        }
                        else if (chunkType.equals("sRGB")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_sRGB_chunk(chunk);
                        }
                        else if (chunkType.equals("tEXt")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_tEXt_chunk(chunk);
                        }
                        else if (chunkType.equals("tIME")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_tIME_chunk(chunk);
                        }
                        else if (chunkType.equals("tRNS")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_tRNS_chunk(chunk);
                        }
                        else if (chunkType.equals("zTXt")) {
                            final PNGChunk chunk = readChunk(distream);
                            this.parse_zTXt_chunk(chunk);
                        }
                        else {
                            final PNGChunk chunk = readChunk(distream);
                            final String type = chunk.getTypeString();
                            final byte[] data = chunk.getData();
                            if (this.encodeParam != null) {
                                this.encodeParam.addPrivateChunk(type, data);
                            }
                            if (!this.emitProperties) {
                                continue;
                            }
                            final String key = "chunk_" + this.chunkIndex++ + ':' + type;
                            this.properties.put(key.toLowerCase(), data);
                        }
                    }
                }
                final PNGChunk chunk = readChunk(distream);
                this.parse_IEND_chunk(chunk);
            }
            catch (final Exception e) {
                e.printStackTrace();
                final String msg2 = PropertyUtil.getString("PNGImageDecoder2");
                throw new RuntimeException(msg2);
            }
        }
        if (this.significantBits == null) {
            this.significantBits = new int[this.inputBands];
            for (int i = 0; i < this.inputBands; ++i) {
                this.significantBits[i] = this.bitDepth;
            }
            if (this.emitProperties) {
                this.properties.put("significant_bits", this.significantBits);
            }
        }
        distream.close();
        stream.close();
    }
    
    private static String getChunkType(final DataInputStream distream) {
        try {
            distream.mark(8);
            distream.readInt();
            final int type = distream.readInt();
            distream.reset();
            final String typeString = "" + (char)(type >> 24 & 0xFF) + (char)(type >> 16 & 0xFF) + (char)(type >> 8 & 0xFF) + (char)(type & 0xFF);
            return typeString;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static PNGChunk readChunk(final DataInputStream distream) {
        try {
            final int length = distream.readInt();
            final int type = distream.readInt();
            final byte[] data = new byte[length];
            distream.readFully(data);
            final int crc = distream.readInt();
            return new PNGChunk(length, type, data, crc);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private void parse_IHDR_chunk(final PNGChunk chunk) {
        final int width = chunk.getInt4(0);
        final int height = chunk.getInt4(4);
        this.bounds = new Rectangle(0, 0, width, height);
        this.bitDepth = chunk.getInt1(8);
        final int validMask = 65814;
        if ((1 << this.bitDepth & validMask) == 0x0) {
            final String msg = PropertyUtil.getString("PNGImageDecoder3");
            throw new RuntimeException(msg);
        }
        this.maxOpacity = (1 << this.bitDepth) - 1;
        this.colorType = chunk.getInt1(9);
        if (this.colorType != 0 && this.colorType != 2 && this.colorType != 3 && this.colorType != 4 && this.colorType != 6) {
            System.out.println(PropertyUtil.getString("PNGImageDecoder4"));
        }
        if (this.colorType == 2 && this.bitDepth < 8) {
            final String msg = PropertyUtil.getString("PNGImageDecoder5");
            throw new RuntimeException(msg);
        }
        if (this.colorType == 3 && this.bitDepth == 16) {
            final String msg = PropertyUtil.getString("PNGImageDecoder6");
            throw new RuntimeException(msg);
        }
        if (this.colorType == 4 && this.bitDepth < 8) {
            final String msg = PropertyUtil.getString("PNGImageDecoder7");
            throw new RuntimeException(msg);
        }
        if (this.colorType == 6 && this.bitDepth < 8) {
            final String msg = PropertyUtil.getString("PNGImageDecoder8");
            throw new RuntimeException(msg);
        }
        if (this.emitProperties) {
            this.properties.put("color_type", PNGRed.colorTypeNames[this.colorType]);
        }
        if (this.generateEncodeParam) {
            if (this.colorType == 3) {
                this.encodeParam = new PNGEncodeParam.Palette();
            }
            else if (this.colorType == 0 || this.colorType == 4) {
                this.encodeParam = new PNGEncodeParam.Gray();
            }
            else {
                this.encodeParam = new PNGEncodeParam.RGB();
            }
            this.decodeParam.setEncodeParam(this.encodeParam);
        }
        if (this.encodeParam != null) {
            this.encodeParam.setBitDepth(this.bitDepth);
        }
        if (this.emitProperties) {
            this.properties.put("bit_depth", this.bitDepth);
        }
        if (this.performGammaCorrection) {
            final float gamma = 0.45454544f * (this.displayExponent / this.userExponent);
            if (this.encodeParam != null) {
                this.encodeParam.setGamma(gamma);
            }
            if (this.emitProperties) {
                this.properties.put("gamma", gamma);
            }
        }
        this.compressionMethod = chunk.getInt1(10);
        if (this.compressionMethod != 0) {
            final String msg = PropertyUtil.getString("PNGImageDecoder9");
            throw new RuntimeException(msg);
        }
        this.filterMethod = chunk.getInt1(11);
        if (this.filterMethod != 0) {
            final String msg = PropertyUtil.getString("PNGImageDecoder10");
            throw new RuntimeException(msg);
        }
        this.interlaceMethod = chunk.getInt1(12);
        if (this.interlaceMethod == 0) {
            if (this.encodeParam != null) {
                this.encodeParam.setInterlacing(false);
            }
            if (this.emitProperties) {
                this.properties.put("interlace_method", "None");
            }
        }
        else {
            if (this.interlaceMethod != 1) {
                final String msg = PropertyUtil.getString("PNGImageDecoder11");
                throw new RuntimeException(msg);
            }
            if (this.encodeParam != null) {
                this.encodeParam.setInterlacing(true);
            }
            if (this.emitProperties) {
                this.properties.put("interlace_method", "Adam7");
            }
        }
        this.bytesPerPixel = ((this.bitDepth == 16) ? 2 : 1);
        switch (this.colorType) {
            case 0: {
                this.inputBands = 1;
                this.outputBands = 1;
                if (this.output8BitGray && this.bitDepth < 8) {
                    this.postProcess = 2;
                    break;
                }
                if (this.performGammaCorrection) {
                    this.postProcess = 1;
                    break;
                }
                this.postProcess = 0;
                break;
            }
            case 2: {
                this.inputBands = 3;
                this.bytesPerPixel *= 3;
                this.outputBands = 3;
                if (this.performGammaCorrection) {
                    this.postProcess = 1;
                    break;
                }
                this.postProcess = 0;
                break;
            }
            case 3: {
                this.inputBands = 1;
                this.bytesPerPixel = 1;
                this.outputBands = (this.expandPalette ? 3 : 1);
                if (this.expandPalette) {
                    this.postProcess = 4;
                    break;
                }
                this.postProcess = 0;
                break;
            }
            case 4: {
                this.inputBands = 2;
                this.bytesPerPixel *= 2;
                if (this.suppressAlpha) {
                    this.outputBands = 1;
                    this.postProcess = 8;
                    break;
                }
                if (this.performGammaCorrection) {
                    this.postProcess = 1;
                }
                else {
                    this.postProcess = 0;
                }
                if (this.expandGrayAlpha) {
                    this.postProcess |= 0x10;
                    this.outputBands = 4;
                    break;
                }
                this.outputBands = 2;
                break;
            }
            case 6: {
                this.inputBands = 4;
                this.bytesPerPixel *= 4;
                this.outputBands = (this.suppressAlpha ? 3 : 4);
                if (this.suppressAlpha) {
                    this.postProcess = 9;
                    break;
                }
                if (this.performGammaCorrection) {
                    this.postProcess = 1;
                    break;
                }
                this.postProcess = 0;
                break;
            }
        }
    }
    
    private void parse_IEND_chunk(final PNGChunk chunk) throws Exception {
        final int textLen = this.textKeys.size();
        final String[] textArray = new String[2 * textLen];
        for (int i = 0; i < textLen; ++i) {
            final String key = this.textKeys.get(i);
            final String val = this.textStrings.get(i);
            textArray[2 * i] = key;
            textArray[2 * i + 1] = val;
            if (this.emitProperties) {
                final String uniqueKey = "text_" + i + ':' + key;
                this.properties.put(uniqueKey.toLowerCase(), val);
            }
        }
        if (this.encodeParam != null) {
            this.encodeParam.setText(textArray);
        }
        final int ztextLen = this.ztextKeys.size();
        final String[] ztextArray = new String[2 * ztextLen];
        for (int j = 0; j < ztextLen; ++j) {
            final String key2 = this.ztextKeys.get(j);
            final String val2 = this.ztextStrings.get(j);
            ztextArray[2 * j] = key2;
            ztextArray[2 * j + 1] = val2;
            if (this.emitProperties) {
                final String uniqueKey2 = "ztext_" + j + ':' + key2;
                this.properties.put(uniqueKey2.toLowerCase(), val2);
            }
        }
        if (this.encodeParam != null) {
            this.encodeParam.setCompressedText(ztextArray);
        }
        final InputStream seqStream = new SequenceInputStream((Enumeration<? extends InputStream>)Collections.enumeration((Collection<Object>)this.streamVec));
        final InputStream infStream = new InflaterInputStream(seqStream, new Inflater());
        this.dataStream = new DataInputStream(infStream);
        int depth = this.bitDepth;
        if (this.colorType == 0 && this.bitDepth < 8 && this.output8BitGray) {
            depth = 8;
        }
        if (this.colorType == 3 && this.expandPalette) {
            depth = 8;
        }
        final int width = this.bounds.width;
        final int height = this.bounds.height;
        final int bytesPerRow = (this.outputBands * width * depth + 7) / 8;
        final int scanlineStride = (depth == 16) ? (bytesPerRow / 2) : bytesPerRow;
        this.theTile = this.createRaster(width, height, this.outputBands, scanlineStride, depth);
        if (this.performGammaCorrection && this.gammaLut == null) {
            this.initGammaLut(this.bitDepth);
        }
        if (this.postProcess == 2 || this.postProcess == 3 || this.postProcess == 19) {
            this.initGrayLut(this.bitDepth);
        }
        this.decodeImage(this.interlaceMethod == 1);
        this.dataStream.close();
        infStream.close();
        seqStream.close();
        this.streamVec = null;
        final SampleModel sm = this.theTile.getSampleModel();
        ColorModel cm;
        if (this.colorType == 3 && !this.expandPalette) {
            if (this.outputHasAlphaPalette) {
                cm = new IndexColorModel(this.bitDepth, this.paletteEntries, this.redPalette, this.greenPalette, this.bluePalette, this.alphaPalette);
            }
            else {
                cm = new IndexColorModel(this.bitDepth, this.paletteEntries, this.redPalette, this.greenPalette, this.bluePalette);
            }
        }
        else if (this.colorType == 0 && this.bitDepth < 8 && !this.output8BitGray) {
            final byte[] palette = this.expandBits[this.bitDepth];
            cm = new IndexColorModel(this.bitDepth, palette.length, palette, palette, palette);
        }
        else {
            cm = createComponentColorModel(sm);
        }
        this.init((CachableRed)null, this.bounds, cm, sm, 0, 0, this.properties);
    }
    
    public static ColorModel createComponentColorModel(final SampleModel sm) {
        final int type = sm.getDataType();
        final int bands = sm.getNumBands();
        ComponentColorModel cm = null;
        if (type == 0) {
            switch (bands) {
                case 1: {
                    cm = PNGRed.colorModelGray8;
                    break;
                }
                case 2: {
                    cm = PNGRed.colorModelGrayAlpha8;
                    break;
                }
                case 3: {
                    cm = PNGRed.colorModelRGB8;
                    break;
                }
                case 4: {
                    cm = PNGRed.colorModelRGBA8;
                    break;
                }
            }
        }
        else if (type == 1) {
            switch (bands) {
                case 1: {
                    cm = PNGRed.colorModelGray16;
                    break;
                }
                case 2: {
                    cm = PNGRed.colorModelGrayAlpha16;
                    break;
                }
                case 3: {
                    cm = PNGRed.colorModelRGB16;
                    break;
                }
                case 4: {
                    cm = PNGRed.colorModelRGBA16;
                    break;
                }
            }
        }
        else if (type == 3) {
            switch (bands) {
                case 1: {
                    cm = PNGRed.colorModelGray32;
                    break;
                }
                case 2: {
                    cm = PNGRed.colorModelGrayAlpha32;
                    break;
                }
                case 3: {
                    cm = PNGRed.colorModelRGB32;
                    break;
                }
                case 4: {
                    cm = PNGRed.colorModelRGBA32;
                    break;
                }
            }
        }
        return cm;
    }
    
    private void parse_PLTE_chunk(final PNGChunk chunk) {
        this.paletteEntries = chunk.getLength() / 3;
        this.redPalette = new byte[this.paletteEntries];
        this.greenPalette = new byte[this.paletteEntries];
        this.bluePalette = new byte[this.paletteEntries];
        int pltIndex = 0;
        if (this.performGammaCorrection) {
            if (this.gammaLut == null) {
                this.initGammaLut((this.bitDepth == 16) ? 16 : 8);
            }
            for (int i = 0; i < this.paletteEntries; ++i) {
                final byte r = chunk.getByte(pltIndex++);
                final byte g = chunk.getByte(pltIndex++);
                final byte b = chunk.getByte(pltIndex++);
                this.redPalette[i] = (byte)this.gammaLut[r & 0xFF];
                this.greenPalette[i] = (byte)this.gammaLut[g & 0xFF];
                this.bluePalette[i] = (byte)this.gammaLut[b & 0xFF];
            }
        }
        else {
            for (int i = 0; i < this.paletteEntries; ++i) {
                this.redPalette[i] = chunk.getByte(pltIndex++);
                this.greenPalette[i] = chunk.getByte(pltIndex++);
                this.bluePalette[i] = chunk.getByte(pltIndex++);
            }
        }
    }
    
    private void parse_bKGD_chunk(final PNGChunk chunk) {
        switch (this.colorType) {
            case 3: {
                final int bkgdIndex = chunk.getByte(0) & 0xFF;
                this.bkgdRed = (this.redPalette[bkgdIndex] & 0xFF);
                this.bkgdGreen = (this.greenPalette[bkgdIndex] & 0xFF);
                this.bkgdBlue = (this.bluePalette[bkgdIndex] & 0xFF);
                if (this.encodeParam != null) {
                    ((PNGEncodeParam.Palette)this.encodeParam).setBackgroundPaletteIndex(bkgdIndex);
                    break;
                }
                break;
            }
            case 0:
            case 4: {
                final int int2;
                final int bkgdGray = int2 = chunk.getInt2(0);
                this.bkgdBlue = int2;
                this.bkgdGreen = int2;
                this.bkgdRed = int2;
                if (this.encodeParam != null) {
                    ((PNGEncodeParam.Gray)this.encodeParam).setBackgroundGray(bkgdGray);
                    break;
                }
                break;
            }
            case 2:
            case 6: {
                this.bkgdRed = chunk.getInt2(0);
                this.bkgdGreen = chunk.getInt2(2);
                this.bkgdBlue = chunk.getInt2(4);
                final int[] bkgdRGB = { this.bkgdRed, this.bkgdGreen, this.bkgdBlue };
                if (this.encodeParam != null) {
                    ((PNGEncodeParam.RGB)this.encodeParam).setBackgroundRGB(bkgdRGB);
                    break;
                }
                break;
            }
        }
        if (this.emitProperties) {
            int r = 0;
            int g = 0;
            int b = 0;
            if (this.colorType == 3 || this.bitDepth == 8) {
                r = this.bkgdRed;
                g = this.bkgdGreen;
                b = this.bkgdBlue;
            }
            else if (this.bitDepth < 8) {
                r = this.expandBits[this.bitDepth][this.bkgdRed];
                g = this.expandBits[this.bitDepth][this.bkgdGreen];
                b = this.expandBits[this.bitDepth][this.bkgdBlue];
            }
            else if (this.bitDepth == 16) {
                r = this.bkgdRed >> 8;
                g = this.bkgdGreen >> 8;
                b = this.bkgdBlue >> 8;
            }
            this.properties.put("background_color", new Color(r, g, b));
        }
    }
    
    private void parse_cHRM_chunk(final PNGChunk chunk) {
        if (this.sRGBRenderingIntent != -1) {
            return;
        }
        (this.chromaticity = new float[8])[0] = chunk.getInt4(0) / 100000.0f;
        this.chromaticity[1] = chunk.getInt4(4) / 100000.0f;
        this.chromaticity[2] = chunk.getInt4(8) / 100000.0f;
        this.chromaticity[3] = chunk.getInt4(12) / 100000.0f;
        this.chromaticity[4] = chunk.getInt4(16) / 100000.0f;
        this.chromaticity[5] = chunk.getInt4(20) / 100000.0f;
        this.chromaticity[6] = chunk.getInt4(24) / 100000.0f;
        this.chromaticity[7] = chunk.getInt4(28) / 100000.0f;
        if (this.encodeParam != null) {
            this.encodeParam.setChromaticity(this.chromaticity);
        }
        if (this.emitProperties) {
            this.properties.put("white_point_x", this.chromaticity[0]);
            this.properties.put("white_point_y", this.chromaticity[1]);
            this.properties.put("red_x", this.chromaticity[2]);
            this.properties.put("red_y", this.chromaticity[3]);
            this.properties.put("green_x", this.chromaticity[4]);
            this.properties.put("green_y", this.chromaticity[5]);
            this.properties.put("blue_x", this.chromaticity[6]);
            this.properties.put("blue_y", this.chromaticity[7]);
        }
    }
    
    private void parse_gAMA_chunk(final PNGChunk chunk) {
        if (this.sRGBRenderingIntent != -1) {
            return;
        }
        this.fileGamma = chunk.getInt4(0) / 100000.0f;
        final float exp = this.performGammaCorrection ? (this.displayExponent / this.userExponent) : 1.0f;
        if (this.encodeParam != null) {
            this.encodeParam.setGamma(this.fileGamma * exp);
        }
        if (this.emitProperties) {
            this.properties.put("gamma", this.fileGamma * exp);
        }
    }
    
    private void parse_hIST_chunk(final PNGChunk chunk) {
        if (this.redPalette == null) {
            final String msg = PropertyUtil.getString("PNGImageDecoder18");
            throw new RuntimeException(msg);
        }
        final int length = this.redPalette.length;
        final int[] hist = new int[length];
        for (int i = 0; i < length; ++i) {
            hist[i] = chunk.getInt2(2 * i);
        }
        if (this.encodeParam != null) {
            this.encodeParam.setPaletteHistogram(hist);
        }
    }
    
    private void parse_iCCP_chunk(final PNGChunk chunk) {
        String name = "";
        int textIndex = 0;
        byte b;
        while ((b = chunk.getByte(textIndex++)) != 0) {
            name += (char)b;
        }
    }
    
    private void parse_pHYs_chunk(final PNGChunk chunk) {
        final int xPixelsPerUnit = chunk.getInt4(0);
        final int yPixelsPerUnit = chunk.getInt4(4);
        final int unitSpecifier = chunk.getInt1(8);
        if (this.encodeParam != null) {
            this.encodeParam.setPhysicalDimension(xPixelsPerUnit, yPixelsPerUnit, unitSpecifier);
        }
        if (this.emitProperties) {
            this.properties.put("x_pixels_per_unit", xPixelsPerUnit);
            this.properties.put("y_pixels_per_unit", yPixelsPerUnit);
            this.properties.put("pixel_aspect_ratio", xPixelsPerUnit / (float)yPixelsPerUnit);
            if (unitSpecifier == 1) {
                this.properties.put("pixel_units", "Meters");
            }
            else if (unitSpecifier != 0) {
                final String msg = PropertyUtil.getString("PNGImageDecoder12");
                throw new RuntimeException(msg);
            }
        }
    }
    
    private void parse_sBIT_chunk(final PNGChunk chunk) {
        if (this.colorType == 3) {
            this.significantBits = new int[3];
        }
        else {
            this.significantBits = new int[this.inputBands];
        }
        for (int i = 0; i < this.significantBits.length; ++i) {
            final int bits = chunk.getByte(i);
            final int depth = (this.colorType == 3) ? 8 : this.bitDepth;
            if (bits <= 0 || bits > depth) {
                final String msg = PropertyUtil.getString("PNGImageDecoder13");
                throw new RuntimeException(msg);
            }
            this.significantBits[i] = bits;
        }
        if (this.encodeParam != null) {
            this.encodeParam.setSignificantBits(this.significantBits);
        }
        if (this.emitProperties) {
            this.properties.put("significant_bits", this.significantBits);
        }
    }
    
    private void parse_sRGB_chunk(final PNGChunk chunk) {
        this.sRGBRenderingIntent = chunk.getByte(0);
        this.fileGamma = 0.45455f;
        (this.chromaticity = new float[8])[0] = 3.127f;
        this.chromaticity[1] = 3.29f;
        this.chromaticity[2] = 6.4f;
        this.chromaticity[3] = 3.3f;
        this.chromaticity[4] = 3.0f;
        this.chromaticity[5] = 6.0f;
        this.chromaticity[6] = 1.5f;
        this.chromaticity[7] = 0.6f;
        if (this.performGammaCorrection) {
            final float gamma = this.fileGamma * (this.displayExponent / this.userExponent);
            if (this.encodeParam != null) {
                this.encodeParam.setGamma(gamma);
                this.encodeParam.setChromaticity(this.chromaticity);
            }
            if (this.emitProperties) {
                this.properties.put("gamma", gamma);
                this.properties.put("white_point_x", this.chromaticity[0]);
                this.properties.put("white_point_y", this.chromaticity[1]);
                this.properties.put("red_x", this.chromaticity[2]);
                this.properties.put("red_y", this.chromaticity[3]);
                this.properties.put("green_x", this.chromaticity[4]);
                this.properties.put("green_y", this.chromaticity[5]);
                this.properties.put("blue_x", this.chromaticity[6]);
                this.properties.put("blue_y", this.chromaticity[7]);
            }
        }
    }
    
    private void parse_tEXt_chunk(final PNGChunk chunk) {
        final StringBuffer key = new StringBuffer();
        final StringBuffer value = new StringBuffer();
        int textIndex = 0;
        byte b;
        while ((b = chunk.getByte(textIndex++)) != 0) {
            key.append((char)b);
        }
        for (int i = textIndex; i < chunk.getLength(); ++i) {
            value.append((char)chunk.getByte(i));
        }
        this.textKeys.add(key.toString());
        this.textStrings.add(value.toString());
    }
    
    private void parse_tIME_chunk(final PNGChunk chunk) {
        final int year = chunk.getInt2(0);
        final int month = chunk.getInt1(2) - 1;
        final int day = chunk.getInt1(3);
        final int hour = chunk.getInt1(4);
        final int minute = chunk.getInt1(5);
        final int second = chunk.getInt1(6);
        final TimeZone gmt = TimeZone.getTimeZone("GMT");
        final GregorianCalendar cal = new GregorianCalendar(gmt);
        cal.set(year, month, day, hour, minute, second);
        final Date date = cal.getTime();
        if (this.encodeParam != null) {
            this.encodeParam.setModificationTime(date);
        }
        if (this.emitProperties) {
            this.properties.put("timestamp", date);
        }
    }
    
    private void parse_tRNS_chunk(final PNGChunk chunk) {
        if (this.colorType == 3) {
            final int entries = chunk.getLength();
            if (entries > this.paletteEntries) {
                final String msg = PropertyUtil.getString("PNGImageDecoder14");
                throw new RuntimeException(msg);
            }
            this.alphaPalette = new byte[this.paletteEntries];
            for (int i = 0; i < entries; ++i) {
                this.alphaPalette[i] = chunk.getByte(i);
            }
            for (int i = entries; i < this.paletteEntries; ++i) {
                this.alphaPalette[i] = -1;
            }
            if (!this.suppressAlpha) {
                if (this.expandPalette) {
                    this.postProcess = 5;
                    this.outputBands = 4;
                }
                else {
                    this.outputHasAlphaPalette = true;
                }
            }
        }
        else if (this.colorType == 0) {
            this.grayTransparentAlpha = chunk.getInt2(0);
            if (!this.suppressAlpha) {
                if (this.bitDepth < 8) {
                    this.output8BitGray = true;
                    this.maxOpacity = 255;
                    this.postProcess = 3;
                }
                else {
                    this.postProcess = 6;
                }
                if (this.expandGrayAlpha) {
                    this.outputBands = 4;
                    this.postProcess |= 0x10;
                }
                else {
                    this.outputBands = 2;
                }
                if (this.encodeParam != null) {
                    ((PNGEncodeParam.Gray)this.encodeParam).setTransparentGray(this.grayTransparentAlpha);
                }
            }
        }
        else if (this.colorType == 2) {
            this.redTransparentAlpha = chunk.getInt2(0);
            this.greenTransparentAlpha = chunk.getInt2(2);
            this.blueTransparentAlpha = chunk.getInt2(4);
            if (!this.suppressAlpha) {
                this.outputBands = 4;
                this.postProcess = 7;
                if (this.encodeParam != null) {
                    final int[] rgbTrans = { this.redTransparentAlpha, this.greenTransparentAlpha, this.blueTransparentAlpha };
                    ((PNGEncodeParam.RGB)this.encodeParam).setTransparentRGB(rgbTrans);
                }
            }
        }
        else if (this.colorType == 4 || this.colorType == 6) {
            final String msg2 = PropertyUtil.getString("PNGImageDecoder15");
            throw new RuntimeException(msg2);
        }
    }
    
    private void parse_zTXt_chunk(final PNGChunk chunk) {
        final StringBuffer key = new StringBuffer();
        final StringBuffer value = new StringBuffer();
        int textIndex = 0;
        byte b;
        while ((b = chunk.getByte(textIndex++)) != 0) {
            key.append((char)b);
        }
        chunk.getByte(textIndex++);
        try {
            final int length = chunk.getLength() - textIndex;
            final byte[] data = chunk.getData();
            final InputStream cis = new ByteArrayInputStream(data, textIndex, length);
            final InputStream iis = new InflaterInputStream(cis);
            int c;
            while ((c = iis.read()) != -1) {
                value.append((char)c);
            }
            this.ztextKeys.add(key.toString());
            this.ztextStrings.add(value.toString());
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private WritableRaster createRaster(final int width, final int height, final int bands, final int scanlineStride, final int bitDepth) {
        WritableRaster ras = null;
        final Point origin = new Point(0, 0);
        if (bitDepth < 8 && bands == 1) {
            final DataBuffer dataBuffer = new DataBufferByte(height * scanlineStride);
            ras = Raster.createPackedRaster(dataBuffer, width, height, bitDepth, origin);
        }
        else if (bitDepth <= 8) {
            final DataBuffer dataBuffer = new DataBufferByte(height * scanlineStride);
            ras = Raster.createInterleavedRaster(dataBuffer, width, height, scanlineStride, bands, this.bandOffsets[bands], origin);
        }
        else {
            final DataBuffer dataBuffer = new DataBufferUShort(height * scanlineStride);
            ras = Raster.createInterleavedRaster(dataBuffer, width, height, scanlineStride, bands, this.bandOffsets[bands], origin);
        }
        return ras;
    }
    
    private static void decodeSubFilter(final byte[] curr, final int count, final int bpp) {
        for (int i = bpp; i < count; ++i) {
            int val = curr[i] & 0xFF;
            val += (curr[i - bpp] & 0xFF);
            curr[i] = (byte)val;
        }
    }
    
    private static void decodeUpFilter(final byte[] curr, final byte[] prev, final int count) {
        for (int i = 0; i < count; ++i) {
            final int raw = curr[i] & 0xFF;
            final int prior = prev[i] & 0xFF;
            curr[i] = (byte)(raw + prior);
        }
    }
    
    private static void decodeAverageFilter(final byte[] curr, final byte[] prev, final int count, final int bpp) {
        for (int i = 0; i < bpp; ++i) {
            final int raw = curr[i] & 0xFF;
            final int priorRow = prev[i] & 0xFF;
            curr[i] = (byte)(raw + priorRow / 2);
        }
        for (int i = bpp; i < count; ++i) {
            final int raw = curr[i] & 0xFF;
            final int priorPixel = curr[i - bpp] & 0xFF;
            final int priorRow2 = prev[i] & 0xFF;
            curr[i] = (byte)(raw + (priorPixel + priorRow2) / 2);
        }
    }
    
    private static int paethPredictor(final int a, final int b, final int c) {
        final int p = a + b - c;
        final int pa = Math.abs(p - a);
        final int pb = Math.abs(p - b);
        final int pc = Math.abs(p - c);
        if (pa <= pb && pa <= pc) {
            return a;
        }
        if (pb <= pc) {
            return b;
        }
        return c;
    }
    
    private static void decodePaethFilter(final byte[] curr, final byte[] prev, final int count, final int bpp) {
        for (int i = 0; i < bpp; ++i) {
            final int raw = curr[i] & 0xFF;
            final int priorRow = prev[i] & 0xFF;
            curr[i] = (byte)(raw + priorRow);
        }
        for (int i = bpp; i < count; ++i) {
            final int raw = curr[i] & 0xFF;
            final int priorPixel = curr[i - bpp] & 0xFF;
            final int priorRow = prev[i] & 0xFF;
            final int priorRowPixel = prev[i - bpp] & 0xFF;
            curr[i] = (byte)(raw + paethPredictor(priorPixel, priorRow, priorRowPixel));
        }
    }
    
    private void processPixels(final int process, final Raster src, final WritableRaster dst, final int xOffset, final int step, final int y, final int width) {
        final int[] ps = src.getPixel(0, 0, (int[])null);
        final int[] pd = dst.getPixel(0, 0, (int[])null);
        int dstX = xOffset;
        switch (process) {
            case 0: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    dst.setPixel(dstX, y, ps);
                    dstX += step;
                }
                break;
            }
            case 1: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    for (int i = 0; i < this.inputBands; ++i) {
                        final int x = ps[i];
                        ps[i] = this.gammaLut[x];
                    }
                    dst.setPixel(dstX, y, ps);
                    dstX += step;
                }
                break;
            }
            case 2: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    pd[0] = this.grayLut[ps[0]];
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 3: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    final int val = ps[0];
                    pd[0] = this.grayLut[val];
                    if (val == this.grayTransparentAlpha) {
                        pd[1] = 0;
                    }
                    else {
                        pd[1] = this.maxOpacity;
                    }
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 4: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    final int val = ps[0];
                    pd[0] = this.redPalette[val];
                    pd[1] = this.greenPalette[val];
                    pd[2] = this.bluePalette[val];
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 5: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    final int val = ps[0];
                    pd[0] = this.redPalette[val];
                    pd[1] = this.greenPalette[val];
                    pd[2] = this.bluePalette[val];
                    pd[3] = this.alphaPalette[val];
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 6: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    int val = ps[0];
                    if (this.performGammaCorrection) {
                        val = this.gammaLut[val];
                    }
                    if ((pd[0] = val) == this.grayTransparentAlpha) {
                        pd[1] = 0;
                    }
                    else {
                        pd[1] = this.maxOpacity;
                    }
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 7: {
                final boolean flagGammaCorrection = this.performGammaCorrection;
                final int[] workGammaLut = this.gammaLut;
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    final int r = ps[0];
                    final int g = ps[1];
                    final int b = ps[2];
                    if (flagGammaCorrection) {
                        pd[0] = workGammaLut[r];
                        pd[1] = workGammaLut[g];
                        pd[2] = workGammaLut[b];
                    }
                    else {
                        pd[0] = r;
                        pd[1] = g;
                        pd[2] = b;
                    }
                    if (r == this.redTransparentAlpha && g == this.greenTransparentAlpha && b == this.blueTransparentAlpha) {
                        pd[3] = 0;
                    }
                    else {
                        pd[3] = this.maxOpacity;
                    }
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 8: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    final int g2 = ps[0];
                    if (this.performGammaCorrection) {
                        pd[0] = this.gammaLut[g2];
                    }
                    else {
                        pd[0] = g2;
                    }
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 9: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    final int r = ps[0];
                    final int g = ps[1];
                    final int b = ps[2];
                    if (this.performGammaCorrection) {
                        pd[0] = this.gammaLut[r];
                        pd[1] = this.gammaLut[g];
                        pd[2] = this.gammaLut[b];
                    }
                    else {
                        pd[0] = r;
                        pd[1] = g;
                        pd[2] = b;
                    }
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 17: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    final int val2 = ps[0];
                    final int alpha = ps[1];
                    final int gamma = this.gammaLut[val2];
                    pd[0] = gamma;
                    pd[2] = (pd[1] = gamma);
                    pd[3] = alpha;
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 16: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    final int val2 = ps[0];
                    final int alpha = ps[1];
                    pd[0] = val2;
                    pd[2] = (pd[1] = val2);
                    pd[3] = alpha;
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 22: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    int val2 = ps[0];
                    if (this.performGammaCorrection) {
                        val2 = this.gammaLut[val2];
                    }
                    pd[1] = (pd[0] = val2);
                    if ((pd[2] = val2) == this.grayTransparentAlpha) {
                        pd[3] = 0;
                    }
                    else {
                        pd[3] = this.maxOpacity;
                    }
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
            case 19: {
                for (int srcX = 0; srcX < width; ++srcX) {
                    src.getPixel(srcX, 0, ps);
                    final int val2 = ps[0];
                    final int val3 = this.grayLut[val2];
                    pd[0] = val3;
                    pd[2] = (pd[1] = val3);
                    if (val2 == this.grayTransparentAlpha) {
                        pd[3] = 0;
                    }
                    else {
                        pd[3] = this.maxOpacity;
                    }
                    dst.setPixel(dstX, y, pd);
                    dstX += step;
                }
                break;
            }
        }
    }
    
    private void decodePass(final WritableRaster imRas, final int xOffset, final int yOffset, final int xStep, final int yStep, final int passWidth, final int passHeight) {
        if (passWidth == 0 || passHeight == 0) {
            return;
        }
        final int bytesPerRow = (this.inputBands * passWidth * this.bitDepth + 7) / 8;
        final int eltsPerRow = (this.bitDepth == 16) ? (bytesPerRow / 2) : bytesPerRow;
        byte[] curr = new byte[bytesPerRow];
        byte[] prior = new byte[bytesPerRow];
        final WritableRaster passRow = this.createRaster(passWidth, 1, this.inputBands, eltsPerRow, this.bitDepth);
        final DataBuffer dataBuffer = passRow.getDataBuffer();
        final int type = dataBuffer.getDataType();
        byte[] byteData = null;
        short[] shortData = null;
        if (type == 0) {
            byteData = ((DataBufferByte)dataBuffer).getData();
        }
        else {
            shortData = ((DataBufferUShort)dataBuffer).getData();
        }
        for (int srcY = 0, dstY = yOffset; srcY < passHeight; ++srcY, dstY += yStep) {
            int filter = 0;
            try {
                filter = this.dataStream.read();
                this.dataStream.readFully(curr, 0, bytesPerRow);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            switch (filter) {
                case 0: {
                    break;
                }
                case 1: {
                    decodeSubFilter(curr, bytesPerRow, this.bytesPerPixel);
                    break;
                }
                case 2: {
                    decodeUpFilter(curr, prior, bytesPerRow);
                    break;
                }
                case 3: {
                    decodeAverageFilter(curr, prior, bytesPerRow, this.bytesPerPixel);
                    break;
                }
                case 4: {
                    decodePaethFilter(curr, prior, bytesPerRow, this.bytesPerPixel);
                    break;
                }
                default: {
                    final String msg = PropertyUtil.getString("PNGImageDecoder16");
                    throw new RuntimeException(msg);
                }
            }
            if (this.bitDepth < 16) {
                System.arraycopy(curr, 0, byteData, 0, bytesPerRow);
            }
            else {
                int idx = 0;
                for (int j = 0; j < eltsPerRow; ++j) {
                    shortData[j] = (short)(curr[idx] << 8 | (curr[idx + 1] & 0xFF));
                    idx += 2;
                }
            }
            this.processPixels(this.postProcess, passRow, imRas, xOffset, xStep, dstY, passWidth);
            final byte[] tmp = prior;
            prior = curr;
            curr = tmp;
        }
    }
    
    private void decodeImage(final boolean useInterlacing) {
        final int width = this.bounds.width;
        final int height = this.bounds.height;
        if (!useInterlacing) {
            this.decodePass(this.theTile, 0, 0, 1, 1, width, height);
        }
        else {
            this.decodePass(this.theTile, 0, 0, 8, 8, (width + 7) / 8, (height + 7) / 8);
            this.decodePass(this.theTile, 4, 0, 8, 8, (width + 3) / 8, (height + 7) / 8);
            this.decodePass(this.theTile, 0, 4, 4, 8, (width + 3) / 4, (height + 3) / 8);
            this.decodePass(this.theTile, 2, 0, 4, 4, (width + 1) / 4, (height + 3) / 4);
            this.decodePass(this.theTile, 0, 2, 2, 4, (width + 1) / 2, (height + 1) / 4);
            this.decodePass(this.theTile, 1, 0, 2, 2, width / 2, (height + 1) / 2);
            this.decodePass(this.theTile, 0, 1, 1, 2, width, height / 2);
        }
    }
    
    @Override
    public WritableRaster copyData(final WritableRaster wr) {
        GraphicsUtil.copyData(this.theTile, wr);
        return wr;
    }
    
    @Override
    public Raster getTile(final int tileX, final int tileY) {
        if (tileX != 0 || tileY != 0) {
            final String msg = PropertyUtil.getString("PNGImageDecoder17");
            throw new IllegalArgumentException(msg);
        }
        return this.theTile;
    }
    
    static {
        colorTypeNames = new String[] { "Grayscale", "Error", "Truecolor", "Index", "Grayscale with alpha", "Error", "Truecolor with alpha" };
        GrayBits8 = new int[] { 8 };
        colorModelGray8 = new ComponentColorModel(ColorSpace.getInstance(1003), PNGRed.GrayBits8, false, false, 1, 0);
        GrayAlphaBits8 = new int[] { 8, 8 };
        colorModelGrayAlpha8 = new ComponentColorModel(ColorSpace.getInstance(1003), PNGRed.GrayAlphaBits8, true, false, 3, 0);
        GrayBits16 = new int[] { 16 };
        colorModelGray16 = new ComponentColorModel(ColorSpace.getInstance(1003), PNGRed.GrayBits16, false, false, 1, 1);
        GrayAlphaBits16 = new int[] { 16, 16 };
        colorModelGrayAlpha16 = new ComponentColorModel(ColorSpace.getInstance(1003), PNGRed.GrayAlphaBits16, true, false, 3, 1);
        GrayBits32 = new int[] { 32 };
        colorModelGray32 = new ComponentColorModel(ColorSpace.getInstance(1003), PNGRed.GrayBits32, false, false, 1, 3);
        GrayAlphaBits32 = new int[] { 32, 32 };
        colorModelGrayAlpha32 = new ComponentColorModel(ColorSpace.getInstance(1003), PNGRed.GrayAlphaBits32, true, false, 3, 3);
        RGBBits8 = new int[] { 8, 8, 8 };
        colorModelRGB8 = new ComponentColorModel(ColorSpace.getInstance(1000), PNGRed.RGBBits8, false, false, 1, 0);
        RGBABits8 = new int[] { 8, 8, 8, 8 };
        colorModelRGBA8 = new ComponentColorModel(ColorSpace.getInstance(1000), PNGRed.RGBABits8, true, false, 3, 0);
        RGBBits16 = new int[] { 16, 16, 16 };
        colorModelRGB16 = new ComponentColorModel(ColorSpace.getInstance(1000), PNGRed.RGBBits16, false, false, 1, 1);
        RGBABits16 = new int[] { 16, 16, 16, 16 };
        colorModelRGBA16 = new ComponentColorModel(ColorSpace.getInstance(1000), PNGRed.RGBABits16, true, false, 3, 1);
        RGBBits32 = new int[] { 32, 32, 32 };
        colorModelRGB32 = new ComponentColorModel(ColorSpace.getInstance(1000), PNGRed.RGBBits32, false, false, 1, 3);
        RGBABits32 = new int[] { 32, 32, 32, 32 };
        colorModelRGBA32 = new ComponentColorModel(ColorSpace.getInstance(1000), PNGRed.RGBABits32, true, false, 3, 3);
    }
    
    static class PNGChunk
    {
        int length;
        int type;
        byte[] data;
        int crc;
        String typeString;
        
        public PNGChunk(final int length, final int type, final byte[] data, final int crc) {
            this.length = length;
            this.type = type;
            this.data = data;
            this.crc = crc;
            this.typeString = "";
            this.typeString += (char)(type >> 24);
            this.typeString += (char)(type >> 16 & 0xFF);
            this.typeString += (char)(type >> 8 & 0xFF);
            this.typeString += (char)(type & 0xFF);
        }
        
        public int getLength() {
            return this.length;
        }
        
        public int getType() {
            return this.type;
        }
        
        public String getTypeString() {
            return this.typeString;
        }
        
        public byte[] getData() {
            return this.data;
        }
        
        public byte getByte(final int offset) {
            return this.data[offset];
        }
        
        public int getInt1(final int offset) {
            return this.data[offset] & 0xFF;
        }
        
        public int getInt2(final int offset) {
            return (this.data[offset] & 0xFF) << 8 | (this.data[offset + 1] & 0xFF);
        }
        
        public int getInt4(final int offset) {
            return (this.data[offset] & 0xFF) << 24 | (this.data[offset + 1] & 0xFF) << 16 | (this.data[offset + 2] & 0xFF) << 8 | (this.data[offset + 3] & 0xFF);
        }
        
        public String getString4(final int offset) {
            String s = new String();
            s += (char)this.data[offset];
            s += (char)this.data[offset + 1];
            s += (char)this.data[offset + 2];
            s += (char)this.data[offset + 3];
            return s;
        }
        
        public boolean isType(final String typeName) {
            return this.typeString.equals(typeName);
        }
    }
}
