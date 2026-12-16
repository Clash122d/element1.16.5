// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;

public class PDActionNamed extends PDAction
{
    public static final String SUB_TYPE = "Named";
    
    public PDActionNamed() {
        this.setSubType("Named");
    }
    
    public PDActionNamed(final COSDictionary a) {
        super(a);
    }
    
    public String getN() {
        return this.action.getNameAsString("N");
    }
    
    public void setN(final String name) {
        this.action.setName("N", name);
    }
}
