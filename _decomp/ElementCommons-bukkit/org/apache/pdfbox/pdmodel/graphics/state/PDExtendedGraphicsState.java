// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.pdmodel.graphics.blend.BlendMode;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.PDFontSetting;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDExtendedGraphicsState implements COSObjectable
{
    private final COSDictionary dict;
    
    public PDExtendedGraphicsState() {
        (this.dict = new COSDictionary()).setItem(COSName.TYPE, COSName.EXT_G_STATE);
    }
    
    public PDExtendedGraphicsState(final COSDictionary dictionary) {
        this.dict = dictionary;
    }
    
    public void copyIntoGraphicsState(final PDGraphicsState gs) throws IOException {
        for (final COSName key : this.dict.keySet()) {
            if (key.equals(COSName.LW)) {
                gs.setLineWidth(this.defaultIfNull(this.getLineWidth(), 1.0f));
            }
            else if (key.equals(COSName.LC)) {
                gs.setLineCap(this.getLineCapStyle());
            }
            else if (key.equals(COSName.LJ)) {
                gs.setLineJoin(this.getLineJoinStyle());
            }
            else if (key.equals(COSName.ML)) {
                gs.setMiterLimit(this.defaultIfNull(this.getMiterLimit(), 10.0f));
            }
            else if (key.equals(COSName.D)) {
                gs.setLineDashPattern(this.getLineDashPattern());
            }
            else if (key.equals(COSName.RI)) {
                gs.setRenderingIntent(this.getRenderingIntent());
            }
            else if (key.equals(COSName.OPM)) {
                gs.setOverprintMode(this.defaultIfNull(this.getOverprintMode(), 0.0f));
            }
            else if (key.equals(COSName.OP)) {
                gs.setOverprint(this.getStrokingOverprintControl());
            }
            else if (key.equals(COSName.OP_NS)) {
                gs.setNonStrokingOverprint(this.getNonStrokingOverprintControl());
            }
            else if (key.equals(COSName.FONT)) {
                final PDFontSetting setting = this.getFontSetting();
                if (setting == null) {
                    continue;
                }
                gs.getTextState().setFont(setting.getFont());
                gs.getTextState().setFontSize(setting.getFontSize());
            }
            else if (key.equals(COSName.FL)) {
                gs.setFlatness(this.defaultIfNull(this.getFlatnessTolerance(), 1.0f));
            }
            else if (key.equals(COSName.SM)) {
                gs.setSmoothness(this.defaultIfNull(this.getSmoothnessTolerance(), 0.0f));
            }
            else if (key.equals(COSName.SA)) {
                gs.setStrokeAdjustment(this.getAutomaticStrokeAdjustment());
            }
            else if (key.equals(COSName.CA)) {
                gs.setAlphaConstant(this.defaultIfNull(this.getStrokingAlphaConstant(), 1.0f));
            }
            else if (key.equals(COSName.CA_NS)) {
                gs.setNonStrokeAlphaConstant(this.defaultIfNull(this.getNonStrokingAlphaConstant(), 1.0f));
            }
            else if (key.equals(COSName.AIS)) {
                gs.setAlphaSource(this.getAlphaSourceFlag());
            }
            else if (key.equals(COSName.TK)) {
                gs.getTextState().setKnockoutFlag(this.getTextKnockoutFlag());
            }
            else if (key.equals(COSName.SMASK)) {
                final PDSoftMask softmask = this.getSoftMask();
                if (softmask != null) {
                    softmask.setInitialTransformationMatrix(gs.getCurrentTransformationMatrix().clone());
                }
                gs.setSoftMask(softmask);
            }
            else if (key.equals(COSName.BM)) {
                gs.setBlendMode(this.getBlendMode());
            }
            else if (key.equals(COSName.TR)) {
                if (this.dict.containsKey(COSName.TR2)) {
                    continue;
                }
                gs.setTransfer(this.getTransfer());
            }
            else {
                if (!key.equals(COSName.TR2)) {
                    continue;
                }
                gs.setTransfer(this.getTransfer2());
            }
        }
    }
    
    private float defaultIfNull(final Float standardValue, final float defaultValue) {
        return (standardValue != null) ? standardValue : defaultValue;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dict;
    }
    
    public Float getLineWidth() {
        return this.getFloatItem(COSName.LW);
    }
    
    public void setLineWidth(final Float width) {
        this.setFloatItem(COSName.LW, width);
    }
    
    public int getLineCapStyle() {
        return this.dict.getInt(COSName.LC);
    }
    
    public void setLineCapStyle(final int style) {
        this.dict.setInt(COSName.LC, style);
    }
    
    public int getLineJoinStyle() {
        return this.dict.getInt(COSName.LJ);
    }
    
    public void setLineJoinStyle(final int style) {
        this.dict.setInt(COSName.LJ, style);
    }
    
    public Float getMiterLimit() {
        return this.getFloatItem(COSName.ML);
    }
    
    public void setMiterLimit(final Float miterLimit) {
        this.setFloatItem(COSName.ML, miterLimit);
    }
    
    public PDLineDashPattern getLineDashPattern() {
        PDLineDashPattern retval = null;
        final COSBase dp = this.dict.getDictionaryObject(COSName.D);
        if (dp instanceof COSArray && ((COSArray)dp).size() == 2) {
            final COSBase dashArray = ((COSArray)dp).getObject(0);
            final COSBase phase = ((COSArray)dp).getObject(1);
            if (dashArray instanceof COSArray && phase instanceof COSNumber) {
                retval = new PDLineDashPattern((COSArray)dashArray, ((COSNumber)phase).intValue());
            }
        }
        return retval;
    }
    
    public void setLineDashPattern(final PDLineDashPattern dashPattern) {
        this.dict.setItem(COSName.D, dashPattern.getCOSObject());
    }
    
    public RenderingIntent getRenderingIntent() {
        final String ri = this.dict.getNameAsString("RI");
        if (ri != null) {
            return RenderingIntent.fromString(ri);
        }
        return null;
    }
    
    public void setRenderingIntent(final String ri) {
        this.dict.setName("RI", ri);
    }
    
    public boolean getStrokingOverprintControl() {
        return this.dict.getBoolean(COSName.OP, false);
    }
    
    public void setStrokingOverprintControl(final boolean op) {
        this.dict.setBoolean(COSName.OP, op);
    }
    
    public boolean getNonStrokingOverprintControl() {
        return this.dict.getBoolean(COSName.OP_NS, this.getStrokingOverprintControl());
    }
    
    public void setNonStrokingOverprintControl(final boolean op) {
        this.dict.setBoolean(COSName.OP_NS, op);
    }
    
    public Float getOverprintMode() {
        return this.getFloatItem(COSName.OPM);
    }
    
    public void setOverprintMode(final Float overprintMode) {
        this.setFloatItem(COSName.OPM, overprintMode);
    }
    
    public PDFontSetting getFontSetting() {
        PDFontSetting setting = null;
        final COSBase base = this.dict.getDictionaryObject(COSName.FONT);
        if (base instanceof COSArray) {
            final COSArray font = (COSArray)base;
            setting = new PDFontSetting(font);
        }
        return setting;
    }
    
    public void setFontSetting(final PDFontSetting fs) {
        this.dict.setItem(COSName.FONT, fs);
    }
    
    public Float getFlatnessTolerance() {
        return this.getFloatItem(COSName.FL);
    }
    
    public void setFlatnessTolerance(final Float flatness) {
        this.setFloatItem(COSName.FL, flatness);
    }
    
    public Float getSmoothnessTolerance() {
        return this.getFloatItem(COSName.SM);
    }
    
    public void setSmoothnessTolerance(final Float smoothness) {
        this.setFloatItem(COSName.SM, smoothness);
    }
    
    public boolean getAutomaticStrokeAdjustment() {
        return this.dict.getBoolean(COSName.SA, false);
    }
    
    public void setAutomaticStrokeAdjustment(final boolean sa) {
        this.dict.setBoolean(COSName.SA, sa);
    }
    
    public Float getStrokingAlphaConstant() {
        return this.getFloatItem(COSName.CA);
    }
    
    public void setStrokingAlphaConstant(final Float alpha) {
        this.setFloatItem(COSName.CA, alpha);
    }
    
    public Float getNonStrokingAlphaConstant() {
        return this.getFloatItem(COSName.CA_NS);
    }
    
    public void setNonStrokingAlphaConstant(final Float alpha) {
        this.setFloatItem(COSName.CA_NS, alpha);
    }
    
    public boolean getAlphaSourceFlag() {
        return this.dict.getBoolean(COSName.AIS, false);
    }
    
    public void setAlphaSourceFlag(final boolean alpha) {
        this.dict.setBoolean(COSName.AIS, alpha);
    }
    
    public BlendMode getBlendMode() {
        return BlendMode.getInstance(this.dict.getDictionaryObject(COSName.BM));
    }
    
    public void setBlendMode(final BlendMode bm) {
        this.dict.setItem(COSName.BM, BlendMode.getCOSName(bm));
    }
    
    public PDSoftMask getSoftMask() {
        if (!this.dict.containsKey(COSName.SMASK)) {
            return null;
        }
        return PDSoftMask.create(this.dict.getDictionaryObject(COSName.SMASK));
    }
    
    public boolean getTextKnockoutFlag() {
        return this.dict.getBoolean(COSName.TK, true);
    }
    
    public void setTextKnockoutFlag(final boolean tk) {
        this.dict.setBoolean(COSName.TK, tk);
    }
    
    private Float getFloatItem(final COSName key) {
        Float retval = null;
        final COSBase base = this.dict.getDictionaryObject(key);
        if (base instanceof COSNumber) {
            final COSNumber value = (COSNumber)base;
            retval = value.floatValue();
        }
        return retval;
    }
    
    private void setFloatItem(final COSName key, final Float value) {
        if (value == null) {
            this.dict.removeItem(key);
        }
        else {
            this.dict.setItem(key, new COSFloat(value));
        }
    }
    
    public COSBase getTransfer() {
        final COSBase base = this.dict.getDictionaryObject(COSName.TR);
        if (base instanceof COSArray && ((COSArray)base).size() != 4) {
            return null;
        }
        return base;
    }
    
    public void setTransfer(final COSBase transfer) {
        this.dict.setItem(COSName.TR, transfer);
    }
    
    public COSBase getTransfer2() {
        final COSBase base = this.dict.getDictionaryObject(COSName.TR2);
        if (base instanceof COSArray && ((COSArray)base).size() != 4) {
            return null;
        }
        return base;
    }
    
    public void setTransfer2(final COSBase transfer2) {
        this.dict.setItem(COSName.TR2, transfer2);
    }
}
