// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDSoundAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDPolylineAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDPolygonAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDInkAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDFreeTextAppearanceHandler;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDCaretAppearanceHandler;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import java.io.IOException;
import java.util.Calendar;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.handlers.PDAppearanceHandler;

public class PDAnnotationMarkup extends PDAnnotation
{
    private PDAppearanceHandler customAppearanceHandler;
    public static final String SUB_TYPE_FREETEXT = "FreeText";
    public static final String SUB_TYPE_POLYGON = "Polygon";
    public static final String SUB_TYPE_POLYLINE = "PolyLine";
    public static final String SUB_TYPE_CARET = "Caret";
    public static final String SUB_TYPE_INK = "Ink";
    public static final String SUB_TYPE_SOUND = "Sound";
    public static final String IT_FREE_TEXT = "FreeText";
    public static final String IT_FREE_TEXT_CALLOUT = "FreeTextCallout";
    public static final String IT_FREE_TEXT_TYPE_WRITER = "FreeTextTypeWriter";
    public static final String RT_REPLY = "R";
    public static final String RT_GROUP = "Group";
    
    public PDAnnotationMarkup() {
    }
    
    public PDAnnotationMarkup(final COSDictionary dict) {
        super(dict);
    }
    
    public String getTitlePopup() {
        return this.getCOSObject().getString(COSName.T);
    }
    
    public void setTitlePopup(final String t) {
        this.getCOSObject().setString(COSName.T, t);
    }
    
    public PDAnnotationPopup getPopup() {
        final COSDictionary popup = (COSDictionary)this.getCOSObject().getDictionaryObject("Popup");
        if (popup != null) {
            return new PDAnnotationPopup(popup);
        }
        return null;
    }
    
    public void setPopup(final PDAnnotationPopup popup) {
        this.getCOSObject().setItem("Popup", popup);
    }
    
    public float getConstantOpacity() {
        return this.getCOSObject().getFloat(COSName.CA, 1.0f);
    }
    
    public void setConstantOpacity(final float ca) {
        this.getCOSObject().setFloat(COSName.CA, ca);
    }
    
