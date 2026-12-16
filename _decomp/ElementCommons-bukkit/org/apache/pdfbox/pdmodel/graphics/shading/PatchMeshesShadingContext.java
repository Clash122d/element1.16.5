// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import java.util.HashMap;
import java.awt.Point;
import java.util.Map;
import javax.imageio.stream.ImageInputStream;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.EOFException;
import java.awt.geom.Point2D;
import java.io.InputStream;
import javax.imageio.stream.MemoryCacheImageInputStream;
import org.apache.pdfbox.pdmodel.common.PDRange;
import java.util.Collections;
import org.apache.pdfbox.cos.COSStream;
import java.io.IOException;
import java.util.ArrayList;
import java.awt.Rectangle;
import org.apache.pdfbox.util.Matrix;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

abstract class PatchMeshesShadingContext extends TriangleBasedShadingContext
{
    private static final Log LOG;
    private List<Patch> patchList;
    
    protected PatchMeshesShadingContext(final PDShadingType6 shading, final ColorModel colorModel, final AffineTransform xform, final Matrix matrix, final Rectangle deviceBounds, final int controlPoints) throws IOException {
        super(shading, colorModel, xform, matrix);
        this.patchList = new ArrayList<Patch>();
        this.patchList = this.collectPatches(shading, xform, matrix, controlPoints);
        this.createPixelTable(deviceBounds);
    }
    
    final List<Patch> collectPatches(final PDShadingType6 shadingType, final AffineTransform xform, final Matrix matrix, final int controlPoints) throws IOException {
        final COSDictionary dict = shadingType.getCOSObject();
        if (!(dict instanceof COSStream)) {
            return Collections.emptyList();
        }
        final PDRange rangeX = shadingType.getDecodeForParameter(0);
        final PDRange rangeY = shadingType.getDecodeForParameter(1);
        if (Float.compare(rangeX.getMin(), rangeX.getMax()) == 0 || Float.compare(rangeY.getMin(), rangeY.getMax()) == 0) {
            return Collections.emptyList();
        }
        final int bitsPerFlag = shadingType.getBitsPerFlag();
        final PDRange[] colRange = new PDRange[this.numberOfColorComponents];
        for (int i = 0; i < this.numberOfColorComponents; ++i) {
            colRange[i] = shadingType.getDecodeForParameter(2 + i);
            if (colRange[i] == null) {
                throw new IOException("Range missing in shading /Decode entry");
            }
        }
        final List<Patch> list = new ArrayList<Patch>();
        final long maxSrcCoord = (long)Math.pow(2.0, this.bitsPerCoordinate) - 1L;
        final long maxSrcColor = (long)Math.pow(2.0, this.bitsPerColorComponent) - 1L;
        final COSStream cosStream = (COSStream)dict;
        final ImageInputStream mciis = new MemoryCacheImageInputStream(cosStream.createInputStream());
        try {
            Point2D[] implicitEdge = new Point2D[4];
            float[][] implicitCornerColor = new float[2][this.numberOfColorComponents];
            byte flag = 0;
            try {
                flag = (byte)(mciis.readBits(bitsPerFlag) & 0x3L);
            }
            catch (final EOFException ex) {
                PatchMeshesShadingContext.LOG.error(ex);
            }
            boolean eof = false;
            while (!eof) {
                try {
                    final boolean isFree = flag == 0;
                    final Patch current = this.readPatch(mciis, isFree, implicitEdge, implicitCornerColor, maxSrcCoord, maxSrcColor, rangeX, rangeY, colRange, matrix, xform, controlPoints);
                    if (current == null) {
                        break;
                    }
                    list.add(current);
                    flag = (byte)(mciis.readBits(bitsPerFlag) & 0x3L);
                    switch (flag) {
                        case 0: {
                            continue;
                        }
                        case 1: {
                            implicitEdge = current.getFlag1Edge();
                            implicitCornerColor = current.getFlag1Color();
                            continue;
                        }
                        case 2: {
                            implicitEdge = current.getFlag2Edge();
                            implicitCornerColor = current.getFlag2Color();
                            continue;
                        }
                        case 3: {
                            implicitEdge = current.getFlag3Edge();
                            implicitCornerColor = current.getFlag3Color();
                            continue;
                        }
                        default: {
                            PatchMeshesShadingContext.LOG.warn("bad flag: " + flag);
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
    
    protected Patch readPatch(final ImageInputStream input, final boolean isFree, final Point2D[] implicitEdge, final float[][] implicitCornerColor, final long maxSrcCoord, final long maxSrcColor, final PDRange rangeX, final PDRange rangeY, final PDRange[] colRange, final Matrix matrix, final AffineTransform xform, final int controlPoints) throws IOException {
        final float[][] color = new float[4][this.numberOfColorComponents];
        final Point2D[] points = new Point2D[controlPoints];
        int pStart = 4;
        int cStart = 2;
        if (isFree) {
            pStart = 0;
            cStart = 0;
        }
        else {
            points[0] = implicitEdge[0];
            points[1] = implicitEdge[1];
            points[2] = implicitEdge[2];
            points[3] = implicitEdge[3];
            for (int i = 0; i < this.numberOfColorComponents; ++i) {
                color[0][i] = implicitCornerColor[0][i];
                color[1][i] = implicitCornerColor[1][i];
            }
        }
        try {
            for (int i = pStart; i < controlPoints; ++i) {
                final long x = input.readBits(this.bitsPerCoordinate);
                final long y = input.readBits(this.bitsPerCoordinate);
                final float px = this.interpolate((float)x, maxSrcCoord, rangeX.getMin(), rangeX.getMax());
                final float py = this.interpolate((float)y, maxSrcCoord, rangeY.getMin(), rangeY.getMax());
                final Point2D p = matrix.transformPoint(px, py);
                xform.transform(p, p);
                points[i] = p;
            }
            for (int i = cStart; i < 4; ++i) {
                for (int j = 0; j < this.numberOfColorComponents; ++j) {
                    final long c = input.readBits(this.bitsPerColorComponent);
                    color[i][j] = this.interpolate((float)c, maxSrcColor, colRange[j].getMin(), colRange[j].getMax());
                }
            }
        }
        catch (final EOFException ex) {
            PatchMeshesShadingContext.LOG.debug("EOF");
            return null;
        }
        return this.generatePatch(points, color);
    }
    
    abstract Patch generatePatch(final Point2D[] p0, final float[][] p1);
    
    private float interpolate(final float x, final long maxValue, final float rangeMin, final float rangeMax) {
        return rangeMin + x / maxValue * (rangeMax - rangeMin);
    }
    
    protected Map<Point, Integer> calcPixelTable(final Rectangle deviceBounds) throws IOException {
        final Map<Point, Integer> map = new HashMap<Point, Integer>();
        for (final Patch it : this.patchList) {
            super.calcPixelTable(it.listOfTriangles, map, deviceBounds);
        }
        return map;
    }
    
    @Override
    public void dispose() {
        this.patchList = null;
        super.dispose();
    }
    
    protected boolean isDataEmpty() {
        return this.patchList.isEmpty();
    }
    
    static {
        LOG = LogFactory.getLog(PatchMeshesShadingContext.class);
    }
}
