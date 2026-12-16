// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSBase;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class FDFNamedPageReference implements COSObjectable
{
    private final COSDictionary ref;
    
    public FDFNamedPageReference() {
        this.ref = new COSDictionary();
    }
    
    public FDFNamedPageReference(final COSDictionary r) {
        this.ref = r;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.ref;
    }
    
    public String getName() {
        return this.ref.getString(COSName.NAME);
    }
    
    public void setName(final String name) {
        this.ref.setString(COSName.NAME, name);
    }
    
    public PDFileSpecification getFileSpecification() throws IOException {
        return PDFileSpecification.createFS(this.ref.getDictionaryObject(COSName.F));
    }
    
    public void setFileSpecification(final PDFileSpecification fs) {
        this.ref.setItem(COSName.F, fs);
    }
}
