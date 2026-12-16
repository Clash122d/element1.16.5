// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSArray;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class FDFTemplate implements COSObjectable
{
    private final COSDictionary template;
    
    public FDFTemplate() {
        this.template = new COSDictionary();
    }
    
    public FDFTemplate(final COSDictionary t) {
        this.template = t;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.template;
    }
    
    public FDFNamedPageReference getTemplateReference() {
        FDFNamedPageReference retval = null;
        final COSDictionary dict = (COSDictionary)this.template.getDictionaryObject(COSName.TREF);
        if (dict != null) {
            retval = new FDFNamedPageReference(dict);
        }
        return retval;
    }
    
    public void setTemplateReference(final FDFNamedPageReference tRef) {
        this.template.setItem(COSName.TREF, tRef);
    }
    
    public List<FDFField> getFields() {
        List<FDFField> retval = null;
        final COSArray array = (COSArray)this.template.getDictionaryObject(COSName.FIELDS);
        if (array != null) {
            final List<FDFField> fields = new ArrayList<FDFField>();
            for (int i = 0; i < array.size(); ++i) {
                fields.add(new FDFField((COSDictionary)array.getObject(i)));
            }
            retval = new COSArrayList<FDFField>(fields, array);
        }
        return retval;
    }
    
    public void setFields(final List<FDFField> fields) {
        this.template.setItem(COSName.FIELDS, COSArrayList.converterToCOSArray(fields));
    }
    
    public boolean shouldRename() {
        return this.template.getBoolean(COSName.RENAME, false);
    }
    
    public void setRename(final boolean value) {
        this.template.setBoolean(COSName.RENAME, value);
    }
}
