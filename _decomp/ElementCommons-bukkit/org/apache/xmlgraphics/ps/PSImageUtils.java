// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps;

import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.awt.image.Raster;
import org.apache.xmlgraphics.util.io.Finalizable;
import org.apache.xmlgraphics.util.io.RunLengthEncodeOutputStream;
import org.apache.xmlgraphics.util.io.FlateEncodeOutputStream;
import org.apache.xmlgraphics.util.io.ASCII85OutputStream;
import java.util.Arrays;
import java.awt.image.IndexColorModel;
import java.awt.Color;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.RenderedImage;
import java.awt.image.ColorModel;
import java.awt.geom.Dimension2D;
import java.io.IOException;
import java.io.OutputStream;
import java.awt.color.ColorSpace;
import java.awt.geom.Rectangle2D;
import java.awt.Dimension;

public class PSImageUtils
{
    private static final char[] HEX;
    
    @Deprecated
    public static void writeImage(final byte[] img, final Dimension imgDim, final String imgDescription, final Rectangle2D targetRect, final boolean isJPEG, final ColorSpace colorSpace, final PSGenerator gen) throws IOException {
        final ImageEncoder encoder = new ImageEncoder() {
            @Override
            public void writeTo(final OutputStream out) throws IOException {
                out.write(img);
            }
            
            @Override
            public String getImplicitFilter() {
                if (isJPEG) {
                    return "<< >> /DCTDecode";
                }
                return null;
            }
        };
        writeImage(encoder, imgDim, imgDescription, targetRect, colorSpace, 8, false, gen);
    }
    
    public static void writeImage(final ImageEncoder encoder, final Dimension imgDim, final String imgDescription, final Rectangle2D targetRect, final ColorSpace colorSpace, final int bitsPerComponent, final boolean invertImage, final PSGenerator gen) throws IOException {
        gen.saveGraphicsState();
        translateAndScale(gen, null, targetRect);
        gen.commentln("%AXGBeginBitmap: " + imgDescription);
        gen.writeln("{{");
        final String implicitFilter = encoder.getImplicitFilter();
        if (implicitFilter != null) {
            gen.writeln("/RawData currentfile /ASCII85Decode filter def");
            gen.writeln("/Data RawData " + implicitFilter + " filter def");
        }
        else if (gen.getPSLevel() >= 3) {
            gen.writeln("/RawData currentfile /ASCII85Decode filter def");
            gen.writeln("/Data RawData /FlateDecode filter def");
        }
        else {
            gen.writeln("/RawData currentfile /ASCII85Decode filter def");
            gen.writeln("/Data RawData /RunLengthDecode filter def");
        }
        final PSDictionary imageDict = new PSDictionary();
        imageDict.put("/DataSource", "Data");
        imageDict.put("/BitsPerComponent", Integer.toString(bitsPerComponent));
        writeImageCommand(imageDict, imgDim, colorSpace, invertImage, gen);
        gen.writeln("} stopped {handleerror} if");
        gen.writeln("  RawData flushfile");
        gen.writeln("} exec");
        compressAndWriteBitmap(encoder, gen);
        gen.newLine();
        gen.commentln("%AXGEndBitmap");
        gen.restoreGraphicsState();
    }
    
    public static void writeImage(final ImageEncoder encoder, final Dimension imgDim, final String imgDescription, final Rectangle2D targetRect, final ColorModel colorModel, final PSGenerator gen) throws IOException {
        writeImage(encoder, imgDim, imgDescription, targetRect, colorModel, gen, null);
    }
    
