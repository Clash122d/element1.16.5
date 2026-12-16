// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.image.WritableRaster;
import java.awt.image.Raster;
import java.util.Iterator;
import java.awt.geom.Point2D;
import java.util.List;
import java.awt.Rectangle;
import java.io.IOException;
import org.apache.pdfbox.util.Matrix;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import java.awt.Point;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.awt.PaintContext;

abstract class TriangleBasedShadingContext extends ShadingContext implements PaintContext
{
    private static final Log LOG;
    protected int bitsPerCoordinate;
    protected int bitsPerColorComponent;
    protected int numberOfColorComponents;
    private final boolean hasFunction;
    private Map<Point, Integer> pixelTable;
    
    TriangleBasedShadingContext(final PDShading shading, final ColorModel cm, final AffineTransform xform, final Matrix matrix) throws IOException {
        super(shading, cm, xform, matrix);
        final PDTriangleBasedShadingType triangleBasedShadingType = (PDTriangleBasedShadingType)shading;
        this.hasFunction = (shading.getFunction() != null);
        this.bitsPerCoordinate = triangleBasedShadingType.getBitsPerCoordinate();
        TriangleBasedShadingContext.LOG.debug("bitsPerCoordinate: " + (Math.pow(2.0, this.bitsPerCoordinate) - 1.0));
        this.bitsPerColorComponent = triangleBasedShadingType.getBitsPerComponent();
        TriangleBasedShadingContext.LOG.debug("bitsPerColorComponent: " + this.bitsPerColorComponent);
        this.numberOfColorComponents = (this.hasFunction ? 1 : this.getShadingColorSpace().getNumberOfComponents());
        TriangleBasedShadingContext.LOG.debug("numberOfColorComponents: " + this.numberOfColorComponents);
    }
    
    protected final void createPixelTable(final Rectangle deviceBounds) throws IOException {
        this.pixelTable = this.calcPixelTable(deviceBounds);
    }
    
    abstract Map<Point, Integer> calcPixelTable(final Rectangle p0) throws IOException;
    
    protected void calcPixelTable(final List<ShadedTriangle> triangleList, final Map<Point, Integer> map, final Rectangle deviceBounds) throws IOException {
        for (final ShadedTriangle tri : triangleList) {
            final int degree = tri.getDeg();
            if (degree == 2) {
                final Line line = tri.getLine();
                for (final Point p : line.linePoints) {
                    map.put(p, this.evalFunctionAndConvertToRGB(line.calcColor(p)));
                }
            }
            else {
                final int[] boundary = tri.getBoundary();
                boundary[0] = Math.max(boundary[0], deviceBounds.x);
                boundary[1] = Math.min(boundary[1], deviceBounds.x + deviceBounds.width);
                boundary[2] = Math.max(boundary[2], deviceBounds.y);
                boundary[3] = Math.min(boundary[3], deviceBounds.y + deviceBounds.height);
                for (int x = boundary[0]; x <= boundary[1]; ++x) {
                    for (int y = boundary[2]; y <= boundary[3]; ++y) {
                        final Point p2 = new IntPoint(x, y);
                        if (tri.contains(p2)) {
                            map.put(p2, this.evalFunctionAndConvertToRGB(tri.calcColor(p2)));
                        }
                    }
                }
                final Point p3 = new IntPoint((int)Math.round(tri.corner[0].getX()), (int)Math.round(tri.corner[0].getY()));
                final Point p4 = new IntPoint((int)Math.round(tri.corner[1].getX()), (int)Math.round(tri.corner[1].getY()));
                final Point p5 = new IntPoint((int)Math.round(tri.corner[2].getX()), (int)Math.round(tri.corner[2].getY()));
                final Line l1 = new Line(p3, p4, tri.color[0], tri.color[1]);
                final Line l2 = new Line(p4, p5, tri.color[1], tri.color[2]);
                final Line l3 = new Line(p5, p3, tri.color[2], tri.color[0]);
                for (final Point p6 : l1.linePoints) {
                    map.put(p6, this.evalFunctionAndConvertToRGB(l1.calcColor(p6)));
                }
                for (final Point p6 : l2.linePoints) {
                    map.put(p6, this.evalFunctionAndConvertToRGB(l2.calcColor(p6)));
                }
                for (final Point p6 : l3.linePoints) {
                    map.put(p6, this.evalFunctionAndConvertToRGB(l3.calcColor(p6)));
                }
            }
        }
    }
    
    private int evalFunctionAndConvertToRGB(float[] values) throws IOException {
        if (this.hasFunction) {
            values = this.getShading().evalFunction(values);
        }
        return this.convertToRGB(values);
    }
    
    abstract boolean isDataEmpty();
    
    @Override
    public final ColorModel getColorModel() {
        return super.getColorModel();
    }
    
    @Override
    public void dispose() {
        super.dispose();
    }
    
    @Override
    public final Raster getRaster(final int x, final int y, final int w, final int h) {
        final WritableRaster raster = this.getColorModel().createCompatibleWritableRaster(w, h);
        final int[] data = new int[w * h * 4];
        if (!this.isDataEmpty() || this.getBackground() != null) {
            for (int row = 0; row < h; ++row) {
                for (int col = 0; col < w; ++col) {
                    final Point p = new IntPoint(x + col, y + row);
                    final Integer v = this.pixelTable.get(p);
                    int value;
                    if (v != null) {
                        value = v;
                    }
                    else {
                        if (this.getBackground() == null) {
                            continue;
                        }
                        value = this.getRgbBackground();
                    }
                    final int index = (row * w + col) * 4;
                    data[index] = (value & 0xFF);
                    value >>= 8;
                    data[index + 1] = (value & 0xFF);
                    value >>= 8;
                    data[index + 2] = (value & 0xFF);
                    data[index + 3] = 255;
                }
            }
        }
        raster.setPixels(0, 0, w, h, data);
        return raster;
    }
    
    static {
        LOG = LogFactory.getLog(TriangleBasedShadingContext.class);
    }
}
