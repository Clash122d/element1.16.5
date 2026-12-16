// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import javax.imageio.ImageReadParam;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.ImageReader;
import org.apache.pdfbox.pdmodel.graphics.color.PDJPXColorSpace;
import java.awt.color.ColorSpace;
import java.awt.image.IndexColorModel;
import java.awt.image.MultiPixelPackedSampleModel;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import javax.imageio.stream.MemoryCacheImageInputStream;
import java.awt.image.Raster;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.awt.image.DataBufferUShort;
import java.awt.image.DataBufferByte;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.InputStream;

public final class JPXFilter extends Filter
{
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index, final DecodeOptions options) throws IOException {
        final DecodeResult result = new DecodeResult(new COSDictionary());
        result.getParameters().addAll(parameters);
        final BufferedImage image = this.readJPX(encoded, options, result);
        final Raster raster = image.getRaster();
        switch (raster.getDataBuffer().getDataType()) {
            case 0: {
                final DataBufferByte byteBuffer = (DataBufferByte)raster.getDataBuffer();
                decoded.write(byteBuffer.getData());
                return result;
            }
            case 1: {
                final DataBufferUShort wordBuffer = (DataBufferUShort)raster.getDataBuffer();
                for (final short w : wordBuffer.getData()) {
                    decoded.write(w >> 8);
                    decoded.write(w);
                }
                return result;
            }
            case 3: {
                final int[] ar = new int[raster.getNumBands()];
                for (int y = 0; y < image.getHeight(); ++y) {
                    for (int x = 0; x < image.getWidth(); ++x) {
                        raster.getPixel(x, y, ar);
                        for (int i = 0; i < ar.length; ++i) {
                            decoded.write(ar[i]);
                        }
                    }
                }
                return result;
            }
            default: {
                throw new IOException("Data type " + raster.getDataBuffer().getDataType() + " not implemented");
            }
        }
    }
    
    @Override
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index) throws IOException {
        return this.decode(encoded, decoded, parameters, index, DecodeOptions.DEFAULT);
    }
    
    private BufferedImage readJPX(final InputStream input, final DecodeOptions options, final DecodeResult result) throws IOException {
        final ImageReader reader = Filter.findImageReader("JPEG2000", "Java Advanced Imaging (JAI) Image I/O Tools are not installed");
        ImageInputStream iis = null;
        try {
            iis = new MemoryCacheImageInputStream(input);
            reader.setInput(iis, true, true);
            final ImageReadParam irp = reader.getDefaultReadParam();
            irp.setSourceRegion(options.getSourceRegion());
            irp.setSourceSubsampling(options.getSubsamplingX(), options.getSubsamplingY(), options.getSubsamplingOffsetX(), options.getSubsamplingOffsetY());
            options.setFilterSubsampled(true);
            BufferedImage image;
            try {
                image = reader.read(0, irp);
            }
            catch (final Exception e) {
                throw new IOException("Could not read JPEG 2000 (JPX) image", e);
            }
            final COSDictionary parameters = result.getParameters();
            final int bpc = image.getColorModel().getPixelSize() / image.getRaster().getNumBands();
            parameters.setInt(COSName.BITS_PER_COMPONENT, bpc);
            if (!parameters.getBoolean(COSName.IMAGE_MASK, false)) {
                parameters.setItem(COSName.DECODE, null);
            }
            parameters.setInt(COSName.WIDTH, reader.getWidth(0));
            parameters.setInt(COSName.HEIGHT, reader.getHeight(0));
            if (!parameters.containsKey(COSName.COLORSPACE)) {
                if (image.getSampleModel() instanceof MultiPixelPackedSampleModel && image.getColorModel().getPixelSize() == 1 && image.getRaster().getNumBands() == 1 && image.getColorModel() instanceof IndexColorModel) {
                    result.setColorSpace(new PDJPXColorSpace(ColorSpace.getInstance(1003)));
                }
                else {
                    result.setColorSpace(new PDJPXColorSpace(image.getColorModel().getColorSpace()));
                }
            }
            return image;
        }
        finally {
            if (iis != null) {
                iis.close();
            }
            reader.dispose();
        }
    }
    
    @Override
    protected void encode(final InputStream input, final OutputStream encoded, final COSDictionary parameters) throws IOException {
        throw new UnsupportedOperationException("JPX encoding not implemented");
    }
}
