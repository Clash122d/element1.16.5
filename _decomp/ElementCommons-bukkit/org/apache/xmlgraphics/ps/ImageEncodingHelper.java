// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps;

import org.apache.xmlgraphics.image.GraphicsUtil;
import java.awt.image.SampleModel;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.ComponentColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.awt.image.DirectColorModel;
import java.awt.color.ColorSpace;
import java.awt.image.Raster;
import java.io.IOException;
import java.io.OutputStream;
import java.awt.image.RenderedImage;
import java.awt.image.ColorModel;

public class ImageEncodingHelper
{
    private static final ColorModel DEFAULT_RGB_COLOR_MODEL;
    private final RenderedImage image;
    private ColorModel encodedColorModel;
    private boolean firstTileDump;
    private boolean enableCMYK;
    private boolean isBGR;
    private boolean isKMYC;
    private boolean outputbw;
    private boolean bwinvert;
    
    public ImageEncodingHelper(final RenderedImage image) {
        this(image, true);
        this.outputbw = true;
    }
    
    public ImageEncodingHelper(final RenderedImage image, final boolean enableCMYK) {
        this.image = image;
        this.enableCMYK = enableCMYK;
        this.determineEncodedColorModel();
    }
    
    public RenderedImage getImage() {
        return this.image;
    }
    
    public ColorModel getNativeColorModel() {
        return this.getImage().getColorModel();
    }
    
    public ColorModel getEncodedColorModel() {
        return this.encodedColorModel;
    }
    
    public boolean hasAlpha() {
        return this.image.getColorModel().hasAlpha();
    }
    
    public boolean isConverted() {
        return this.getNativeColorModel() != this.getEncodedColorModel();
    }
    
    private void writeRGBTo(final OutputStream out) throws IOException {
        final boolean encoded = encodeRenderedImageWithDirectColorModelAsRGB(this.image, out);
        if (encoded) {
            return;
        }
        encodeRenderedImageAsRGB(this.image, out, this.outputbw, this.bwinvert);
    }
    
    public static void encodeRenderedImageAsRGB(final RenderedImage image, final OutputStream out) throws IOException {
        encodeRenderedImageAsRGB(image, out, false, false);
    }
    
    public static void encodeRenderedImageAsRGB(final RenderedImage image, final OutputStream out, final boolean outputbw, final boolean bwinvert) throws IOException {
        final Raster raster = getRaster(image);
        final int nbands = raster.getNumBands();
        final int dataType = raster.getDataBuffer().getDataType();
        Object data = null;
        switch (dataType) {
            case 0: {
                data = new byte[nbands];
                break;
            }
            case 1: {
                data = null;
                break;
            }
            case 3: {
                data = new int[nbands];
                break;
            }
            case 4: {
                data = new float[nbands];
                break;
            }
            case 5: {
                data = new double[nbands];
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown data buffer type: " + dataType);
            }
        }
        final ColorModel colorModel = image.getColorModel();
        final int w = image.getWidth();
        final int h = image.getHeight();
        int numDataElements = 3;
        if (colorModel.getPixelSize() == 1 && outputbw) {
            numDataElements = 1;
        }
        final byte[] buf = new byte[w * numDataElements];
        for (int y = 0; y < h; ++y) {
            int idx = -1;
            for (int x = 0; x < w; ++x) {
                int rgb = colorModel.getRGB(raster.getDataElements(x, y, data));
                if (numDataElements > 1) {
                    buf[++idx] = (byte)(rgb >> 16);
                    buf[++idx] = (byte)(rgb >> 8);
                }
                else if (bwinvert && rgb == -1) {
                    rgb = 1;
                }
                buf[++idx] = (byte)rgb;
            }
            out.write(buf);
        }
    }
    
