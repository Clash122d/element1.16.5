// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import java.awt.geom.PathIterator;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

class CloudyBorder
{
    private static final double ANGLE_180_DEG = 3.141592653589793;
    private static final double ANGLE_90_DEG = 1.5707963267948966;
    private static final double ANGLE_34_DEG;
    private static final double ANGLE_30_DEG;
    private static final double ANGLE_12_DEG;
    private final PDAppearanceContentStream output;
    private final PDRectangle annotRect;
    private final double intensity;
    private final double lineWidth;
    private PDRectangle rectWithDiff;
    private boolean outputStarted;
    private double bboxMinX;
    private double bboxMinY;
    private double bboxMaxX;
    private double bboxMaxY;
    
    CloudyBorder(final PDAppearanceContentStream stream, final double intensity, final double lineWidth, final PDRectangle rect) {
        this.outputStarted = false;
        this.output = stream;
        this.intensity = intensity;
        this.lineWidth = lineWidth;
        this.annotRect = rect;
    }
    
    void createCloudyRectangle(final PDRectangle rd) throws IOException {
        this.rectWithDiff = this.applyRectDiff(rd, this.lineWidth / 2.0);
        final double left = this.rectWithDiff.getLowerLeftX();
        final double bottom = this.rectWithDiff.getLowerLeftY();
        final double right = this.rectWithDiff.getUpperRightX();
        final double top = this.rectWithDiff.getUpperRightY();
        this.cloudyRectangleImpl(left, bottom, right, top, false);
        this.finish();
    }
    
    void createCloudyPolygon(final float[][] path) throws IOException {
        final int n = path.length;
        final Point2D.Double[] polygon = new Point2D.Double[n];
        for (int i = 0; i < n; ++i) {
            final float[] array = path[i];
            if (array.length == 2) {
                polygon[i] = new Point2D.Double(array[0], array[1]);
            }
            else if (array.length == 6) {
                polygon[i] = new Point2D.Double(array[4], array[5]);
            }
        }
        this.cloudyPolygonImpl(polygon, false);
        this.finish();
    }
    
    void createCloudyEllipse(final PDRectangle rd) throws IOException {
        this.rectWithDiff = this.applyRectDiff(rd, 0.0);
        final double left = this.rectWithDiff.getLowerLeftX();
        final double bottom = this.rectWithDiff.getLowerLeftY();
        final double right = this.rectWithDiff.getUpperRightX();
        final double top = this.rectWithDiff.getUpperRightY();
        this.cloudyEllipseImpl(left, bottom, right, top);
        this.finish();
    }
    
    PDRectangle getBBox() {
        return this.getRectangle();
    }
    
    PDRectangle getRectangle() {
        return new PDRectangle((float)this.bboxMinX, (float)this.bboxMinY, (float)(this.bboxMaxX - this.bboxMinX), (float)(this.bboxMaxY - this.bboxMinY));
    }
    
    AffineTransform getMatrix() {
        return AffineTransform.getTranslateInstance(-this.bboxMinX, -this.bboxMinY);
    }
    
    PDRectangle getRectDifference() {
        if (this.annotRect == null) {
            final float d = (float)this.lineWidth / 2.0f;
            return new PDRectangle(d, d, (float)this.lineWidth, (float)this.lineWidth);
        }
        final PDRectangle re = (this.rectWithDiff != null) ? this.rectWithDiff : this.annotRect;
        final float left = re.getLowerLeftX() - (float)this.bboxMinX;
        final float bottom = re.getLowerLeftY() - (float)this.bboxMinY;
        final float right = (float)this.bboxMaxX - re.getUpperRightX();
        final float top = (float)this.bboxMaxY - re.getUpperRightY();
        return new PDRectangle(left, bottom, right - left, top - bottom);
    }
    
    private static double cosine(final double dx, final double hypot) {
        if (Double.compare(hypot, 0.0) == 0) {
            return 0.0;
        }
        return dx / hypot;
    }
    
    private static double sine(final double dy, final double hypot) {
        if (Double.compare(hypot, 0.0) == 0) {
            return 0.0;
        }
        return dy / hypot;
    }
    
