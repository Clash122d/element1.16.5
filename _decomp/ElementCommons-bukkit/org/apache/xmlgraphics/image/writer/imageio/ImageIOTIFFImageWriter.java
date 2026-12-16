// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer.imageio;

import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import org.apache.xmlgraphics.image.writer.Endianness;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import org.apache.xmlgraphics.image.writer.ResolutionUnit;
import javax.imageio.metadata.IIOInvalidTreeException;
import org.w3c.dom.Node;
import javax.imageio.metadata.IIOMetadataNode;
import org.apache.xmlgraphics.image.writer.ImageWriterParams;
import javax.imageio.metadata.IIOMetadata;
import java.awt.image.RenderedImage;

public class ImageIOTIFFImageWriter extends ImageIOImageWriter
{
    private static final String SUN_TIFF_NATIVE_FORMAT = "com_sun_media_imageio_plugins_tiff_image_1.0";
    private static final String JAVA_TIFF_NATIVE_FORMAT = "javax_imageio_tiff_image_1.0";
    private static final String SUN_TIFF_NATIVE_STREAM_FORMAT = "com_sun_media_imageio_plugins_tiff_stream_1.0";
    private static final String JAVA_TIFF_NATIVE_STREAM_FORMAT = "javax_imageio_tiff_stream_1.0";
    private static final String DENOMINATOR_CENTIMETER = "/10000";
    private static final String DENOMINATOR_INCH = "/1";
    
    public ImageIOTIFFImageWriter() {
        super("image/tiff");
    }
    
    @Override
    protected IIOMetadata updateMetadata(final RenderedImage image, IIOMetadata meta, final ImageWriterParams params) {
        meta = super.updateMetadata(image, meta, params);
        if (params.getResolution() != null && ("com_sun_media_imageio_plugins_tiff_image_1.0".equals(meta.getNativeMetadataFormatName()) || "javax_imageio_tiff_image_1.0".equals(meta.getNativeMetadataFormatName()))) {
            final IIOMetadataNode root = new IIOMetadataNode(meta.getNativeMetadataFormatName());
            IIOMetadataNode ifd = ImageIOImageWriter.getChildNode(root, "TIFFIFD");
            if (ifd == null) {
                ifd = new IIOMetadataNode("TIFFIFD");
                root.appendChild(ifd);
            }
            ifd.appendChild(this.createResolutionUnitField(params));
            ifd.appendChild(this.createResolutionField(282, "XResolution", params.getXResolution(), params.getResolutionUnit()));
            ifd.appendChild(this.createResolutionField(283, "YResolution", params.getYResolution(), params.getResolutionUnit()));
            final int rows = params.isSingleStrip() ? image.getHeight() : params.getRowsPerStrip();
            ifd.appendChild(createShortMetadataNode(278, "RowsPerStrip", Integer.toString(rows)));
            try {
                meta.mergeTree(meta.getNativeMetadataFormatName(), root);
            }
            catch (final IIOInvalidTreeException e) {
                throw new RuntimeException("Cannot update image metadata: " + e.getMessage(), e);
            }
        }
        return meta;
    }
    
    private IIOMetadataNode createResolutionField(final int number, final String name, final Integer resolution, final ResolutionUnit unit) {
        String value;
        if (unit == ResolutionUnit.INCH) {
            value = resolution + "/1";
        }
        else {
            final float pixSzMM = 25.4f / resolution;
            final int numPix = (int)(100000.0f / pixSzMM + 0.5);
            value = numPix + "/10000";
        }
        return createRationalMetadataNode(number, name, value);
    }
    
    private IIOMetadataNode createResolutionUnitField(final ImageWriterParams params) {
        return createShortMetadataNode(296, "ResolutionUnit", Integer.toString(params.getResolutionUnit().getValue()), params.getResolutionUnit().getDescription());
    }
    
    public static final IIOMetadataNode createShortMetadataNode(final int number, final String name, final String value) {
        return createShortMetadataNode(number, name, value, null);
    }
    
    public static final IIOMetadataNode createShortMetadataNode(final int number, final String name, final String value, final String description) {
        final IIOMetadataNode field = createMetadataField(number, name);
        final IIOMetadataNode arrayNode = new IIOMetadataNode("TIFFShorts");
        field.appendChild(arrayNode);
        final IIOMetadataNode valueNode = new IIOMetadataNode("TIFFShort");
        valueNode.setAttribute("value", value);
        if (description != null) {
            valueNode.setAttribute("description", description);
        }
        arrayNode.appendChild(valueNode);
        return field;
    }
    
    public static final IIOMetadataNode createRationalMetadataNode(final int number, final String name, final String value) {
        final IIOMetadataNode field = createMetadataField(number, name);
        final IIOMetadataNode arrayNode = new IIOMetadataNode("TIFFRationals");
        field.appendChild(arrayNode);
        final IIOMetadataNode valueNode = new IIOMetadataNode("TIFFRational");
        valueNode.setAttribute("value", value);
        arrayNode.appendChild(valueNode);
        return field;
    }
    
    public static final IIOMetadataNode createMetadataField(final int number, final String name) {
        final IIOMetadataNode field = new IIOMetadataNode("TIFFField");
        field.setAttribute("number", Integer.toString(number));
        field.setAttribute("name", name);
        return field;
    }
    
    @Override
    protected IIOMetadata createStreamMetadata(final javax.imageio.ImageWriter writer, final ImageWriteParam writeParam, final ImageWriterParams params) {
        final Endianness endian = (params != null) ? params.getEndianness() : Endianness.DEFAULT;
        if (endian == Endianness.DEFAULT || endian == null) {
            return super.createStreamMetadata(writer, writeParam, params);
        }
        final IIOMetadata streamMetadata = writer.getDefaultStreamMetadata(writeParam);
        if (streamMetadata != null) {
            final Set<String> names = new HashSet<String>(Arrays.asList(streamMetadata.getMetadataFormatNames()));
            this.setFromTree(names, streamMetadata, endian, "com_sun_media_imageio_plugins_tiff_stream_1.0");
            this.setFromTree(names, streamMetadata, endian, "javax_imageio_tiff_stream_1.0");
        }
        return streamMetadata;
    }
    
    private void setFromTree(final Set<String> names, final IIOMetadata streamMetadata, final Endianness endian, final String format) {
        if (names.contains(format)) {
            final Node root = streamMetadata.getAsTree(format);
            root.getFirstChild().getAttributes().item(0).setNodeValue(endian.toString());
            try {
                streamMetadata.setFromTree(format, root);
            }
            catch (final IIOInvalidTreeException e) {
                throw new IllegalStateException("Could not replace TIFF stream metadata: " + e.getMessage(), e);
            }
        }
    }
}
