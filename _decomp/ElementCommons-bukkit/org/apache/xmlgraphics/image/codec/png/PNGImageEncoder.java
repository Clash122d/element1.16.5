// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.png;

import java.awt.image.ColorModel;
import java.awt.image.SampleModel;
import java.awt.image.IndexColorModel;
import org.apache.xmlgraphics.image.codec.util.PropertyUtil;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.awt.Rectangle;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Deflater;
import java.awt.image.Raster;
import java.io.IOException;
import org.apache.xmlgraphics.image.codec.util.ImageEncodeParam;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.awt.image.RenderedImage;
import org.apache.xmlgraphics.image.codec.util.ImageEncoderImpl;

public class PNGImageEncoder extends ImageEncoderImpl
{
    private static final int PNG_COLOR_GRAY = 0;
    private static final int PNG_COLOR_RGB = 2;
    private static final int PNG_COLOR_PALETTE = 3;
    private static final int PNG_COLOR_GRAY_ALPHA = 4;
    private static final int PNG_COLOR_RGB_ALPHA = 6;
    private static final byte[] MAGIC;
    private PNGEncodeParam param;
    private RenderedImage image;
    private int width;
    private int height;
    private int bitDepth;
    private int bitShift;
    private int numBands;
    private int colorType;
    private int bpp;
    private boolean skipAlpha;
    private boolean compressGray;
    private boolean interlace;
    private byte[] redPalette;
    private byte[] greenPalette;
    private byte[] bluePalette;
    private byte[] alphaPalette;
    private DataOutputStream dataOutput;
    private byte[] prevRow;
    private byte[] currRow;
    private byte[][] filteredRows;
    private static final float[] SRGB_CHROMA;
    
    public PNGImageEncoder(final OutputStream output, final PNGEncodeParam param) {
        super(output, param);
        if (param != null) {
            this.param = param;
        }
        this.dataOutput = new DataOutputStream(output);
    }
    
    private void writeMagic() throws IOException {
        this.dataOutput.write(PNGImageEncoder.MAGIC);
    }
    
    private void writeIHDR() throws IOException {
        final ChunkStream cs = new ChunkStream("IHDR");
        try {
            cs.writeInt(this.width);
            cs.writeInt(this.height);
            cs.writeByte((byte)this.bitDepth);
            cs.writeByte((byte)this.colorType);
            cs.writeByte(0);
            cs.writeByte(0);
            cs.writeByte(this.interlace ? 1 : 0);
            cs.writeToStream(this.dataOutput);
        }
        finally {
            cs.close();
        }
    }
    
    private static int clamp(final int val, final int maxValue) {
        return (val > maxValue) ? maxValue : val;
    }
    
