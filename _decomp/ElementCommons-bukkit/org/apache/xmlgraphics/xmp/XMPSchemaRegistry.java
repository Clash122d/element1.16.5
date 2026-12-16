// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import org.apache.xmlgraphics.xmp.schemas.pdf.PDFUAXMPSchema;
import org.apache.xmlgraphics.xmp.schemas.pdf.XAPMMXMPSchema;
import org.apache.xmlgraphics.xmp.schemas.pdf.PDFVTXMPSchema;
import org.apache.xmlgraphics.xmp.schemas.pdf.PDFXXMPSchema;
import org.apache.xmlgraphics.xmp.schemas.pdf.AdobePDFSchema;
import org.apache.xmlgraphics.xmp.schemas.XMPBasicSchema;
import org.apache.xmlgraphics.xmp.schemas.pdf.PDFAXMPSchema;
import org.apache.xmlgraphics.xmp.schemas.DublinCoreSchema;
import java.util.HashMap;
import java.util.Map;

public final class XMPSchemaRegistry
{
    private static XMPSchemaRegistry instance;
    private Map schemas;
    
    private XMPSchemaRegistry() {
        this.schemas = new HashMap();
        this.init();
    }
    
    public static XMPSchemaRegistry getInstance() {
        return XMPSchemaRegistry.instance;
    }
    
    private void init() {
        this.addSchema(new DublinCoreSchema());
        this.addSchema(new PDFAXMPSchema());
        this.addSchema(new XMPBasicSchema());
        this.addSchema(new AdobePDFSchema());
        this.addSchema(new PDFXXMPSchema());
        this.addSchema(new PDFVTXMPSchema());
        this.addSchema(new XAPMMXMPSchema());
        this.addSchema(new PDFUAXMPSchema());
    }
    
    public void addSchema(final XMPSchema schema) {
        this.schemas.put(schema.getNamespace(), schema);
    }
    
    public XMPSchema getSchema(final String namespace) {
        return this.schemas.get(namespace);
    }
    
    static {
        XMPSchemaRegistry.instance = new XMPSchemaRegistry();
    }
}
