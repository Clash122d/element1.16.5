// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDLineAppearanceHandler;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;

public class PDAnnotationLine extends PDAnnotationMarkup
{
    private PDAppearanceHandler customAppearanceHandler;
    public static final String IT_LINE_ARROW = "LineArrow";
    public static final String IT_LINE_DIMENSION = "LineDimension";
    public static final String LE_SQUARE = "Square";
    public static final String LE_CIRCLE = "Circle";
    public static final String LE_DIAMOND = "Diamond";
    public static final String LE_OPEN_ARROW = "OpenArrow";
    public static final String LE_CLOSED_ARROW = "ClosedArrow";
    public static final String LE_NONE = "None";
    public static final String LE_BUTT = "Butt";
    public static final String LE_R_OPEN_ARROW = "ROpenArrow";
    public static final String LE_R_CLOSED_ARROW = "RClosedArrow";
    public static final String LE_SLASH = "Slash";
    public static final String SUB_TYPE = "Line";
    
    public PDAnnotationLine() {
        this.getCOSObject().setName(COSName.SUBTYPE, "Line");
        this.setLine(new float[] { 0.0f, 0.0f, 0.0f, 0.0f });
    }
    
    public PDAnnotationLine(final COSDictionary field) {
        super(field);
    }
    
    public void setLine(final float[] l) {
        final COSArray newL = new COSArray();
        newL.setFloatArray(l);
        this.getCOSObject().setItem(COSName.L, newL);
    }
    
    public float[] getLine() {
        final COSArray l = (COSArray)this.getCOSObject().getDictionaryObject(COSName.L);
        return l.toFloatArray();
    }
    
    @Override
    public void setStartPointEndingStyle(String style) {
        if (style == null) {
            style = "None";
        }
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.LE);
        if (!(base instanceof COSArray) || ((COSArray)base).size() == 0) {
            final COSArray array = new COSArray();
            array.add(COSName.getPDFName(style));
            array.add(COSName.getPDFName("None"));
            this.getCOSObject().setItem(COSName.LE, array);
        }
        else {
            final COSArray array = (COSArray)base;
            array.setName(0, style);
        }
    }
    
    @Override
    public String getStartPointEndingStyle() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.LE);
        if (base instanceof COSArray && ((COSArray)base).size() >= 2) {
            return ((COSArray)base).getName(0);
        }
        return "None";
    }
    
    @Override
    public void setEndPointEndingStyle(String style) {
        if (style == null) {
            style = "None";
        }
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.LE);
        if (!(base instanceof COSArray) || ((COSArray)base).size() < 2) {
            final COSArray array = new COSArray();
            array.add(COSName.getPDFName("None"));
            array.add(COSName.getPDFName(style));
            this.getCOSObject().setItem(COSName.LE, array);
        }
        else {
            final COSArray array = (COSArray)base;
            array.setName(1, style);
        }
    }
    
    @Override
    public String getEndPointEndingStyle() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.LE);
        if (base instanceof COSArray && ((COSArray)base).size() >= 2) {
            return ((COSArray)base).getName(1);
        }
        return "None";
    }
    
    @Override
    public void setInteriorColor(final PDColor ic) {
        this.getCOSObject().setItem(COSName.IC, ic.toCOSArray());
    }
    
    @Override
    public PDColor getInteriorColor() {
        return this.getColor(COSName.IC);
    }
    
    public void setCaption(final boolean cap) {
        this.getCOSObject().setBoolean(COSName.CAP, cap);
    }
    
    public boolean getCaption() {
        return this.getCOSObject().getBoolean(COSName.CAP, false);
    }
    
    @Override
    public void setBorderStyle(final PDBorderStyleDictionary bs) {
        this.getCOSObject().setItem(COSName.BS, bs);
    }
    
    @Override
    public PDBorderStyleDictionary getBorderStyle() {
        final COSBase bs = this.getCOSObject().getDictionaryObject(COSName.BS);
        if (bs instanceof COSDictionary) {
            return new PDBorderStyleDictionary((COSDictionary)bs);
        }
        return null;
    }
    
    public float getLeaderLineLength() {
        return this.getCOSObject().getFloat(COSName.LL, 0.0f);
    }
    
    public void setLeaderLineLength(final float leaderLineLength) {
        this.getCOSObject().setFloat(COSName.LL, leaderLineLength);
    }
    
    public float getLeaderLineExtensionLength() {
        return this.getCOSObject().getFloat(COSName.LLE, 0.0f);
    }
    
    public void setLeaderLineExtensionLength(final float leaderLineExtensionLength) {
        this.getCOSObject().setFloat(COSName.LLE, leaderLineExtensionLength);
    }
    
    public float getLeaderLineOffsetLength() {
        return this.getCOSObject().getFloat(COSName.LLO, 0.0f);
    }
    
    public void setLeaderLineOffsetLength(final float leaderLineOffsetLength) {
        this.getCOSObject().setFloat(COSName.LLO, leaderLineOffsetLength);
    }
    
    public String getCaptionPositioning() {
        return this.getCOSObject().getNameAsString(COSName.CP);
    }
    
    public void setCaptionPositioning(final String captionPositioning) {
        this.getCOSObject().setName(COSName.CP, captionPositioning);
    }
    
    public void setCaptionHorizontalOffset(final float offset) {
        COSArray array = (COSArray)this.getCOSObject().getDictionaryObject(COSName.CO);
        if (array == null) {
            array = new COSArray();
            array.setFloatArray(new float[] { offset, 0.0f });
            this.getCOSObject().setItem(COSName.CO, array);
        }
        else {
            array.set(0, new COSFloat(offset));
        }
    }
    
    public float getCaptionHorizontalOffset() {
        float retval = 0.0f;
        final COSArray array = (COSArray)this.getCOSObject().getDictionaryObject(COSName.CO);
        if (array != null) {
            retval = array.toFloatArray()[0];
        }
        return retval;
    }
    
    public void setCaptionVerticalOffset(final float offset) {
        COSArray array = (COSArray)this.getCOSObject().getDictionaryObject(COSName.CO);
        if (array == null) {
            array = new COSArray();
            array.setFloatArray(new float[] { 0.0f, offset });
            this.getCOSObject().setItem(COSName.CO, array);
        }
        else {
            array.set(1, new COSFloat(offset));
        }
    }
    
    public float getCaptionVerticalOffset() {
        float retval = 0.0f;
        final COSArray array = (COSArray)this.getCOSObject().getDictionaryObject(COSName.CO);
        if (array != null) {
            retval = array.toFloatArray()[1];
        }
        return retval;
    }
    
    @Override
    public void setCustomAppearanceHandler(final PDAppearanceHandler appearanceHandler) {
        this.customAppearanceHandler = appearanceHandler;
    }
    
    @Override
    public void constructAppearances() {
        this.constructAppearances(null);
    }
    
    @Override
    public void constructAppearances(final PDDocument document) {
        if (this.customAppearanceHandler == null) {
            final PDLineAppearanceHandler appearanceHandler = new PDLineAppearanceHandler(this, document);
            appearanceHandler.generateAppearanceStreams();
        }
        else {
            this.customAppearanceHandler.generateAppearanceStreams();
        }
    }
}
