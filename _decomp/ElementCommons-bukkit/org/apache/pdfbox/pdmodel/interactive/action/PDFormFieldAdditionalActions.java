// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDFormFieldAdditionalActions implements COSObjectable
{
    private final COSDictionary actions;
    
    public PDFormFieldAdditionalActions() {
        this.actions = new COSDictionary();
    }
    
    public PDFormFieldAdditionalActions(final COSDictionary a) {
        this.actions = a;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.actions;
    }
    
    public PDAction getK() {
        final COSDictionary k = (COSDictionary)this.actions.getDictionaryObject(COSName.K);
        PDAction retval = null;
        if (k != null) {
            retval = PDActionFactory.createAction(k);
        }
        return retval;
    }
    
    public void setK(final PDAction k) {
        this.actions.setItem(COSName.K, k);
    }
    
    public PDAction getF() {
        final COSDictionary f = (COSDictionary)this.actions.getDictionaryObject(COSName.F);
        PDAction retval = null;
        if (f != null) {
            retval = PDActionFactory.createAction(f);
        }
        return retval;
    }
    
    public void setF(final PDAction f) {
        this.actions.setItem(COSName.F, f);
    }
    
    public PDAction getV() {
        final COSDictionary v = (COSDictionary)this.actions.getDictionaryObject(COSName.V);
        PDAction retval = null;
        if (v != null) {
            retval = PDActionFactory.createAction(v);
        }
        return retval;
    }
    
    public void setV(final PDAction v) {
        this.actions.setItem(COSName.V, v);
    }
    
    public PDAction getC() {
        final COSDictionary c = (COSDictionary)this.actions.getDictionaryObject(COSName.C);
        PDAction retval = null;
        if (c != null) {
            retval = PDActionFactory.createAction(c);
        }
        return retval;
    }
    
    public void setC(final PDAction c) {
        this.actions.setItem(COSName.C, c);
    }
}
