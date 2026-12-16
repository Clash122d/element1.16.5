// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import javax.imageio.stream.ImageInputStream;
import org.apache.pdfbox.cos.COSDictionary;
import java.awt.geom.Point2D;
import java.io.EOFException;
import java.io.InputStream;
import javax.imageio.stream.MemoryCacheImageInputStream;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.common.PDRange;
import java.util.Collections;
import org.apache.pdfbox.cos.COSStream;
import java.util.List;
import java.io.IOException;
import java.awt.Rectangle;
import org.apache.pdfbox.util.Matrix;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

class Type4ShadingContext extends GouraudShadingContext
{
    private static final Log LOG;
    private final int bitsPerFlag;
    
    Type4ShadingContext(final PDShadingType4 shading, final ColorModel cm, final AffineTransform xform, final Matrix matrix, final Rectangle deviceBounds) throws IOException {
        super(shading, cm, xform, matrix);
        Type4ShadingContext.LOG.debug("Type4ShadingContext");
        this.bitsPerFlag = shading.getBitsPerFlag();
        Type4ShadingContext.LOG.debug("bitsPerFlag: " + this.bitsPerFlag);
        this.setTriangleList(this.collectTriangles(shading, xform, matrix));
        this.createPixelTable(deviceBounds);
    }
    
    private List<ShadedTriangle> collectTriangles(final PDShadingType4 freeTriangleShadingType, final AffineTransform xform, final Matrix matrix) throws IOException {
        final COSDictionary dict = freeTriangleShadingType.getCOSObject();
        if (!(dict instanceof COSStream)) {
            return Collections.emptyList();
        }
        final PDRange rangeX = freeTriangleShadingType.getDecodeForParameter(0);
        final PDRange rangeY = freeTriangleShadingType.getDecodeForParameter(1);
        if (Float.compare(rangeX.getMin(), rangeX.getMax()) == 0 || Float.compare(rangeY.getMin(), rangeY.getMax()) == 0) {
            return Collections.emptyList();
        }
        final PDRange[] colRange = new PDRange[this.numberOfColorComponents];
        for (int i = 0; i < this.numberOfColorComponents; ++i) {
            colRange[i] = freeTriangleShadingType.getDecodeForParameter(2 + i);
        }
        final List<ShadedTriangle> list = new ArrayList<ShadedTriangle>();
        final long maxSrcCoord = (long)Math.pow(2.0, this.bitsPerCoordinate) - 1L;
        final long maxSrcColor = (long)Math.pow(2.0, this.bitsPerColorComponent) - 1L;
        final COSStream stream = (COSStream)dict;
        final ImageInputStream mciis = new MemoryCacheImageInputStream(stream.createInputStream());
        try {
            byte flag = 0;
            try {
                flag = (byte)(mciis.readBits(this.bitsPerFlag) & 0x3L);
            }
            catch (final EOFException ex) {
                Type4ShadingContext.LOG.error(ex);
            }
            boolean eof = false;
            while (!eof) {
                try {
                    switch (flag) {
                        case 0: {
                            final Vertex p0 = this.readVertex(mciis, maxSrcCoord, maxSrcColor, rangeX, rangeY, colRange, matrix, xform);
                            flag = (byte)(mciis.readBits(this.bitsPerFlag) & 0x3L);
                            if (flag != 0) {
                                Type4ShadingContext.LOG.error("bad triangle: " + flag);
                            }
                            final Vertex p2 = this.readVertex(mciis, maxSrcCoord, maxSrcColor, rangeX, rangeY, colRange, matrix, xform);
                            mciis.readBits(this.bitsPerFlag);
                            if (flag != 0) {
                                Type4ShadingContext.LOG.error("bad triangle: " + flag);
                            }
                            final Vertex p3 = this.readVertex(mciis, maxSrcCoord, maxSrcColor, rangeX, rangeY, colRange, matrix, xform);
                            final Point2D[] ps = { p0.point, p2.point, p3.point };
                            final float[][] cs = { p0.color, p2.color, p3.color };
                            list.add(new ShadedTriangle(ps, cs));
                            flag = (byte)(mciis.readBits(this.bitsPerFlag) & 0x3L);
                            continue;
                        }
                        case 1:
                        case 2: {
                            final int lastIndex = list.size() - 1;
                            if (lastIndex < 0) {
                                Type4ShadingContext.LOG.error("broken data stream: " + list.size());
                                continue;
                            }
                            final ShadedTriangle preTri = list.get(lastIndex);
                            final Vertex p3 = this.readVertex(mciis, maxSrcCoord, maxSrcColor, rangeX, rangeY, colRange, matrix, xform);
                            final Point2D[] ps = { (flag == 1) ? preTri.corner[1] : preTri.corner[0], preTri.corner[2], p3.point };
                            final float[][] cs = { (flag == 1) ? preTri.color[1] : preTri.color[0], preTri.color[2], p3.color };
                            list.add(new ShadedTriangle(ps, cs));
                            flag = (byte)(mciis.readBits(this.bitsPerFlag) & 0x3L);
                            continue;
                        }
                        default: {
                            Type4ShadingContext.LOG.warn("bad flag: " + flag);
                            continue;
                        }
                    }
                }
                catch (final EOFException ex2) {
                    eof = true;
                }
            }
        }
        finally {
            mciis.close();
        }
        return list;
    }
    
    static {
        LOG = LogFactory.getLog(Type4ShadingContext.class);
    }
}
