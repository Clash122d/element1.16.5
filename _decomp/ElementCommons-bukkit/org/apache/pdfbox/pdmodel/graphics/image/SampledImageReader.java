// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.image;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSNumber;
import java.io.Closeable;
import java.io.InputStream;
import org.apache.pdfbox.io.IOUtils;
import java.awt.image.DataBufferByte;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.pdmodel.graphics.color.PDIndexed;
import org.apache.pdfbox.filter.DecodeOptions;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import java.util.Arrays;
import java.awt.image.Raster;
import java.awt.Point;
import java.awt.Rectangle;
import org.apache.pdfbox.cos.COSArray;
import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import java.awt.image.WritableRaster;
import java.awt.Graphics2D;
import javax.imageio.stream.MemoryCacheImageInputStream;
import java.awt.image.BufferedImage;
import java.awt.Paint;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class SampledImageReader
{
    private static final Log LOG;
    
    private SampledImageReader() {
    }
    
    public static BufferedImage getStencilImage(final PDImage pdImage, final Paint paint) throws IOException {
        final int width = pdImage.getWidth();
        final int height = pdImage.getHeight();
        final BufferedImage masked = new BufferedImage(width, height, 2);
        final Graphics2D g = masked.createGraphics();
        g.setPaint(paint);
        g.fillRect(0, 0, width, height);
        g.dispose();
        final WritableRaster raster = masked.getRaster();
        final int[] transparent = new int[4];
        ImageInputStream iis = null;
        try {
            iis = new MemoryCacheImageInputStream(pdImage.createInputStream());
            final float[] decode = getDecodeArray(pdImage);
            final int value = (decode[0] < decode[1]) ? 1 : 0;
            int rowLen = width / 8;
            if (width % 8 > 0) {
                ++rowLen;
            }
            final byte[] buff = new byte[rowLen];
            for (int y = 0; y < height; ++y) {
                int x = 0;
                final int readLen = iis.read(buff);
                for (int r = 0; r < rowLen && r < readLen; ++r) {
                    final int byteValue = buff[r];
                    int mask = 128;
                    int shift = 7;
                    for (int i = 0; i < 8; ++i) {
                        final int bit = (byteValue & mask) >> shift;
                        mask >>= 1;
                        --shift;
                        if (bit == value) {
                            raster.setPixel(x, y, transparent);
                        }
                        if (++x == width) {
                            break;
                        }
                    }
                }
                if (readLen != rowLen) {
                    SampledImageReader.LOG.warn("premature EOF, image will be incomplete");
                    break;
                }
            }
        }
        finally {
            if (iis != null) {
                iis.close();
            }
        }
        return masked;
    }
    
    public static BufferedImage getRGBImage(final PDImage pdImage, final COSArray colorKey) throws IOException {
        return getRGBImage(pdImage, null, 1, colorKey);
    }
    
    private static Rectangle clipRegion(final PDImage pdImage, final Rectangle region) {
        if (region == null) {
            return new Rectangle(0, 0, pdImage.getWidth(), pdImage.getHeight());
        }
        final int x = Math.max(0, region.x);
        final int y = Math.max(0, region.y);
        final int width = Math.min(region.width, pdImage.getWidth() - x);
        final int height = Math.min(region.height, pdImage.getHeight() - y);
        return new Rectangle(x, y, width, height);
    }
    
    public static BufferedImage getRGBImage(final PDImage pdImage, final Rectangle region, final int subsampling, final COSArray colorKey) throws IOException {
        if (pdImage.isEmpty()) {
            throw new IOException("Image stream is empty");
        }
        final Rectangle clipped = clipRegion(pdImage, region);
        final PDColorSpace colorSpace = pdImage.getColorSpace();
        final int numComponents = colorSpace.getNumberOfComponents();
        final int width = (int)Math.ceil(clipped.getWidth() / subsampling);
        final int height = (int)Math.ceil(clipped.getHeight() / subsampling);
        final int bitsPerComponent = pdImage.getBitsPerComponent();
        final float[] decode = getDecodeArray(pdImage);
        if (width <= 0 || height <= 0 || pdImage.getWidth() <= 0 || pdImage.getHeight() <= 0) {
            throw new IOException("image width and height must be positive");
        }
        try {
            if (bitsPerComponent == 1 && colorKey == null && numComponents == 1) {
                return from1Bit(pdImage, clipped, subsampling, width, height);
            }
            final WritableRaster raster = Raster.createInterleavedRaster(0, width, height, numComponents, new Point(0, 0));
            final float[] defaultDecode = pdImage.getColorSpace().getDefaultDecode(8);
            if (bitsPerComponent == 8 && Arrays.equals(decode, defaultDecode) && colorKey == null) {
                return from8bit(pdImage, raster, clipped, subsampling, width, height);
            }
            return fromAny(pdImage, raster, colorKey, clipped, subsampling, width, height);
        }
        catch (final NegativeArraySizeException ex) {
            throw new IOException(ex);
        }
    }
    
    public static WritableRaster getRawRaster(final PDImage pdImage) throws IOException {
        if (pdImage.isEmpty()) {
            throw new IOException("Image stream is empty");
        }
        final PDColorSpace colorSpace = pdImage.getColorSpace();
        final int numComponents = colorSpace.getNumberOfComponents();
        final int width = pdImage.getWidth();
        final int height = pdImage.getHeight();
        final int bitsPerComponent = pdImage.getBitsPerComponent();
        if (width <= 0 || height <= 0) {
            throw new IOException("image width and height must be positive");
        }
        try {
            int dataBufferType = 0;
            if (bitsPerComponent > 8) {
                dataBufferType = 1;
            }
            final WritableRaster raster = Raster.createInterleavedRaster(dataBufferType, width, height, numComponents, new Point(0, 0));
            readRasterFromAny(pdImage, raster);
            return raster;
        }
        catch (final NegativeArraySizeException ex) {
            throw new IOException(ex);
        }
    }
    
    private static void readRasterFromAny(final PDImage pdImage, final WritableRaster raster) throws IOException {
        final PDColorSpace colorSpace = pdImage.getColorSpace();
        final int numComponents = colorSpace.getNumberOfComponents();
        final int bitsPerComponent = pdImage.getBitsPerComponent();
        final float[] decode = getDecodeArray(pdImage);
        final DecodeOptions options = new DecodeOptions();
        ImageInputStream iis = null;
        try {
            iis = new MemoryCacheImageInputStream(pdImage.createInputStream(options));
            final int inputWidth = pdImage.getWidth();
            final int scanWidth = pdImage.getWidth();
            final int scanHeight = pdImage.getHeight();
            final float sampleMax = (float)Math.pow(2.0, bitsPerComponent) - 1.0f;
            final boolean isIndexed = colorSpace instanceof PDIndexed;
            int padding = 0;
            if (inputWidth * numComponents * bitsPerComponent % 8 > 0) {
                padding = 8 - inputWidth * numComponents * bitsPerComponent % 8;
            }
            final boolean isShort = raster.getDataBuffer().getDataType() == 1;
            assert !isShort;
            final byte[] srcColorValuesBytes = (byte[])(isShort ? null : new byte[numComponents]);
            final short[] srcColorValuesShort = (short[])(isShort ? new short[numComponents] : null);
            for (int y = 0; y < scanHeight; ++y) {
                for (int x = 0; x < scanWidth; ++x) {
                    for (int c = 0; c < numComponents; ++c) {
                        final int value = (int)iis.readBits(bitsPerComponent);
                        final float dMin = decode[c * 2];
                        final float dMax = decode[c * 2 + 1];
                        final float output = dMin + value * ((dMax - dMin) / sampleMax);
                        if (isIndexed) {
                            srcColorValuesBytes[c] = (byte)Math.round(output);
                        }
                        else if (isShort) {
                            final int outputShort = Math.round((output - Math.min(dMin, dMax)) / Math.abs(dMax - dMin) * 65535.0f);
                            srcColorValuesShort[c] = (short)outputShort;
                        }
                        else {
                            final int outputByte = Math.round((output - Math.min(dMin, dMax)) / Math.abs(dMax - dMin) * 255.0f);
                            srcColorValuesBytes[c] = (byte)outputByte;
                        }
                    }
                    if (isShort) {
                        raster.setDataElements(x, y, srcColorValuesShort);
                    }
                    else {
                        raster.setDataElements(x, y, srcColorValuesBytes);
                    }
                }
                iis.readBits(padding);
            }
        }
        finally {
            if (iis != null) {
                iis.close();
            }
        }
    }
    
    private static BufferedImage from1Bit(final PDImage pdImage, final Rectangle clipped, final int subsampling, final int width, final int height) throws IOException {
        int currentSubsampling = subsampling;
        final PDColorSpace colorSpace = pdImage.getColorSpace();
        final float[] decode = getDecodeArray(pdImage);
        BufferedImage bim = null;
        final DecodeOptions options = new DecodeOptions(currentSubsampling);
        options.setSourceRegion(clipped);
        InputStream iis = null;
        try {
            iis = pdImage.createInputStream(options);
            int inputWidth;
            int startx;
            int starty;
            int scanWidth;
            int scanHeight;
            if (options.isFilterSubsampled()) {
                inputWidth = width;
                startx = 0;
                starty = 0;
                scanWidth = width;
                scanHeight = height;
                currentSubsampling = 1;
            }
            else {
                inputWidth = pdImage.getWidth();
                startx = clipped.x;
                starty = clipped.y;
                scanWidth = clipped.width;
                scanHeight = clipped.height;
            }
            WritableRaster raster;
            if (colorSpace instanceof PDDeviceGray) {
                bim = new BufferedImage(width, height, 10);
                raster = bim.getRaster();
            }
            else {
                raster = Raster.createBandedRaster(0, width, height, 1, new Point(0, 0));
            }
            final byte[] output = ((DataBufferByte)raster.getDataBuffer()).getData();
            final boolean isIndexed = colorSpace instanceof PDIndexed;
            int rowLen = inputWidth / 8;
            if (inputWidth % 8 > 0) {
                ++rowLen;
            }
            byte value0;
            if (isIndexed || decode[0] < decode[1]) {
                value0 = 0;
                final byte value2 = -1;
            }
            else {
                value0 = -1;
                final byte value2 = 0;
            }
            final byte[] buff = new byte[rowLen];
            int idx = 0;
            for (int y = 0; y < starty + scanHeight; ++y) {
                int x = 0;
                final int readLen = (int)IOUtils.populateBuffer(iis, buff);
                if (y >= starty) {
                    if (y % currentSubsampling <= 0) {
                        for (int r = 0; r < rowLen && r < readLen; ++r) {
                            final int value3 = buff[r];
                            int mask = 128;
                            for (int i = 0; i < 8 && x < startx + scanWidth; ++x, ++i) {
                                final int bit = value3 & mask;
                                mask >>= 1;
                                if (x >= startx && x % currentSubsampling == 0) {
                                    final byte value2;
                                    output[idx++] = ((bit == 0) ? value0 : value2);
                                }
                            }
                        }
                        if (readLen != rowLen) {
                            SampledImageReader.LOG.warn("premature EOF, image will be incomplete");
                            break;
                        }
                    }
                }
            }
            if (bim != null) {
                return bim;
            }
            return colorSpace.toRGBImage(raster);
        }
        finally {
            if (iis != null) {
                iis.close();
            }
        }
    }
    
    private static BufferedImage from8bit(final PDImage pdImage, final WritableRaster raster, final Rectangle clipped, final int subsampling, final int width, final int height) throws IOException {
        int currentSubsampling = subsampling;
        final DecodeOptions options = new DecodeOptions(currentSubsampling);
        options.setSourceRegion(clipped);
        final InputStream input = pdImage.createInputStream(options);
        try {
            int inputWidth;
            int startx;
            int starty;
            int scanWidth;
            int scanHeight;
            if (options.isFilterSubsampled()) {
                inputWidth = width;
                startx = 0;
                starty = 0;
                scanWidth = width;
                scanHeight = height;
                currentSubsampling = 1;
            }
            else {
                inputWidth = pdImage.getWidth();
                startx = clipped.x;
                starty = clipped.y;
                scanWidth = clipped.width;
                scanHeight = clipped.height;
            }
            final int numComponents = pdImage.getColorSpace().getNumberOfComponents();
            final byte[] bank = ((DataBufferByte)raster.getDataBuffer()).getData();
            if (startx == 0 && starty == 0 && scanWidth == width && scanHeight == height && currentSubsampling == 1) {
                final long inputResult = IOUtils.populateBuffer(input, bank);
                if (inputResult != width * height * (long)numComponents) {
                    SampledImageReader.LOG.debug("Tried reading " + width * height * (long)numComponents + " bytes but only " + inputResult + " bytes read");
                }
                return pdImage.getColorSpace().toRGBImage(raster);
            }
            final byte[] tempBytes = new byte[numComponents * inputWidth];
            int i = 0;
            for (int y = 0; y < starty + scanHeight; ++y) {
                IOUtils.populateBuffer(input, tempBytes);
                if (y >= starty) {
                    if (y % currentSubsampling <= 0) {
                        if (currentSubsampling == 1) {
                            System.arraycopy(tempBytes, startx * numComponents, bank, y * inputWidth * numComponents, scanWidth * numComponents);
                        }
                        else {
                            for (int x = startx; x < startx + scanWidth; x += currentSubsampling) {
                                for (int c = 0; c < numComponents; ++c) {
                                    bank[i] = tempBytes[x * numComponents + c];
                                    ++i;
                                }
                            }
                        }
                    }
                }
            }
            return pdImage.getColorSpace().toRGBImage(raster);
        }
        finally {
            IOUtils.closeQuietly(input);
        }
    }
    
    private static BufferedImage fromAny(final PDImage pdImage, final WritableRaster raster, final COSArray colorKey, final Rectangle clipped, final int subsampling, final int width, final int height) throws IOException {
        int currentSubsampling = subsampling;
        final PDColorSpace colorSpace = pdImage.getColorSpace();
        final int numComponents = colorSpace.getNumberOfComponents();
        final int bitsPerComponent = pdImage.getBitsPerComponent();
        final float[] decode = getDecodeArray(pdImage);
        final DecodeOptions options = new DecodeOptions(currentSubsampling);
        options.setSourceRegion(clipped);
        ImageInputStream iis = null;
        try {
            iis = new MemoryCacheImageInputStream(pdImage.createInputStream(options));
            int inputWidth;
            int startx;
            int starty;
            int scanWidth;
            int scanHeight;
            if (options.isFilterSubsampled()) {
                inputWidth = width;
                startx = 0;
                starty = 0;
                scanWidth = width;
                scanHeight = height;
                currentSubsampling = 1;
            }
            else {
                inputWidth = pdImage.getWidth();
                startx = clipped.x;
                starty = clipped.y;
                scanWidth = clipped.width;
                scanHeight = clipped.height;
            }
            final float sampleMax = (float)Math.pow(2.0, bitsPerComponent) - 1.0f;
            final boolean isIndexed = colorSpace instanceof PDIndexed;
            float[] colorKeyRanges = null;
            BufferedImage colorKeyMask = null;
            if (colorKey != null) {
                colorKeyRanges = colorKey.toFloatArray();
                colorKeyMask = new BufferedImage(width, height, 10);
            }
            int padding = 0;
            if (inputWidth * numComponents * bitsPerComponent % 8 > 0) {
                padding = 8 - inputWidth * numComponents * bitsPerComponent % 8;
            }
            final byte[] srcColorValues = new byte[numComponents];
            final byte[] alpha = { 0 };
            for (int y = 0; y < starty + scanHeight; ++y) {
                for (int x = 0; x < startx + scanWidth; ++x) {
                    boolean isMasked = true;
                    for (int c = 0; c < numComponents; ++c) {
                        final int value = (int)iis.readBits(bitsPerComponent);
                        if (colorKeyRanges != null) {
                            isMasked &= (value >= colorKeyRanges[c * 2] && value <= colorKeyRanges[c * 2 + 1]);
                        }
                        final float dMin = decode[c * 2];
                        final float dMax = decode[c * 2 + 1];
                        final float output = dMin + value * ((dMax - dMin) / sampleMax);
                        if (isIndexed) {
                            srcColorValues[c] = (byte)Math.round(output);
                        }
                        else {
                            final int outputByte = Math.round((output - Math.min(dMin, dMax)) / Math.abs(dMax - dMin) * 255.0f);
                            srcColorValues[c] = (byte)outputByte;
                        }
                    }
                    if (x >= startx && y >= starty && x % currentSubsampling == 0 && y % currentSubsampling == 0) {
                        raster.setDataElements((x - startx) / currentSubsampling, (y - starty) / currentSubsampling, srcColorValues);
                        if (colorKeyMask != null) {
                            alpha[0] = (byte)(isMasked ? 255 : 0);
                            colorKeyMask.getRaster().setDataElements((x - startx) / currentSubsampling, (y - starty) / currentSubsampling, alpha);
                        }
                    }
                }
                iis.readBits(padding);
            }
            final BufferedImage rgbImage = colorSpace.toRGBImage(raster);
            if (colorKeyMask != null) {
                return applyColorKeyMask(rgbImage, colorKeyMask);
            }
            return rgbImage;
        }
        finally {
            if (iis != null) {
                iis.close();
            }
        }
    }
    
    private static BufferedImage applyColorKeyMask(final BufferedImage image, final BufferedImage mask) {
        final int width = image.getWidth();
        final int height = image.getHeight();
        final BufferedImage masked = new BufferedImage(width, height, 2);
        final WritableRaster src = image.getRaster();
        final WritableRaster dest = masked.getRaster();
        final WritableRaster alpha = mask.getRaster();
        final float[] rgb = new float[3];
        final float[] rgba = new float[4];
        float[] alphaPixel = null;
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                src.getPixel(x, y, rgb);
                rgba[0] = rgb[0];
                rgba[1] = rgb[1];
                rgba[2] = rgb[2];
                alphaPixel = alpha.getPixel(x, y, alphaPixel);
                rgba[3] = 255.0f - alphaPixel[0];
                dest.setPixel(x, y, rgba);
            }
        }
        return masked;
    }
    
    private static float[] getDecodeArray(final PDImage pdImage) throws IOException {
        final COSArray cosDecode = pdImage.getDecode();
        float[] decode = null;
        if (cosDecode != null) {
            final int numberOfComponents = pdImage.getColorSpace().getNumberOfComponents();
            if (cosDecode.size() != numberOfComponents * 2) {
                if (pdImage.isStencil() && cosDecode.size() >= 2 && cosDecode.get(0) instanceof COSNumber && cosDecode.get(1) instanceof COSNumber) {
                    final float decode2 = ((COSNumber)cosDecode.get(0)).floatValue();
                    final float decode3 = ((COSNumber)cosDecode.get(1)).floatValue();
                    if (decode2 >= 0.0f && decode2 <= 1.0f && decode3 >= 0.0f && decode3 <= 1.0f) {
                        SampledImageReader.LOG.warn("decode array " + cosDecode + " not compatible with color space, using the first two entries");
                        return new float[] { decode2, decode3 };
                    }
                }
                SampledImageReader.LOG.error("decode array " + cosDecode + " not compatible with color space, using default");
            }
            else {
                decode = cosDecode.toFloatArray();
            }
        }
        if (decode == null) {
            return pdImage.getColorSpace().getDefaultDecode(pdImage.getBitsPerComponent());
        }
        return decode;
    }
    
    static {
        LOG = LogFactory.getLog(SampledImageReader.class);
    }
}
