// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class FDFPage implements COSObjectable
{
    private final COSDictionary page;
    
    public FDFPage() {
        this.page = new COSDictionary();
    }
    
    public FDFPage(final COSDictionary p) {
        this.page = p;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.page;
    }
    
    public List<FDFTemplate> getTemplates() {
        List<FDFTemplate> retval = null;
        final COSArray array = (COSArray)this.page.getDictionaryObject(COSName.TEMPLATES);
        if (array != null) {
            final List<FDFTemplate> objects = new ArrayList<FDFTemplate>();
            for (int i = 0; i < array.size(); ++i) {
                objects.add(new FDFTemplate((COSDictionary)array.getObject(i)));
            }
            retval = new COSArrayList<FDFTemplate>(objects, array);
        }
        return retval;
    }
    
    public void setTemplates(final List<FDFTemplate> templates) {
        this.page.setItem(COSName.TEMPLATES, COSArrayList.converterToCOSArray(templates));
    }
    
    public FDFPageInfo getPageInfo() {
        FDFPageInfo retval = null;
        final COSDictionary dict = this.page.getCOSDictionary(COSName.INFO);
        if (dict != null) {
            retval = new FDFPageInfo(dict);
        }
        return retval;
    }
    
    public void setPageInfo(final FDFPageInfo info) {
        this.page.setItem(COSName.INFO, info);
    }
}
