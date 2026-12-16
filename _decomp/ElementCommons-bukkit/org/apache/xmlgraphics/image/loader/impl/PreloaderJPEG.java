// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.nio.ByteOrder;
import org.apache.xmlgraphics.image.loader.ImageSize;
import org.apache.xmlgraphics.image.loader.ImageException;
import java.io.IOException;
import javax.imageio.stream.ImageInputStream;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageContext;
import javax.xml.transform.Source;

public class PreloaderJPEG extends AbstractImagePreloader implements JPEGConstants
{
    private static final int JPG_SIG_LENGTH = 3;
    private static final int[] BYTES_PER_COMPONENT;
    private static final int EXIF = 1165519206;
    private static final int II = 18761;
    private static final int MM = 19789;
    private static final int X_RESOLUTION = 282;
    private static final int Y_RESOLUTION = 283;
    private static final int RESOLUTION_UNIT = 296;
    
    @Override
    public ImageInfo preloadImage(final String uri, final Source src, final ImageContext context) throws IOException, ImageException {
        if (!ImageUtil.hasImageInputStream(src)) {
            return null;
        }
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        final byte[] header = this.getHeader(in, 3);
        final boolean supported = header[0] == -1 && header[1] == -40 && header[2] == -1;
        if (supported) {
            final ImageInfo info = new ImageInfo(uri, "image/jpeg");
            info.setSize(this.determineSize(in, context));
            return info;
        }
        return null;
    }
    
    private ImageSize determineSize(final ImageInputStream in, final ImageContext context) throws IOException, ImageException {
        in.mark();
        try {
            final ImageSize size = new ImageSize();
            final JPEGFile jpeg = new JPEGFile(in);
            while (true) {
                final int segID = jpeg.readMarkerSegment();
                switch (segID) {
                    case 0:
                    case 216: {
                        continue;
                    }
                    case 224: {
                        final int reclen = jpeg.readSegmentLength();
                        in.skipBytes(7);
                        final int densityUnits = in.read();
                        final int xdensity = in.readUnsignedShort();
                        final int ydensity = in.readUnsignedShort();
                        if (size.getDpiHorizontal() == 0.0) {
                            if (densityUnits == 2) {
                                size.setResolution(xdensity * 2.54f, ydensity * 2.54f);
                            }
                            else if (densityUnits == 1) {
                                size.setResolution(xdensity, ydensity);
                            }
                            else {
                                size.setResolution(context.getSourceResolution());
                            }
                        }
                        if (size.getWidthPx() != 0) {
                            size.calcSizeFromPixels();
                            return size;
                        }
                        in.skipBytes(reclen - 14);
                        continue;
                    }
                    case 225: {
                        final int reclen = jpeg.readSegmentLength();
                        int bytesToEnd = reclen - 2;
                        final int exif = in.readInt();
                        in.readUnsignedShort();
                        bytesToEnd -= 6;
                        if (exif != 1165519206) {
                            in.skipBytes(bytesToEnd);
                            continue;
                        }
                        int currentTIFFOffset = 0;
                        final int align = in.readUnsignedShort();
                        bytesToEnd -= 2;
                        currentTIFFOffset += 2;
                        final ByteOrder originalByteOrder = in.getByteOrder();
                        in.setByteOrder((align == 19789) ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                        in.skipBytes(2);
                        bytesToEnd -= 2;
                        currentTIFFOffset += 2;
                        final int firstIFDOffset = in.readInt();
                        bytesToEnd -= 4;
                        currentTIFFOffset += 4;
                        in.skipBytes(firstIFDOffset - 8);
                        bytesToEnd -= firstIFDOffset - 8;
                        currentTIFFOffset += firstIFDOffset - 8;
                        final int directoryEntries = in.readUnsignedShort();
                        bytesToEnd -= 2;
                        currentTIFFOffset += 2;
                        int resolutionOffset = 0;
                        int resolutionFormat = 0;
                        int resolutionUnits = 0;
                        int resolution = 0;
                        boolean foundResolution = false;
                        for (int j = 0; j < directoryEntries; ++j) {
                            final int tag = in.readUnsignedShort();
                            if ((tag == 282 || tag == 283) && !foundResolution) {
                                final int format = in.readUnsignedShort();
                                final int components = in.readInt();
                                final int dataByteLength = components * PreloaderJPEG.BYTES_PER_COMPONENT[format];
                                final int value = in.readInt();
                                if (dataByteLength > 4) {
                                    resolutionOffset = value;
                                }
                                else {
                                    resolution = value;
                                }
                                resolutionFormat = format;
                                foundResolution = true;
                            }
                            else if (tag == 296) {
                                final int format = in.readUnsignedShort();
                                final int components = in.readInt();
                                final int dataByteLength = components * PreloaderJPEG.BYTES_PER_COMPONENT[format];
                                if (dataByteLength < 5 && format == 3) {
                                    final int value = in.readUnsignedShort();
                                    in.skipBytes(2);
                                    resolutionUnits = value;
                                }
                                else {
                                    in.skipBytes(4);
                                }
                            }
                            else {
                                in.skipBytes(10);
                            }
                            bytesToEnd -= 12;
                            currentTIFFOffset += 12;
                        }
                        in.readInt();
                        bytesToEnd -= 4;
                        currentTIFFOffset += 4;
                        if (resolutionOffset != 0) {
                            in.skipBytes(resolutionOffset - currentTIFFOffset);
                            bytesToEnd -= resolutionOffset - currentTIFFOffset;
                            if (resolutionFormat == 5 || resolutionFormat == 10) {
                                final int numerator = in.readInt();
                                final int denominator = in.readInt();
                                resolution = numerator / denominator;
                                bytesToEnd -= 8;
                            }
                        }
                        in.skipBytes(bytesToEnd);
                        in.setByteOrder(originalByteOrder);
                        if (resolutionUnits == 3) {
                            size.setResolution(resolution * 2.54f, resolution * 2.54f);
                        }
                        else if (resolutionUnits == 2) {
                            size.setResolution(resolution, resolution);
                        }
                        else if (size.getDpiHorizontal() == 0.0) {
                            size.setResolution(context.getSourceResolution());
                        }
                        if (size.getWidthPx() != 0) {
                            size.calcSizeFromPixels();
                            return size;
                        }
                        continue;
                    }
                    case 192:
                    case 193:
                    case 194:
                    case 202: {
                        final int reclen = jpeg.readSegmentLength();
                        in.skipBytes(1);
                        final int height = in.readUnsignedShort();
                        final int width = in.readUnsignedShort();
                        size.setSizeInPixels(width, height);
                        if (size.getDpiHorizontal() != 0.0) {
                            size.calcSizeFromPixels();
                            return size;
                        }
                        in.skipBytes(reclen - 7);
                        continue;
                    }
                    case 217:
                    case 218: {
                        if (size.getDpiHorizontal() == 0.0) {
                            size.setResolution(context.getSourceResolution());
                            size.calcSizeFromPixels();
                        }
                        return size;
                    }
                    default: {
                        jpeg.skipCurrentMarkerSegment();
                        continue;
                    }
                }
            }
        }
        finally {
            in.reset();
        }
    }
    
    static {
        BYTES_PER_COMPONENT = new int[] { 0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8 };
    }
}