    private void cloudyRectangleImpl(final double left, final double bottom, final double right, final double top, final boolean isEllipse) throws IOException {
        final double w = right - left;
        final double h = top - bottom;
        if (this.intensity <= 0.0) {
            this.output.addRect((float)left, (float)bottom, (float)w, (float)h);
            this.bboxMinX = left;
            this.bboxMinY = bottom;
            this.bboxMaxX = right;
            this.bboxMaxY = top;
            return;
        }
        Point2D.Double[] polygon;
        if (w < 1.0) {
            polygon = new Point2D.Double[] { new Point2D.Double(left, bottom), new Point2D.Double(left, top), new Point2D.Double(left, bottom) };
        }
        else if (h < 1.0) {
            polygon = new Point2D.Double[] { new Point2D.Double(left, bottom), new Point2D.Double(right, bottom), new Point2D.Double(left, bottom) };
        }
        else {
            polygon = new Point2D.Double[] { new Point2D.Double(left, bottom), new Point2D.Double(right, bottom), new Point2D.Double(right, top), new Point2D.Double(left, top), new Point2D.Double(left, bottom) };
        }
        this.cloudyPolygonImpl(polygon, isEllipse);
    }
    
    private void cloudyPolygonImpl(final Point2D.Double[] vertices, final boolean isEllipse) throws IOException {
        final Point2D.Double[] polygon = this.removeZeroLengthSegments(vertices);
        this.getPositivePolygon(polygon);
        final int numPoints = polygon.length;
        if (numPoints < 2) {
            return;
        }
        if (this.intensity <= 0.0) {
            this.moveTo(polygon[0]);
            for (int i = 1; i < numPoints; ++i) {
                this.lineTo(polygon[i]);
            }
            return;
        }
        double cloudRadius = isEllipse ? this.getEllipseCloudRadius() : this.getPolygonCloudRadius();
        if (cloudRadius < 0.5) {
            cloudRadius = 0.5;
        }
        final double k = Math.cos(CloudyBorder.ANGLE_34_DEG);
        final double advIntermDefault = 2.0 * k * cloudRadius;
        final double advCornerDefault = k * cloudRadius;
        final double[] array = new double[2];
        double anglePrev = 0.0;
        final int n0 = this.computeParamsPolygon(advIntermDefault, advCornerDefault, k, cloudRadius, polygon[numPoints - 2].distance(polygon[0]), array);
        double alphaPrev = (n0 == 0) ? array[0] : CloudyBorder.ANGLE_34_DEG;
        for (int j = 0; j + 1 < numPoints; ++j) {
            final Point2D.Double pt = polygon[j];
            final Point2D.Double ptNext = polygon[j + 1];
            final double length = pt.distance(ptNext);
            if (Double.compare(length, 0.0) == 0) {
                alphaPrev = CloudyBorder.ANGLE_34_DEG;
            }
            else {
                final int n2 = this.computeParamsPolygon(advIntermDefault, advCornerDefault, k, cloudRadius, length, array);
                if (n2 < 0) {
                    if (!this.outputStarted) {
                        this.moveTo(pt);
                    }
                }
                else {
                    final double alpha = array[0];
                    final double dx = array[1];
                    final double angleCur = Math.atan2(ptNext.y - pt.y, ptNext.x - pt.x);
                    if (j == 0) {
                        final Point2D.Double ptPrev = polygon[numPoints - 2];
                        anglePrev = Math.atan2(pt.y - ptPrev.y, pt.x - ptPrev.x);
                    }
                    final double cos = cosine(ptNext.x - pt.x, length);
                    final double sin = sine(ptNext.y - pt.y, length);
                    double x = pt.x;
                    double y = pt.y;
                    this.addCornerCurl(anglePrev, angleCur, cloudRadius, pt.x, pt.y, alpha, alphaPrev, !this.outputStarted);
                    final double adv = 2.0 * k * cloudRadius + 2.0 * dx;
                    x += adv * cos;
                    y += adv * sin;
                    int numInterm;
                    if ((numInterm = n2) >= 1) {
                        this.addFirstIntermediateCurl(angleCur, cloudRadius, alpha, x, y);
                        x += advIntermDefault * cos;
                        y += advIntermDefault * sin;
                        numInterm = n2 - 1;
                    }
                    final Point2D.Double[] template = this.getIntermediateCurlTemplate(angleCur, cloudRadius);
                    for (int l = 0; l < numInterm; ++l) {
                        this.outputCurlTemplate(template, x, y);
                        x += advIntermDefault * cos;
                        y += advIntermDefault * sin;
                    }
                    anglePrev = angleCur;
                    alphaPrev = ((n2 == 0) ? alpha : CloudyBorder.ANGLE_34_DEG);
                }
            }
        }
    }
    
