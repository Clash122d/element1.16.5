// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas.pdf;

import org.apache.xmlgraphics.xmp.XMPSchemaRegistry;
import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.XMPSchemaAdapter;

public class XAPMMAdapter extends XMPSchemaAdapter
{
    public XAPMMAdapter(final Metadata meta, final String namespace) {
        super(meta, XMPSchemaRegistry.getInstance().getSchema(namespace));
    }
    
    public void setVersion(final String v) {
        this.setValue("VersionID", v);
    }
    
    public void setRenditionClass(final String c) {
        this.setValue("RenditionClass", c);
    }
    
    public void setInstanceID(final String v) {
        this.setValue("InstanceID", v);
    }
    
    public void setDocumentID(final String v) {
        this.setValue("DocumentID", v);
    }
}
