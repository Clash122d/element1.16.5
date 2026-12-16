// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas.pdf;

import org.apache.xmlgraphics.xmp.XMPSchemaRegistry;
import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.XMPSchemaAdapter;

public class AdobePDFAdapter extends XMPSchemaAdapter
{
    private static final String KEYWORDS = "Keywords";
    private static final String PDFVERSION = "PDFVersion";
    private static final String PRODUCER = "Producer";
    private static final String TRAPPED = "Trapped";
    
    public AdobePDFAdapter(final Metadata meta, final String namespace) {
        super(meta, XMPSchemaRegistry.getInstance().getSchema(namespace));
    }
    
    public String getKeywords() {
        return this.getValue("Keywords");
    }
    
    public void setKeywords(final String value) {
        this.setValue("Keywords", value);
    }
    
    public String getPDFVersion() {
        return this.getValue("PDFVersion");
    }
    
    public void setPDFVersion(final String value) {
        this.setValue("PDFVersion", value);
    }
    
    public String getProducer() {
        return this.getValue("Producer");
    }
    
    public void setProducer(final String value) {
        this.setValue("Producer", value);
    }
    
    public void setTrapped(final String v) {
        this.setValue("Trapped", v);
    }
}