    private void encodePass(final OutputStream os, final Raster ras, int xOffset, final int yOffset, int xSkip, final int ySkip) throws IOException {
        final int minX = ras.getMinX();
        final int minY = ras.getMinY();
        final int width = ras.getWidth();
        final int height = ras.getHeight();
        xOffset *= this.numBands;
        xSkip *= this.numBands;
        final int samplesPerByte = 8 / this.bitDepth;
        final int numSamples = width * this.numBands;
        final int[] samples = new int[numSamples];
        final int pixels = (numSamples - xOffset + xSkip - 1) / xSkip;
        int bytesPerRow = pixels * this.numBands;
        if (this.bitDepth < 8) {
            bytesPerRow = (bytesPerRow + samplesPerByte - 1) / samplesPerByte;
        }
        else if (this.bitDepth == 16) {
            bytesPerRow *= 2;
        }
        if (bytesPerRow == 0) {
            return;
        }
        this.currRow = new byte[bytesPerRow + this.bpp];
        this.prevRow = new byte[bytesPerRow + this.bpp];
        this.filteredRows = new byte[5][bytesPerRow + this.bpp];
        final int maxValue = (1 << this.bitDepth) - 1;
        for (int row = minY + yOffset; row < minY + height; row += ySkip) {
            ras.getPixels(minX, row, width, 1, samples);
            if (this.compressGray) {
                final int shift = 8 - this.bitDepth;
                for (int i = 0; i < width; ++i) {
                    final int[] array = samples;
                    final int n = i;
                    array[n] >>= shift;
                }
            }
            int count = this.bpp;
            int pos = 0;
            int tmp = 0;
            switch (this.bitDepth) {
                case 1:
                case 2:
                case 4: {
                    final int mask = samplesPerByte - 1;
                    for (int s = xOffset; s < numSamples; s += xSkip) {
                        final int val = clamp(samples[s] >> this.bitShift, maxValue);
                        tmp = (tmp << this.bitDepth | val);
                        if (pos++ == mask) {
                            this.currRow[count++] = (byte)tmp;
                            tmp = 0;
                            pos = 0;
                        }
                    }
                    if (pos != 0) {
                        tmp <<= (samplesPerByte - pos) * this.bitDepth;
                        this.currRow[count++] = (byte)tmp;
                        break;
                    }
                    break;
                }
                case 8: {
                    for (int s = xOffset; s < numSamples; s += xSkip) {
                        for (int b = 0; b < this.numBands; ++b) {
                            this.currRow[count++] = (byte)clamp(samples[s + b] >> this.bitShift, maxValue);
                        }
                    }
                    break;
                }
                case 16: {
                    for (int s = xOffset; s < numSamples; s += xSkip) {
                        for (int b = 0; b < this.numBands; ++b) {
                            final int val2 = clamp(samples[s + b] >> this.bitShift, maxValue);
                            this.currRow[count++] = (byte)(val2 >> 8);
                            this.currRow[count++] = (byte)(val2 & 0xFF);
                        }
                    }
                    break;
                }
            }
            final int filterType = this.param.filterRow(this.currRow, this.prevRow, this.filteredRows, bytesPerRow, this.bpp);
            os.write(filterType);
            os.write(this.filteredRows[filterType], this.bpp, bytesPerRow);
            final byte[] swap = this.currRow;
            this.currRow = this.prevRow;
            this.prevRow = swap;
        }
    }
    
    private void writeIDAT() throws IOException {
        final IDATOutputStream ios = new IDATOutputStream(this.dataOutput, 8192);
        final DeflaterOutputStream dos = new DeflaterOutputStream(ios, new Deflater(9));
        Raster ras = this.image.getData(new Rectangle(this.image.getMinX(), this.image.getMinY(), this.image.getWidth(), this.image.getHeight()));
        if (this.skipAlpha) {
            final int numBands = ras.getNumBands() - 1;
            final int[] bandList = new int[numBands];
            for (int i = 0; i < numBands; ++i) {
                bandList[i] = i;
            }
            ras = ras.createChild(0, 0, ras.getWidth(), ras.getHeight(), 0, 0, bandList);
        }
        if (this.interlace) {
            this.encodePass(dos, ras, 0, 0, 8, 8);
            this.encodePass(dos, ras, 4, 0, 8, 8);
            this.encodePass(dos, ras, 0, 4, 4, 8);
            this.encodePass(dos, ras, 2, 0, 4, 4);
            this.encodePass(dos, ras, 0, 2, 2, 4);
            this.encodePass(dos, ras, 1, 0, 2, 2);
            this.encodePass(dos, ras, 0, 1, 1, 2);
        }
        else {
            this.encodePass(dos, ras, 0, 0, 1, 1);
        }
        dos.finish();
        dos.close();
        ios.flush();
        ios.close();
    }
    
    private void writeIEND() throws IOException {
        final ChunkStream cs = new ChunkStream("IEND");
        try {
            cs.writeToStream(this.dataOutput);
        }
        finally {
            cs.close();
        }
    }
    
