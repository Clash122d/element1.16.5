// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas.pdf;

import java.util.Date;
import org.apache.xmlgraphics.xmp.XMPSchemaRegistry;
import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.XMPSchemaAdapter;

public class PDFVTAdapter extends XMPSchemaAdapter
{
    public PDFVTAdapter(final Metadata meta, final String namespace) {
        super(meta, XMPSchemaRegistry.getInstance().getSchema(namespace));
    }
    
    public void setVersion(final String v) {
        this.setValue("GTS_PDFVTVersion", v);
    }
    
    public void setModifyDate(final Date modifyDate) {
        this.setDateValue("GTS_PDFVTModDate", modifyDate);
    }
}
