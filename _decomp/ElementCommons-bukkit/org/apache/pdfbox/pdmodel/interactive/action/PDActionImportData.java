// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification;
import org.apache.pdfbox.cos.COSDictionary;

public class PDActionImportData extends PDAction
{
    public static final String SUB_TYPE = "ImportData";
    
    public PDActionImportData() {
        this.setSubType("ImportData");
    }
    
    public PDActionImportData(final COSDictionary a) {
        super(a);
    }
    
    public PDFileSpecification getFile() throws IOException {
        return PDFileSpecification.createFS(this.action.getDictionaryObject(COSName.F));
    }
    
    public void setFile(final PDFileSpecification fs) {
        this.action.setItem(COSName.F, fs);
    }
}
