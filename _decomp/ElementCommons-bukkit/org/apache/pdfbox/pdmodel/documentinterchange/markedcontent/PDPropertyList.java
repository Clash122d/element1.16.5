// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.documentinterchange.markedcontent;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentMembershipDictionary;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDPropertyList implements COSObjectable
{
    protected final COSDictionary dict;
    
    public static PDPropertyList create(final COSDictionary dict) {
        if (COSName.OCG.equals(dict.getItem(COSName.TYPE))) {
            return new PDOptionalContentGroup(dict);
        }
        if (COSName.OCMD.equals(dict.getItem(COSName.TYPE))) {
            return new PDOptionalContentMembershipDictionary(dict);
        }
        return new PDPropertyList(dict);
    }
    
    protected PDPropertyList() {
        this.dict = new COSDictionary();
    }
    
    protected PDPropertyList(final COSDictionary dict) {
        this.dict = dict;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dict;
    }
}