    public static void writeImage(final ImageEncoder encoder, final Dimension imgDim, final String imgDescription, final Rectangle2D targetRect, final ColorModel colorModel, final PSGenerator gen, final RenderedImage ri) throws IOException {
        gen.saveGraphicsState();
        translateAndScale(gen, null, targetRect);
        gen.commentln("%AXGBeginBitmap: " + imgDescription);
        gen.writeln("{{");
        final String implicitFilter = encoder.getImplicitFilter();
        if (implicitFilter != null) {
            gen.writeln("/RawData currentfile /ASCII85Decode filter def");
            gen.writeln("/Data RawData " + implicitFilter + " filter def");
        }
        else if (gen.getPSLevel() >= 3) {
            gen.writeln("/RawData currentfile /ASCII85Decode filter def");
            gen.writeln("/Data RawData /FlateDecode filter def");
        }
        else {
            gen.writeln("/RawData currentfile /ASCII85Decode filter def");
            gen.writeln("/Data RawData /RunLengthDecode filter def");
        }
        final PSDictionary imageDict = new PSDictionary();
        imageDict.put("/DataSource", "Data");
        populateImageDictionary(imgDim, colorModel, imageDict);
        if (ri != null) {
            final DataBuffer buffer = ri.getData().getDataBuffer();
            if (!(buffer instanceof DataBufferByte)) {
                imageDict.put("/BitsPerComponent", 8);
            }
        }
        writeImageCommand(imageDict, colorModel, gen);
        gen.writeln("} stopped {handleerror} if");
        gen.writeln("  RawData flushfile");
        gen.writeln("} exec");
        compressAndWriteBitmap(encoder, gen);
        gen.newLine();
        gen.commentln("%AXGEndBitmap");
        gen.restoreGraphicsState();
    }
    
    public static void writeImage(final ImageEncoder encoder, final Dimension imgDim, final String imgDescription, final Rectangle2D targetRect, final ColorModel colorModel, final PSGenerator gen, final RenderedImage ri, final Color maskColor) throws IOException {
        gen.saveGraphicsState();
        translateAndScale(gen, null, targetRect);
        gen.commentln("%AXGBeginBitmap: " + imgDescription);
        gen.writeln("{{");
        final String implicitFilter = encoder.getImplicitFilter();
        if (implicitFilter != null) {
            gen.writeln("/RawData currentfile /ASCII85Decode filter def");
            gen.writeln("/Data RawData " + implicitFilter + " filter def");
        }
        else if (gen.getPSLevel() >= 3) {
            gen.writeln("/RawData currentfile /ASCII85Decode filter def");
            gen.writeln("/Data RawData /FlateDecode filter def");
        }
        else {
            gen.writeln("/RawData currentfile /ASCII85Decode filter def");
            gen.writeln("/Data RawData /RunLengthDecode filter def");
        }
        final PSDictionary imageDict = new PSDictionary();
        imageDict.put("/DataSource", "Data");
        populateImageDictionary(imgDim, colorModel, imageDict, maskColor);
        if (ri != null) {
            final DataBuffer buffer = ri.getData().getDataBuffer();
            if (!(buffer instanceof DataBufferByte)) {
                imageDict.put("/BitsPerComponent", 8);
            }
        }
        writeImageCommand(imageDict, colorModel, gen);
        gen.writeln("} stopped {handleerror} if");
        gen.writeln("  RawData flushfile");
        gen.writeln("} exec");
        compressAndWriteBitmap(encoder, gen);
        gen.newLine();
        gen.commentln("%AXGEndBitmap");
        gen.restoreGraphicsState();
    }
    
    private static ColorModel populateImageDictionary(final Dimension imgDim, ColorModel colorModel, final PSDictionary imageDict) {
        imageDict.put("/ImageType", "1");
        colorModel = writeImageDictionary(imgDim, imageDict, colorModel);
        return colorModel;
    }
    
    private static ColorModel populateImageDictionary(final Dimension imgDim, ColorModel colorModel, final PSDictionary imageDict, final Color maskColor) {
        imageDict.put("/ImageType", "4");
        colorModel = writeImageDictionary(imgDim, imageDict, colorModel);
        imageDict.put("/MaskColor", String.format("[ %d %d %d ]", maskColor.getRed(), maskColor.getGreen(), maskColor.getBlue()));
        return colorModel;
    }
    