    private int computeParamsPolygon(final double advInterm, final double advCorner, final double k, final double r, final double length, final double[] array) {
        if (Double.compare(length, 0.0) == 0) {
            array[0] = CloudyBorder.ANGLE_34_DEG;
            array[1] = 0.0;
            return -1;
        }
        final int n = (int)Math.ceil((length - 2.0 * advCorner) / advInterm);
        final double e = length - (2.0 * advCorner + n * advInterm);
        final double dx = e / 2.0;
        final double arg = (k * r + dx) / r;
        final double alpha = (arg < -1.0 || arg > 1.0) ? 0.0 : Math.acos(arg);
        array[0] = alpha;
        array[1] = dx;
        return n;
    }
    
    private void addCornerCurl(final double anglePrev, final double angleCur, final double radius, final double cx, final double cy, final double alpha, final double alphaPrev, final boolean addMoveTo) throws IOException {
        double a = anglePrev + 3.141592653589793 + alphaPrev;
        double b = anglePrev + 3.141592653589793 + alphaPrev - Math.toRadians(22.0);
        this.getArcSegment(a, b, cx, cy, radius, radius, null, addMoveTo);
        a = b;
        b = angleCur - alpha;
        this.getArc(a, b, radius, radius, cx, cy, null, false);
    }
    
    private void addFirstIntermediateCurl(final double angleCur, final double r, final double alpha, final double cx, final double cy) throws IOException {
        final double a = angleCur + 3.141592653589793;
        this.getArcSegment(a + alpha, a + alpha - CloudyBorder.ANGLE_30_DEG, cx, cy, r, r, null, false);
        this.getArcSegment(a + alpha - CloudyBorder.ANGLE_30_DEG, a + 1.5707963267948966, cx, cy, r, r, null, false);
        this.getArcSegment(a + 1.5707963267948966, a + 3.141592653589793 - CloudyBorder.ANGLE_34_DEG, cx, cy, r, r, null, false);
    }
    
    private Point2D.Double[] getIntermediateCurlTemplate(final double angleCur, final double r) throws IOException {
        final ArrayList<Point2D.Double> points = new ArrayList<Point2D.Double>();
        final double a = angleCur + 3.141592653589793;
        this.getArcSegment(a + CloudyBorder.ANGLE_34_DEG, a + CloudyBorder.ANGLE_12_DEG, 0.0, 0.0, r, r, points, false);
        this.getArcSegment(a + CloudyBorder.ANGLE_12_DEG, a + 1.5707963267948966, 0.0, 0.0, r, r, points, false);
        this.getArcSegment(a + 1.5707963267948966, a + 3.141592653589793 - CloudyBorder.ANGLE_34_DEG, 0.0, 0.0, r, r, points, false);
        return points.toArray(new Point2D.Double[points.size()]);
    }
    
    private void outputCurlTemplate(final Point2D.Double[] template, final double x, final double y) throws IOException {
        final int n = template.length;
        int i = 0;
        if (n % 3 == 1) {
            final Point2D.Double a = template[0];
            this.moveTo(a.x + x, a.y + y);
            ++i;
        }
        while (i + 2 < n) {
            final Point2D.Double a = template[i];
            final Point2D.Double b = template[i + 1];
            final Point2D.Double c = template[i + 2];
            this.curveTo(a.x + x, a.y + y, b.x + x, b.y + y, c.x + x, c.y + y);
            i += 3;
        }
    }
    
