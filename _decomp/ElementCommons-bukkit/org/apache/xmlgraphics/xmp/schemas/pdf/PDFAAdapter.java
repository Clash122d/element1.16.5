// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas.pdf;

import org.apache.xmlgraphics.xmp.XMPSchemaRegistry;
import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.XMPSchemaAdapter;

public class PDFAAdapter extends XMPSchemaAdapter
{
    private static final String PART = "part";
    private static final String AMD = "amd";
    private static final String CONFORMANCE = "conformance";
    
    public PDFAAdapter(final Metadata meta, final String namespace) {
        super(meta, XMPSchemaRegistry.getInstance().getSchema(namespace));
    }
    
    public void setPart(final int value) {
        this.setValue("part", Integer.toString(value));
    }
    
    public int getPart() {
        return Integer.parseInt(this.getValue("part"));
    }
    
    public void setAmendment(final String value) {
        this.setValue("amd", value);
    }
    
    public String getAmendment() {
        return this.getValue("amd");
    }
    
    public void setConformance(final String value) {
        this.setValue("conformance", value);
    }
    
    public String getConformance() {
        return this.getValue("conformance");
    }
}
