// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.cos.COSDictionary;

public class PDActionGoTo extends PDAction
{
    public static final String SUB_TYPE = "GoTo";
    
    public PDActionGoTo() {
        this.setSubType("GoTo");
    }
    
    public PDActionGoTo(final COSDictionary a) {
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
                    throw new IllegalArgumentException("Destination of a GoTo action must be a page dictionary object");
                }
            }
        }
        this.getCOSObject().setItem(COSName.D, d);
    }
}
