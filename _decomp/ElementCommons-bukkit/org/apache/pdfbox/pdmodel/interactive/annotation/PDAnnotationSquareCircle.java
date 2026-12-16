// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDSquareAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDCircleAppearanceHandler;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;

public class PDAnnotationSquareCircle extends PDAnnotationMarkup
{
    public static final String SUB_TYPE_SQUARE = "Square";
    public static final String SUB_TYPE_CIRCLE = "Circle";
    private PDAppearanceHandler customAppearanceHandler;
    
    public PDAnnotationSquareCircle(final String subType) {
        this.setSubtype(subType);
    }
    
    public PDAnnotationSquareCircle(final COSDictionary field) {
        super(field);
    }
    
    @Override
    public void setInteriorColor(final PDColor ic) {
        this.getCOSObject().setItem(COSName.IC, ic.toCOSArray());
    }
    
    @Override
    public PDColor getInteriorColor() {
        return this.getColor(COSName.IC);
    }
    
    @Override
    public void setBorderEffect(final PDBorderEffectDictionary be) {
        this.getCOSObject().setItem(COSName.BE, be);
    }
    
    @Override
    public PDBorderEffectDictionary getBorderEffect() {
        final COSDictionary be = (COSDictionary)this.getCOSObject().getDictionaryObject(COSName.BE);
        if (be != null) {
            return new PDBorderEffectDictionary(be);
        }
        return null;
    }
    
    @Override
    public void setRectDifference(final PDRectangle rd) {
        this.getCOSObject().setItem(COSName.RD, rd);
    }
    
    @Override
    public PDRectangle getRectDifference() {
        final COSArray rd = (COSArray)this.getCOSObject().getDictionaryObject(COSName.RD);
        if (rd != null) {
            return new PDRectangle(rd);
        }
        return null;
    }
    
    public void setSubtype(final String subType) {
        this.getCOSObject().setName(COSName.SUBTYPE, subType);
    }
    
    @Override
    public String getSubtype() {
        return this.getCOSObject().getNameAsString(COSName.SUBTYPE);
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
    
    @Override
    public void setRectDifferences(final float difference) {
        this.setRectDifferences(difference, difference, difference, difference);
    }
    
    @Override
    public void setRectDifferences(final float differenceLeft, final float differenceTop, final float differenceRight, final float differenceBottom) {
        final COSArray margins = new COSArray();
        margins.add(new COSFloat(differenceLeft));
        margins.add(new COSFloat(differenceTop));
        margins.add(new COSFloat(differenceRight));
        margins.add(new COSFloat(differenceBottom));
        this.getCOSObject().setItem(COSName.RD, margins);
    }
    
    @Override
    public float[] getRectDifferences() {
        final COSBase margin = this.getCOSObject().getItem(COSName.RD);
        if (margin instanceof COSArray) {
            return ((COSArray)margin).toFloatArray();
        }
        return new float[0];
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
            if ("Circle".equals(this.getSubtype())) {
                final PDCircleAppearanceHandler appearanceHandler = new PDCircleAppearanceHandler(this, document);
                appearanceHandler.generateAppearanceStreams();
            }
            else if ("Square".equals(this.getSubtype())) {
                final PDSquareAppearanceHandler appearanceHandler2 = new PDSquareAppearanceHandler(this, document);
                appearanceHandler2.generateAppearanceStreams();
            }
        }
        else {
            this.customAppearanceHandler.generateAppearanceStreams();
        }
    }
}