    private PDRectangle applyRectDiff(final PDRectangle rd, final double min) {
        float rectLeft = this.annotRect.getLowerLeftX();
        float rectBottom = this.annotRect.getLowerLeftY();
        float rectRight = this.annotRect.getUpperRightX();
        float rectTop = this.annotRect.getUpperRightY();
        rectLeft = Math.min(rectLeft, rectRight);
        rectBottom = Math.min(rectBottom, rectTop);
        rectRight = Math.max(rectLeft, rectRight);
        rectTop = Math.max(rectBottom, rectTop);
        double rdLeft;
        double rdBottom;
        double rdRight;
        double rdTop;
        if (rd != null) {
            rdLeft = Math.max(rd.getLowerLeftX(), min);
            rdBottom = Math.max(rd.getLowerLeftY(), min);
            rdRight = Math.max(rd.getUpperRightX(), min);
            rdTop = Math.max(rd.getUpperRightY(), min);
        }
        else {
            rdLeft = min;
            rdBottom = min;
            rdRight = min;
            rdTop = min;
        }
        rectLeft += (float)rdLeft;
        rectBottom += (float)rdBottom;
        rectRight -= (float)rdRight;
        rectTop -= (float)rdTop;
        return new PDRectangle(rectLeft, rectBottom, rectRight - rectLeft, rectTop - rectBottom);
    }
    
    private void reversePolygon(final Point2D.Double[] points) {
        final int len = points.length;
        for (int n = len / 2, i = 0; i < n; ++i) {
            final int j = len - i - 1;
            final Point2D.Double pi = points[i];
            final Point2D.Double pj = points[j];
            points[i] = pj;
            points[j] = pi;
        }
    }
    
    private void getPositivePolygon(final Point2D.Double[] points) {
        if (this.getPolygonDirection(points) < 0.0) {
            this.reversePolygon(points);
        }
    }
    
    private double getPolygonDirection(final Point2D.Double[] points) {
        double a = 0.0;
        for (int len = points.length, i = 0; i < len; ++i) {
            final int j = (i + 1) % len;
            a += points[i].x * points[j].y - points[i].y * points[j].x;
        }
        return a;
    }
    
    private void getArc(final double startAng, final double endAng, final double rx, final double ry, final double cx, final double cy, final ArrayList<Point2D.Double> out, final boolean addMoveTo) throws IOException {
        final double angleIncr = 1.5707963267948966;
        final double startx = rx * Math.cos(startAng) + cx;
        final double starty = ry * Math.sin(startAng) + cy;
        double angleTodo;
        for (angleTodo = endAng - startAng; angleTodo < 0.0; angleTodo += 6.283185307179586) {}
        final double sweep = angleTodo;
        double angleDone = 0.0;
        if (addMoveTo) {
            if (out != null) {
                out.add(new Point2D.Double(startx, starty));
            }
            else {
                this.moveTo(startx, starty);
            }
        }
        while (angleTodo > 1.5707963267948966) {
            this.getArcSegment(startAng + angleDone, startAng + angleDone + 1.5707963267948966, cx, cy, rx, ry, out, false);
            angleDone += 1.5707963267948966;
            angleTodo -= 1.5707963267948966;
        }
        if (angleTodo > 0.0) {
            this.getArcSegment(startAng + angleDone, startAng + sweep, cx, cy, rx, ry, out, false);
        }
    }
    
