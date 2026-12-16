// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import javax.imageio.metadata.IIOMetadataNode;
import java.awt.image.WritableRaster;
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;
import javax.imageio.metadata.IIOMetadata;
import java.io.IOException;
import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import javax.imageio.ImageReadParam;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.ImageReader;
import java.awt.image.DataBufferByte;
import javax.imageio.IIOException;
import javax.imageio.ImageIO;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class DCTFilter extends Filter
{
    private static final Log LOG;
    private static final int POS_TRANSFORM = 11;
    private static final String ADOBE = "Adobe";
    
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index, final DecodeOptions options) throws IOException {
        final ImageReader reader = Filter.findImageReader("JPEG", "a suitable JAI I/O image filter is not installed");
        ImageInputStream iis = null;
        try {
            iis = ImageIO.createImageInputStream(encoded);
            if (iis.read() != 10) {
                iis.seek(0L);
            }
            reader.setInput(iis);
            final ImageReadParam irp = reader.getDefaultReadParam();
            irp.setSourceSubsampling(options.getSubsamplingX(), options.getSubsamplingY(), options.getSubsamplingOffsetX(), options.getSubsamplingOffsetY());
            irp.setSourceRegion(options.getSourceRegion());
            options.setFilterSubsampled(true);
            final String numChannels = this.getNumChannels(reader);
            ImageIO.setUseCache(false);
            Raster raster = null;
            Label_0168: {
                if (!"3".equals(numChannels)) {
                    if (!numChannels.isEmpty()) {
                        raster = reader.readRaster(0, irp);
                        break Label_0168;
                    }
                }
                try {
                    final BufferedImage image = reader.read(0, irp);
                    raster = image.getRaster();
                }
                catch (final IIOException e) {
                    raster = reader.readRaster(0, irp);
                }
            }
            if (raster.getNumBands() == 4) {
                Integer transform;
                try {
                    transform = this.getAdobeTransform(reader.getImageMetadata(0));
                }
                catch (final IIOException e2) {
                    transform = this.getAdobeTransformByBruteForce(iis);
                }
                catch (final NegativeArraySizeException e3) {
                    transform = this.getAdobeTransformByBruteForce(iis);
                }
                final int colorTransform = (transform != null) ? transform : 0;
                switch (colorTransform) {
                    case 0: {
                        break;
                    }
                    case 1: {
                        raster = this.fromYCbCrtoCMYK(raster);
                        break;
                    }
                    case 2: {
                        raster = this.fromYCCKtoCMYK(raster);
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("Unknown colorTransform");
                    }
                }
            }
            else if (raster.getNumBands() == 3) {
                raster = this.fromBGRtoRGB(raster);
            }
            final DataBufferByte dataBuffer = (DataBufferByte)raster.getDataBuffer();
            decoded.write(dataBuffer.getData());
        }
        finally {
            if (iis != null) {
                iis.close();
            }
            reader.dispose();
        }
        return new DecodeResult(parameters);
    }
    
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index) throws IOException {
        return this.decode(encoded, decoded, parameters, index, DecodeOptions.DEFAULT);
    }
    
    private Integer getAdobeTransform(final IIOMetadata metadata) {
        final Element tree = (Element)metadata.getAsTree("javax_imageio_jpeg_image_1.0");
        final Element markerSequence = (Element)tree.getElementsByTagName("markerSequence").item(0);
        final NodeList app14AdobeNodeList = markerSequence.getElementsByTagName("app14Adobe");
        if (app14AdobeNodeList != null && app14AdobeNodeList.getLength() > 0) {
            final Element adobe = (Element)app14AdobeNodeList.item(0);
            return Integer.parseInt(adobe.getAttribute("transform"));
        }
        return 0;
    }
    
    private int getAdobeTransformByBruteForce(final ImageInputStream iis) throws IOException {
        int a = 0;
        iis.seek(0L);
        int by;
        while ((by = iis.read()) != -1) {
            if ("Adobe".charAt(a) == by) {
                if (++a != "Adobe".length()) {
                    continue;
                }
                a = 0;
                final long afterAdobePos = iis.getStreamPosition();
                iis.seek(iis.getStreamPosition() - 9L);
                final int tag = iis.readUnsignedShort();
                if (tag != 65518) {
                    iis.seek(afterAdobePos);
                }
                else {
                    final int len = iis.readUnsignedShort();
                    if (len < 12) {
                        continue;
                    }
                    final byte[] app14 = new byte[Math.max(len, 12)];
                    if (iis.read(app14) >= 12) {
                        return app14[11];
                    }
                    continue;
                }
            }
            else {
                a = 0;
            }
        }
        return 0;
    }
    
    private WritableRaster fromYCCKtoCMYK(final Raster raster) {
        final WritableRaster writableRaster = raster.createCompatibleWritableRaster();
        final int[] value = new int[4];
        for (int y = 0, height = raster.getHeight(); y < height; ++y) {
            for (int x = 0, width = raster.getWidth(); x < width; ++x) {
                raster.getPixel(x, y, value);
                final float Y = (float)value[0];
                final float Cb = (float)value[1];
                final float Cr = (float)value[2];
                final float K = (float)value[3];
                final int r = this.clamp(Y + 1.402f * Cr - 179.456f);
                final int g = this.clamp(Y - 0.34414f * Cb - 0.71414f * Cr + 135.45984f);
                final int b = this.clamp(Y + 1.772f * Cb - 226.816f);
                final int cyan = 255 - r;
                final int magenta = 255 - g;
                final int yellow = 255 - b;
                value[0] = cyan;
                value[1] = magenta;
                value[2] = yellow;
                value[3] = (int)K;
                writableRaster.setPixel(x, y, value);
            }
        }
        return writableRaster;
    }
    
    private WritableRaster fromYCbCrtoCMYK(final Raster raster) {
        final WritableRaster writableRaster = raster.createCompatibleWritableRaster();
        final int[] value = new int[4];
        for (int y = 0, height = raster.getHeight(); y < height; ++y) {
            for (int x = 0, width = raster.getWidth(); x < width; ++x) {
                raster.getPixel(x, y, value);
                final float Y = (float)value[0];
                final float Cb = (float)value[1];
                final float Cr = (float)value[2];
                final float K = (float)value[3];
                final int r = this.clamp(1.164f * (Y - 16.0f) + 1.596f * (Cr - 128.0f));
                final int g = this.clamp(1.164f * (Y - 16.0f) + -0.392f * (Cb - 128.0f) + -0.813f * (Cr - 128.0f));
                final int b = this.clamp(1.164f * (Y - 16.0f) + 2.017f * (Cb - 128.0f));
                final int cyan = 255 - r;
                final int magenta = 255 - g;
                final int yellow = 255 - b;
                value[0] = cyan;
                value[1] = magenta;
                value[2] = yellow;
                value[3] = (int)K;
                writableRaster.setPixel(x, y, value);
            }
        }
        return writableRaster;
    }
    
    private WritableRaster fromBGRtoRGB(final Raster raster) {
        final WritableRaster writableRaster = raster.createCompatibleWritableRaster();
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        final int w3 = width * 3;
        final int[] tab = new int[w3];
        for (int y = 0; y < height; ++y) {
            raster.getPixels(0, y, width, 1, tab);
            for (int off = 0; off < w3; off += 3) {
                final int tmp = tab[off];
                tab[off] = tab[off + 2];
                tab[off + 2] = tmp;
            }
            writableRaster.setPixels(0, y, width, 1, tab);
        }
        return writableRaster;
    }
    
    private String getNumChannels(final ImageReader reader) {
        try {
            final IIOMetadata imageMetadata = reader.getImageMetadata(0);
            if (imageMetadata == null) {
                return "";
            }
            final IIOMetadataNode metaTree = (IIOMetadataNode)imageMetadata.getAsTree("javax_imageio_1.0");
            final Element numChannelsItem = (Element)metaTree.getElementsByTagName("NumChannels").item(0);
            if (numChannelsItem == null) {
                return "";
            }
            return numChannelsItem.getAttribute("value");
        }
        catch (final IOException e) {
            return "";
        }
        catch (final NegativeArraySizeException e2) {
            return "";
        }
    }
    
    private int clamp(final float value) {
        return (int)((value < 0.0f) ? 0.0f : ((value > 255.0f) ? 255.0f : value));
    }
    
    @Override
    protected void encode(final InputStream input, final OutputStream encoded, final COSDictionary parameters) throws IOException {
        throw new UnsupportedOperationException("DCTFilter encoding not implemented, use the JPEGFactory methods instead");
    }
    
    static {
        LOG = LogFactory.getLog(DCTFilter.class);
    }
}