    public static boolean encodeRenderedImageWithDirectColorModelAsRGB(final RenderedImage image, final OutputStream out) throws IOException {
        final ColorModel cm = image.getColorModel();
        if (cm.getColorSpace() != ColorSpace.getInstance(1000)) {
            return false;
        }
        if (!(cm instanceof DirectColorModel)) {
            return false;
        }
        final DirectColorModel dcm = (DirectColorModel)cm;
        final int[] templateMasks = { 16711680, 65280, 255, -16777216 };
        final int[] masks = dcm.getMasks();
        if (!Arrays.equals(templateMasks, masks)) {
            return false;
        }
        final Raster raster = getRaster(image);
        final int dataType = raster.getDataBuffer().getDataType();
        if (dataType != 3) {
            return false;
        }
        final int w = image.getWidth();
        final int h = image.getHeight();
        final int[] data = new int[w];
        final byte[] buf = new byte[w * 3];
        for (int y = 0; y < h; ++y) {
            int idx = -1;
            raster.getDataElements(0, y, w, 1, data);
            for (final int rgb : data) {
                buf[++idx] = (byte)(rgb >> 16);
                buf[++idx] = (byte)(rgb >> 8);
                buf[++idx] = (byte)rgb;
            }
            out.write(buf);
        }
        return true;
    }
    
    private static Raster getRaster(final RenderedImage image) {
        if (image instanceof BufferedImage) {
            return ((BufferedImage)image).getRaster();
        }
        return image.getData();
    }
    
    public static void encodeRGBAsGrayScale(final byte[] raw, final int width, final int height, final int bitsPerPixel, final OutputStream out) throws IOException {
        final int pixelsPerByte = 8 / bitsPerPixel;
        int bytewidth = width / pixelsPerByte;
        if (width % pixelsPerByte != 0) {
            ++bytewidth;
        }
        final byte[] linedata = new byte[bytewidth];
        for (int y = 0; y < height; ++y) {
            byte ib = 0;
            for (int i = 3 * y * width, x = 0; x < width; ++x, i += 3) {
                double greyVal = 0.212671 * (raw[i] & 0xFF) + 0.71516 * (raw[i + 1] & 0xFF) + 0.072169 * (raw[i + 2] & 0xFF);
                switch (bitsPerPixel) {
                    case 1: {
                        if (greyVal < 128.0) {
                            ib |= (byte)(1 << 7 - x % 8);
                            break;
                        }
                        break;
                    }
                    case 4: {
                        greyVal /= 16.0;
                        ib |= (byte)((byte)greyVal << (1 - x % 2) * 4);
                        break;
                    }
                    case 8: {
                        ib = (byte)greyVal;
                        break;
                    }
                    default: {
                        throw new UnsupportedOperationException("Unsupported bits per pixel: " + bitsPerPixel);
                    }
                }
                if (x % pixelsPerByte == pixelsPerByte - 1 || x + 1 == width) {
                    linedata[x / pixelsPerByte] = ib;
                    ib = 0;
                }
            }
            out.write(linedata);
        }
    }
    
    private boolean optimizedWriteTo(final OutputStream out) throws IOException {
        if (this.firstTileDump) {
            final Raster raster = this.image.getTile(0, 0);
            final DataBuffer buffer = raster.getDataBuffer();
            if (buffer instanceof DataBufferByte) {
                final byte[] bytes = ((DataBufferByte)buffer).getData();
                if (this.isBGR) {
                    final byte[] bytesPermutated = new byte[bytes.length];
                    for (int i = 0; i < bytes.length; i += 3) {
                        bytesPermutated[i] = bytes[i + 2];
                        bytesPermutated[i + 1] = bytes[i + 1];
                        bytesPermutated[i + 2] = bytes[i];
                    }
                    out.write(bytesPermutated);
                }
                else if (this.isKMYC) {
                    final byte[] bytesPermutated = new byte[bytes.length];
                    for (int i = 0; i < bytes.length; i += 4) {
                        bytesPermutated[i] = bytes[i + 3];
                        bytesPermutated[i + 1] = bytes[i + 2];
                        bytesPermutated[i + 2] = bytes[i + 1];
                        bytesPermutated[i + 3] = bytes[i];
                    }
                    out.write(bytesPermutated);
                }
                else {
                    out.write(bytes);
                }
                return true;
            }
        }
        return false;
    }
    
