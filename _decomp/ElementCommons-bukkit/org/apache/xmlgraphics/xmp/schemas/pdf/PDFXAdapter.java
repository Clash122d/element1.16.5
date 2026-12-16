// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas.pdf;

import org.apache.xmlgraphics.xmp.XMPSchemaRegistry;
import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.XMPSchemaAdapter;

public class PDFXAdapter extends XMPSchemaAdapter
{
    public PDFXAdapter(final Metadata meta, final String namespace) {
        super(meta, XMPSchemaRegistry.getInstance().getSchema(namespace));
    }
    
    public void setVersion(final String v) {
        this.setValue("GTS_PDFXVersion", v);
    }
}