    private void getArcSegment(final double startAng, final double endAng, final double cx, final double cy, final double rx, final double ry, final ArrayList<Point2D.Double> out, final boolean addMoveTo) throws IOException {
        final double cosA = Math.cos(startAng);
        final double sinA = Math.sin(startAng);
        final double cosB = Math.cos(endAng);
        final double sinB = Math.sin(endAng);
        final double denom = Math.sin((endAng - startAng) / 2.0);
        if (Double.compare(denom, 0.0) == 0) {
            if (addMoveTo) {
                final double xs = cx + rx * cosA;
                final double ys = cy + ry * sinA;
                if (out != null) {
                    out.add(new Point2D.Double(xs, ys));
                }
                else {
                    this.moveTo(xs, ys);
                }
            }
            return;
        }
        final double bcp = 1.333333333 * (1.0 - Math.cos((endAng - startAng) / 2.0)) / denom;
        final double p1x = cx + rx * (cosA - bcp * sinA);
        final double p1y = cy + ry * (sinA + bcp * cosA);
        final double p2x = cx + rx * (cosB + bcp * sinB);
        final double p2y = cy + ry * (sinB - bcp * cosB);
        final double p3x = cx + rx * cosB;
        final double p3y = cy + ry * sinB;
        if (addMoveTo) {
            final double xs2 = cx + rx * cosA;
            final double ys2 = cy + ry * sinA;
            if (out != null) {
                out.add(new Point2D.Double(xs2, ys2));
            }
            else {
                this.moveTo(xs2, ys2);
            }
        }
        if (out != null) {
            out.add(new Point2D.Double(p1x, p1y));
            out.add(new Point2D.Double(p2x, p2y));
            out.add(new Point2D.Double(p3x, p3y));
        }
        else {
            this.curveTo(p1x, p1y, p2x, p2y, p3x, p3y);
        }
    }
    
    private static Point2D.Double[] flattenEllipse(final double left, final double bottom, final double right, final double top) {
        final Ellipse2D.Double ellipse = new Ellipse2D.Double(left, bottom, right - left, top - bottom);
        final double flatness = 0.5;
        final PathIterator iterator = ellipse.getPathIterator(null, 0.5);
        final double[] coords = new double[6];
        final ArrayList<Point2D.Double> points = new ArrayList<Point2D.Double>();
        while (!iterator.isDone()) {
            switch (iterator.currentSegment(coords)) {
                case 0:
                case 1: {
                    points.add(new Point2D.Double(coords[0], coords[1]));
                    break;
                }
            }
            iterator.next();
        }
        final int size = points.size();
        final double closeTestLimit = 0.05;
        if (size >= 2 && points.get(size - 1).distance(points.get(0)) > 0.05) {
            points.add(points.get(points.size() - 1));
        }
        return points.toArray(new Point2D.Double[points.size()]);
    }
    
