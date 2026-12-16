// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas.pdf;

import org.apache.xmlgraphics.xmp.XMPSchemaRegistry;
import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.XMPSchemaAdapter;

public class PDFUAAdapter extends XMPSchemaAdapter
{
    private static final String PART = "part";
    
    public PDFUAAdapter(final Metadata meta, final String namespace) {
        super(meta, XMPSchemaRegistry.getInstance().getSchema(namespace));
    }
    
    public void setPart(final int value) {
        this.setValue("part", Integer.toString(value));
    }
    
    public int getPart() {
        return Integer.parseInt(this.getValue("part"));
    }
}
