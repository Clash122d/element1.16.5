// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.HashMap;
import java.awt.Point;
import java.util.Map;
import java.awt.Rectangle;
import java.awt.geom.Point2D;
import org.apache.pdfbox.pdmodel.common.PDRange;
import javax.imageio.stream.ImageInputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.pdfbox.util.Matrix;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

abstract class GouraudShadingContext extends TriangleBasedShadingContext
{
    private static final Log LOG;
    private List<ShadedTriangle> triangleList;
    
    protected GouraudShadingContext(final PDShading shading, final ColorModel colorModel, final AffineTransform xform, final Matrix matrix) throws IOException {
        super(shading, colorModel, xform, matrix);
        this.triangleList = new ArrayList<ShadedTriangle>();
    }
    
    protected Vertex readVertex(final ImageInputStream input, final long maxSrcCoord, final long maxSrcColor, final PDRange rangeX, final PDRange rangeY, final PDRange[] colRangeTab, final Matrix matrix, final AffineTransform xform) throws IOException {
        final float[] colorComponentTab = new float[this.numberOfColorComponents];
        final long x = input.readBits(this.bitsPerCoordinate);
        final long y = input.readBits(this.bitsPerCoordinate);
        final float dstX = this.interpolate((float)x, maxSrcCoord, rangeX.getMin(), rangeX.getMax());
        final float dstY = this.interpolate((float)y, maxSrcCoord, rangeY.getMin(), rangeY.getMax());
        GouraudShadingContext.LOG.debug("coord: " + String.format("[%06X,%06X] -> [%f,%f]", x, y, dstX, dstY));
        final Point2D p = matrix.transformPoint(dstX, dstY);
        xform.transform(p, p);
        for (int n = 0; n < this.numberOfColorComponents; ++n) {
            final int color = (int)input.readBits(this.bitsPerColorComponent);
            colorComponentTab[n] = this.interpolate((float)color, maxSrcColor, colRangeTab[n].getMin(), colRangeTab[n].getMax());
            GouraudShadingContext.LOG.debug("color[" + n + "]: " + color + "/" + String.format("%02x", color) + "-> color[" + n + "]: " + colorComponentTab[n]);
        }
        final int bitOffset = input.getBitOffset();
        if (bitOffset != 0) {
            input.readBits(8 - bitOffset);
        }
        return new Vertex(p, colorComponentTab);
    }
    
    final void setTriangleList(final List<ShadedTriangle> triangleList) {
        this.triangleList = triangleList;
    }
    
    protected Map<Point, Integer> calcPixelTable(final Rectangle deviceBounds) throws IOException {
        final Map<Point, Integer> map = new HashMap<Point, Integer>();
        super.calcPixelTable(this.triangleList, map, deviceBounds);
        return map;
    }
    
    @Override
    public void dispose() {
        this.triangleList = null;
        super.dispose();
    }
    
    private float interpolate(final float src, final long srcMax, final float dstMin, final float dstMax) {
        return dstMin + src * (dstMax - dstMin) / srcMax;
    }
    
    protected boolean isDataEmpty() {
        return this.triangleList.isEmpty();
    }
    
    static {
        LOG = LogFactory.getLog(GouraudShadingContext.class);
    }
}
