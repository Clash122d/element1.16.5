// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import java.io.Writer;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class FDFCatalog implements COSObjectable
{
    private COSDictionary catalog;
    
    public FDFCatalog() {
        this.catalog = new COSDictionary();
    }
    
    public FDFCatalog(final COSDictionary cat) {
        this.catalog = cat;
    }
    
    public FDFCatalog(final Element element) {
        this();
        final FDFDictionary fdfDict = new FDFDictionary(element);
        this.setFDF(fdfDict);
    }
    
    public void writeXML(final Writer output) throws IOException {
        final FDFDictionary fdf = this.getFDF();
        fdf.writeXML(output);
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.catalog;
    }
    
    public String getVersion() {
        return this.catalog.getNameAsString(COSName.VERSION);
    }
    
    public void setVersion(final String version) {
        this.catalog.setName(COSName.VERSION, version);
    }
    
    public FDFDictionary getFDF() {
        final COSDictionary fdf = (COSDictionary)this.catalog.getDictionaryObject(COSName.FDF);
        FDFDictionary retval;
        if (fdf != null) {
            retval = new FDFDictionary(fdf);
        }
        else {
            retval = new FDFDictionary();
            this.setFDF(retval);
        }
        return retval;
    }
    
    public void setFDF(final FDFDictionary fdf) {
        this.catalog.setItem(COSName.FDF, fdf);
    }
    
    public PDSignature getSignature() {
        PDSignature signature = null;
        final COSDictionary sig = (COSDictionary)this.catalog.getDictionaryObject(COSName.SIG);
        if (sig != null) {
            signature = new PDSignature(sig);
        }
        return signature;
    }
    
    public void setSignature(final PDSignature sig) {
        this.catalog.setItem(COSName.SIG, sig);
    }
}
