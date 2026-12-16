// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Locale;
import java.util.List;
import java.util.ArrayList;
import java.awt.geom.GeneralPath;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

class GlyphRenderer
{
    private static final Log LOG;
    private GlyphDescription glyphDescription;
    
    GlyphRenderer(final GlyphDescription glyphDescription) {
        this.glyphDescription = glyphDescription;
    }
    
    public GeneralPath getPath() {
        final Point[] points = this.describe(this.glyphDescription);
        return this.calculatePath(points);
    }
    
    private Point[] describe(final GlyphDescription gd) {
        int endPtIndex = 0;
        int endPtOfContourIndex = -1;
        final Point[] points = new Point[gd.getPointCount()];
        for (int i = 0; i < gd.getPointCount(); ++i) {
            if (endPtOfContourIndex == -1) {
                endPtOfContourIndex = gd.getEndPtOfContours(endPtIndex);
            }
            final boolean endPt = endPtOfContourIndex == i;
            if (endPt) {
                ++endPtIndex;
                endPtOfContourIndex = -1;
            }
            points[i] = new Point(gd.getXCoordinate(i), gd.getYCoordinate(i), (gd.getFlags(i) & 0x1) != 0x0, endPt);
        }
        return points;
    }
    
    private GeneralPath calculatePath(final Point[] points) {
        final GeneralPath path = new GeneralPath();
        int start = 0;
        for (int p = 0, len = points.length; p < len; ++p) {
            if (points[p].endOfContour) {
                final Point firstPoint = points[start];
                final Point lastPoint = points[p];
                final List<Point> contour = new ArrayList<Point>();
                for (int q = start; q <= p; ++q) {
                    contour.add(points[q]);
                }
                if (points[start].onCurve) {
                    contour.add(firstPoint);
                }
                else if (points[p].onCurve) {
                    contour.add(0, lastPoint);
                }
                else {
                    final Point pmid = this.midValue(firstPoint, lastPoint);
                    contour.add(0, pmid);
                    contour.add(pmid);
                }
                this.moveTo(path, contour.get(0));
                for (int j = 1, clen = contour.size(); j < clen; ++j) {
                    final Point pnow = contour.get(j);
                    if (pnow.onCurve) {
                        this.lineTo(path, pnow);
                    }
                    else if (contour.get(j + 1).onCurve) {
                        this.quadTo(path, pnow, contour.get(j + 1));
                        ++j;
                    }
                    else {
                        this.quadTo(path, pnow, this.midValue(pnow, contour.get(j + 1)));
                    }
                }
                path.closePath();
                start = p + 1;
            }
        }
        return path;
    }
    
    private void moveTo(final GeneralPath path, final Point point) {
        path.moveTo((float)point.x, (float)point.y);
        if (GlyphRenderer.LOG.isDebugEnabled()) {
            GlyphRenderer.LOG.trace("moveTo: " + String.format(Locale.US, "%d,%d", point.x, point.y));
        }
    }
    
    private void lineTo(final GeneralPath path, final Point point) {
        path.lineTo((float)point.x, (float)point.y);
        if (GlyphRenderer.LOG.isDebugEnabled()) {
            GlyphRenderer.LOG.trace("lineTo: " + String.format(Locale.US, "%d,%d", point.x, point.y));
        }
    }
    
    private void quadTo(final GeneralPath path, final Point ctrlPoint, final Point point) {
        path.quadTo((float)ctrlPoint.x, (float)ctrlPoint.y, (float)point.x, (float)point.y);
        if (GlyphRenderer.LOG.isDebugEnabled()) {
            GlyphRenderer.LOG.trace("quadTo: " + String.format(Locale.US, "%d,%d %d,%d", ctrlPoint.x, ctrlPoint.y, point.x, point.y));
        }
    }
    
    private int midValue(final int a, final int b) {
        return a + (b - a) / 2;
    }
    
    private Point midValue(final Point point1, final Point point2) {
        return new Point(this.midValue(point1.x, point2.x), this.midValue(point1.y, point2.y));
    }
    
    static {
        LOG = LogFactory.getLog(GlyphRenderer.class);
    }
    
    private static class Point
    {
        private int x;
        private int y;
        private boolean onCurve;
        private boolean endOfContour;
        
        Point(final int xValue, final int yValue, final boolean onCurveValue, final boolean endOfContourValue) {
            this.x = 0;
            this.y = 0;
            this.onCurve = true;
            this.endOfContour = false;
            this.x = xValue;
            this.y = yValue;
            this.onCurve = onCurveValue;
            this.endOfContour = endOfContourValue;
        }
        
        Point(final int xValue, final int yValue) {
            this(xValue, yValue, true, false);
        }
        
        @Override
        public String toString() {
            return String.format(Locale.US, "Point(%d,%d,%s,%s)", this.x, this.y, this.onCurve ? "onCurve" : "", this.endOfContour ? "endOfContour" : "");
        }
    }
}