    private static ColorModel writeImageDictionary(final Dimension imgDim, final PSDictionary imageDict, final ColorModel colorModel) {
        final String w = Integer.toString(imgDim.width);
        final String h = Integer.toString(imgDim.height);
        imageDict.put("/Width", w);
        imageDict.put("/Height", h);
        final boolean invertColors = false;
        String decodeArray = getDecodeArray(colorModel.getNumColorComponents(), invertColors);
        int bitsPerComp = colorModel.getComponentSize(0);
        imageDict.put("/ImageMatrix", "[" + w + " 0 0 " + h + " 0 0]");
        if (colorModel instanceof IndexColorModel) {
            final IndexColorModel indexColorModel = (IndexColorModel)colorModel;
            final int c = indexColorModel.getMapSize();
            final int hival = c - 1;
            if (hival > 4095) {
                throw new UnsupportedOperationException("hival must not go beyond 4095");
            }
            bitsPerComp = indexColorModel.getPixelSize();
            final int ceiling = (int)Math.pow(2.0, bitsPerComp) - 1;
            decodeArray = "[0 " + ceiling + "]";
        }
        imageDict.put("/BitsPerComponent", Integer.toString(bitsPerComp));
        imageDict.put("/Decode", decodeArray);
        return colorModel;
    }
    
    private static String getDecodeArray(final int numComponents, final boolean invertColors) {
        final StringBuffer sb = new StringBuffer("[");
        for (int i = 0; i < numComponents; ++i) {
            if (i > 0) {
                sb.append(" ");
            }
            if (invertColors) {
                sb.append("1 0");
            }
            else {
                sb.append("0 1");
            }
        }
        sb.append("]");
        final String decodeArray = sb.toString();
        return decodeArray;
    }
    
    private static void prepareColorspace(final PSGenerator gen, final ColorSpace colorSpace) throws IOException {
        gen.writeln(getColorSpaceName(colorSpace) + " setcolorspace");
    }
    
    private static void prepareColorSpace(final PSGenerator gen, final ColorModel cm) throws IOException {
        if (cm instanceof IndexColorModel) {
            final ColorSpace cs = cm.getColorSpace();
            final IndexColorModel im = (IndexColorModel)cm;
            final int c = im.getMapSize();
            final int[] palette = new int[c];
            im.getRGBs(palette);
            final byte[] reds = new byte[c];
            final byte[] greens = new byte[c];
            final byte[] blues = new byte[c];
            im.getReds(reds);
            im.getGreens(greens);
            im.getBlues(blues);
            final int hival = c - 1;
            if (hival > 4095) {
                throw new UnsupportedOperationException("hival must not go beyond 4095");
            }
            final boolean isDeviceGray = Arrays.equals(reds, blues) && Arrays.equals(blues, greens);
            if (isDeviceGray) {
                gen.write("[/Indexed /DeviceGray");
            }
            else {
                gen.write("[/Indexed " + getColorSpaceName(cs));
            }
            gen.writeln(" " + Integer.toString(hival));
            gen.write("  <");
            if (isDeviceGray) {
                gen.write(toHexString(blues));
            }
            else {
                for (int i = 0; i < c; ++i) {
                    if (i > 0) {
                        if (i % 8 == 0) {
                            gen.newLine();
                            gen.write("   ");
                        }
                        else {
                            gen.write(" ");
                        }
                    }
                    gen.write(rgb2Hex(palette[i]));
                }
            }
            gen.writeln(">");
            gen.writeln("] setcolorspace");
        }
        else {
            gen.writeln(getColorSpaceName(cm.getColorSpace()) + " setcolorspace");
        }
    }
    
    static String toHexString(final byte[] color) {
        final char[] hexChars = new char[color.length * 2];
        for (int i = 0; i < color.length; ++i) {
            final int x = color[i] & 0xFF;
            hexChars[i * 2] = PSImageUtils.HEX[x >>> 4];
            hexChars[i * 2 + 1] = PSImageUtils.HEX[x & 0xF];
        }
        return new String(hexChars);
    }
    
