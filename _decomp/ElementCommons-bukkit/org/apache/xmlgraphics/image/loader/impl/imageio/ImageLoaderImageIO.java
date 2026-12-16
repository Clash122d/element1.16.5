// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl.imageio;

import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.xmlgraphics.java2d.color.profile.ColorProfileUtil;
import java.util.zip.DataFormatException;
import java.io.ByteArrayOutputStream;
import java.util.zip.Inflater;
import javax.imageio.metadata.IIOMetadataNode;
import java.util.Locale;
import javax.imageio.ImageTypeSpecifier;
import java.io.IOException;
import java.awt.image.WritableRaster;
import java.awt.color.ICC_Profile;
import java.awt.image.ColorModel;
import javax.imageio.ImageReadParam;
import java.util.Iterator;
import javax.imageio.stream.ImageInputStream;
import javax.xml.transform.Source;
import java.awt.image.RenderedImage;
import org.apache.xmlgraphics.image.loader.impl.ImageRendered;
import org.apache.xmlgraphics.image.loader.impl.ImageBuffered;
import java.util.StringTokenizer;
import java.awt.Color;
import org.w3c.dom.Element;
import java.util.Hashtable;
import java.awt.image.BufferedImage;
import java.awt.Point;
import java.awt.image.Raster;
import java.awt.color.ColorSpace;
import java.awt.color.ICC_ColorSpace;
import java.awt.image.ComponentColorModel;
import java.awt.image.IndexColorModel;
import org.apache.xmlgraphics.io.XmlSourceUtil;
import javax.imageio.IIOException;
import org.apache.xmlgraphics.image.loader.ImageException;
import javax.imageio.spi.IIOServiceProvider;
import javax.imageio.ImageReader;
import javax.imageio.ImageIO;
import org.apache.xmlgraphics.image.loader.util.ImageUtil;
import javax.imageio.metadata.IIOMetadata;
import org.apache.xmlgraphics.image.loader.Image;
import org.apache.xmlgraphics.image.loader.ImageSessionContext;
import java.util.Map;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import java.util.Set;
import org.apache.xmlgraphics.image.loader.ImageFlavor;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.xmlgraphics.image.loader.impl.AbstractImageLoader;

public class ImageLoaderImageIO extends AbstractImageLoader
{
    protected static final Log log;
    private ImageFlavor targetFlavor;
    private static final String PNG_METADATA_NODE = "javax_imageio_png_1.0";
    private static final String JPEG_METADATA_NODE = "javax_imageio_jpeg_image_1.0";
    private static final Set PROVIDERS_IGNORING_ICC;
    
    public ImageLoaderImageIO(final ImageFlavor targetFlavor) {
        if (!ImageFlavor.BUFFERED_IMAGE.equals(targetFlavor) && !ImageFlavor.RENDERED_IMAGE.equals(targetFlavor)) {
            throw new IllegalArgumentException("Unsupported target ImageFlavor: " + targetFlavor);
        }
        this.targetFlavor = targetFlavor;
    }
    
    @Override
    public ImageFlavor getTargetFlavor() {
        return this.targetFlavor;
    }
    
