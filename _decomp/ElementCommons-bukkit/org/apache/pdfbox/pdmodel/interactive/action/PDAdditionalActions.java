// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDAdditionalActions implements COSObjectable
{
    private final COSDictionary actions;
    
    public PDAdditionalActions() {
        this.actions = new COSDictionary();
    }
    
    public PDAdditionalActions(final COSDictionary a) {
        this.actions = a;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.actions;
    }
    
    public PDAction getF() {
        return PDActionFactory.createAction((COSDictionary)this.actions.getDictionaryObject(COSName.F));
    }
    
    public void setF(final PDAction action) {
        this.actions.setItem(COSName.F, action);
    }
}
