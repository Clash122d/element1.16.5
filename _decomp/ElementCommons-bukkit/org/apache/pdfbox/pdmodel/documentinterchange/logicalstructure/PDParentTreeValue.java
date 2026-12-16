// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDParentTreeValue implements COSObjectable
{
    COSObjectable obj;
    
    public PDParentTreeValue(final COSArray obj) {
        this.obj = obj;
    }
    
    public PDParentTreeValue(final COSDictionary obj) {
        this.obj = obj;
    }
    
    @Override
    public COSBase getCOSObject() {
        return this.obj.getCOSObject();
    }
    
    @Override
    public String toString() {
        return this.obj.toString();
    }
}