    public String getRichContents() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.RC);
        if (base instanceof COSString) {
            return ((COSString)base).getString();
        }
        if (base instanceof COSStream) {
            return ((COSStream)base).toTextString();
        }
        return null;
    }
    
    public void setRichContents(final String rc) {
        this.getCOSObject().setItem(COSName.RC, new COSString(rc));
    }
    
    public Calendar getCreationDate() throws IOException {
        return this.getCOSObject().getDate(COSName.CREATION_DATE);
    }
    
    public void setCreationDate(final Calendar creationDate) {
        this.getCOSObject().setDate(COSName.CREATION_DATE, creationDate);
    }
    
    public PDAnnotation getInReplyTo() throws IOException {
        final COSBase base = this.getCOSObject().getDictionaryObject("IRT");
        if (base instanceof COSDictionary) {
            return PDAnnotation.createAnnotation(base);
        }
        return null;
    }
    
    public void setInReplyTo(final PDAnnotation irt) {
        this.getCOSObject().setItem("IRT", irt);
    }
    
    public String getSubject() {
        return this.getCOSObject().getString(COSName.SUBJ);
    }
    
    public void setSubject(final String subj) {
        this.getCOSObject().setString(COSName.SUBJ, subj);
    }
    
    public String getReplyType() {
        return this.getCOSObject().getNameAsString("RT", "R");
    }
    
    public void setReplyType(final String rt) {
        this.getCOSObject().setName("RT", rt);
    }
    
    public String getIntent() {
        return this.getCOSObject().getNameAsString(COSName.IT);
    }
    
    public void setIntent(final String it) {
        this.getCOSObject().setName(COSName.IT, it);
    }
    
    public PDExternalDataDictionary getExternalData() {
        final COSBase exData = this.getCOSObject().getDictionaryObject("ExData");
        if (exData instanceof COSDictionary) {
            return new PDExternalDataDictionary((COSDictionary)exData);
        }
        return null;
    }
    
    public void setExternalData(final PDExternalDataDictionary externalData) {
        this.getCOSObject().setItem("ExData", externalData);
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
    
    public final void setLineEndingStyle(final String style) {
        this.getCOSObject().setName(COSName.LE, style);
    }
    
    public String getLineEndingStyle() {
        return this.getCOSObject().getNameAsString(COSName.LE, "None");
    }
    
    public void setInteriorColor(final PDColor ic) {
        this.getCOSObject().setItem(COSName.IC, ic.toCOSArray());
    }
    
    public PDColor getInteriorColor() {
        return this.getColor(COSName.IC);
    }
    
    public void setBorderEffect(final PDBorderEffectDictionary be) {
        this.getCOSObject().setItem(COSName.BE, be);
    }
    
    public PDBorderEffectDictionary getBorderEffect() {
        final COSDictionary be = (COSDictionary)this.getCOSObject().getDictionaryObject(COSName.BE);
        if (be != null) {
            return new PDBorderEffectDictionary(be);
        }
        return null;
    }
    
    public void setInkList(final float[][] inkList) {
        if (inkList == null) {
            this.getCOSObject().removeItem(COSName.INKLIST);
            return;
        }
        final COSArray array = new COSArray();
        for (final float[] path : inkList) {
            final COSArray innerArray = new COSArray();
            innerArray.setFloatArray(path);
            array.add(innerArray);
        }
        this.getCOSObject().setItem(COSName.INKLIST, array);
    }
    
    public float[][] getInkList() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.INKLIST);
        if (base instanceof COSArray) {
            final COSArray array = (COSArray)base;
            final float[][] inkList = new float[array.size()][];
            for (int i = 0; i < array.size(); ++i) {
                final COSBase base2 = array.getObject(i);
                if (base2 instanceof COSArray) {
                    inkList[i] = ((COSArray)array.getObject(i)).toFloatArray();
                }
                else {
                    inkList[i] = new float[0];
                }
            }
            return inkList;
        }
        return new float[0][0];
    }
    
    public String getDefaultAppearance() {
        return this.getCOSObject().getString(COSName.DA);
    }
    
    public void setDefaultAppearance(final String daValue) {
        this.getCOSObject().setString(COSName.DA, daValue);
    }
    
    public String getDefaultStyleString() {
        return this.getCOSObject().getString(COSName.DS);
    }
    
    public void setDefaultStyleString(final String defaultStyleString) {
        this.getCOSObject().setString(COSName.DS, defaultStyleString);
    }
    
    public int getQ() {
        return this.getCOSObject().getInt(COSName.Q, 0);
    }
    
    public void setQ(final int q) {
        this.getCOSObject().setInt(COSName.Q, q);
    }
    
    public void setRectDifference(final PDRectangle rd) {
        this.getCOSObject().setItem(COSName.RD, rd);
    }
    
    public PDRectangle getRectDifference() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.RD);
        if (base instanceof COSArray) {
            return new PDRectangle((COSArray)base);
        }
        return null;
    }
    
    public void setRectDifferences(final float difference) {
        this.setRectDifferences(difference, difference, difference, difference);
    }
    
    public void setRectDifferences(final float differenceLeft, final float differenceTop, final float differenceRight, final float differenceBottom) {
        final COSArray margins = new COSArray();
        margins.add(new COSFloat(differenceLeft));
        margins.add(new COSFloat(differenceTop));
        margins.add(new COSFloat(differenceRight));
        margins.add(new COSFloat(differenceBottom));
        this.getCOSObject().setItem(COSName.RD, margins);
    }
    
    public float[] getRectDifferences() {
        final COSBase margin = this.getCOSObject().getItem(COSName.RD);
        if (margin instanceof COSArray) {
            return ((COSArray)margin).toFloatArray();
        }
        return new float[0];
    }
    
    public final void setCallout(final float[] callout) {
        final COSArray newCallout = new COSArray();
        newCallout.setFloatArray(callout);
        this.getCOSObject().setItem(COSName.CL, newCallout);
    }
    
    public float[] getCallout() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.CL);
        if (base instanceof COSArray) {
            return ((COSArray)base).toFloatArray();
        }
        return null;
    }
    
    public void setStartPointEndingStyle(final String style) {
        final String actualStyle = (style == null) ? "None" : style;
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.LE);
        if (!(base instanceof COSArray) || ((COSArray)base).size() == 0) {
            final COSArray array = new COSArray();
            array.add(COSName.getPDFName(actualStyle));
            array.add(COSName.getPDFName("None"));
            this.getCOSObject().setItem(COSName.LE, array);
        }
        else {
            final COSArray array = (COSArray)base;
            array.setName(0, actualStyle);
        }
    }
    
    public String getStartPointEndingStyle() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.LE);
        if (base instanceof COSArray && ((COSArray)base).size() >= 2) {
            return ((COSArray)base).getName(0, "None");
        }
        return "None";
    }
    
    public void setEndPointEndingStyle(final String style) {
        final String actualStyle = (style == null) ? "None" : style;
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.LE);
        if (!(base instanceof COSArray) || ((COSArray)base).size() < 2) {
            final COSArray array = new COSArray();
            array.add(COSName.getPDFName("None"));
            array.add(COSName.getPDFName(actualStyle));
            this.getCOSObject().setItem(COSName.LE, array);
        }
        else {
            final COSArray array = (COSArray)base;
            array.setName(1, actualStyle);
        }
    }
    
    public String getEndPointEndingStyle() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.LE);
        if (base instanceof COSArray && ((COSArray)base).size() >= 2) {
            return ((COSArray)base).getName(1, "None");
        }
        return "None";
    }
    
    public float[] getVertices() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.VERTICES);
        if (base instanceof COSArray) {
            return ((COSArray)base).toFloatArray();
        }
        return null;
    }
    
    public void setVertices(final float[] points) {
        final COSArray ar = new COSArray();
        ar.setFloatArray(points);
        this.getCOSObject().setItem(COSName.VERTICES, ar);
    }
    
    public float[][] getPath() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.PATH);
        if (base instanceof COSArray) {
            final COSArray array = (COSArray)base;
            final float[][] pathArray = new float[array.size()][];
            for (int i = 0; i < array.size(); ++i) {
                final COSBase base2 = array.getObject(i);
                if (base2 instanceof COSArray) {
                    pathArray[i] = ((COSArray)array.getObject(i)).toFloatArray();
                }
                else {
                    pathArray[i] = new float[0];
                }
            }
            return pathArray;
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
            PDAppearanceHandler appearanceHandler = null;
            if ("Caret".equals(this.getSubtype())) {
                appearanceHandler = new PDCaretAppearanceHandler(this, document);
            }
            else if ("FreeText".equals(this.getSubtype())) {
                appearanceHandler = new PDFreeTextAppearanceHandler(this, document);
            }
            else if ("Ink".equals(this.getSubtype())) {
                appearanceHandler = new PDInkAppearanceHandler(this, document);
            }
            else if ("Polygon".equals(this.getSubtype())) {
                appearanceHandler = new PDPolygonAppearanceHandler(this, document);
            }
            else if ("PolyLine".equals(this.getSubtype())) {
                appearanceHandler = new PDPolylineAppearanceHandler(this, document);
            }
            else if ("Sound".equals(this.getSubtype())) {
                appearanceHandler = new PDSoundAppearanceHandler(this, document);
            }
            if (appearanceHandler != null) {
                appearanceHandler.generateAppearanceStreams();
            }
        }
        else {
            this.customAppearanceHandler.generateAppearanceStreams();
        }
    }
}
