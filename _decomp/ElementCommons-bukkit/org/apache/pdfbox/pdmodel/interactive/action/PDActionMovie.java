// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDActionMovie extends PDAction
{
    public static final String SUB_TYPE = "Movie";
    
    public PDActionMovie() {
        this.setSubType("Movie");
    }
    
    public PDActionMovie(final COSDictionary a) {
        super(a);
    }
    
    @Deprecated
    public String getS() {
        return this.action.getNameAsString(COSName.S);
    }
    
    @Deprecated
    public void setS(final String s) {
        this.action.setName(COSName.S, s);
    }
}