    static void writeImageCommand(final RenderedImage img, final PSDictionary imageDict, final PSGenerator gen) throws IOException {
        final ImageEncodingHelper helper = new ImageEncodingHelper(img, true);
        final ColorModel cm = helper.getEncodedColorModel();
        final Dimension imgDim = new Dimension(img.getWidth(), img.getHeight());
        populateImageDictionary(imgDim, cm, imageDict);
        writeImageCommand(imageDict, cm, gen);
    }
    
    static void writeImageCommand(final PSDictionary imageDict, final ColorModel cm, final PSGenerator gen) throws IOException {
        prepareColorSpace(gen, cm);
        gen.write(imageDict.toString());
        gen.writeln(" image");
    }
    
    static void writeImageCommand(final PSDictionary imageDict, final Dimension imgDim, final ColorSpace colorSpace, final boolean invertImage, final PSGenerator gen) throws IOException {
        imageDict.put("/ImageType", "1");
        imageDict.put("/Width", Integer.toString(imgDim.width));
        imageDict.put("/Height", Integer.toString(imgDim.height));
        final String decodeArray = getDecodeArray(colorSpace.getNumComponents(), invertImage);
        imageDict.put("/Decode", decodeArray);
        imageDict.put("/ImageMatrix", "[" + imgDim.width + " 0 0 " + imgDim.height + " 0 0]");
        prepareColorspace(gen, colorSpace);
        gen.write(imageDict.toString());
        gen.writeln(" image");
    }
    
    private static String rgb2Hex(final int rgb) {
        final StringBuffer sb = new StringBuffer();
        for (int i = 5; i >= 0; --i) {
            final int shift = i * 4;
            final int n = (rgb & 15 << shift) >> shift;
            sb.append(PSImageUtils.HEX[n % 16]);
        }
        return sb.toString();
    }
    
    public static void renderBitmapImage(final RenderedImage img, final float x, final float y, final float w, final float h, final PSGenerator gen, final Color mask) throws IOException {
        final Rectangle2D targetRect = new Rectangle2D.Double(x, y, w, h);
        final ImageEncoder encoder = ImageEncodingHelper.createRenderedImageEncoder(img);
        final Dimension imgDim = new Dimension(img.getWidth(), img.getHeight());
        final String imgDescription = img.getClass().getName();
        final ImageEncodingHelper helper = new ImageEncodingHelper(img);
        final ColorModel cm = helper.getEncodedColorModel();
        if (mask == null) {
            writeImage(encoder, imgDim, imgDescription, targetRect, cm, gen, img);
        }
        else {
            writeImage(encoder, imgDim, imgDescription, targetRect, cm, gen, img, mask);
        }
    }
    
    @Deprecated
    public static PSResource writeReusableImage(final byte[] img, final Dimension imgDim, final String formName, final String imageDescription, final boolean isJPEG, final ColorSpace colorSpace, final PSGenerator gen) throws IOException {
        final ImageEncoder encoder = new ImageEncoder() {
            @Override
            public void writeTo(final OutputStream out) throws IOException {
                out.write(img);
            }
            
            @Override
            public String getImplicitFilter() {
                if (isJPEG) {
                    return "<< >> /DCTDecode";
                }
                return null;
            }
        };
        return writeReusableImage(encoder, imgDim, formName, imageDescription, colorSpace, false, gen);
    }
    