    private void cloudyEllipseImpl(final double leftOrig, final double bottomOrig, final double rightOrig, final double topOrig) throws IOException {
        if (this.intensity <= 0.0) {
            this.drawBasicEllipse(leftOrig, bottomOrig, rightOrig, topOrig);
            return;
        }
        double left = leftOrig;
        double bottom = bottomOrig;
        double right = rightOrig;
        double top = topOrig;
        final double width = right - left;
        final double height = top - bottom;
        double cloudRadius = this.getEllipseCloudRadius();
        final double threshold1 = 0.5 * cloudRadius;
        if (width < threshold1 && height < threshold1) {
            this.drawBasicEllipse(left, bottom, right, top);
            return;
        }
        final double threshold2 = 5.0;
        if ((width < 5.0 && height > 20.0) || (width > 20.0 && height < 5.0)) {
            this.cloudyRectangleImpl(left, bottom, right, top, true);
            return;
        }
        final double radiusAdj = Math.sin(CloudyBorder.ANGLE_12_DEG) * cloudRadius - 1.5;
        if (width > 2.0 * radiusAdj) {
            left += radiusAdj;
            right -= radiusAdj;
        }
        else {
            final double mid = (left + right) / 2.0;
            left = mid - 0.1;
            right = mid + 0.1;
        }
        if (height > 2.0 * radiusAdj) {
            top -= radiusAdj;
            bottom += radiusAdj;
        }
        else {
            final double mid = (top + bottom) / 2.0;
            top = mid + 0.1;
            bottom = mid - 0.1;
        }
        final Point2D.Double[] flatPolygon = flattenEllipse(left, bottom, right, top);
        int numPoints = flatPolygon.length;
        if (numPoints < 2) {
            return;
        }
        double totLen = 0.0;
        for (int i = 1; i < numPoints; ++i) {
            totLen += flatPolygon[i - 1].distance(flatPolygon[i]);
        }
        final double k = Math.cos(CloudyBorder.ANGLE_34_DEG);
        double curlAdvance = 2.0 * k * cloudRadius;
        final int n = (int)Math.ceil(totLen / curlAdvance);
        if (n < 2) {
            this.drawBasicEllipse(leftOrig, bottomOrig, rightOrig, topOrig);
            return;
        }
        curlAdvance = totLen / n;
        cloudRadius = curlAdvance / (2.0 * k);
        if (cloudRadius < 0.5) {
            cloudRadius = 0.5;
            curlAdvance = 2.0 * k * cloudRadius;
        }
        else if (cloudRadius < 3.0) {
            this.drawBasicEllipse(leftOrig, bottomOrig, rightOrig, topOrig);
            return;
        }
        final int centerPointsLength = n;
        final Point2D.Double[] centerPoints = new Point2D.Double[centerPointsLength];
        int centerPointsIndex = 0;
        double lengthRemain = 0.0;
        final double comparisonToler = this.lineWidth * 0.1;
        for (int j = 0; j + 1 < numPoints; ++j) {
            final Point2D.Double p1 = flatPolygon[j];
            final Point2D.Double p2 = flatPolygon[j + 1];
            final double dx = p2.x - p1.x;
            final double dy = p2.y - p1.y;
            final double length = p1.distance(p2);
            if (Double.compare(length, 0.0) != 0) {
                double lengthTodo = length + lengthRemain;
                if (lengthTodo >= curlAdvance - comparisonToler || j == numPoints - 2) {
                    final double cos = cosine(dx, length);
                    final double sin = sine(dy, length);
                    double d = curlAdvance - lengthRemain;
                    do {
                        final double x = p1.x + d * cos;
                        final double y = p1.y + d * sin;
                        if (centerPointsIndex < centerPointsLength) {
                            centerPoints[centerPointsIndex++] = new Point2D.Double(x, y);
                        }
                        lengthTodo -= curlAdvance;
                        d += curlAdvance;
                    } while (lengthTodo >= curlAdvance - comparisonToler);
                    lengthRemain = lengthTodo;
                    if (lengthRemain < 0.0) {
                        lengthRemain = 0.0;
                    }
                }
                else {
                    lengthRemain += length;
                }
            }
        }
        numPoints = centerPointsIndex;
        double anglePrev = 0.0;
        double alphaPrev = 0.0;
        for (int l = 0; l < numPoints; ++l) {
            int idxNext = l + 1;
            if (l + 1 >= numPoints) {
                idxNext = 0;
            }
            final Point2D.Double pt = centerPoints[l];
            final Point2D.Double ptNext = centerPoints[idxNext];
            if (l == 0) {
                final Point2D.Double ptPrev = centerPoints[numPoints - 1];
                anglePrev = Math.atan2(pt.y - ptPrev.y, pt.x - ptPrev.x);
                alphaPrev = this.computeParamsEllipse(ptPrev, pt, cloudRadius, curlAdvance);
            }
            final double angleCur = Math.atan2(ptNext.y - pt.y, ptNext.x - pt.x);
            final double alpha = this.computeParamsEllipse(pt, ptNext, cloudRadius, curlAdvance);
            this.addCornerCurl(anglePrev, angleCur, cloudRadius, pt.x, pt.y, alpha, alphaPrev, !this.outputStarted);
            anglePrev = angleCur;
            alphaPrev = alpha;
        }
    }
    
    private double computeParamsEllipse(final Point2D.Double pt, final Point2D.Double ptNext, final double r, final double curlAdv) {
        final double length = pt.distance(ptNext);
        if (Double.compare(length, 0.0) == 0) {
            return CloudyBorder.ANGLE_34_DEG;
        }
        final double e = length - curlAdv;
        final double arg = (curlAdv / 2.0 + e / 2.0) / r;
        return (arg < -1.0 || arg > 1.0) ? 0.0 : Math.acos(arg);
    }
    