    protected boolean isMultiTile() {
        final int tilesX = this.image.getNumXTiles();
        final int tilesY = this.image.getNumYTiles();
        return tilesX != 1 || tilesY != 1;
    }
    
    protected void determineEncodedColorModel() {
        this.firstTileDump = false;
        this.encodedColorModel = ImageEncodingHelper.DEFAULT_RGB_COLOR_MODEL;
        final ColorModel cm = this.image.getColorModel();
        final ColorSpace cs = cm.getColorSpace();
        final int numComponents = cm.getNumComponents();
        if (!this.isMultiTile()) {
            if (numComponents == 1 && cs.getType() == 6) {
                if (cm.getTransferType() == 0) {
                    this.firstTileDump = true;
                    this.encodedColorModel = cm;
                }
            }
            else if (cm instanceof IndexColorModel) {
                if (cm.getTransferType() == 0) {
                    this.firstTileDump = true;
                    this.encodedColorModel = cm;
                }
            }
            else if (cm instanceof ComponentColorModel && (numComponents == 3 || (this.enableCMYK && numComponents == 4)) && !cm.hasAlpha()) {
                final Raster raster = this.image.getTile(0, 0);
                final DataBuffer buffer = raster.getDataBuffer();
                final SampleModel sampleModel = raster.getSampleModel();
                if (sampleModel instanceof PixelInterleavedSampleModel) {
                    final PixelInterleavedSampleModel piSampleModel = (PixelInterleavedSampleModel)sampleModel;
                    final int[] offsets = piSampleModel.getBandOffsets();
                    for (int i = 0; i < offsets.length; ++i) {
                        if (offsets[i] != i && offsets[i] != offsets.length - 1 - i) {
                            return;
                        }
                    }
                    this.isBGR = false;
                    if (offsets.length == 3 && offsets[0] == 2 && offsets[1] == 1 && offsets[2] == 0) {
                        this.isBGR = true;
                    }
                    if (offsets.length == 4 && offsets[0] == 3 && offsets[1] == 2 && offsets[2] == 1 && offsets[3] == 0) {
                        this.isKMYC = true;
                    }
                }
                if (cm.getTransferType() == 0 && buffer.getOffset() == 0 && buffer.getNumBanks() == 1) {
                    this.firstTileDump = true;
                    this.encodedColorModel = cm;
                }
            }
        }
    }
    
    public void encode(final OutputStream out) throws IOException {
        if (!this.isConverted() && this.optimizedWriteTo(out)) {
            return;
        }
        this.writeRGBTo(out);
    }
    
    public void encodeAlpha(final OutputStream out) throws IOException {
        if (!this.hasAlpha()) {
            throw new IllegalStateException("Image doesn't have an alpha channel");
        }
        final Raster alpha = GraphicsUtil.getAlphaRaster(this.image);
        final DataBuffer buffer = alpha.getDataBuffer();
        if (buffer instanceof DataBufferByte) {
            out.write(((DataBufferByte)buffer).getData());
            return;
        }
        throw new UnsupportedOperationException("Alpha raster not supported: " + buffer.getClass().getName());
    }
    
    public static void encodePackedColorComponents(final RenderedImage image, final OutputStream out) throws IOException {
        final ImageEncodingHelper helper = new ImageEncodingHelper(image);
        helper.encode(out);
    }
    
    public static ImageEncoder createRenderedImageEncoder(final RenderedImage img) {
        return new RenderedImageEncoder(img);
    }
    
    public void setBWInvert(final boolean v) {
        this.bwinvert = v;
    }
    
    static {
        DEFAULT_RGB_COLOR_MODEL = new ComponentColorModel(ColorSpace.getInstance(1000), false, false, 1, 0);
    }
    
    private static class RenderedImageEncoder implements ImageEncoder
    {
        private final RenderedImage img;
        
        public RenderedImageEncoder(final RenderedImage img) {
            this.img = img;
        }
        
        @Override
        public void writeTo(final OutputStream out) throws IOException {
            ImageEncodingHelper.encodePackedColorComponents(this.img, out);
        }
        
        @Override
        public String getImplicitFilter() {
            return null;
        }
    }
}
