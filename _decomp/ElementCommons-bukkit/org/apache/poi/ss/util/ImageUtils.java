// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.util;

import org.apache.poi.util.POILogFactory;
import java.util.function.Consumer;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.util.Units;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.PictureData;
import org.apache.poi.ss.usermodel.ClientAnchor;
import java.util.function.Function;
import java.io.ByteArrayInputStream;
import org.apache.poi.hssf.usermodel.HSSFClientAnchor;
import org.apache.poi.ss.usermodel.Picture;
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;
import java.awt.image.BufferedImage;
import java.util.Iterator;
import javax.imageio.stream.ImageInputStream;
import java.io.IOException;
import javax.imageio.ImageReader;
import javax.imageio.ImageIO;
import java.awt.Dimension;
import java.io.InputStream;
import org.apache.poi.util.POILogger;

public final class ImageUtils
{
    private static final POILogger logger;
    private static final int WIDTH_UNITS = 1024;
    private static final int HEIGHT_UNITS = 256;
    
    private ImageUtils() {
    }
    
    public static Dimension getImageDimension(final InputStream is, final int type) {
        final Dimension size = new Dimension();
        switch (type) {
            case 5:
            case 6:
            case 7: {
                try (final ImageInputStream iis = ImageIO.createImageInputStream(is)) {
                    final Iterator<ImageReader> i = ImageIO.getImageReaders(iis);
                    if (i.hasNext()) {
                        final ImageReader r = i.next();
                        try {
                            r.setInput(iis);
                            final BufferedImage img = r.read(0);
                            final int[] dpi = getResolution(r);
                            if (dpi[0] == 0) {
                                dpi[0] = 96;
                            }
                            if (dpi[1] == 0) {
                                dpi[1] = 96;
                            }
                            size.width = img.getWidth() * 96 / dpi[0];
                            size.height = img.getHeight() * 96 / dpi[1];
                        }
                        finally {
                            r.dispose();
                        }
                    }
                    else {
                        ImageUtils.logger.log(5, "ImageIO found no images");
                    }
                }
                catch (final IOException e) {
                    ImageUtils.logger.log(5, e);
                }
                break;
            }
            default: {
                ImageUtils.logger.log(5, "Only JPEG, PNG and DIB pictures can be automatically sized");
                break;
            }
        }
        return size;
    }
    
    public static int[] getResolution(final ImageReader r) throws IOException {
        int hdpi = 96;
        int vdpi = 96;
        final double mm2inch = 25.4;
        final Element node = (Element)r.getImageMetadata(0).getAsTree("javax_imageio_1.0");
        NodeList lst = node.getElementsByTagName("HorizontalPixelSize");
        if (lst != null && lst.getLength() == 1) {
            hdpi = (int)(mm2inch / Float.parseFloat(((Element)lst.item(0)).getAttribute("value")));
        }
        lst = node.getElementsByTagName("VerticalPixelSize");
        if (lst != null && lst.getLength() == 1) {
            vdpi = (int)(mm2inch / Float.parseFloat(((Element)lst.item(0)).getAttribute("value")));
        }
        return new int[] { hdpi, vdpi };
    }
    
    public static Dimension setPreferredSize(final Picture picture, final double scaleX, final double scaleY) {
        final ClientAnchor anchor = picture.getClientAnchor();
        final boolean isHSSF = anchor instanceof HSSFClientAnchor;
        final PictureData data = picture.getPictureData();
        final Sheet sheet = picture.getSheet();
        final Dimension imgSize = (scaleX == Double.MAX_VALUE || scaleY == Double.MAX_VALUE) ? getImageDimension(new ByteArrayInputStream(data.getData()), data.getPictureType()) : new Dimension();
        final Dimension anchorSize = (scaleX != Double.MAX_VALUE || scaleY != Double.MAX_VALUE) ? getDimensionFromAnchor(picture) : new Dimension();
        final double scaledWidth = (scaleX == Double.MAX_VALUE) ? imgSize.getWidth() : (anchorSize.getWidth() / 9525.0 * scaleX);
        final double scaledHeight = (scaleY == Double.MAX_VALUE) ? imgSize.getHeight() : (anchorSize.getHeight() / 9525.0 * scaleY);
        scaleCell(scaledWidth, anchor.getCol1(), anchor.getDx1(), anchor::setCol2, anchor::setDx2, isHSSF ? 1024 : 0, (Function<Integer, Number>)sheet::getColumnWidthInPixels);
        scaleCell(scaledHeight, anchor.getRow1(), anchor.getDy1(), anchor::setRow2, anchor::setDy2, isHSSF ? 256 : 0, row -> getRowHeightInPixels(sheet, row));
        return new Dimension((int)Math.round(scaledWidth * 9525.0), (int)Math.round(scaledHeight * 9525.0));
    }
    
