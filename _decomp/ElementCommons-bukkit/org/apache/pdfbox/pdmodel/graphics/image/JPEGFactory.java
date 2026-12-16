// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.image;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.RenderingHints;
import java.awt.image.ColorConvertOp;
import java.awt.color.ColorSpace;
import java.awt.color.ICC_ColorSpace;
import javax.imageio.ImageWriteParam;
import javax.imageio.stream.ImageOutputStream;
import java.io.Closeable;
import java.util.List;
import javax.imageio.IIOImage;
import java.awt.image.RenderedImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.plugins.jpeg.JPEGImageWriteParam;
import javax.imageio.ImageWriter;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.awt.image.WritableRaster;
import java.awt.image.BufferedImage;
import javax.xml.xpath.XPath;
import javax.imageio.metadata.IIOMetadata;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Element;
import java.awt.image.Raster;
import javax.imageio.stream.ImageInputStream;
import java.util.Iterator;
import javax.imageio.ImageReadParam;
import org.apache.pdfbox.filter.MissingImageReaderException;
import javax.imageio.ImageReader;
import javax.imageio.ImageIO;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.apache.pdfbox.io.IOUtils;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class JPEGFactory
{
    private static final Log LOG;
    
    private JPEGFactory() {
    }
    
    public static PDImageXObject createFromStream(final PDDocument document, final InputStream stream) throws IOException {
        return createFromByteArray(document, IOUtils.toByteArray(stream));
    }
    
    public static PDImageXObject createFromByteArray(final PDDocument document, final byte[] byteArray) throws IOException {
        final ByteArrayInputStream byteStream = new ByteArrayInputStream(byteArray);
        final Dimensions meta = retrieveDimensions(byteStream);
        PDColorSpace colorSpace = null;
        switch (meta.numComponents) {
            case 1: {
                colorSpace = PDDeviceGray.INSTANCE;
                break;
            }
            case 3: {
                colorSpace = PDDeviceRGB.INSTANCE;
                break;
            }
            case 4: {
                colorSpace = PDDeviceCMYK.INSTANCE;
                break;
            }
            default: {
                throw new UnsupportedOperationException("number of data elements not supported: " + meta.numComponents);
            }
        }
        final PDImageXObject pdImage = new PDImageXObject(document, byteStream, COSName.DCT_DECODE, meta.width, meta.height, 8, colorSpace);
        if (colorSpace instanceof PDDeviceCMYK) {
            final COSArray decode = new COSArray();
            decode.add(COSInteger.ONE);
            decode.add(COSInteger.ZERO);
            decode.add(COSInteger.ONE);
            decode.add(COSInteger.ZERO);
            decode.add(COSInteger.ONE);
            decode.add(COSInteger.ZERO);
            decode.add(COSInteger.ONE);
            decode.add(COSInteger.ZERO);
            pdImage.setDecode(decode);
        }
        return pdImage;
    }
    
    private static Dimensions retrieveDimensions(final ByteArrayInputStream stream) throws IOException {
        final Iterator<ImageReader> readers = ImageIO.getImageReadersByFormatName("JPEG");
        ImageReader reader = null;
        while (readers.hasNext()) {
            reader = readers.next();
            if (reader.canReadRaster()) {
                break;
            }
        }
        if (reader == null) {
            throw new MissingImageReaderException("Cannot read JPEG image: a suitable JAI I/O image filter is not installed");
        }
        ImageInputStream iis = null;
        try {
            iis = ImageIO.createImageInputStream(stream);
            reader.setInput(iis);
            final Dimensions meta = new Dimensions();
            meta.width = reader.getWidth(0);
            meta.height = reader.getHeight(0);
            try {
                meta.numComponents = getNumComponentsFromImageMetadata(reader);
                if (meta.numComponents != 0) {
                    return meta;
                }
                JPEGFactory.LOG.warn("No image metadata, will decode image and use raster size");
            }
            catch (final IOException ex) {
                JPEGFactory.LOG.warn("Error reading image metadata, will decode image and use raster size", ex);
            }
            ImageIO.setUseCache(false);
            final Raster raster = reader.readRaster(0, null);
            meta.numComponents = raster.getNumDataElements();
            return meta;
        }
        finally {
            if (iis != null) {
                iis.close();
            }
            stream.reset();
            reader.dispose();
        }
    }
    
    private static int getNumComponentsFromImageMetadata(final ImageReader reader) throws IOException {
        final IIOMetadata imageMetadata = reader.getImageMetadata(0);
        if (imageMetadata == null) {
            return 0;
        }
        final Element root = (Element)imageMetadata.getAsTree("javax_imageio_jpeg_image_1.0");
        if (root == null) {
            return 0;
        }
        try {
            final XPath xpath = XPathFactory.newInstance().newXPath();
            final String numScanComponents = xpath.evaluate("markerSequence/sos/@numScanComponents", root);
            if (numScanComponents.isEmpty()) {
                return 0;
            }
            return Integer.parseInt(numScanComponents);
        }
        catch (final NumberFormatException ex) {
            JPEGFactory.LOG.warn(ex.getMessage(), ex);
            return 0;
        }
        catch (final XPathExpressionException ex2) {
            JPEGFactory.LOG.warn(ex2.getMessage(), ex2);
            return 0;
        }
    }
    
    public static PDImageXObject createFromImage(final PDDocument document, final BufferedImage image) throws IOException {
        return createFromImage(document, image, 0.75f);
    }
    
    public static PDImageXObject createFromImage(final PDDocument document, final BufferedImage image, final float quality) throws IOException {
        return createFromImage(document, image, quality, 72);
    }
    
    public static PDImageXObject createFromImage(final PDDocument document, final BufferedImage image, final float quality, final int dpi) throws IOException {
        return createJPEG(document, image, quality, dpi);
    }
    
    private static BufferedImage getAlphaImage(final BufferedImage image) {
        if (!image.getColorModel().hasAlpha()) {
            return null;
        }
        if (image.getTransparency() == 2) {
            throw new UnsupportedOperationException("BITMASK Transparency JPEG compression is not useful, use LosslessImageFactory instead");
        }
        final WritableRaster alphaRaster = image.getAlphaRaster();
        if (alphaRaster == null) {
            return null;
        }
        final BufferedImage alphaImage = new BufferedImage(image.getWidth(), image.getHeight(), 10);
        alphaImage.setData(alphaRaster);
        return alphaImage;
    }
    
    private static PDImageXObject createJPEG(final PDDocument document, final BufferedImage image, final float quality, final int dpi) throws IOException {
        final BufferedImage awtColorImage = getColorImage(image);
        final BufferedImage awtAlphaImage = getAlphaImage(image);
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        encodeImageToJPEGStream(awtColorImage, quality, dpi, baos);
        final ByteArrayInputStream byteStream = new ByteArrayInputStream(baos.toByteArray());
        final PDImageXObject pdImage = new PDImageXObject(document, byteStream, COSName.DCT_DECODE, awtColorImage.getWidth(), awtColorImage.getHeight(), 8, getColorSpaceFromAWT(awtColorImage));
        if (awtAlphaImage != null) {
            final PDImage xAlpha = createFromImage(document, awtAlphaImage, quality);
            pdImage.getCOSObject().setItem(COSName.SMASK, xAlpha);
        }
        return pdImage;
    }
    
    private static ImageWriter getJPEGImageWriter() throws IOException {
        ImageWriter writer = null;
        final Iterator<ImageWriter> writers = ImageIO.getImageWritersBySuffix("jpeg");
        while (writers.hasNext()) {
            if (writer != null) {
                writer.dispose();
            }
            writer = writers.next();
            if (writer == null) {
                continue;
            }
            if (writer.getDefaultWriteParam() instanceof JPEGImageWriteParam) {
                return writer;
            }
        }
        throw new IOException("No ImageWriter found for JPEG format");
    }
    
    private static void encodeImageToJPEGStream(final BufferedImage image, final float quality, final int dpi, final OutputStream out) throws IOException {
        ImageOutputStream ios = null;
        ImageWriter imageWriter = null;
        try {
            imageWriter = getJPEGImageWriter();
            ios = ImageIO.createImageOutputStream(out);
            imageWriter.setOutput(ios);
            final ImageWriteParam jpegParam = imageWriter.getDefaultWriteParam();
            jpegParam.setCompressionMode(2);
            jpegParam.setCompressionQuality(quality);
            final ImageTypeSpecifier imageTypeSpecifier = new ImageTypeSpecifier(image);
            final IIOMetadata data = imageWriter.getDefaultImageMetadata(imageTypeSpecifier, jpegParam);
            final Element tree = (Element)data.getAsTree("javax_imageio_jpeg_image_1.0");
            final Element jfif = (Element)tree.getElementsByTagName("app0JFIF").item(0);
            jfif.setAttribute("Xdensity", Integer.toString(dpi));
            jfif.setAttribute("Ydensity", Integer.toString(dpi));
            jfif.setAttribute("resUnits", "1");
            imageWriter.write(data, new IIOImage(image, null, null), jpegParam);
        }
        finally {
            IOUtils.closeQuietly(out);
            if (ios != null) {
                ios.close();
            }
            if (imageWriter != null) {
                imageWriter.dispose();
            }
        }
    }
    
    private static PDColorSpace getColorSpaceFromAWT(final BufferedImage awtImage) {
        if (awtImage.getColorModel().getNumComponents() == 1) {
            return PDDeviceGray.INSTANCE;
        }
        final ColorSpace awtColorSpace = awtImage.getColorModel().getColorSpace();
        if (awtColorSpace instanceof ICC_ColorSpace && !awtColorSpace.isCS_sRGB()) {
            throw new UnsupportedOperationException("ICC color spaces not implemented");
        }
        switch (awtColorSpace.getType()) {
            case 5: {
                return PDDeviceRGB.INSTANCE;
            }
            case 6: {
                return PDDeviceGray.INSTANCE;
            }
            case 9: {
                return PDDeviceCMYK.INSTANCE;
            }
            default: {
                throw new UnsupportedOperationException("color space not implemented: " + awtColorSpace.getType());
            }
        }
    }
    
    private static BufferedImage getColorImage(final BufferedImage image) {
        if (!image.getColorModel().hasAlpha()) {
            return image;
        }
        if (image.getColorModel().getColorSpace().getType() != 5) {
            throw new UnsupportedOperationException("only RGB color spaces are implemented");
        }
        final BufferedImage rgbImage = new BufferedImage(image.getWidth(), image.getHeight(), 5);
        return new ColorConvertOp(null).filter(image, rgbImage);
    }
    
    static {
        LOG = LogFactory.getLog(JPEGFactory.class);
    }
    
    private static class Dimensions
    {
        private int width;
        private int height;
        private int numComponents;
    }
}
