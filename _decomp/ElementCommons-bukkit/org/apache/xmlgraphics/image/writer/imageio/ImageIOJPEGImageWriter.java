// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer.imageio;

import javax.imageio.plugins.jpeg.JPEGImageWriteParam;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOInvalidTreeException;
import org.w3c.dom.Node;
import javax.imageio.metadata.IIOMetadataNode;
import org.apache.xmlgraphics.image.writer.ImageWriterParams;
import javax.imageio.metadata.IIOMetadata;
import java.awt.image.RenderedImage;

public class ImageIOJPEGImageWriter extends ImageIOImageWriter
{
    private static final String JPEG_NATIVE_FORMAT = "javax_imageio_jpeg_image_1.0";
    
    public ImageIOJPEGImageWriter() {
        super("image/jpeg");
    }
    
    @Override
    protected IIOMetadata updateMetadata(final RenderedImage image, IIOMetadata meta, final ImageWriterParams params) {
        if ("javax_imageio_jpeg_image_1.0".equals(meta.getNativeMetadataFormatName())) {
            meta = addAdobeTransform(meta);
            final IIOMetadataNode root = (IIOMetadataNode)meta.getAsTree("javax_imageio_jpeg_image_1.0");
            IIOMetadataNode jv = ImageIOImageWriter.getChildNode(root, "JPEGvariety");
            if (jv == null) {
                jv = new IIOMetadataNode("JPEGvariety");
                root.appendChild(jv);
            }
            if (params.getResolution() != null) {
                IIOMetadataNode child = ImageIOImageWriter.getChildNode(jv, "app0JFIF");
                if (child == null) {
                    child = new IIOMetadataNode("app0JFIF");
                    jv.appendChild(child);
                }
                child.setAttribute("majorVersion", null);
                child.setAttribute("minorVersion", null);
                switch (params.getResolutionUnit()) {
                    case INCH: {
                        child.setAttribute("resUnits", "1");
                        break;
                    }
                    case CENTIMETER: {
                        child.setAttribute("resUnits", "2");
                        break;
                    }
                    default: {
                        child.setAttribute("resUnits", "0");
                        break;
                    }
                }
                child.setAttribute("Xdensity", params.getXResolution().toString());
                child.setAttribute("Ydensity", params.getYResolution().toString());
                child.setAttribute("thumbWidth", null);
                child.setAttribute("thumbHeight", null);
            }
            try {
                meta.setFromTree("javax_imageio_jpeg_image_1.0", root);
            }
            catch (final IIOInvalidTreeException e) {
                throw new RuntimeException("Cannot update image metadata: " + e.getMessage(), e);
            }
        }
        return meta;
    }
    
    private static IIOMetadata addAdobeTransform(final IIOMetadata meta) {
        final IIOMetadataNode root = (IIOMetadataNode)meta.getAsTree("javax_imageio_jpeg_image_1.0");
        final IIOMetadataNode markerSequence = ImageIOImageWriter.getChildNode(root, "markerSequence");
        if (markerSequence == null) {
            throw new RuntimeException("Invalid metadata!");
        }
        IIOMetadataNode adobeTransform = ImageIOImageWriter.getChildNode(markerSequence, "app14Adobe");
        if (adobeTransform == null) {
            adobeTransform = new IIOMetadataNode("app14Adobe");
            adobeTransform.setAttribute("transform", "1");
            adobeTransform.setAttribute("version", "101");
            adobeTransform.setAttribute("flags0", "0");
            adobeTransform.setAttribute("flags1", "0");
            markerSequence.appendChild(adobeTransform);
        }
        else {
            adobeTransform.setAttribute("transform", "1");
        }
        try {
            meta.setFromTree("javax_imageio_jpeg_image_1.0", root);
        }
        catch (final IIOInvalidTreeException e) {
            throw new RuntimeException("Cannot update image metadata: " + e.getMessage(), e);
        }
        return meta;
    }
    
    @Override
    protected ImageWriteParam getDefaultWriteParam(final javax.imageio.ImageWriter iiowriter, final RenderedImage image, final ImageWriterParams params) {
        final JPEGImageWriteParam param = new JPEGImageWriteParam(iiowriter.getLocale());
        return param;
    }
}