    @Deprecated
    protected static PSResource writeReusableImage(final ImageEncoder encoder, final Dimension imgDim, final String formName, final String imageDescription, final ColorSpace colorSpace, final boolean invertImage, final PSGenerator gen) throws IOException {
        if (gen.getPSLevel() < 2) {
            throw new UnsupportedOperationException("Reusable images requires at least Level 2 PostScript");
        }
        final String dataName = formName + ":Data";
        gen.writeDSCComment("BeginResource", formName);
        if (imageDescription != null) {
            gen.writeDSCComment("Title", imageDescription);
        }
        final String implicitFilter = encoder.getImplicitFilter();
        String additionalFilters;
        if (implicitFilter != null) {
            additionalFilters = "/ASCII85Decode filter " + implicitFilter + " filter";
        }
        else if (gen.getPSLevel() >= 3) {
            additionalFilters = "/ASCII85Decode filter /FlateDecode filter";
        }
        else {
            additionalFilters = "/ASCII85Decode filter /RunLengthDecode filter";
        }
        gen.writeln("/" + formName);
        gen.writeln("<< /FormType 1");
        gen.writeln("  /BBox [0 0 " + imgDim.width + " " + imgDim.height + "]");
        gen.writeln("  /Matrix [1 0 0 1 0 0]");
        gen.writeln("  /PaintProc {");
        gen.writeln("    pop");
        gen.writeln("    gsave");
        if (gen.getPSLevel() == 2) {
            gen.writeln("    userdict /i 0 put");
        }
        else {
            gen.writeln("    " + dataName + " 0 setfileposition");
        }
        String dataSource;
        if (gen.getPSLevel() == 2) {
            dataSource = "{ " + dataName + " i get /i i 1 add store } bind";
        }
        else {
            dataSource = dataName;
        }
        final PSDictionary imageDict = new PSDictionary();
        imageDict.put("/DataSource", dataSource);
        imageDict.put("/BitsPerComponent", Integer.toString(8));
        writeImageCommand(imageDict, imgDim, colorSpace, invertImage, gen);
        gen.writeln("    grestore");
        gen.writeln("  } bind");
        gen.writeln(">> def");
        gen.writeln("/" + dataName + " currentfile");
        gen.writeln(additionalFilters);
        if (gen.getPSLevel() == 2) {
            gen.writeln("{ /temp exch def [ { temp 16384 string readstring not {exit } if } loop ] } exec");
        }
        else {
            gen.writeln("/ReusableStreamDecode filter");
        }
        compressAndWriteBitmap(encoder, gen);
        gen.writeln("def");
        gen.writeDSCComment("EndResource");
        final PSResource res = new PSResource("form", formName);
        gen.getResourceTracker().registerSuppliedResource(res);
        return res;
    }
    
    @Deprecated
    public static void paintReusableImage(final String formName, final Rectangle2D targetRect, final PSGenerator gen) throws IOException {
        final PSResource form = new PSResource("form", formName);
        paintForm(form, null, targetRect, gen);
    }
    
    @Deprecated
    public static void paintForm(final PSResource form, final Rectangle2D targetRect, final PSGenerator gen) throws IOException {
        paintForm(form, null, targetRect, gen);
    }
    
    public static void paintForm(final PSResource form, final Dimension2D formDimensions, final Rectangle2D targetRect, final PSGenerator gen) throws IOException {
        gen.saveGraphicsState();
        translateAndScale(gen, formDimensions, targetRect);
        gen.writeln(form.getName() + " execform");
        gen.getResourceTracker().notifyResourceUsageOnPage(form);
        gen.restoreGraphicsState();
    }
    
    private static String getColorSpaceName(final ColorSpace colorSpace) {
        if (colorSpace.getType() == 9) {
            return "/DeviceCMYK";
        }
        if (colorSpace.getType() == 6) {
            return "/DeviceGray";
        }
        return "/DeviceRGB";
    }
    
    static void compressAndWriteBitmap(final ImageEncoder encoder, final PSGenerator gen) throws IOException {
        OutputStream out = gen.getOutputStream();
        out = new ASCII85OutputStream(out);
        final String implicitFilter = encoder.getImplicitFilter();
        if (implicitFilter == null) {
            if (gen.getPSLevel() >= 3) {
                out = new FlateEncodeOutputStream(out);
            }
            else {
                out = new RunLengthEncodeOutputStream(out);
            }
        }
        encoder.writeTo(out);
        if (out instanceof Finalizable) {
            ((Finalizable)out).finalizeStream();
        }
        else {
            out.flush();
        }
        gen.newLine();
    }
    
