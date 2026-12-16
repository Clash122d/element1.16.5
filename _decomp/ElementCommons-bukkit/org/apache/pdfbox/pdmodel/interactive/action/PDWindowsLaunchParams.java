// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDWindowsLaunchParams implements COSObjectable
{
    public static final String OPERATION_OPEN = "open";
    public static final String OPERATION_PRINT = "print";
    protected COSDictionary params;
    
    public PDWindowsLaunchParams() {
        this.params = new COSDictionary();
    }
    
    public PDWindowsLaunchParams(final COSDictionary p) {
        this.params = p;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.params;
    }
    
    public String getFilename() {
        return this.params.getString(COSName.F);
    }
    
    public void setFilename(final String file) {
        this.params.setString(COSName.F, file);
    }
    
    public String getDirectory() {
        return this.params.getString(COSName.D);
    }
    
    public void setDirectory(final String dir) {
        this.params.setString(COSName.D, dir);
    }
    
    public String getOperation() {
        return this.params.getString(COSName.O, "open");
    }
    
    public void setOperation(final String op) {
        this.params.setString(COSName.D, op);
    }
    
    public String getExecuteParam() {
        return this.params.getString(COSName.P);
    }
    
    public void setExecuteParam(final String param) {
        this.params.setString(COSName.P, param);
    }
}
