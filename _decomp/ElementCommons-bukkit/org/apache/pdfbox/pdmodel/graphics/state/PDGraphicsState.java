// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.pdmodel.graphics.blend.BlendComposite;
import java.awt.Composite;
import java.awt.geom.GeneralPath;
import java.awt.Shape;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.graphics.blend.BlendMode;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.util.Matrix;
import java.awt.geom.Area;

public class PDGraphicsState implements Cloneable
{
    private boolean isClippingPathDirty;
    private Area clippingPath;
    private Matrix currentTransformationMatrix;
    private PDColor strokingColor;
    private PDColor nonStrokingColor;
    private PDColorSpace strokingColorSpace;
    private PDColorSpace nonStrokingColorSpace;
    private PDTextState textState;
    private float lineWidth;
    private int lineCap;
    private int lineJoin;
    private float miterLimit;
    private PDLineDashPattern lineDashPattern;
    private RenderingIntent renderingIntent;
    private boolean strokeAdjustment;
    private BlendMode blendMode;
    private PDSoftMask softMask;
    private double alphaConstant;
    private double nonStrokingAlphaConstant;
    private boolean alphaSource;
    private boolean overprint;
    private boolean nonStrokingOverprint;
    private double overprintMode;
    private COSBase transfer;
    private double flatness;
    private double smoothness;
    
    public PDGraphicsState(final PDRectangle page) {
        this.currentTransformationMatrix = new Matrix();
        this.strokingColor = PDDeviceGray.INSTANCE.getInitialColor();
        this.nonStrokingColor = PDDeviceGray.INSTANCE.getInitialColor();
        this.strokingColorSpace = PDDeviceGray.INSTANCE;
        this.nonStrokingColorSpace = PDDeviceGray.INSTANCE;
        this.textState = new PDTextState();
        this.lineWidth = 1.0f;
        this.lineCap = 0;
        this.lineJoin = 0;
        this.miterLimit = 10.0f;
        this.lineDashPattern = new PDLineDashPattern();
        this.strokeAdjustment = false;
        this.blendMode = BlendMode.COMPATIBLE;
        this.alphaConstant = 1.0;
        this.nonStrokingAlphaConstant = 1.0;
        this.alphaSource = false;
        this.overprint = false;
        this.nonStrokingOverprint = false;
        this.overprintMode = 0.0;
        this.transfer = null;
        this.flatness = 1.0;
        this.smoothness = 0.0;
        this.clippingPath = new Area(page.toGeneralPath());
    }
    
    public Matrix getCurrentTransformationMatrix() {
        return this.currentTransformationMatrix;
    }
    
    public void setCurrentTransformationMatrix(final Matrix value) {
        this.currentTransformationMatrix = value;
    }
    
    public float getLineWidth() {
        return this.lineWidth;
    }
    
    public void setLineWidth(final float value) {
        this.lineWidth = value;
    }
    
    public int getLineCap() {
        return this.lineCap;
    }
    
    public void setLineCap(final int value) {
        this.lineCap = value;
    }
    
    public int getLineJoin() {
        return this.lineJoin;
    }
    
    public void setLineJoin(final int value) {
        this.lineJoin = value;
    }
    
    public float getMiterLimit() {
        return this.miterLimit;
    }
    
    public void setMiterLimit(final float value) {
        this.miterLimit = value;
    }
    
    public boolean isStrokeAdjustment() {
        return this.strokeAdjustment;
    }
    
    public void setStrokeAdjustment(final boolean value) {
        this.strokeAdjustment = value;
    }
    
    public double getAlphaConstant() {
        return this.alphaConstant;
    }
    
    public void setAlphaConstant(final double value) {
        this.alphaConstant = value;
    }
    
    @Deprecated
    public double getNonStrokeAlphaConstants() {
        return this.nonStrokingAlphaConstant;
    }
    
    @Deprecated
    public void setNonStrokeAlphaConstants(final double value) {
        this.nonStrokingAlphaConstant = value;
    }
    
    public double getNonStrokeAlphaConstant() {
        return this.nonStrokingAlphaConstant;
    }
    
    public void setNonStrokeAlphaConstant(final double value) {
        this.nonStrokingAlphaConstant = value;
    }
    
    public boolean isAlphaSource() {
        return this.alphaSource;
    }
    
