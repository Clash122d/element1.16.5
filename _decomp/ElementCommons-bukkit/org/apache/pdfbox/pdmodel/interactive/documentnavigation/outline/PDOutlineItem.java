// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import java.awt.Color;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionGoTo;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageXYZDestination;
import org.apache.pdfbox.pdmodel.PDPage;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public final class PDOutlineItem extends PDOutlineNode
{
    private static final int ITALIC_FLAG = 1;
    private static final int BOLD_FLAG = 2;
    
    public PDOutlineItem() {
    }
    
    public PDOutlineItem(final COSDictionary dic) {
        super(dic);
    }
    
    public void insertSiblingAfter(final PDOutlineItem newSibling) {
        this.requireSingleNode(newSibling);
        final PDOutlineNode parent = this.getParent();
        newSibling.setParent(parent);
        final PDOutlineItem next = this.getNextSibling();
        this.setNextSibling(newSibling);
        newSibling.setPreviousSibling(this);
        if (next != null) {
            newSibling.setNextSibling(next);
            next.setPreviousSibling(newSibling);
        }
        else if (parent != null) {
            this.getParent().setLastChild(newSibling);
        }
        this.updateParentOpenCountForAddedChild(newSibling);
    }
    
    public void insertSiblingBefore(final PDOutlineItem newSibling) {
        this.requireSingleNode(newSibling);
        final PDOutlineNode parent = this.getParent();
        newSibling.setParent(parent);
        final PDOutlineItem previous = this.getPreviousSibling();
        this.setPreviousSibling(newSibling);
        newSibling.setNextSibling(this);
        if (previous != null) {
            previous.setNextSibling(newSibling);
            newSibling.setPreviousSibling(previous);
        }
        else if (parent != null) {
            this.getParent().setFirstChild(newSibling);
        }
        this.updateParentOpenCountForAddedChild(newSibling);
    }
    
    public PDOutlineItem getPreviousSibling() {
        return this.getOutlineItem(COSName.PREV);
    }
    
    void setPreviousSibling(final PDOutlineNode outlineNode) {
        this.getCOSObject().setItem(COSName.PREV, outlineNode);
    }
    
    public PDOutlineItem getNextSibling() {
        return this.getOutlineItem(COSName.NEXT);
    }
    
    void setNextSibling(final PDOutlineNode outlineNode) {
        this.getCOSObject().setItem(COSName.NEXT, outlineNode);
    }
    
    public String getTitle() {
        return this.getCOSObject().getString(COSName.TITLE);
    }
    
    public void setTitle(final String title) {
        this.getCOSObject().setString(COSName.TITLE, title);
    }
    
    public PDDestination getDestination() throws IOException {
        return PDDestination.create(this.getCOSObject().getDictionaryObject(COSName.DEST));
    }
    
    public void setDestination(final PDDestination dest) {
        this.getCOSObject().setItem(COSName.DEST, dest);
    }
    
    public void setDestination(final PDPage page) {
        PDPageXYZDestination dest = null;
        if (page != null) {
            dest = new PDPageXYZDestination();
            dest.setPage(page);
        }
        this.setDestination(dest);
    }
    
    public PDPage findDestinationPage(final PDDocument doc) throws IOException {
        PDDestination dest = this.getDestination();
        if (dest == null) {
            final PDAction outlineAction = this.getAction();
            if (outlineAction instanceof PDActionGoTo) {
                dest = ((PDActionGoTo)outlineAction).getDestination();
            }
        }
        if (dest == null) {
            return null;
        }
        PDPageDestination pageDestination = null;
        if (dest instanceof PDNamedDestination) {
            pageDestination = doc.getDocumentCatalog().findNamedDestinationPage((PDNamedDestination)dest);
            if (pageDestination == null) {
                return null;
            }
        }
        else {
            if (!(dest instanceof PDPageDestination)) {
                throw new IOException("Error: Unknown destination type " + dest);
            }
            pageDestination = (PDPageDestination)dest;
        }
        PDPage page = pageDestination.getPage();
        if (page == null) {
            final int pageNumber = pageDestination.getPageNumber();
            if (pageNumber != -1) {
                page = doc.getPage(pageNumber);
            }
        }
        return page;
    }
    
    public PDAction getAction() {
        return PDActionFactory.createAction((COSDictionary)this.getCOSObject().getDictionaryObject(COSName.A));
    }
    
    public void setAction(final PDAction action) {
        this.getCOSObject().setItem(COSName.A, action);
    }
    
    public PDStructureElement getStructureElement() {
        PDStructureElement se = null;
        final COSDictionary dic = (COSDictionary)this.getCOSObject().getDictionaryObject(COSName.SE);
        if (dic != null) {
            se = new PDStructureElement(dic);
        }
        return se;
    }
    
    public void setStructureElement(final PDStructureElement structureElement) {
        this.getCOSObject().setItem(COSName.SE, structureElement);
    }
    
    public PDColor getTextColor() {
        COSArray csValues = (COSArray)this.getCOSObject().getDictionaryObject(COSName.C);
        if (csValues == null) {
            csValues = new COSArray();
            csValues.growToSize(3, new COSFloat(0.0f));
            this.getCOSObject().setItem(COSName.C, csValues);
        }
        return new PDColor(csValues, PDDeviceRGB.INSTANCE);
    }
    
    public void setTextColor(final PDColor textColor) {
        this.getCOSObject().setItem(COSName.C, textColor.toCOSArray());
    }
    
    public void setTextColor(final Color textColor) {
        final COSArray array = new COSArray();
        array.add(new COSFloat(textColor.getRed() / 255.0f));
        array.add(new COSFloat(textColor.getGreen() / 255.0f));
        array.add(new COSFloat(textColor.getBlue() / 255.0f));
        this.getCOSObject().setItem(COSName.C, array);
    }
    
    public boolean isItalic() {
        return this.getCOSObject().getFlag(COSName.F, 1);
    }
    
    public void setItalic(final boolean italic) {
        this.getCOSObject().setFlag(COSName.F, 1, italic);
    }
    
    public boolean isBold() {
        return this.getCOSObject().getFlag(COSName.F, 2);
    }
    
    public void setBold(final boolean bold) {
        this.getCOSObject().setFlag(COSName.F, 2, bold);
    }
}
