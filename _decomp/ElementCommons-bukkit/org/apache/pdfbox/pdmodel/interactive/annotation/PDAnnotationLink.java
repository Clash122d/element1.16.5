// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDLinkAppearanceHandler;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionURI;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;

public class PDAnnotationLink extends PDAnnotation
{
    private PDAppearanceHandler customAppearanceHandler;
    public static final String HIGHLIGHT_MODE_NONE = "N";
    public static final String HIGHLIGHT_MODE_INVERT = "I";
    public static final String HIGHLIGHT_MODE_OUTLINE = "O";
    public static final String HIGHLIGHT_MODE_PUSH = "P";
    public static final String SUB_TYPE = "Link";
    
    public PDAnnotationLink() {
        this.getCOSObject().setName(COSName.SUBTYPE, "Link");
    }
    
    public PDAnnotationLink(final COSDictionary field) {
        super(field);
    }
    
    public PDAction getAction() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.A);
        if (base instanceof COSDictionary) {
            return PDActionFactory.createAction((COSDictionary)base);
        }
        return null;
    }
    
    public void setAction(final PDAction action) {
        this.getCOSObject().setItem(COSName.A, action);
    }
    
    public void setBorderStyle(final PDBorderStyleDictionary bs) {
        this.getCOSObject().setItem(COSName.BS, bs);
    }
    
    public PDBorderStyleDictionary getBorderStyle() {
        final COSBase bs = this.getCOSObject().getDictionaryObject(COSName.BS);
        if (bs instanceof COSDictionary) {
            return new PDBorderStyleDictionary((COSDictionary)bs);
        }
        return null;
    }
    
    public PDDestination getDestination() throws IOException {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.DEST);
        return PDDestination.create(base);
    }
    
    public void setDestination(final PDDestination dest) {
        this.getCOSObject().setItem(COSName.DEST, dest);
    }
    
    public String getHighlightMode() {
        return this.getCOSObject().getNameAsString(COSName.H, "I");
    }
    
    public void setHighlightMode(final String mode) {
        this.getCOSObject().setName(COSName.H, mode);
    }
    
    public void setPreviousURI(final PDActionURI pa) {
        this.getCOSObject().setItem("PA", pa);
    }
    
    public PDActionURI getPreviousURI() {
        final COSBase base = this.getCOSObject().getDictionaryObject("PA");
        if (base instanceof COSDictionary) {
            return new PDActionURI((COSDictionary)base);
        }
        return null;
    }
    
    public void setQuadPoints(final float[] quadPoints) {
        final COSArray newQuadPoints = new COSArray();
        newQuadPoints.setFloatArray(quadPoints);
        this.getCOSObject().setItem(COSName.QUADPOINTS, newQuadPoints);
    }
    
    public float[] getQuadPoints() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.QUADPOINTS);
        if (base instanceof COSArray) {
            return ((COSArray)base).toFloatArray();
        }
        return null;
    }
    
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
            final PDLinkAppearanceHandler appearanceHandler = new PDLinkAppearanceHandler(this, document);
            appearanceHandler.generateAppearanceStreams();
        }
        else {
            this.customAppearanceHandler.generateAppearanceStreams();
        }
    }
}
