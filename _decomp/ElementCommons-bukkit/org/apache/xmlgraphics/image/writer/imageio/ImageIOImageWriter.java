// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer.imageio;

import org.apache.xmlgraphics.image.writer.MultiImageWriter;
import org.w3c.dom.NodeList;
import javax.imageio.metadata.IIOInvalidTreeException;
import org.w3c.dom.Node;
import javax.imageio.metadata.IIOMetadataNode;
import org.apache.xmlgraphics.image.writer.ResolutionUnit;
import java.util.Iterator;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.ImageWriteParam;
import javax.imageio.stream.ImageOutputStream;
import java.awt.image.BufferedImage;
import java.util.List;
import javax.imageio.IIOImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageIO;
import java.io.IOException;
import org.apache.xmlgraphics.image.writer.ImageWriterParams;
import java.io.OutputStream;
import java.awt.image.RenderedImage;
import javax.imageio.event.IIOWriteWarningListener;
import org.apache.xmlgraphics.image.writer.ImageWriter;

public class ImageIOImageWriter implements ImageWriter, IIOWriteWarningListener
{
    private static final String DIMENSION = "Dimension";
    private static final String VERTICAL_PIXEL_SIZE = "VerticalPixelSize";
    private static final String HORIZONTAL_PIXEL_SIZE = "HorizontalPixelSize";
    private static final String STANDARD_METADATA_FORMAT = "javax_imageio_1.0";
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
        final javax.imageio.ImageWriter iiowriter = this.getIIOImageWriter();
        iiowriter.addIIOWriteWarningListener(this);
        final ImageOutputStream imgout = ImageIO.createImageOutputStream(out);
        try {
            final ImageWriteParam iwParam = this.getDefaultWriteParam(iiowriter, image, params);
            final IIOMetadata streamMetadata = this.createStreamMetadata(iiowriter, iwParam, params);
            ImageTypeSpecifier type;
            if (iwParam.getDestinationType() != null) {
                type = iwParam.getDestinationType();
            }
            else {
                type = ImageTypeSpecifier.createFromRenderedImage(image);
            }
            IIOMetadata meta = iiowriter.getDefaultImageMetadata(type, iwParam);
            if (params != null && meta != null) {
                meta = this.updateMetadata(image, meta, params);
            }
            iiowriter.setOutput(imgout);
            final IIOImage iioimg = new IIOImage(image, null, meta);
            iiowriter.write(streamMetadata, iioimg, iwParam);
        }
        finally {
            imgout.close();
            iiowriter.dispose();
        }
    }
    
    protected IIOMetadata createStreamMetadata(final javax.imageio.ImageWriter writer, final ImageWriteParam writeParam, final ImageWriterParams params) {
        return null;
    }
    
    private javax.imageio.ImageWriter getIIOImageWriter() {
        final Iterator<javax.imageio.ImageWriter> iter = ImageIO.getImageWritersByMIMEType(this.getMIMEType());
        javax.imageio.ImageWriter iiowriter = null;
        if (iter.hasNext()) {
            iiowriter = iter.next();
        }
        if (iiowriter == null) {
            throw new UnsupportedOperationException("No ImageIO codec for writing " + this.getMIMEType() + " is available!");
        }
        return iiowriter;
    }
    
    protected ImageWriteParam getDefaultWriteParam(final javax.imageio.ImageWriter iiowriter, final RenderedImage image, final ImageWriterParams params) {
        final ImageWriteParam param = iiowriter.getDefaultWriteParam();
        if (params != null && params.getCompressionMethod() != null) {
            param.setCompressionMode(2);
            param.setCompressionType(params.getCompressionMethod());
        }
        return param;
    }
    
    protected IIOMetadata updateMetadata(final RenderedImage image, final IIOMetadata meta, final ImageWriterParams params) {
        if (meta.isStandardMetadataFormatSupported() && params.getResolution() != null) {
            final float multiplier = (ResolutionUnit.CENTIMETER == params.getResolutionUnit()) ? 10.0f : 25.4f;
            final double pixelWidthInMillimeters = multiplier / (double)params.getXResolution();
            final double pixelHeightInMillimeters = multiplier / (double)params.getYResolution();
            this.updatePixelSize(meta, pixelWidthInMillimeters, pixelHeightInMillimeters);
            final double checkMerged = this.getHorizontalPixelSize(meta);
            if (!equals(checkMerged, pixelWidthInMillimeters, 1.0E-5)) {
                final double horzValue = 1.0 / pixelWidthInMillimeters;
                final double vertValue = 1.0 / pixelHeightInMillimeters;
                this.updatePixelSize(meta, horzValue, vertValue);
            }
        }
        return meta;
    }
    
    private static boolean equals(final double d1, final double d2, final double maxDelta) {
        return Math.abs(d1 - d2) <= maxDelta;
    }
    
    private double getHorizontalPixelSize(final IIOMetadata meta) {
        double result = 0.0;
        final IIOMetadataNode root = (IIOMetadataNode)meta.getAsTree("javax_imageio_1.0");
        final IIOMetadataNode dim = getChildNode(root, "Dimension");
        if (dim != null) {
            final IIOMetadataNode horz = getChildNode(dim, "HorizontalPixelSize");
            if (horz != null) {
                result = Double.parseDouble(horz.getAttribute("value"));
            }
        }
        return result;
    }
    
    private void updatePixelSize(final IIOMetadata meta, final double horzValue, final double vertValue) {
        final IIOMetadataNode root = (IIOMetadataNode)meta.getAsTree("javax_imageio_1.0");
        final IIOMetadataNode dim = getChildNode(root, "Dimension");
        IIOMetadataNode child = getChildNode(dim, "HorizontalPixelSize");
        if (child == null) {
            child = new IIOMetadataNode("HorizontalPixelSize");
            dim.appendChild(child);
        }
        child.setAttribute("value", Double.toString(horzValue));
        child = getChildNode(dim, "VerticalPixelSize");
        if (child == null) {
            child = new IIOMetadataNode("VerticalPixelSize");
            dim.appendChild(child);
        }
        child.setAttribute("value", Double.toString(vertValue));
        try {
            meta.mergeTree("javax_imageio_1.0", root);
        }
        catch (final IIOInvalidTreeException e) {
            throw new RuntimeException("Cannot update image metadata: " + e.getMessage());
        }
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
    public boolean isFunctional() {
        final Iterator<javax.imageio.ImageWriter> iter = ImageIO.getImageWritersByMIMEType(this.getMIMEType());
        return iter.hasNext();
    }
    
    @Override
    public void warningOccurred(final javax.imageio.ImageWriter source, final int imageIndex, final String warning) {
        System.err.println("Problem while writing image using ImageI/O: " + warning);
    }
    
    @Override
    public MultiImageWriter createMultiImageWriter(final OutputStream out) throws IOException {
        return new IIOMultiImageWriter(out);
    }
    
    @Override
    public boolean supportsMultiImageWriter() {
        final javax.imageio.ImageWriter iiowriter = this.getIIOImageWriter();
        try {
            return iiowriter.canWriteSequence();
        }
        finally {
            iiowriter.dispose();
        }
    }
    
    private class IIOMultiImageWriter implements MultiImageWriter
    {
        private javax.imageio.ImageWriter iiowriter;
        private ImageOutputStream imageStream;
        private boolean prepared;
        
        public IIOMultiImageWriter(final OutputStream out) throws IOException {
            this.iiowriter = ImageIOImageWriter.this.getIIOImageWriter();
            if (!this.iiowriter.canWriteSequence()) {
                throw new UnsupportedOperationException("This ImageWriter does not support writing multiple images to a single image file.");
            }
            this.iiowriter.addIIOWriteWarningListener(ImageIOImageWriter.this);
            this.imageStream = ImageIO.createImageOutputStream(out);
            this.iiowriter.setOutput(this.imageStream);
        }
        
        @Override
        public void writeImage(final RenderedImage image, final ImageWriterParams params) throws IOException {
            if (this.iiowriter == null) {
                throw new IllegalStateException("MultiImageWriter already closed!");
            }
            final ImageWriteParam iwParam = ImageIOImageWriter.this.getDefaultWriteParam(this.iiowriter, image, params);
            if (!this.prepared) {
                final IIOMetadata streamMetadata = ImageIOImageWriter.this.createStreamMetadata(this.iiowriter, iwParam, params);
                this.iiowriter.prepareWriteSequence(streamMetadata);
                this.prepared = true;
            }
            ImageTypeSpecifier type;
            if (iwParam.getDestinationType() != null) {
                type = iwParam.getDestinationType();
            }
            else {
                type = ImageTypeSpecifier.createFromRenderedImage(image);
            }
            IIOMetadata meta = this.iiowriter.getDefaultImageMetadata(type, iwParam);
            if (params != null && meta != null) {
                meta = ImageIOImageWriter.this.updateMetadata(image, meta, params);
            }
            final IIOImage iioimg = new IIOImage(image, null, meta);
            this.iiowriter.writeToSequence(iioimg, iwParam);
        }
        
        @Override
        public void close() throws IOException {
            this.imageStream.close();
            this.imageStream = null;
            this.iiowriter.dispose();
            this.iiowriter = null;
        }
    }
}
