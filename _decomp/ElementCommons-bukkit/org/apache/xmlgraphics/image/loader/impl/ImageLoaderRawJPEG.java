// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.xmlgraphics.java2d.color.profile.ColorProfileUtil;
import java.io.IOException;
import java.awt.color.ICC_Profile;
import javax.imageio.stream.ImageInputStream;
import javax.xml.transform.Source;
import org.apache.xmlgraphics.io.XmlSourceUtil;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.output.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import org.apache.xmlgraphics.java2d.color.ColorSpaces;
import org.apache.xmlgraphics.image.loader.ImageException;
import java.awt.color.ColorSpace;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class ImageLoaderRawJPEG extends AbstractImageLoader implements JPEGConstants
{
    protected static final Log log;
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return ImageFlavor.RAW_JPEG;
    }
    
    @Override
    public Image loadImage(final ImageInfo info, final Map hints, final ImageSessionContext session) throws ImageException, IOException {
        if (!"image/jpeg".equals(info.getMimeType())) {
            throw new IllegalArgumentException("ImageInfo must be from a image with MIME type: image/jpeg");
        }
        ColorSpace colorSpace = null;
        boolean appeFound = false;
        int sofType = 0;
        ByteArrayOutputStream iccStream = null;
        final Source src = session.needSource(info.getOriginalURI());
        final ImageInputStream in = ImageUtil.needImageInputStream(src);
        final JPEGFile jpeg = new JPEGFile(in);
        in.mark();
        try {
        Label_0794:
            while (true) {
                final int segID = jpeg.readMarkerSegment();
                if (ImageLoaderRawJPEG.log.isTraceEnabled()) {
                    ImageLoaderRawJPEG.log.trace("Seg Marker: " + Integer.toHexString(segID));
                }
                switch (segID) {
                    case 217: {
                        ImageLoaderRawJPEG.log.trace("EOI found. Stopping.");
                        break Label_0794;
                    }
                    case 218: {
                        ImageLoaderRawJPEG.log.trace("SOS found. Stopping early.");
                        break Label_0794;
                    }
                    case 0:
                    case 216: {
                        continue;
                    }
                    case 192:
                    case 193:
                    case 194:
                    case 202: {
                        sofType = segID;
                        if (ImageLoaderRawJPEG.log.isTraceEnabled()) {
                            ImageLoaderRawJPEG.log.trace("SOF: " + Integer.toHexString(sofType));
                        }
                        in.mark();
                        int reclen;
                        try {
                            reclen = jpeg.readSegmentLength();
                            in.skipBytes(1);
                            in.skipBytes(2);
                            in.skipBytes(2);
                            final int numComponents = in.readUnsignedByte();
                            if (numComponents == 1) {
                                colorSpace = ColorSpace.getInstance(1003);
                            }
                            else if (numComponents == 3) {
                                colorSpace = ColorSpace.getInstance(1004);
                            }
                            else {
                                if (numComponents != 4) {
                                    throw new ImageException("Unsupported ColorSpace for image " + info + ". The number of components supported are 1, 3 and 4.");
                                }
                                colorSpace = ColorSpaces.getDeviceCMYKColorSpace();
                            }
                        }
                        finally {
                            in.reset();
                        }
                        in.skipBytes(reclen);
                        continue;
                    }
                    case 226: {
                        in.mark();
                        int reclen;
                        try {
                            reclen = jpeg.readSegmentLength();
                            final byte[] iccString = new byte[11];
                            in.readFully(iccString);
                            in.skipBytes(1);
                            if ("ICC_PROFILE".equals(new String(iccString, "US-ASCII"))) {
                                in.skipBytes(2);
                                final int payloadSize = reclen - 2 - 12 - 2;
                                if (this.ignoreColorProfile(hints)) {
                                    ImageLoaderRawJPEG.log.debug("Ignoring ICC profile data in JPEG");
                                    in.skipBytes(payloadSize);
                                }
                                else {
                                    final byte[] buf = new byte[payloadSize];
                                    in.readFully(buf);
                                    if (iccStream == null) {
                                        if (ImageLoaderRawJPEG.log.isDebugEnabled()) {
                                            ImageLoaderRawJPEG.log.debug("JPEG has an ICC profile");
                                            final DataInputStream din = new DataInputStream(new ByteArrayInputStream(buf));
                                            ImageLoaderRawJPEG.log.debug("Declared ICC profile size: " + din.readInt());
                                        }
                                        iccStream = new ByteArrayOutputStream();
                                    }
                                    iccStream.write(buf);
                                }
                            }
                        }
                        finally {
                            in.reset();
                        }
                        in.skipBytes(reclen);
                        continue;
                    }
                    case 238: {
                        in.mark();
                        int reclen;
                        try {
                            reclen = jpeg.readSegmentLength();
                            final byte[] adobeHeader = new byte[5];
                            in.readFully(adobeHeader);
                            if ("Adobe".equals(new String(adobeHeader, "US-ASCII"))) {
                                appeFound = true;
                            }
                        }
                        finally {
                            in.reset();
                        }
                        in.skipBytes(reclen);
                        continue;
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
        final ICC_Profile iccProfile = this.buildICCProfile(info, colorSpace, iccStream);
        if (iccProfile == null && colorSpace == null) {
            throw new ImageException("ColorSpace could not be identified for JPEG image " + info);
        }
        boolean invertImage = false;
        if (appeFound && colorSpace.getType() == 9) {
            if (ImageLoaderRawJPEG.log.isDebugEnabled()) {
                ImageLoaderRawJPEG.log.debug("JPEG has an Adobe APPE marker. Note: CMYK Image will be inverted. (" + info.getOriginalURI() + ")");
            }
            invertImage = true;
        }
        final ImageRawJPEG rawImage = new ImageRawJPEG(info, XmlSourceUtil.needInputStream(src), sofType, colorSpace, iccProfile, invertImage);
        return rawImage;
    }
    
    private ICC_Profile buildICCProfile(final ImageInfo info, final ColorSpace colorSpace, final ByteArrayOutputStream iccStream) throws IOException, ImageException {
        if (iccStream == null || iccStream.size() <= 0) {
            return null;
        }
        if (ImageLoaderRawJPEG.log.isDebugEnabled()) {
            ImageLoaderRawJPEG.log.debug("Effective ICC profile size: " + iccStream.size());
        }
        final int alignment = 4;
        final int padding = (4 - iccStream.size() % 4) % 4;
        if (padding != 0) {
            try {
                iccStream.write(new byte[padding]);
            }
            catch (final IOException ioe) {
                throw new IOException("Error while aligning ICC stream: " + ioe.getMessage());
            }
        }
        ICC_Profile iccProfile = null;
        try {
            iccProfile = ColorProfileUtil.getICC_Profile(iccStream.toByteArray());
            if (ImageLoaderRawJPEG.log.isDebugEnabled()) {
                ImageLoaderRawJPEG.log.debug("JPEG has an ICC profile: " + iccProfile.toString());
            }
        }
        catch (final IllegalArgumentException iae) {
            ImageLoaderRawJPEG.log.warn("An ICC profile is present in the JPEG file but it is invalid (" + iae.getMessage() + "). The color profile will be ignored. (" + info.getOriginalURI() + ")");
            return null;
        }
        if (iccProfile.getNumComponents() != colorSpace.getNumComponents()) {
            ImageLoaderRawJPEG.log.warn("The number of components of the ICC profile (" + iccProfile.getNumComponents() + ") doesn't match the image (" + colorSpace.getNumComponents() + "). Ignoring the ICC color profile.");
            return null;
        }
        return iccProfile;
    }
    
    static {
        log = LogFactory.getLog(ImageLoaderRawJPEG.class);
    }
}
