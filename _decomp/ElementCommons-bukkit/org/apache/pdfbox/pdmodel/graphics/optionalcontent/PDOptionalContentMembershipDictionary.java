// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import java.util.Iterator;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSArray;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;

public class PDOptionalContentMembershipDictionary extends PDPropertyList
{
    public PDOptionalContentMembershipDictionary() {
        this.dict.setItem(COSName.TYPE, COSName.OCMD);
    }
    
    public PDOptionalContentMembershipDictionary(final COSDictionary dict) {
        super(dict);
        if (!dict.getItem(COSName.TYPE).equals(COSName.OCMD)) {
            throw new IllegalArgumentException("Provided dictionary is not of type '" + COSName.OCMD + "'");
        }
    }
    
    public List<PDPropertyList> getOCGs() {
        final List<PDPropertyList> list = new ArrayList<PDPropertyList>();
        final COSBase base = this.dict.getDictionaryObject(COSName.OCGS);
        if (base instanceof COSDictionary) {
            list.add(PDPropertyList.create((COSDictionary)base));
        }
        else if (base instanceof COSArray) {
            final COSArray ar = (COSArray)base;
            for (int i = 0; i < ar.size(); ++i) {
                final COSBase elem = ar.getObject(i);
                if (elem instanceof COSDictionary) {
                    list.add(PDPropertyList.create((COSDictionary)elem));
                }
            }
        }
        return list;
    }
    
    public void setOCGs(final List<PDPropertyList> ocgs) {
        final COSArray ar = new COSArray();
        for (final PDPropertyList prop : ocgs) {
            ar.add(prop);
        }
        this.dict.setItem(COSName.OCGS, ar);
    }
    
    public COSName getVisibilityPolicy() {
        return this.dict.getCOSName(COSName.P, COSName.ANY_ON);
    }
    
    public void setVisibilityPolicy(final COSName visibilityPolicy) {
        this.dict.setItem(COSName.P, visibilityPolicy);
    }
}
