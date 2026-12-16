// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.imageio;

import org.w3c.dom.NodeList;
import javax.imageio.metadata.IIOInvalidTreeException;
import org.w3c.dom.Node;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.ImageWriteParam;
import javax.imageio.stream.ImageOutputStream;
import java.util.Iterator;
import javax.imageio.metadata.IIOMetadata;
import java.awt.image.BufferedImage;
import java.util.List;
import javax.imageio.IIOImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageIO;
import java.io.IOException;
import org.apache.batik.ext.awt.image.spi.ImageWriterParams;
import java.io.OutputStream;
import java.awt.image.RenderedImage;
import javax.imageio.event.IIOWriteWarningListener;
import org.apache.batik.ext.awt.image.spi.ImageWriter;

public class ImageIOImageWriter implements ImageWriter, IIOWriteWarningListener
{
    private String targetMIME;
    
    public ImageIOImageWriter(final String mime) {
        this.targetMIME = mime;
    }
    
    @Override
    public void writeImage(final RenderedImage image, final OutputStream out) throws IOException {
        this.writeImage(image, out, null);
    }
    
    @Override
    public void writeImage(final RenderedImage image, final OutputStream out, final ImageWriterParams params) throws IOException {
        final Iterator iter = ImageIO.getImageWritersByMIMEType(this.getMIMEType());
        javax.imageio.ImageWriter iiowriter = null;
        try {
            iiowriter = iter.next();
            if (iiowriter == null) {
                throw new UnsupportedOperationException("No ImageIO codec for writing " + this.getMIMEType() + " is available!");
            }
            iiowriter.addIIOWriteWarningListener(this);
            ImageOutputStream imgout = null;
            try {
                imgout = ImageIO.createImageOutputStream(out);
                final ImageWriteParam iwParam = this.getDefaultWriteParam(iiowriter, image, params);
                ImageTypeSpecifier type;
                if (iwParam.getDestinationType() != null) {
                    type = iwParam.getDestinationType();
                }
                else {
                    type = ImageTypeSpecifier.createFromRenderedImage(image);
                }
                IIOMetadata meta = iiowriter.getDefaultImageMetadata(type, iwParam);
                if (params != null && meta != null) {
                    meta = this.updateMetadata(meta, params);
                }
                iiowriter.setOutput(imgout);
                final IIOImage iioimg = new IIOImage(image, null, meta);
                iiowriter.write(null, iioimg, iwParam);
            }
            finally {
                if (imgout != null) {
                    imgout.close();
                }
            }
        }
        finally {
            if (iiowriter != null) {
                iiowriter.dispose();
            }
        }
    }
    
    protected ImageWriteParam getDefaultWriteParam(final javax.imageio.ImageWriter iiowriter, final RenderedImage image, final ImageWriterParams params) {
        final ImageWriteParam param = iiowriter.getDefaultWriteParam();
        if (params != null && params.getCompressionMethod() != null) {
            param.setCompressionMode(2);
            param.setCompressionType(params.getCompressionMethod());
        }
        return param;
    }
    
    protected IIOMetadata updateMetadata(final IIOMetadata meta, final ImageWriterParams params) {
        final String stdmeta = "javax_imageio_1.0";
        if (meta.isStandardMetadataFormatSupported()) {
            final IIOMetadataNode root = (IIOMetadataNode)meta.getAsTree("javax_imageio_1.0");
            final IIOMetadataNode dim = getChildNode(root, "Dimension");
            if (params.getResolution() != null) {
                IIOMetadataNode child = getChildNode(dim, "HorizontalPixelSize");
                if (child == null) {
                    child = new IIOMetadataNode("HorizontalPixelSize");
                    dim.appendChild(child);
                }
                child.setAttribute("value", Double.toString(params.getResolution() / 25.4));
                child = getChildNode(dim, "VerticalPixelSize");
                if (child == null) {
                    child = new IIOMetadataNode("VerticalPixelSize");
                    dim.appendChild(child);
                }
                child.setAttribute("value", Double.toString(params.getResolution() / 25.4));
            }
            try {
                meta.mergeTree("javax_imageio_1.0", root);
            }
            catch (final IIOInvalidTreeException e) {
                throw new RuntimeException("Cannot update image metadata: " + e.getMessage());
            }
        }
        return meta;
    }
    
    protected static IIOMetadataNode getChildNode(final Node n, final String name) {
        final NodeList nodes = n.getChildNodes();
        for (int i = 0; i < nodes.getLength(); ++i) {
            final Node child = nodes.item(i);
            if (name.equals(child.getNodeName())) {
                return (IIOMetadataNode)child;
            }
        }
        return null;
    }
    
    @Override
    public String getMIMEType() {
        return this.targetMIME;
    }
    
    @Override
    public void warningOccurred(final javax.imageio.ImageWriter source, final int imageIndex, final String warning) {
        System.err.println("Problem while writing image using ImageI/O: " + warning);
    }
}
