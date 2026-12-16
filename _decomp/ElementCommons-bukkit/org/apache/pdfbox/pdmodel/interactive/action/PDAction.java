// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.PDDestinationOrAction;

public abstract class PDAction implements PDDestinationOrAction
{
    public static final String TYPE = "Action";
    protected COSDictionary action;
    
    public PDAction() {
        this.action = new COSDictionary();
        this.setType("Action");
    }
    
    public PDAction(final COSDictionary a) {
        this.action = a;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.action;
    }
    
    public String getType() {
        return this.action.getNameAsString(COSName.TYPE);
    }
    
    public final void setType(final String type) {
        this.action.setName(COSName.TYPE, type);
    }
    
    public String getSubType() {
        return this.action.getNameAsString(COSName.S);
    }
    
    public void setSubType(final String s) {
        this.action.setName(COSName.S, s);
    }
    
    public List<PDAction> getNext() {
        List<PDAction> retval = null;
        final COSBase next = this.action.getDictionaryObject(COSName.NEXT);
        if (next instanceof COSDictionary) {
            final PDAction pdAction = PDActionFactory.createAction((COSDictionary)next);
            retval = new COSArrayList<PDAction>(pdAction, next, this.action, COSName.NEXT);
        }
        else if (next instanceof COSArray) {
            final COSArray array = (COSArray)next;
            final List<PDAction> actions = new ArrayList<PDAction>();
            for (int i = 0; i < array.size(); ++i) {
                actions.add(PDActionFactory.createAction((COSDictionary)array.getObject(i)));
            }
            retval = new COSArrayList<PDAction>(actions, array);
        }
        return retval;
    }
    
    public void setNext(final List<?> next) {
        this.action.setItem(COSName.NEXT, COSArrayList.converterToCOSArray(next));
    }
}