    private Point2D.Double[] removeZeroLengthSegments(final Point2D.Double[] polygon) {
        final int np = polygon.length;
        if (np <= 2) {
            return polygon;
        }
        final double toler = 0.5;
        int npNew = np;
        Point2D.Double ptPrev = polygon[0];
        for (int i = 1; i < np; ++i) {
            final Point2D.Double pt = polygon[i];
            if (Math.abs(pt.x - ptPrev.x) < 0.5 && Math.abs(pt.y - ptPrev.y) < 0.5) {
                polygon[i] = null;
                --npNew;
            }
            ptPrev = pt;
        }
        if (npNew == np) {
            return polygon;
        }
        final Point2D.Double[] polygonNew = new Point2D.Double[npNew];
        int j = 0;
        for (final Point2D.Double pt2 : polygon) {
            if (pt2 != null) {
                polygonNew[j++] = pt2;
            }
        }
        return polygonNew;
    }
    
    private void drawBasicEllipse(final double left, final double bottom, final double right, final double top) throws IOException {
        final double rx = Math.abs(right - left) / 2.0;
        final double ry = Math.abs(top - bottom) / 2.0;
        final double cx = (left + right) / 2.0;
        final double cy = (bottom + top) / 2.0;
        this.getArc(0.0, 6.283185307179586, rx, ry, cx, cy, null, true);
    }
    
    private void beginOutput(final double x, final double y) throws IOException {
        this.bboxMinX = x;
        this.bboxMinY = y;
        this.bboxMaxX = x;
        this.bboxMaxY = y;
        this.outputStarted = true;
        this.output.setLineJoinStyle(2);
    }
    
    private void updateBBox(final double x, final double y) {
        this.bboxMinX = Math.min(this.bboxMinX, x);
        this.bboxMinY = Math.min(this.bboxMinY, y);
        this.bboxMaxX = Math.max(this.bboxMaxX, x);
        this.bboxMaxY = Math.max(this.bboxMaxY, y);
    }
    
    private void moveTo(final Point2D.Double p) throws IOException {
        this.moveTo(p.x, p.y);
    }
    
    private void moveTo(final double x, final double y) throws IOException {
        if (this.outputStarted) {
            this.updateBBox(x, y);
        }
        else {
            this.beginOutput(x, y);
        }
        this.output.moveTo((float)x, (float)y);
    }
    
    private void lineTo(final Point2D.Double p) throws IOException {
        this.lineTo(p.x, p.y);
    }
    
    private void lineTo(final double x, final double y) throws IOException {
        if (this.outputStarted) {
            this.updateBBox(x, y);
        }
        else {
            this.beginOutput(x, y);
        }
        this.output.lineTo((float)x, (float)y);
    }
    
    private void curveTo(final double ax, final double ay, final double bx, final double by, final double cx, final double cy) throws IOException {
        this.updateBBox(ax, ay);
        this.updateBBox(bx, by);
        this.updateBBox(cx, cy);
        this.output.curveTo((float)ax, (float)ay, (float)bx, (float)by, (float)cx, (float)cy);
    }
    
    private void finish() throws IOException {
        if (this.outputStarted) {
            this.output.closePath();
        }
        if (this.lineWidth > 0.0) {
            final double d = this.lineWidth / 2.0;
            this.bboxMinX -= d;
            this.bboxMinY -= d;
            this.bboxMaxX += d;
            this.bboxMaxY += d;
        }
    }
    
    private double getEllipseCloudRadius() {
        return 4.75 * this.intensity + 0.5 * this.lineWidth;
    }
    
    private double getPolygonCloudRadius() {
        return 4.0 * this.intensity + 0.5 * this.lineWidth;
    }
    
    static {
        ANGLE_34_DEG = Math.toRadians(34.0);
        ANGLE_30_DEG = Math.toRadians(30.0);
        ANGLE_12_DEG = Math.toRadians(12.0);
    }
}
