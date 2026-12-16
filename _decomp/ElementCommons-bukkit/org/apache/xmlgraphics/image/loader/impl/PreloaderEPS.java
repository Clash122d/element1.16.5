// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import org.apache.xmlgraphics.ps.dsc.events.DSCComment;
import org.apache.xmlgraphics.ps.dsc.events.DSCEvent;
import org.apache.xmlgraphics.image.loader.ImageSize;
import org.apache.xmlgraphics.ps.dsc.DSCException;
import java.awt.geom.Rectangle2D;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentBoundingBox;
import java.io.InputStream;
import org.apache.xmlgraphics.ps.dsc.DSCParser;
import org.apache.xmlgraphics.image.loader.util.ImageInputStreamAdapter;
import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import java.nio.ByteOrder;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageContext;
import javax.xml.transform.Source;

public class PreloaderEPS extends AbstractImagePreloader
{
    public static final Object EPS_BINARY_HEADER;
    public static final Object EPS_BOUNDING_BOX;
    
    @Override
    public ImageInfo preloadImage(final String uri, final Source src, final ImageContext context) throws IOException {
        if (!ImageUtil.hasImageInputStream(src)) {
            return null;
        }
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        in.mark();
        final ByteOrder originalByteOrder = in.getByteOrder();
        in.setByteOrder(ByteOrder.LITTLE_ENDIAN);
        EPSBinaryFileHeader binaryHeader = null;
        try {
            long magic = in.readUnsignedInt();
            magic &= 0xFFFFFFFFL;
            boolean supported = false;
            if (magic == 3335770309L) {
                supported = true;
                binaryHeader = this.readBinaryFileHeader(in);
                in.reset();
                in.mark();
                in.seek(binaryHeader.psStart);
            }
            else if (magic == 1397760293L) {
                supported = true;
                in.reset();
                in.mark();
            }
            else {
                in.reset();
            }
            if (!supported) {
                return null;
            }
            final ImageInfo info = new ImageInfo(uri, "application/postscript");
            final boolean success = this.determineSize(in, context, info);
            in.reset();
            if (!success) {
                return null;
            }
            if (in.getStreamPosition() != 0L) {
                throw new IllegalStateException("Need to be at the start of the file here");
            }
            if (binaryHeader != null) {
                info.getCustomObjects().put(PreloaderEPS.EPS_BINARY_HEADER, binaryHeader);
            }
            return info;
        }
        finally {
            in.setByteOrder(originalByteOrder);
        }
    }
    
    private EPSBinaryFileHeader readBinaryFileHeader(final ImageInputStream in) throws IOException {
        final EPSBinaryFileHeader offsets = new EPSBinaryFileHeader();
        offsets.psStart = in.readUnsignedInt();
        offsets.psLength = in.readUnsignedInt();
        offsets.wmfStart = in.readUnsignedInt();
        offsets.wmfLength = in.readUnsignedInt();
        offsets.tiffStart = in.readUnsignedInt();
        offsets.tiffLength = in.readUnsignedInt();
        return offsets;
    }
    
    private boolean determineSize(final ImageInputStream in, final ImageContext context, final ImageInfo info) throws IOException {
        in.mark();
        try {
            Rectangle2D bbox = null;
            try {
                final DSCParser parser = new DSCParser(new ImageInputStreamAdapter(in));
            Label_0175:
                while (parser.hasNext()) {
                    final DSCEvent event = parser.nextEvent();
                    switch (event.getEventType()) {
                        case 0:
                        case 2: {
                            continue;
                        }
                        case 1: {
                            final DSCComment comment = event.asDSCComment();
                            if (comment instanceof DSCCommentBoundingBox) {
                                final DSCCommentBoundingBox bboxComment = (DSCCommentBoundingBox)comment;
                                if ("BoundingBox".equals(bboxComment.getName()) && bbox == null) {
                                    bbox = (Rectangle2D)bboxComment.getBoundingBox().clone();
                                }
                                else {
                                    if ("HiResBoundingBox".equals(bboxComment.getName())) {
                                        bbox = (Rectangle2D)bboxComment.getBoundingBox().clone();
                                        break Label_0175;
                                    }
                                    continue;
                                }
                                continue;
                            }
                            continue;
                        }
                        default: {
                            break Label_0175;
                        }
                    }
                }
                if (bbox == null) {
                    return false;
                }
            }
            catch (final DSCException e) {
                throw new IOException("Error while parsing EPS file: " + e.getMessage());
            }
            final ImageSize size = new ImageSize();
            size.setSizeInMillipoints((int)Math.round(bbox.getWidth() * 1000.0), (int)Math.round(bbox.getHeight() * 1000.0));
            size.setResolution(context.getSourceResolution());
            size.calcPixelsFromSize();
            info.setSize(size);
            info.getCustomObjects().put(PreloaderEPS.EPS_BOUNDING_BOX, bbox);
            return true;
        }
        finally {
            in.reset();
        }
    }
    
    static {
        EPS_BINARY_HEADER = EPSBinaryFileHeader.class;
        EPS_BOUNDING_BOX = Rectangle2D.class;
    }
    
    public static class EPSBinaryFileHeader
    {
        private long psStart;
        private long psLength;
        private long wmfStart;
        private long wmfLength;
        private long tiffStart;
        private long tiffLength;
        
        public long getPSStart() {
            return this.psStart;
        }
        
        public long getPSLength() {
            return this.psLength;
        }
        
        public boolean hasWMFPreview() {
            return this.wmfStart != 0L;
        }
        
        public long getWMFStart() {
            return this.wmfStart;
        }
        
        public long getWMFLength() {
            return this.wmfLength;
        }
        
        public boolean hasTIFFPreview() {
            return this.tiffStart != 0L;
        }
        
        public long getTIFFStart() {
            return this.tiffStart;
        }
        
        public long getTIFFLength() {
            return this.tiffLength;
        }
    }
}
