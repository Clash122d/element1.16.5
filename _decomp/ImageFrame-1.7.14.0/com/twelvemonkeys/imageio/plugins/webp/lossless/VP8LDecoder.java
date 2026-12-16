// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.lossless;

import java.awt.image.DataBufferInt;
import com.twelvemonkeys.imageio.util.RasterUtils;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.Point;
import java.io.IOException;
import java.util.Iterator;
import java.awt.image.Raster;
import java.awt.Rectangle;
import javax.imageio.IIOException;
import java.util.List;
import java.util.ArrayList;
import javax.imageio.ImageReadParam;
import java.awt.image.WritableRaster;
import com.twelvemonkeys.imageio.plugins.webp.LSBBitReader;
import javax.imageio.stream.ImageInputStream;

public final class VP8LDecoder
{
    private static final byte[] DISTANCES;
    private final ImageInputStream imageInput;
    private final LSBBitReader lsbBitReader;
    
    public VP8LDecoder(final ImageInputStream imageInput, final boolean b) {
        this.imageInput = imageInput;
        this.lsbBitReader = new LSBBitReader(imageInput);
    }
    
    public void readVP8Lossless(final WritableRaster writableRaster, final boolean b, final ImageReadParam imageReadParam, final int width, final int n) throws IOException {
        if (b) {
            this.imageInput.seek(this.imageInput.getStreamPosition() + 5L);
        }
        int transform = width;
        final ArrayList list = new ArrayList();
        while (b && this.lsbBitReader.readBit() == 1) {
            transform = this.readTransform(transform, n, list);
        }
        int i = 0;
        if (this.lsbBitReader.readBit() == 1) {
            i = (int)this.lsbBitReader.readBits(4);
            if (i < 1 || i > 11) {
                throw new IIOException("Corrupt WebP stream, colorCacheBits < 1 || > 11: " + i);
            }
        }
        final HuffmanInfo huffmanCodes = this.readHuffmanCodes(transform, n, i, b);
        ColorCache colorCache = null;
        if (i > 0) {
            colorCache = new ColorCache(i);
        }
        WritableRaster decodeRaster;
        WritableRaster writableChild;
        if (b) {
            decodeRaster = this.createDecodeRaster(writableRaster, imageReadParam, new Rectangle(width, n));
            writableChild = decodeRaster.createWritableChild(0, 0, transform, n, 0, 0, null);
        }
        else {
            decodeRaster = writableRaster;
            writableChild = writableRaster;
        }
        this.decodeImage(writableChild, huffmanCodes, colorCache);
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ((Transform)iterator.next()).applyInverse(decodeRaster);
        }
        if (decodeRaster != writableRaster) {
            copyIntoRasterWithParams(decodeRaster, writableRaster, imageReadParam);
        }
    }
    
    private WritableRaster createDecodeRaster(final WritableRaster writableRaster, final ImageReadParam imageReadParam, final Rectangle rectangle) {
        boolean b = false;
        if (imageReadParam != null) {
            if ((imageReadParam.getSourceRegion() != null && !imageReadParam.getSourceRegion().contains(rectangle)) || imageReadParam.getSourceXSubsampling() != 1 || imageReadParam.getSourceYSubsampling() != 1) {
                return Raster.createInterleavedRaster(0, rectangle.width, rectangle.height, 4 * rectangle.width, 4, new int[] { 0, 1, 2, 3 }, null);
            }
            rectangle.setLocation(imageReadParam.getDestinationOffset());
            b = true;
        }
        if (!writableRaster.getBounds().contains(rectangle)) {
            return Raster.createInterleavedRaster(0, rectangle.width, rectangle.height, 4 * rectangle.width, 4, new int[] { 0, 1, 2, 3 }, null);
        }
        return b ? writableRaster.createWritableChild(rectangle.x, rectangle.y, rectangle.width, rectangle.height, 0, 0, null) : writableRaster;
    }
    
    public static void copyIntoRasterWithParams(final Raster srcRaster, final WritableRaster writableRaster, final ImageReadParam imageReadParam) {
        final Rectangle rectangle = (imageReadParam != null && imageReadParam.getSourceRegion() != null) ? imageReadParam.getSourceRegion() : srcRaster.getBounds();
        final int n = (imageReadParam != null) ? imageReadParam.getSourceXSubsampling() : 1;
        final int n2 = (imageReadParam != null) ? imageReadParam.getSourceYSubsampling() : 1;
        final int n3 = (imageReadParam != null) ? imageReadParam.getSubsamplingXOffset() : 0;
        final int n4 = (imageReadParam != null) ? imageReadParam.getSubsamplingYOffset() : 0;
        final Point point = (imageReadParam != null) ? imageReadParam.getDestinationOffset() : new Point(0, 0);
        if (n == 1 && n2 == 1) {
            writableRaster.setRect(point.x, point.y, srcRaster);
        }
        else {
            final byte[] array = new byte[4];
            final int n5 = writableRaster.getWidth() + writableRaster.getMinX();
            for (int n6 = writableRaster.getHeight() + writableRaster.getMinY(), i = point.y, y = rectangle.y + n4; i < n6; ++i, y += n2) {
                for (int j = point.x, x = rectangle.x + n3; j < n5; ++j, x += n) {
                    srcRaster.getDataElements(x, y, array);
                    writableRaster.setDataElements(j, i, array);
                }
            }
        }
    }
    
    private void decodeImage(final WritableRaster writableRaster, final HuffmanInfo huffmanInfo, final ColorCache colorCache) throws IOException {
        final int width = writableRaster.getWidth();
        final int height = writableRaster.getHeight();
        final int n = (huffmanInfo.metaCodeBits == 0) ? -1 : ((1 << huffmanInfo.metaCodeBits) - 1);
        HuffmanCodeGroup huffmanCodeGroup = huffmanInfo.huffmanGroups[0];
        final byte[] array = new byte[4];
        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < width; ++j) {
                if ((j & n) == 0x0 && huffmanInfo.huffmanMetaCodes != null) {
                    huffmanCodeGroup = huffmanInfo.huffmanGroups[huffmanInfo.huffmanMetaCodes.getSample(j >> huffmanInfo.metaCodeBits, i >> huffmanInfo.metaCodeBits, 0)];
                }
                final short symbol = huffmanCodeGroup.mainCode.readSymbol(this.lsbBitReader);
                if (symbol < 256) {
                    this.decodeLiteral(writableRaster, colorCache, huffmanCodeGroup, array, i, j, symbol);
                }
                else if (symbol < 280) {
                    final int decodeBwRef = this.decodeBwRef(writableRaster, colorCache, width, huffmanCodeGroup, array, symbol, j, i);
                    --j;
                    i += (j + decodeBwRef) / width;
                    j = (j + decodeBwRef) % width;
                    if (i < height && j < width && huffmanInfo.huffmanMetaCodes != null) {
                        huffmanCodeGroup = huffmanInfo.huffmanGroups[huffmanInfo.huffmanMetaCodes.getSample(j >> huffmanInfo.metaCodeBits, i >> huffmanInfo.metaCodeBits, 0)];
                    }
                }
                else {
                    this.decodeCached(writableRaster, colorCache, array, i, j, symbol);
                }
            }
        }
    }
    
    private void decodeCached(final WritableRaster writableRaster, final ColorCache colorCache, final byte[] inData, final int y, final int x, final short n) {
        final int lookup = colorCache.lookup(n - 256 - 24);
        inData[0] = (byte)(lookup >> 16 & 0xFF);
        inData[1] = (byte)(lookup >> 8 & 0xFF);
        inData[2] = (byte)(lookup & 0xFF);
        inData[3] = (byte)(lookup >>> 24);
        writableRaster.setDataElements(x, y, inData);
    }
    
    private void decodeLiteral(final WritableRaster writableRaster, final ColorCache colorCache, final HuffmanCodeGroup huffmanCodeGroup, final byte[] inData, final int y, final int x, final short n) throws IOException {
        final byte b = (byte)huffmanCodeGroup.redCode.readSymbol(this.lsbBitReader);
        final byte b2 = (byte)huffmanCodeGroup.blueCode.readSymbol(this.lsbBitReader);
        final byte b3 = (byte)huffmanCodeGroup.alphaCode.readSymbol(this.lsbBitReader);
        inData[0] = b;
        inData[1] = (byte)n;
        inData[2] = b2;
        inData[3] = b3;
        writableRaster.setDataElements(x, y, inData);
        if (colorCache != null) {
            colorCache.insert((b3 & 0xFF) << 24 | (b & 0xFF) << 16 | (n & 0xFF) << 8 | (b2 & 0xFF));
        }
    }
    
    private int decodeBwRef(final WritableRaster writableRaster, final ColorCache colorCache, final int n, final HuffmanCodeGroup huffmanCodeGroup, final byte[] array, final short n2, int x, int y) throws IOException {
        final int lz77decode = this.lz77decode(n2 - 256);
        final int lz77decode2 = this.lz77decode(huffmanCodeGroup.distanceCode.readSymbol(this.lsbBitReader));
        int y2;
        int n4;
        if (lz77decode2 > 120) {
            final int n3 = lz77decode2 - 120;
            y2 = y - n3 / n;
            n4 = x - n3 % n;
        }
        else {
            n4 = x - (8 - (VP8LDecoder.DISTANCES[lz77decode2 - 1] & 0xF));
            y2 = y - (VP8LDecoder.DISTANCES[lz77decode2 - 1] >> 4);
        }
        if (n4 < 0) {
            --y2;
            n4 += n;
        }
        else if (n4 >= n) {
            n4 -= n;
            ++y2;
        }
        for (int i = lz77decode; i > 0; --i) {
            if (x == n) {
                x = 0;
                ++y;
            }
            writableRaster.getDataElements(n4++, y2, array);
            writableRaster.setDataElements(x, y, array);
            if (n4 == n) {
                n4 = 0;
                ++y2;
            }
            if (colorCache != null) {
                colorCache.insert((array[3] & 0xFF) << 24 | (array[0] & 0xFF) << 16 | (array[1] & 0xFF) << 8 | (array[2] & 0xFF));
            }
            ++x;
        }
        return lz77decode;
    }
    
    private int lz77decode(final int n) throws IOException {
        if (n < 4) {
            return n + 1;
        }
        final int n2 = n - 2 >> 1;
        return (2 + (n & 0x1) << n2) + (int)this.lsbBitReader.readBits(n2) + 1;
    }
    
    private int readTransform(int subSampleSize, final int n, final List<Transform> list) throws IOException {
        final int i = (int)this.lsbBitReader.readBits(2);
        switch (i) {
            case 0:
            case 1: {
                final byte b = (byte)(this.lsbBitReader.readBits(3) + 2L);
                final int subSampleSize2 = subSampleSize(subSampleSize, b);
                final int subSampleSize3 = subSampleSize(n, b);
                final WritableRaster interleavedRaster = Raster.createInterleavedRaster(0, subSampleSize2, subSampleSize3, 4 * subSampleSize2, 4, new int[] { 0, 1, 2, 3 }, null);
                this.readVP8Lossless(interleavedRaster, false, null, subSampleSize2, subSampleSize3);
                if (i == 0) {
                    list.add(0, new PredictorTransform(interleavedRaster, b));
                    break;
                }
                list.add(0, new ColorTransform(interleavedRaster, b));
                break;
            }
            case 2: {
                list.add(0, new SubtractGreenTransform());
                break;
            }
            case 3: {
                final int w = (int)this.lsbBitReader.readBits(8) + 1;
                final byte[] dataArray = new byte[((w > 16) ? 256 : ((w > 4) ? 16 : ((w > 2) ? 4 : 2))) * 4];
                this.readVP8Lossless(Raster.createInterleavedRaster(new DataBufferByte(dataArray, w * 4), w, 1, w * 4, 4, new int[] { 0, 1, 2, 3 }, null), false, null, w, 1);
                for (int j = 4; j < dataArray.length; ++j) {
                    final byte[] array = dataArray;
                    final int n2 = j;
                    array[n2] += dataArray[j - 4];
                }
                final byte b2 = (byte)((w > 16) ? 0 : ((w > 4) ? 1 : ((w > 2) ? 2 : 3)));
                subSampleSize = subSampleSize(subSampleSize, b2);
                list.add(0, new ColorIndexingTransform(dataArray, b2));
                break;
            }
            default: {
                throw new AssertionError((Object)("Invalid transformType: " + i));
            }
        }
        return subSampleSize;
    }
    
    private HuffmanInfo readHuffmanCodes(final int n, final int n2, final int n3, final boolean b) throws IOException {
        int n4 = 1;
        int n5 = 0;
        Raster packedRaster = null;
        if (b && this.lsbBitReader.readBit() == 1) {
            n5 = (int)this.lsbBitReader.readBits(3) + 2;
            final int subSampleSize = subSampleSize(n, n5);
            final int subSampleSize2 = subSampleSize(n2, n5);
            final WritableRaster packedRaster2 = Raster.createPackedRaster(3, subSampleSize, subSampleSize2, new int[] { 65280, 255, -16777216, 16711680 }, null);
            this.readVP8Lossless(RasterUtils.asByteRaster(packedRaster2), false, null, subSampleSize, subSampleSize2);
            final int[] data = ((DataBufferInt)packedRaster2.getDataBuffer()).getData();
            int max = Integer.MIN_VALUE;
            final int[] array = data;
            for (int length = array.length, i = 0; i < length; ++i) {
                max = Math.max(max, array[i] & 0xFFFF);
            }
            n4 = max + 1;
            packedRaster = Raster.createPackedRaster(packedRaster2.getDataBuffer(), subSampleSize, subSampleSize2, subSampleSize, new int[] { 65535 }, null);
        }
        final HuffmanCodeGroup[] array2 = new HuffmanCodeGroup[n4];
        for (int j = 0; j < array2.length; ++j) {
            array2[j] = new HuffmanCodeGroup(this.lsbBitReader, n3);
        }
        return new HuffmanInfo(packedRaster, n5, array2);
    }
    
    private static int subSampleSize(final int n, final int n2) {
        return n + (1 << n2) - 1 >> n2;
    }
    
    static {
        DISTANCES = new byte[] { 24, 7, 23, 25, 40, 6, 39, 41, 22, 26, 38, 42, 56, 5, 55, 57, 21, 27, 54, 58, 37, 43, 72, 4, 71, 73, 20, 28, 53, 59, 70, 74, 36, 44, 88, 69, 75, 52, 60, 3, 87, 89, 19, 29, 86, 90, 35, 45, 68, 76, 85, 91, 51, 61, 104, 2, 103, 105, 18, 30, 102, 106, 34, 46, 84, 92, 67, 77, 101, 107, 50, 62, 120, 1, 119, 121, 83, 93, 17, 31, 100, 108, 66, 78, 118, 122, 33, 47, 117, 123, 49, 63, 99, 109, 82, 94, 0, 116, 124, 65, 79, 16, 32, 98, 110, 48, 115, 125, 81, 95, 64, 114, 126, 97, 111, 80, 113, 127, 96, 112 };
    }
}