    public static Dimension getDimensionFromAnchor(final Picture picture) {
        final ClientAnchor anchor = picture.getClientAnchor();
        final boolean isHSSF = anchor instanceof HSSFClientAnchor;
        final Sheet sheet = picture.getSheet();
        Dimension imgSize = null;
        if (anchor.getCol2() < anchor.getCol1() || anchor.getRow2() < anchor.getRow1()) {
            final PictureData data = picture.getPictureData();
            imgSize = getImageDimension(new ByteArrayInputStream(data.getData()), data.getPictureType());
        }
        final int w = getDimFromCell((imgSize == null) ? 0.0 : imgSize.getWidth(), anchor.getCol1(), anchor.getDx1(), anchor.getCol2(), anchor.getDx2(), isHSSF ? 1024 : 0, (Function<Integer, Number>)sheet::getColumnWidthInPixels);
        final int h = getDimFromCell((imgSize == null) ? 0.0 : imgSize.getHeight(), anchor.getRow1(), anchor.getDy1(), anchor.getRow2(), anchor.getDy2(), isHSSF ? 256 : 0, row -> getRowHeightInPixels(sheet, row));
        return new Dimension(w, h);
    }
    
    public static double getRowHeightInPixels(final Sheet sheet, final int rowNum) {
        final Row r = sheet.getRow(rowNum);
        final double points = (r == null) ? sheet.getDefaultRowHeightInPoints() : ((double)r.getHeightInPoints());
        return Units.toEMU(points) / 9525.0;
    }
    
    private static void scaleCell(final double targetSize, final int startCell, final int startD, final Consumer<Integer> endCell, final Consumer<Integer> endD, final int hssfUnits, final Function<Integer, Number> nextSize) {
        if (targetSize < 0.0) {
            throw new IllegalArgumentException("target size < 0");
        }
        int cellIdx = startCell;
        double totalDim = 0.0;
        double dim;
        double delta;
        while (true) {
            double remDim;
            dim = (remDim = nextSize.apply(cellIdx).doubleValue());
            if (cellIdx == startCell) {
                if (hssfUnits > 0) {
                    remDim *= 1.0 - startD / (double)hssfUnits;
                }
                else {
                    remDim -= startD / 9525.0;
                }
            }
            delta = targetSize - totalDim;
            if (delta < remDim) {
                break;
            }
            ++cellIdx;
            totalDim += remDim;
        }
        double endDval;
        if (hssfUnits > 0) {
            endDval = delta / dim * hssfUnits;
        }
        else {
            endDval = delta * 9525.0;
        }
        if (cellIdx == startCell) {
            endDval += startD;
        }
        endCell.accept(cellIdx);
        endD.accept((int)Math.rint(endDval));
    }
    
    private static int getDimFromCell(final double imgSize, final int startCell, final int startD, final int endCell, final int endD, final int hssfUnits, final Function<Integer, Number> nextSize) {
        double targetSize;
        if (endCell < startCell) {
            targetSize = imgSize * 9525.0;
        }
        else {
            targetSize = 0.0;
            for (int cellIdx = startCell; cellIdx <= endCell; ++cellIdx) {
                final double dim = nextSize.apply(cellIdx).doubleValue() * 9525.0;
                double leadSpace = 0.0;
                if (cellIdx == startCell) {
                    leadSpace = ((hssfUnits > 0) ? (dim * startD / hssfUnits) : startD);
                }
                double trailSpace = 0.0;
                if (cellIdx == endCell) {
                    trailSpace = ((hssfUnits > 0) ? (dim * (hssfUnits - endD) / hssfUnits) : (dim - endD));
                }
                targetSize += dim - leadSpace - trailSpace;
            }
        }
        return (int)Math.rint(targetSize);
    }
    
    static {
        logger = POILogFactory.getLogger(ImageUtils.class);
    }
}
