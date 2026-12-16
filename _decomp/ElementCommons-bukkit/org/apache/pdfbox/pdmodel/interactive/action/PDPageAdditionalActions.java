// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDPageAdditionalActions implements COSObjectable
{
    private final COSDictionary actions;
    
    public PDPageAdditionalActions() {
        this.actions = new COSDictionary();
    }
    
    public PDPageAdditionalActions(final COSDictionary a) {
        this.actions = a;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.actions;
    }
    
    public PDAction getO() {
        final COSDictionary o = (COSDictionary)this.actions.getDictionaryObject(COSName.O);
        PDAction retval = null;
        if (o != null) {
            retval = PDActionFactory.createAction(o);
        }
        return retval;
    }
    
    public void setO(final PDAction o) {
        this.actions.setItem(COSName.O, o);
    }
    
    public PDAction getC() {
        final COSDictionary c = (COSDictionary)this.actions.getDictionaryObject("C");
        PDAction retval = null;
        if (c != null) {
            retval = PDActionFactory.createAction(c);
        }
        return retval;
    }
    
    public void setC(final PDAction c) {
        this.actions.setItem("C", c);
    }
}