    public static void translateAndScale(final PSGenerator gen, Dimension2D imageDimensions, final Rectangle2D targetRect) throws IOException {
        gen.writeln(gen.formatDouble(targetRect.getX()) + " " + gen.formatDouble(targetRect.getY()) + " translate");
        if (imageDimensions == null) {
            imageDimensions = new Dimension(1, 1);
        }
        final double sx = targetRect.getWidth() / imageDimensions.getWidth();
        final double sy = targetRect.getHeight() / imageDimensions.getHeight();
        if (sx != 1.0 || sy != 1.0) {
            gen.writeln(gen.formatDouble(sx) + " " + gen.formatDouble(sy) + " scale");
        }
    }
    
    public static int[] getRGB(final RenderedImage img, final int startX, final int startY, final int w, final int h, int[] rgbArray, final int offset, final int scansize) {
        final Raster raster = img.getData();
        int yoff = offset;
        final int nbands = raster.getNumBands();
        final int dataType = raster.getDataBuffer().getDataType();
        Object data = null;
        switch (dataType) {
            case 0: {
                data = new byte[nbands];
                break;
            }
            case 1: {
                data = new short[nbands];
                break;
            }
            case 3: {
                data = new int[nbands];
                break;
            }
            case 4: {
                data = new float[nbands];
                break;
            }
            case 5: {
                data = new double[nbands];
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown data buffer type: " + dataType);
            }
        }
        if (rgbArray == null) {
            rgbArray = new int[offset + h * scansize];
        }
        final ColorModel colorModel = img.getColorModel();
        for (int y = startY; y < startY + h; ++y, yoff += scansize) {
            int off = yoff;
            for (int x = startX; x < startX + w; ++x) {
                rgbArray[off++] = colorModel.getRGB(raster.getDataElements(x, y, data));
            }
        }
        return rgbArray;
    }
    
    @Deprecated
    public static void renderEPS(final byte[] rawEPS, final String name, final float x, final float y, final float w, final float h, final float bboxx, final float bboxy, final float bboxw, final float bboxh, final PSGenerator gen) throws IOException {
        renderEPS(new ByteArrayInputStream(rawEPS), name, new Rectangle2D.Float(x, y, w, h), new Rectangle2D.Float(bboxx, bboxy, bboxw, bboxh), gen);
    }
    
    public static void renderEPS(final InputStream in, final String name, final Rectangle2D viewport, final Rectangle2D bbox, final PSGenerator gen) throws IOException {
        gen.getResourceTracker().notifyResourceUsageOnPage(PSProcSets.EPS_PROCSET);
        gen.writeln("%AXGBeginEPS: " + name);
        gen.writeln("BeginEPSF");
        gen.writeln(gen.formatDouble(viewport.getX()) + " " + gen.formatDouble(viewport.getY()) + " translate");
        gen.writeln("0 " + gen.formatDouble(viewport.getHeight()) + " translate");
        gen.writeln("1 -1 scale");
        final double sx = viewport.getWidth() / bbox.getWidth();
        final double sy = viewport.getHeight() / bbox.getHeight();
        if (sx != 1.0 || sy != 1.0) {
            gen.writeln(gen.formatDouble(sx) + " " + gen.formatDouble(sy) + " scale");
        }
        if (bbox.getX() != 0.0 || bbox.getY() != 0.0) {
            gen.writeln(gen.formatDouble(-bbox.getX()) + " " + gen.formatDouble(-bbox.getY()) + " translate");
        }
        gen.writeln(gen.formatDouble(bbox.getX()) + " " + gen.formatDouble(bbox.getY()) + " " + gen.formatDouble(bbox.getWidth()) + " " + gen.formatDouble(bbox.getHeight()) + " re clip");
        gen.writeln("newpath");
        final PSResource res = new PSResource("file", name);
        gen.getResourceTracker().registerSuppliedResource(res);
        gen.getResourceTracker().notifyResourceUsageOnPage(res);
        gen.writeDSCComment("BeginDocument", res.getName());
        IOUtils.copy(in, gen.getOutputStream());
        gen.newLine();
        gen.writeDSCComment("EndDocument");
        gen.writeln("EndEPSF");
        gen.writeln("%AXGEndEPS");
    }
    
    static {
        HEX = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
    }
}
