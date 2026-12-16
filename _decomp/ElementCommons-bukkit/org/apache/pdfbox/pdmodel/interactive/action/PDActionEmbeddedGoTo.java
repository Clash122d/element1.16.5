// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.cos.COSDictionary;

public class PDActionEmbeddedGoTo extends PDAction
{
    public static final String SUB_TYPE = "GoToE";
    
    public PDActionEmbeddedGoTo() {
        this.setSubType("GoToE");
    }
    
    public PDActionEmbeddedGoTo(final COSDictionary a) {
        super(a);
    }
    
    public PDDestination getDestination() throws IOException {
        return PDDestination.create(this.getCOSObject().getDictionaryObject(COSName.D));
    }
    
    public void setDestination(final PDDestination d) {
        if (d instanceof PDPageDestination) {
            final PDPageDestination pageDest = (PDPageDestination)d;
            final COSArray destArray = pageDest.getCOSObject();
            if (destArray.size() >= 1) {
                final COSBase page = destArray.getObject(0);
                if (!(page instanceof COSDictionary)) {
                    throw new IllegalArgumentException("Destination of a GoToE action must be a page dictionary object");
                }
            }
        }
        this.getCOSObject().setItem(COSName.D, d);
    }
    
    public PDFileSpecification getFile() throws IOException {
        return PDFileSpecification.createFS(this.getCOSObject().getDictionaryObject(COSName.F));
    }
    
    public void setFile(final PDFileSpecification fs) {
        this.getCOSObject().setItem(COSName.F, fs);
    }
    
    public OpenMode getOpenInNewWindow() {
        if (this.getCOSObject().getDictionaryObject(COSName.NEW_WINDOW) instanceof COSBoolean) {
            final COSBoolean b = (COSBoolean)this.getCOSObject().getDictionaryObject(COSName.NEW_WINDOW);
            return b.getValue() ? OpenMode.NEW_WINDOW : OpenMode.SAME_WINDOW;
        }
        return OpenMode.USER_PREFERENCE;
    }
    
    public void setOpenInNewWindow(final OpenMode value) {
        if (null == value) {
            this.getCOSObject().removeItem(COSName.NEW_WINDOW);
            return;
        }
        switch (value) {
            case USER_PREFERENCE: {
                this.getCOSObject().removeItem(COSName.NEW_WINDOW);
                break;
            }
            case SAME_WINDOW: {
                this.getCOSObject().setBoolean(COSName.NEW_WINDOW, false);
                break;
            }
            case NEW_WINDOW: {
                this.getCOSObject().setBoolean(COSName.NEW_WINDOW, true);
                break;
            }
        }
    }
    
    public PDTargetDirectory getTargetDirectory() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.T);
        if (base instanceof COSDictionary) {
            return new PDTargetDirectory((COSDictionary)base);
        }
        return null;
    }
    
    public void setTargetDirectory(final PDTargetDirectory targetDirectory) {
        this.getCOSObject().setItem(COSName.T, targetDirectory);
    }
}
