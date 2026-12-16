// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;

public class PDActionThread extends PDAction
{
    public static final String SUB_TYPE = "Thread";
    
    public PDActionThread() {
        this.setSubType("Thread");
    }
    
    public PDActionThread(final COSDictionary a) {
        super(a);
    }
    
    public COSBase getD() {
        return this.action.getDictionaryObject(COSName.D);
    }
    
    public void setD(final COSBase d) {
        this.action.setItem(COSName.D, d);
    }
    
    public PDFileSpecification getFile() throws IOException {
        return PDFileSpecification.createFS(this.action.getDictionaryObject(COSName.F));
    }
    
    public void setFile(final PDFileSpecification fs) {
        this.action.setItem(COSName.F, fs);
    }
    
    public COSBase getB() {
        return this.action.getDictionaryObject(COSName.B);
    }
    
    public void setB(final COSBase b) {
        this.action.setItem(COSName.B, b);
    }
}