    private void writeCHRM() throws IOException {
        if (this.param.isChromaticitySet() || this.param.isSRGBIntentSet()) {
            final ChunkStream cs = new ChunkStream("cHRM");
            try {
                float[] chroma;
                if (!this.param.isSRGBIntentSet()) {
                    chroma = this.param.getChromaticity();
                }
                else {
                    chroma = PNGImageEncoder.SRGB_CHROMA;
                }
                for (int i = 0; i < 8; ++i) {
                    cs.writeInt((int)(chroma[i] * 100000.0f));
                }
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private void writeGAMA() throws IOException {
        if (this.param.isGammaSet() || this.param.isSRGBIntentSet()) {
            final ChunkStream cs = new ChunkStream("gAMA");
            try {
                float gamma;
                if (!this.param.isSRGBIntentSet()) {
                    gamma = this.param.getGamma();
                }
                else {
                    gamma = 0.45454544f;
                }
                cs.writeInt((int)(gamma * 100000.0f));
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private void writeICCP() throws IOException {
        if (this.param.isICCProfileDataSet()) {
            final ChunkStream cs = new ChunkStream("iCCP");
            try {
                final byte[] iccProfileData = this.param.getICCProfileData();
                cs.write(iccProfileData);
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private void writeSBIT() throws IOException {
        if (this.param.isSignificantBitsSet()) {
            final ChunkStream cs = new ChunkStream("sBIT");
            try {
                final int[] significantBits2;
                final int[] significantBits = significantBits2 = this.param.getSignificantBits();
                for (final int significantBit : significantBits2) {
                    cs.writeByte(significantBit);
                }
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private void writeSRGB() throws IOException {
        if (this.param.isSRGBIntentSet()) {
            final ChunkStream cs = new ChunkStream("sRGB");
            try {
                final int intent = this.param.getSRGBIntent();
                cs.write(intent);
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private void writePLTE() throws IOException {
        if (this.redPalette == null) {
            return;
        }
        final ChunkStream cs = new ChunkStream("PLTE");
        try {
            for (int i = 0; i < this.redPalette.length; ++i) {
                cs.writeByte(this.redPalette[i]);
                cs.writeByte(this.greenPalette[i]);
                cs.writeByte(this.bluePalette[i]);
            }
            cs.writeToStream(this.dataOutput);
        }
        finally {
            cs.close();
        }
    }
    
    private void writeBKGD() throws IOException {
        if (this.param.isBackgroundSet()) {
            final ChunkStream cs = new ChunkStream("bKGD");
            try {
                switch (this.colorType) {
                    case 0:
                    case 4: {
                        final int gray = ((PNGEncodeParam.Gray)this.param).getBackgroundGray();
                        cs.writeShort(gray);
                        break;
                    }
                    case 3: {
                        final int index = ((PNGEncodeParam.Palette)this.param).getBackgroundPaletteIndex();
                        cs.writeByte(index);
                        break;
                    }
                    case 2:
                    case 6: {
                        final int[] rgb = ((PNGEncodeParam.RGB)this.param).getBackgroundRGB();
                        cs.writeShort(rgb[0]);
                        cs.writeShort(rgb[1]);
                        cs.writeShort(rgb[2]);
                        break;
                    }
                }
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private void writeHIST() throws IOException {
        if (this.param.isPaletteHistogramSet()) {
            final ChunkStream cs = new ChunkStream("hIST");
            try {
                final int[] paletteHistogram;
                final int[] hist = paletteHistogram = this.param.getPaletteHistogram();
                for (final int aHist : paletteHistogram) {
                    cs.writeShort(aHist);
                }
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private void writeTRNS() throws IOException {
        if (this.param.isTransparencySet() && this.colorType != 4 && this.colorType != 6) {
            final ChunkStream cs = new ChunkStream("tRNS");
            try {
                if (this.param instanceof PNGEncodeParam.Palette) {
                    final byte[] paletteTransparency;
                    final byte[] t = paletteTransparency = ((PNGEncodeParam.Palette)this.param).getPaletteTransparency();
                    for (final byte aT : paletteTransparency) {
                        cs.writeByte(aT);
                    }
                }
                else if (this.param instanceof PNGEncodeParam.Gray) {
                    final int t2 = ((PNGEncodeParam.Gray)this.param).getTransparentGray();
                    cs.writeShort(t2);
                }
                else if (this.param instanceof PNGEncodeParam.RGB) {
                    final int[] t3 = ((PNGEncodeParam.RGB)this.param).getTransparentRGB();
                    cs.writeShort(t3[0]);
                    cs.writeShort(t3[1]);
                    cs.writeShort(t3[2]);
                }
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
        else if (this.colorType == 3) {
            int nonOpaque;
            for (int lastEntry = nonOpaque = Math.min(255, this.alphaPalette.length - 1); nonOpaque >= 0 && this.alphaPalette[nonOpaque] == -1; --nonOpaque) {}
            if (nonOpaque >= 0) {
                final ChunkStream cs2 = new ChunkStream("tRNS");
                try {
                    for (int i = 0; i <= nonOpaque; ++i) {
                        cs2.writeByte(this.alphaPalette[i]);
                    }
                    cs2.writeToStream(this.dataOutput);
                }
                finally {
                    cs2.close();
                }
            }
        }
    }
    
    private void writePHYS() throws IOException {
        if (this.param.isPhysicalDimensionSet()) {
            final ChunkStream cs = new ChunkStream("pHYs");
            try {
                final int[] dims = this.param.getPhysicalDimension();
                cs.writeInt(dims[0]);
                cs.writeInt(dims[1]);
                cs.writeByte((byte)dims[2]);
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private void writeSPLT() throws IOException {
        if (this.param.isSuggestedPaletteSet()) {
            final ChunkStream cs = new ChunkStream("sPLT");
            try {
                System.out.println("sPLT not supported yet.");
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private void writeTIME() throws IOException {
        if (this.param.isModificationTimeSet()) {
            final ChunkStream cs = new ChunkStream("tIME");
            try {
                final Date date = this.param.getModificationTime();
                final TimeZone gmt = TimeZone.getTimeZone("GMT");
                final GregorianCalendar cal = new GregorianCalendar(gmt);
                cal.setTime(date);
                final int year = cal.get(1);
                final int month = cal.get(2);
                final int day = cal.get(5);
                final int hour = cal.get(11);
                final int minute = cal.get(12);
                final int second = cal.get(13);
                cs.writeShort(year);
                cs.writeByte(month + 1);
                cs.writeByte(day);
                cs.writeByte(hour);
                cs.writeByte(minute);
                cs.writeByte(second);
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private void writeTEXT() throws IOException {
        if (this.param.isTextSet()) {
            final String[] text = this.param.getText();
            for (int i = 0; i < text.length / 2; ++i) {
                final byte[] keyword = text[2 * i].getBytes("UTF-8");
                final byte[] value = text[2 * i + 1].getBytes("UTF-8");
                final ChunkStream cs = new ChunkStream("tEXt");
                try {
                    cs.write(keyword, 0, Math.min(keyword.length, 79));
                    cs.write(0);
                    cs.write(value);
                    cs.writeToStream(this.dataOutput);
                }
                finally {
                    cs.close();
                }
            }
        }
    }
    
    private void writeZTXT() throws IOException {
        if (this.param.isCompressedTextSet()) {
            final String[] text = this.param.getCompressedText();
            for (int i = 0; i < text.length / 2; ++i) {
                final byte[] keyword = text[2 * i].getBytes("UTF-8");
                final byte[] value = text[2 * i + 1].getBytes("UTF-8");
                final ChunkStream cs = new ChunkStream("zTXt");
                try {
                    cs.write(keyword, 0, Math.min(keyword.length, 79));
                    cs.write(0);
                    cs.write(0);
                    final DeflaterOutputStream dos = new DeflaterOutputStream(cs);
                    try {
                        dos.write(value);
                        dos.finish();
                    }
                    finally {
                        dos.close();
                    }
                    cs.writeToStream(this.dataOutput);
                }
                finally {
                    cs.close();
                }
            }
        }
    }
    
    private void writePrivateChunks() throws IOException {
        for (int numChunks = this.param.getNumPrivateChunks(), i = 0; i < numChunks; ++i) {
            final String type = this.param.getPrivateChunkType(i);
            final byte[] data = this.param.getPrivateChunkData(i);
            final ChunkStream cs = new ChunkStream(type);
            try {
                cs.write(data);
                cs.writeToStream(this.dataOutput);
            }
            finally {
                cs.close();
            }
        }
    }
    
    private PNGEncodeParam.Gray createGrayParam(final byte[] redPalette, final byte[] greenPalette, final byte[] bluePalette, final byte[] alphaPalette) {
        final PNGEncodeParam.Gray param = new PNGEncodeParam.Gray();
        int numTransparent = 0;
        final int grayFactor = 255 / ((1 << this.bitDepth) - 1);
        for (int entries = 1 << this.bitDepth, i = 0; i < entries; ++i) {
            final byte red = redPalette[i];
            if (red != i * grayFactor || red != greenPalette[i] || red != bluePalette[i]) {
                return null;
            }
            final byte alpha = alphaPalette[i];
            if (alpha == 0) {
                param.setTransparentGray(i);
                if (++numTransparent > 1) {
                    return null;
                }
            }
            else if (alpha != -1) {
                return null;
            }
        }
        return param;
    }
    
    @Override
    public void encode(final RenderedImage im) throws IOException {
        this.image = im;
        this.width = this.image.getWidth();
        this.height = this.image.getHeight();
        final SampleModel sampleModel = this.image.getSampleModel();
        final int[] sampleSize = sampleModel.getSampleSize();
        this.bitDepth = -1;
        this.bitShift = 0;
        if (this.param instanceof PNGEncodeParam.Gray) {
            final PNGEncodeParam.Gray paramg = (PNGEncodeParam.Gray)this.param;
            if (paramg.isBitDepthSet()) {
                this.bitDepth = paramg.getBitDepth();
            }
            if (paramg.isBitShiftSet()) {
                this.bitShift = paramg.getBitShift();
            }
        }
        if (this.bitDepth == -1) {
            this.bitDepth = sampleSize[0];
            for (int i = 1; i < sampleSize.length; ++i) {
                if (sampleSize[i] != this.bitDepth) {
                    throw new RuntimeException(PropertyUtil.getString("PNGImageEncoder0"));
                }
            }
            if (this.bitDepth > 2 && this.bitDepth < 4) {
                this.bitDepth = 4;
            }
            else if (this.bitDepth > 4 && this.bitDepth < 8) {
                this.bitDepth = 8;
            }
            else if (this.bitDepth > 8 && this.bitDepth < 16) {
                this.bitDepth = 16;
            }
            else if (this.bitDepth > 16) {
                throw new RuntimeException(PropertyUtil.getString("PNGImageEncoder1"));
            }
        }
        this.numBands = sampleModel.getNumBands();
        this.bpp = this.numBands * ((this.bitDepth == 16) ? 2 : 1);
        final ColorModel colorModel = this.image.getColorModel();
        if (colorModel instanceof IndexColorModel) {
            if (this.bitDepth < 1 || this.bitDepth > 8) {
                throw new RuntimeException(PropertyUtil.getString("PNGImageEncoder2"));
            }
            if (sampleModel.getNumBands() != 1) {
                throw new RuntimeException(PropertyUtil.getString("PNGImageEncoder3"));
            }
            final IndexColorModel icm = (IndexColorModel)colorModel;
            int size = icm.getMapSize();
            this.redPalette = new byte[size];
            this.greenPalette = new byte[size];
            this.bluePalette = new byte[size];
            this.alphaPalette = new byte[size];
            icm.getReds(this.redPalette);
            icm.getGreens(this.greenPalette);
            icm.getBlues(this.bluePalette);
            icm.getAlphas(this.alphaPalette);
            this.bpp = 1;
            if (this.param == null) {
                this.param = this.createGrayParam(this.redPalette, this.greenPalette, this.bluePalette, this.alphaPalette);
            }
            if (this.param == null) {
                this.param = new PNGEncodeParam.Palette();
            }
            if (this.param instanceof PNGEncodeParam.Palette) {
                final PNGEncodeParam.Palette parami = (PNGEncodeParam.Palette)this.param;
                if (parami.isPaletteSet()) {
                    final int[] palette = parami.getPalette();
                    size = palette.length / 3;
                    int index = 0;
                    for (int j = 0; j < size; ++j) {
                        this.redPalette[j] = (byte)palette[index++];
                        this.greenPalette[j] = (byte)palette[index++];
                        this.bluePalette[j] = (byte)palette[index++];
                        this.alphaPalette[j] = -1;
                    }
                }
                this.colorType = 3;
            }
            else {
                if (!(this.param instanceof PNGEncodeParam.Gray)) {
                    throw new RuntimeException(PropertyUtil.getString("PNGImageEncoder4"));
                }
                final byte[] array = null;
                this.alphaPalette = array;
                this.bluePalette = array;
                this.greenPalette = array;
                this.redPalette = array;
                this.colorType = 0;
            }
        }
        else if (this.numBands == 1) {
            if (this.param == null) {
                this.param = new PNGEncodeParam.Gray();
            }
            this.colorType = 0;
        }
        else if (this.numBands == 2) {
            if (this.param == null) {
                this.param = new PNGEncodeParam.Gray();
            }
            if (this.param.isTransparencySet()) {
                this.skipAlpha = true;
                this.numBands = 1;
                if (sampleSize[0] == 8 && this.bitDepth < 8) {
                    this.compressGray = true;
                }
                this.bpp = ((this.bitDepth == 16) ? 2 : 1);
                this.colorType = 0;
            }
            else {
                if (this.bitDepth < 8) {
                    this.bitDepth = 8;
                }
                this.colorType = 4;
            }
        }
        else if (this.numBands == 3) {
            if (this.param == null) {
                this.param = new PNGEncodeParam.RGB();
            }
            this.colorType = 2;
        }
        else if (this.numBands == 4) {
            if (this.param == null) {
                this.param = new PNGEncodeParam.RGB();
            }
            if (this.param.isTransparencySet()) {
                this.skipAlpha = true;
                this.numBands = 3;
                this.bpp = ((this.bitDepth == 16) ? 6 : 3);
                this.colorType = 2;
            }
            else {
                this.colorType = 6;
            }
        }
        this.interlace = this.param.getInterlacing();
        this.writeMagic();
        this.writeIHDR();
        this.writeCHRM();
        this.writeGAMA();
        this.writeICCP();
        this.writeSBIT();
        this.writeSRGB();
        this.writePLTE();
        this.writeHIST();
        this.writeTRNS();
        this.writeBKGD();
        this.writePHYS();
        this.writeSPLT();
        this.writeTIME();
        this.writeTEXT();
        this.writeZTXT();
        this.writePrivateChunks();
        this.writeIDAT();
        this.writeIEND();
        this.dataOutput.flush();
        this.dataOutput.close();
    }
    
    static {
        MAGIC = new byte[] { -119, 80, 78, 71, 13, 10, 26, 10 };
        SRGB_CHROMA = new float[] { 0.3127f, 0.329f, 0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f };
    }
}
