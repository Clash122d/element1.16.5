// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common;

import java.awt.geom.Point2D;
import java.awt.geom.GeneralPath;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSNumber;
import java.util.Arrays;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSArray;

public class PDRectangle implements COSObjectable
{
    private static final float POINTS_PER_INCH = 72.0f;
    private static final float POINTS_PER_MM = 2.8346457f;
    public static final PDRectangle LETTER;
    public static final PDRectangle LEGAL;
    public static final PDRectangle A0;
    public static final PDRectangle A1;
    public static final PDRectangle A2;
    public static final PDRectangle A3;
    public static final PDRectangle A4;
    public static final PDRectangle A5;
    public static final PDRectangle A6;
    private final COSArray rectArray;
    
    public PDRectangle() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }
    
    public PDRectangle(final float width, final float height) {
        this(0.0f, 0.0f, width, height);
    }
    
    public PDRectangle(final float x, final float y, final float width, final float height) {
        (this.rectArray = new COSArray()).add(new COSFloat(x));
        this.rectArray.add(new COSFloat(y));
        this.rectArray.add(new COSFloat(x + width));
        this.rectArray.add(new COSFloat(y + height));
    }
    
    public PDRectangle(final BoundingBox box) {
        (this.rectArray = new COSArray()).add(new COSFloat(box.getLowerLeftX()));
        this.rectArray.add(new COSFloat(box.getLowerLeftY()));
        this.rectArray.add(new COSFloat(box.getUpperRightX()));
        this.rectArray.add(new COSFloat(box.getUpperRightY()));
    }
    
    public PDRectangle(final COSArray array) {
        final float[] values = Arrays.copyOf(array.toFloatArray(), 4);
        (this.rectArray = new COSArray()).add(new COSFloat(Math.min(values[0], values[2])));
        this.rectArray.add(new COSFloat(Math.min(values[1], values[3])));
        this.rectArray.add(new COSFloat(Math.max(values[0], values[2])));
        this.rectArray.add(new COSFloat(Math.max(values[1], values[3])));
    }
    
    public boolean contains(final float x, final float y) {
        final float llx = this.getLowerLeftX();
        final float urx = this.getUpperRightX();
        final float lly = this.getLowerLeftY();
        final float ury = this.getUpperRightY();
        return x >= llx && x <= urx && y >= lly && y <= ury;
    }
    
    public PDRectangle createRetranslatedRectangle() {
        final PDRectangle retval = new PDRectangle();
        retval.setUpperRightX(this.getWidth());
        retval.setUpperRightY(this.getHeight());
        return retval;
    }
    
    public COSArray getCOSArray() {
        return this.rectArray;
    }
    
    public float getLowerLeftX() {
        return ((COSNumber)this.rectArray.get(0)).floatValue();
    }
    
    public void setLowerLeftX(final float value) {
        this.rectArray.set(0, new COSFloat(value));
    }
    
    public float getLowerLeftY() {
        return ((COSNumber)this.rectArray.get(1)).floatValue();
    }
    
    public void setLowerLeftY(final float value) {
        this.rectArray.set(1, new COSFloat(value));
    }
    
    public float getUpperRightX() {
        return ((COSNumber)this.rectArray.get(2)).floatValue();
    }
    
    public void setUpperRightX(final float value) {
        this.rectArray.set(2, new COSFloat(value));
    }
    
    public float getUpperRightY() {
        return ((COSNumber)this.rectArray.get(3)).floatValue();
    }
    
    public void setUpperRightY(final float value) {
        this.rectArray.set(3, new COSFloat(value));
    }
    
    public float getWidth() {
        return this.getUpperRightX() - this.getLowerLeftX();
    }
    
    public float getHeight() {
        return this.getUpperRightY() - this.getLowerLeftY();
    }
    
    public GeneralPath transform(final Matrix matrix) {
        final float x1 = this.getLowerLeftX();
        final float y1 = this.getLowerLeftY();
        final float x2 = this.getUpperRightX();
        final float y2 = this.getUpperRightY();
        final Point2D.Float p0 = matrix.transformPoint(x1, y1);
        final Point2D.Float p2 = matrix.transformPoint(x2, y1);
        final Point2D.Float p3 = matrix.transformPoint(x2, y2);
        final Point2D.Float p4 = matrix.transformPoint(x1, y2);
        final GeneralPath path = new GeneralPath();
        path.moveTo(p0.getX(), p0.getY());
        path.lineTo(p2.getX(), p2.getY());
        path.lineTo(p3.getX(), p3.getY());
        path.lineTo(p4.getX(), p4.getY());
        path.closePath();
        return path;
    }
    
    @Override
    public COSBase getCOSObject() {
        return this.rectArray;
    }
    
    public GeneralPath toGeneralPath() {
        final float x1 = this.getLowerLeftX();
        final float y1 = this.getLowerLeftY();
        final float x2 = this.getUpperRightX();
        final float y2 = this.getUpperRightY();
        final GeneralPath path = new GeneralPath();
        path.moveTo(x1, y1);
        path.lineTo(x2, y1);
        path.lineTo(x2, y2);
        path.lineTo(x1, y2);
        path.closePath();
        return path;
    }
    
    @Override
    public String toString() {
        return "[" + this.getLowerLeftX() + "," + this.getLowerLeftY() + "," + this.getUpperRightX() + "," + this.getUpperRightY() + "]";
    }
    
    static {
        LETTER = new PDRectangle(612.0f, 792.0f);
        LEGAL = new PDRectangle(612.0f, 1008.0f);
        A0 = new PDRectangle(2383.937f, 3370.3938f);
        A1 = new PDRectangle(1683.7795f, 2383.937f);
        A2 = new PDRectangle(1190.5513f, 1683.7795f);
        A3 = new PDRectangle(841.8898f, 1190.5513f);
        A4 = new PDRectangle(595.27563f, 841.8898f);
        A5 = new PDRectangle(419.52756f, 595.27563f);
        A6 = new PDRectangle(297.63782f, 419.52756f);
    }
}
