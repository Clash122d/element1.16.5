// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import java.util.Calendar;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class PDAnnotation implements COSObjectable
{
    private static final Log LOG;
    private static final int FLAG_INVISIBLE = 1;
    private static final int FLAG_HIDDEN = 2;
    private static final int FLAG_PRINTED = 4;
    private static final int FLAG_NO_ZOOM = 8;
    private static final int FLAG_NO_ROTATE = 16;
    private static final int FLAG_NO_VIEW = 32;
    private static final int FLAG_READ_ONLY = 64;
    private static final int FLAG_LOCKED = 128;
    private static final int FLAG_TOGGLE_NO_VIEW = 256;
    private static final int FLAG_LOCKED_CONTENTS = 512;
    private final COSDictionary dictionary;
    
    public static PDAnnotation createAnnotation(final COSBase base) throws IOException {
        PDAnnotation annot = null;
        if (base instanceof COSDictionary) {
            final COSDictionary annotDic = (COSDictionary)base;
            final String subtype = annotDic.getNameAsString(COSName.SUBTYPE);
            if ("FileAttachment".equals(subtype)) {
                annot = new PDAnnotationFileAttachment(annotDic);
            }
            else if ("Line".equals(subtype)) {
                annot = new PDAnnotationLine(annotDic);
            }
            else if ("Link".equals(subtype)) {
                annot = new PDAnnotationLink(annotDic);
            }
            else if ("Popup".equals(subtype)) {
                annot = new PDAnnotationPopup(annotDic);
            }
            else if ("Stamp".equals(subtype)) {
                annot = new PDAnnotationRubberStamp(annotDic);
            }
            else if ("Square".equals(subtype) || "Circle".equals(subtype)) {
                annot = new PDAnnotationSquareCircle(annotDic);
            }
            else if ("Text".equals(subtype)) {
                annot = new PDAnnotationText(annotDic);
            }
            else if ("Highlight".equals(subtype) || "Underline".equals(subtype) || "Squiggly".equals(subtype) || "StrikeOut".equals(subtype)) {
                annot = new PDAnnotationTextMarkup(annotDic);
            }
            else if ("Widget".equals(subtype)) {
                annot = new PDAnnotationWidget(annotDic);
            }
            else if ("FreeText".equals(subtype) || "Polygon".equals(subtype) || "PolyLine".equals(subtype) || "Caret".equals(subtype) || "Ink".equals(subtype) || "Sound".equals(subtype)) {
                annot = new PDAnnotationMarkup(annotDic);
            }
            else {
                annot = new PDAnnotationUnknown(annotDic);
                PDAnnotation.LOG.debug("Unknown or unsupported annotation subtype " + subtype);
            }
            return annot;
        }
        throw new IOException("Error: Unknown annotation type " + base);
    }
    
    public PDAnnotation() {
        (this.dictionary = new COSDictionary()).setItem(COSName.TYPE, COSName.ANNOT);
    }
    
    public PDAnnotation(final COSDictionary dict) {
        (this.dictionary = dict).setItem(COSName.TYPE, COSName.ANNOT);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PDAnnotation)) {
            return false;
        }
        final COSDictionary toBeCompared = ((PDAnnotation)o).getCOSObject();
        return toBeCompared.equals(this.getCOSObject());
    }
    
    @Override
    public int hashCode() {
        return this.dictionary.hashCode();
    }
    
    public PDRectangle getRectangle() {
        final COSArray rectArray = (COSArray)this.dictionary.getDictionaryObject(COSName.RECT);
        PDRectangle rectangle = null;
        if (rectArray != null) {
            if (rectArray.size() == 4 && rectArray.getObject(0) instanceof COSNumber && rectArray.getObject(1) instanceof COSNumber && rectArray.getObject(2) instanceof COSNumber && rectArray.getObject(3) instanceof COSNumber) {
                rectangle = new PDRectangle(rectArray);
            }
            else {
                PDAnnotation.LOG.warn(rectArray + " is not a rectangle array, returning null");
            }
        }
        return rectangle;
    }
    
    public void setRectangle(final PDRectangle rectangle) {
        this.dictionary.setItem(COSName.RECT, rectangle.getCOSArray());
    }
    
    public int getAnnotationFlags() {
        return this.getCOSObject().getInt(COSName.F, 0);
    }
    
    public void setAnnotationFlags(final int flags) {
        this.getCOSObject().setInt(COSName.F, flags);
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public COSName getAppearanceState() {
        return this.getCOSObject().getCOSName(COSName.AS);
    }
    
    public void setAppearanceState(final String as) {
        this.getCOSObject().setName(COSName.AS, as);
    }
    
    public PDAppearanceDictionary getAppearance() {
        final COSBase base = this.dictionary.getDictionaryObject(COSName.AP);
        if (base instanceof COSDictionary) {
            return new PDAppearanceDictionary((COSDictionary)base);
        }
        return null;
    }
    
    public void setAppearance(final PDAppearanceDictionary appearance) {
        this.dictionary.setItem(COSName.AP, appearance);
    }
    
    public PDAppearanceStream getNormalAppearanceStream() {
        final PDAppearanceDictionary appearanceDict = this.getAppearance();
        if (appearanceDict == null) {
            return null;
        }
        final PDAppearanceEntry normalAppearance = appearanceDict.getNormalAppearance();
        if (normalAppearance == null) {
            return null;
        }
        if (normalAppearance.isSubDictionary()) {
            final COSName state = this.getAppearanceState();
            return normalAppearance.getSubDictionary().get(state);
        }
        return normalAppearance.getAppearanceStream();
    }
    
    public boolean isInvisible() {
        return this.getCOSObject().getFlag(COSName.F, 1);
    }
    
    public void setInvisible(final boolean invisible) {
        this.getCOSObject().setFlag(COSName.F, 1, invisible);
    }
    
    public boolean isHidden() {
        return this.getCOSObject().getFlag(COSName.F, 2);
    }
    
    public void setHidden(final boolean hidden) {
        this.getCOSObject().setFlag(COSName.F, 2, hidden);
    }
    
    public boolean isPrinted() {
        return this.getCOSObject().getFlag(COSName.F, 4);
    }
    
    public void setPrinted(final boolean printed) {
        this.getCOSObject().setFlag(COSName.F, 4, printed);
    }
    
    public boolean isNoZoom() {
        return this.getCOSObject().getFlag(COSName.F, 8);
    }
    
    public void setNoZoom(final boolean noZoom) {
        this.getCOSObject().setFlag(COSName.F, 8, noZoom);
    }
    
    public boolean isNoRotate() {
        return this.getCOSObject().getFlag(COSName.F, 16);
    }
    
    public void setNoRotate(final boolean noRotate) {
        this.getCOSObject().setFlag(COSName.F, 16, noRotate);
    }
    
    public boolean isNoView() {
        return this.getCOSObject().getFlag(COSName.F, 32);
    }
    
    public void setNoView(final boolean noView) {
        this.getCOSObject().setFlag(COSName.F, 32, noView);
    }
    
    public boolean isReadOnly() {
        return this.getCOSObject().getFlag(COSName.F, 64);
    }
    
    public void setReadOnly(final boolean readOnly) {
        this.getCOSObject().setFlag(COSName.F, 64, readOnly);
    }
    
    public boolean isLocked() {
        return this.getCOSObject().getFlag(COSName.F, 128);
    }
    
    public void setLocked(final boolean locked) {
        this.getCOSObject().setFlag(COSName.F, 128, locked);
    }
    
    public boolean isToggleNoView() {
        return this.getCOSObject().getFlag(COSName.F, 256);
    }
    
    public void setToggleNoView(final boolean toggleNoView) {
        this.getCOSObject().setFlag(COSName.F, 256, toggleNoView);
    }
    
    public boolean isLockedContents() {
        return this.getCOSObject().getFlag(COSName.F, 512);
    }
    
    public void setLockedContents(final boolean lockedContents) {
        this.getCOSObject().setFlag(COSName.F, 512, lockedContents);
    }
    
    public String getContents() {
        return this.dictionary.getString(COSName.CONTENTS);
    }
    
    public void setContents(final String value) {
        this.dictionary.setString(COSName.CONTENTS, value);
    }
    
    public String getModifiedDate() {
        return this.getCOSObject().getString(COSName.M);
    }
    
    public void setModifiedDate(final String m) {
        this.getCOSObject().setString(COSName.M, m);
    }
    
    public void setModifiedDate(final Calendar c) {
        this.getCOSObject().setDate(COSName.M, c);
    }
    
    public String getAnnotationName() {
        return this.getCOSObject().getString(COSName.NM);
    }
    
    public void setAnnotationName(final String nm) {
        this.getCOSObject().setString(COSName.NM, nm);
    }
    
    public int getStructParent() {
        return this.getCOSObject().getInt(COSName.STRUCT_PARENT);
    }
    
    public void setStructParent(final int structParent) {
        this.getCOSObject().setInt(COSName.STRUCT_PARENT, structParent);
    }
    
    public PDPropertyList getOptionalContent() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.OC);
        if (base instanceof COSDictionary) {
            return PDPropertyList.create((COSDictionary)base);
        }
        return null;
    }
    
    public void setOptionalContent(final PDPropertyList oc) {
        this.getCOSObject().setItem(COSName.OC, oc);
    }
    
    public COSArray getBorder() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.BORDER);
        COSArray border;
        if (base instanceof COSArray) {
            border = (COSArray)base;
            if (border.size() < 3) {
                final COSArray newBorder = new COSArray();
                newBorder.addAll(border);
                border = newBorder;
                while (border.size() < 3) {
                    border.add(COSInteger.ZERO);
                }
            }
        }
        else {
            border = new COSArray();
            border.add(COSInteger.ZERO);
            border.add(COSInteger.ZERO);
            border.add(COSInteger.ONE);
        }
        return border;
    }
    
    public void setBorder(final COSArray borderArray) {
        this.getCOSObject().setItem(COSName.BORDER, borderArray);
    }
    
    public void setColor(final PDColor c) {
        this.getCOSObject().setItem(COSName.C, c.toCOSArray());
    }
    
    public PDColor getColor() {
        return this.getColor(COSName.C);
    }
    
    protected PDColor getColor(final COSName itemName) {
        final COSBase c = this.getCOSObject().getItem(itemName);
        if (c instanceof COSArray) {
            PDColorSpace colorSpace = null;
            switch (((COSArray)c).size()) {
                case 1: {
                    colorSpace = PDDeviceGray.INSTANCE;
                    break;
                }
                case 3: {
                    colorSpace = PDDeviceRGB.INSTANCE;
                    break;
                }
                case 4: {
                    colorSpace = PDDeviceCMYK.INSTANCE;
                    break;
                }
            }
            return new PDColor((COSArray)c, colorSpace);
        }
        return null;
    }
    
    public String getSubtype() {
        return this.getCOSObject().getNameAsString(COSName.SUBTYPE);
    }
    
    public void setPage(final PDPage page) {
        this.getCOSObject().setItem(COSName.P, page);
    }
    
    public PDPage getPage() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.P);
        if (base instanceof COSDictionary) {
            return new PDPage((COSDictionary)base);
        }
        return null;
    }
    
    public void constructAppearances(final PDDocument document) {
    }
    
    public void constructAppearances() {
    }
    
    static {
        LOG = LogFactory.getLog(PDAnnotation.class);
    }
}