    @Override
    public Image loadImage(final ImageInfo info, final Map hints, final ImageSessionContext session) throws ImageException, IOException {
        RenderedImage imageData = null;
        IIOException firstException = null;
        IIOMetadata iiometa = info.getCustomObjects().get(ImageIOUtil.IMAGEIO_METADATA);
        final boolean ignoreMetadata = iiometa != null;
        boolean providerIgnoresICC = false;
        final Source src = session.needSource(info.getOriginalURI());
        final ImageInputStream imgStream = ImageUtil.needImageInputStream(src);
        try {
            final Iterator iter = ImageIO.getImageReaders(imgStream);
            while (iter.hasNext()) {
                final ImageReader reader = iter.next();
                try {
                    imgStream.mark();
                    reader.setInput(imgStream, false, ignoreMetadata);
                    final ImageReadParam param = this.getParam(reader, hints);
                    final int pageIndex = ImageUtil.needPageIndexFromURI(info.getOriginalURI());
                    try {
                        imageData = reader.read(pageIndex, param);
                        if (iiometa == null) {
                            iiometa = reader.getImageMetadata(pageIndex);
                        }
                        providerIgnoresICC = this.checkProviderIgnoresICC(reader.getOriginatingProvider());
                    }
                    catch (final IndexOutOfBoundsException indexe) {
                        throw new ImageException("Page does not exist. Invalid image index: " + pageIndex);
                    }
                    catch (final IllegalArgumentException iae) {
                        throw new ImageException("Error loading image using ImageIO codec", iae);
                    }
                    catch (final IIOException iioe) {
                        if (firstException == null) {
                            firstException = iioe;
                        }
                        else {
                            ImageLoaderImageIO.log.debug("non-first error loading image: " + iioe.getMessage());
                        }
                        try {
                            final BufferedImage bi = (BufferedImage)(imageData = this.getFallbackBufferedImage(reader, pageIndex, param));
                            firstException = null;
                        }
                        catch (final IIOException ex) {
                            imgStream.reset();
                        }
                    }
                }
                finally {
                    reader.dispose();
                }
            }
        }
        finally {
            XmlSourceUtil.closeQuietly(src);
        }
        if (firstException != null) {
            throw new ImageException("Error while loading image: " + firstException.getMessage(), firstException);
        }
        if (imageData == null) {
            throw new ImageException("No ImageIO ImageReader found .");
        }
        ColorModel cm = imageData.getColorModel();
        Color transparentColor = null;
        if (!(cm instanceof IndexColorModel)) {
            if (providerIgnoresICC && cm instanceof ComponentColorModel) {
                final ICC_Profile iccProf = this.tryToExctractICCProfile(iiometa);
                if (iccProf != null) {
                    final ColorModel cm2 = new ComponentColorModel(new ICC_ColorSpace(iccProf), cm.hasAlpha(), cm.isAlphaPremultiplied(), cm.getTransparency(), cm.getTransferType());
                    final WritableRaster wr = Raster.createWritableRaster(imageData.getSampleModel(), null);
                    imageData.copyData(wr);
                    try {
                        final BufferedImage bi2 = (BufferedImage)(imageData = new BufferedImage(cm2, wr, cm2.isAlphaPremultiplied(), null));
                        cm = cm2;
                    }
                    catch (final IllegalArgumentException iae2) {
                        final String msg = "Image " + info.getOriginalURI() + " has an incompatible color profile. The color profile will be ignored.\nColor model of loaded bitmap: " + cm + "\nColor model of color profile: " + cm2;
                        if (info.getCustomObjects().get("warningincustomobject") != null) {
                            info.getCustomObjects().put("warning", msg);
                        }
                        else {
                            ImageLoaderImageIO.log.warn(msg);
                        }
                    }
                }
            }
            if (iiometa != null && iiometa.isStandardMetadataFormatSupported()) {
                final Element metanode = (Element)iiometa.getAsTree("javax_imageio_1.0");
                final Element dim = ImageIOUtil.getChild(metanode, "Transparency");
                if (dim != null) {
                    final Element child = ImageIOUtil.getChild(dim, "TransparentColor");
                    if (child != null) {
                        final String value = child.getAttribute("value");
                        if (value.length() != 0) {
                            if (cm.getNumColorComponents() == 1) {
                                final int gray = Integer.parseInt(value);
                                transparentColor = new Color(gray, gray, gray);
                            }
                            else {
                                final StringTokenizer st = new StringTokenizer(value);
                                transparentColor = new Color(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
                            }
                        }
                    }
                }
            }
        }
        if (ImageFlavor.BUFFERED_IMAGE.equals(this.targetFlavor)) {
            return new ImageBuffered(info, (BufferedImage)imageData, transparentColor);
        }
        return new ImageRendered(info, imageData, transparentColor);
    }
    
    private ImageReadParam getParam(final ImageReader reader, final Map hints) throws IOException {
        if (hints != null && Boolean.TRUE.equals(hints.get("CMYK"))) {
            final Iterator<ImageTypeSpecifier> types = reader.getImageTypes(0);
            while (types.hasNext()) {
                final ImageTypeSpecifier type = types.next();
                if (type.getNumComponents() == 4) {
                    final ImageReadParam param = new ImageReadParam();
                    param.setDestinationType(type);
                    return param;
                }
            }
        }
        return reader.getDefaultReadParam();
    }
    
    private boolean checkProviderIgnoresICC(final IIOServiceProvider provider) {
        final StringBuffer b = new StringBuffer(provider.getDescription(Locale.ENGLISH));
        b.append('/').append(provider.getVendorName());
        b.append('/').append(provider.getVersion());
        if (ImageLoaderImageIO.log.isDebugEnabled()) {
            ImageLoaderImageIO.log.debug("Image Provider: " + b.toString());
        }
        return ImageLoaderImageIO.PROVIDERS_IGNORING_ICC.contains(b.toString());
    }
    
    private ICC_Profile tryToExctractICCProfile(final IIOMetadata iiometa) {
        ICC_Profile iccProf = null;
        final String[] metadataFormatNames;
        final String[] supportedFormats = metadataFormatNames = iiometa.getMetadataFormatNames();
        for (final String format : metadataFormatNames) {
            final Element root = (Element)iiometa.getAsTree(format);
            if ("javax_imageio_png_1.0".equals(format)) {
                iccProf = this.tryToExctractICCProfileFromPNGMetadataNode(root);
            }
            else if ("javax_imageio_jpeg_image_1.0".equals(format)) {
                iccProf = this.tryToExctractICCProfileFromJPEGMetadataNode(root);
            }
        }
        return iccProf;
    }
    
    private ICC_Profile tryToExctractICCProfileFromPNGMetadataNode(final Element pngNode) {
        ICC_Profile iccProf = null;
        final Element iccpNode = ImageIOUtil.getChild(pngNode, "iCCP");
        if (iccpNode instanceof IIOMetadataNode) {
            final IIOMetadataNode imn = (IIOMetadataNode)iccpNode;
            final byte[] prof = (byte[])imn.getUserObject();
            final String comp = imn.getAttribute("compressionMethod");
            if ("deflate".equalsIgnoreCase(comp)) {
                final Inflater decompresser = new Inflater();
                decompresser.setInput(prof);
                final byte[] result = new byte[100];
                final ByteArrayOutputStream bos = new ByteArrayOutputStream();
                boolean failed = false;
                while (!decompresser.finished() && !failed) {
                    try {
                        final int resultLength = decompresser.inflate(result);
                        bos.write(result, 0, resultLength);
                        if (resultLength != 0) {
                            continue;
                        }
                        ImageLoaderImageIO.log.debug("Failed to deflate ICC Profile");
                        failed = true;
                    }
                    catch (final DataFormatException e) {
                        ImageLoaderImageIO.log.debug("Failed to deflate ICC Profile", e);
                        failed = true;
                    }
                }
                decompresser.end();
                try {
                    iccProf = ColorProfileUtil.getICC_Profile(bos.toByteArray());
                }
                catch (final IllegalArgumentException e2) {
                    ImageLoaderImageIO.log.debug("Failed to interpret embedded ICC Profile", e2);
                    iccProf = null;
                }
            }
        }
        return iccProf;
    }
    
    private ICC_Profile tryToExctractICCProfileFromJPEGMetadataNode(final Element jpgNode) {
        ICC_Profile iccProf = null;
        final Element jfifNode = ImageIOUtil.getChild(jpgNode, "app0JFIF");
        if (jfifNode != null) {
            final Element app2iccNode = ImageIOUtil.getChild(jfifNode, "app2ICC");
            if (app2iccNode instanceof IIOMetadataNode) {
                final IIOMetadataNode imn = (IIOMetadataNode)app2iccNode;
                iccProf = (ICC_Profile)imn.getUserObject();
            }
        }
        return iccProf;
    }
    
    private BufferedImage getFallbackBufferedImage(final ImageReader reader, final int pageIndex, final ImageReadParam param) throws IOException {
        final Raster raster = reader.readRaster(pageIndex, param);
        final int numBands = raster.getNumBands();
        int imageType = 0;
        switch (numBands) {
            case 1: {
                imageType = 10;
                break;
            }
            case 3: {
                imageType = 5;
                break;
            }
            case 4: {
                imageType = 6;
                break;
            }
            default: {
                throw new UnsupportedOperationException("Unsupported band count: " + numBands);
            }
        }
        final BufferedImage bi = new BufferedImage(raster.getWidth(), raster.getHeight(), imageType);
        bi.getRaster().setRect(raster);
        return bi;
    }
    
    static {
        log = LogFactory.getLog(ImageLoaderImageIO.class);
        (PROVIDERS_IGNORING_ICC = new HashSet()).add("Standard PNG image reader/Sun Microsystems, Inc./1.0");
        ImageLoaderImageIO.PROVIDERS_IGNORING_ICC.add("Standard PNG image reader/Oracle Corporation/1.0");
        ImageLoaderImageIO.PROVIDERS_IGNORING_ICC.add("Standard JPEG Image Reader/Sun Microsystems, Inc./0.5");
        ImageLoaderImageIO.PROVIDERS_IGNORING_ICC.add("Standard JPEG Image Reader/Oracle Corporation/0.5");
    }
}