    public void setAlphaSource(final boolean value) {
        this.alphaSource = value;
    }
    
    public PDSoftMask getSoftMask() {
        return this.softMask;
    }
    
    public void setSoftMask(final PDSoftMask softMask) {
        this.softMask = softMask;
    }
    
    public BlendMode getBlendMode() {
        return this.blendMode;
    }
    
    public void setBlendMode(final BlendMode blendMode) {
        this.blendMode = blendMode;
    }
    
    public boolean isOverprint() {
        return this.overprint;
    }
    
    public void setOverprint(final boolean value) {
        this.overprint = value;
    }
    
    public boolean isNonStrokingOverprint() {
        return this.nonStrokingOverprint;
    }
    
    public void setNonStrokingOverprint(final boolean value) {
        this.nonStrokingOverprint = value;
    }
    
    public double getOverprintMode() {
        return this.overprintMode;
    }
    
    public void setOverprintMode(final double value) {
        this.overprintMode = value;
    }
    
    public double getFlatness() {
        return this.flatness;
    }
    
    public void setFlatness(final double value) {
        this.flatness = value;
    }
    
    public double getSmoothness() {
        return this.smoothness;
    }
    
    public void setSmoothness(final double value) {
        this.smoothness = value;
    }
    
    public PDTextState getTextState() {
        return this.textState;
    }
    
    public void setTextState(final PDTextState value) {
        this.textState = value;
    }
    
    public PDLineDashPattern getLineDashPattern() {
        return this.lineDashPattern;
    }
    
    public void setLineDashPattern(final PDLineDashPattern value) {
        this.lineDashPattern = value;
    }
    
    public RenderingIntent getRenderingIntent() {
        return this.renderingIntent;
    }
    
    public void setRenderingIntent(final RenderingIntent value) {
        this.renderingIntent = value;
    }
    
    public PDGraphicsState clone() {
        try {
            final PDGraphicsState clone = (PDGraphicsState)super.clone();
            clone.textState = this.textState.clone();
            clone.currentTransformationMatrix = this.currentTransformationMatrix.clone();
            clone.strokingColor = this.strokingColor;
            clone.nonStrokingColor = this.nonStrokingColor;
            clone.lineDashPattern = this.lineDashPattern;
            clone.clippingPath = this.clippingPath;
            clone.isClippingPathDirty = false;
            return clone;
        }
        catch (final CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
    
    public PDColor getStrokingColor() {
        return this.strokingColor;
    }
    
    public void setStrokingColor(final PDColor color) {
        this.strokingColor = color;
    }
    
    public PDColor getNonStrokingColor() {
        return this.nonStrokingColor;
    }
    
    public void setNonStrokingColor(final PDColor color) {
        this.nonStrokingColor = color;
    }
    
    public PDColorSpace getStrokingColorSpace() {
        return this.strokingColorSpace;
    }
    
    public void setStrokingColorSpace(final PDColorSpace colorSpace) {
        this.strokingColorSpace = colorSpace;
    }
    
    public PDColorSpace getNonStrokingColorSpace() {
        return this.nonStrokingColorSpace;
    }
    
    public void setNonStrokingColorSpace(final PDColorSpace colorSpace) {
        this.nonStrokingColorSpace = colorSpace;
    }
    
    public void intersectClippingPath(final GeneralPath path) {
        this.intersectClippingPath(new Area(path));
    }
    
    public void intersectClippingPath(final Area area) {
        if (!this.isClippingPathDirty) {
            final Area cloned = new Area();
            cloned.add(this.clippingPath);
            this.clippingPath = cloned;
            this.isClippingPathDirty = true;
        }
        this.clippingPath.intersect(area);
    }
    
    public Area getCurrentClippingPath() {
        return this.clippingPath;
    }
    
    public Composite getStrokingJavaComposite() {
        return BlendComposite.getInstance(this.blendMode, (float)this.alphaConstant);
    }
    
    public Composite getNonStrokingJavaComposite() {
        return BlendComposite.getInstance(this.blendMode, (float)this.nonStrokingAlphaConstant);
    }
    
    public COSBase getTransfer() {
        return this.transfer;
    }
    
    public void setTransfer(final COSBase transfer) {
        this.transfer = transfer;
    }
}
