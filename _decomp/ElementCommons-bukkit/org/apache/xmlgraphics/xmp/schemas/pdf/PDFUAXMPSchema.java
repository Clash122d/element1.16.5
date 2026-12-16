// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas.pdf;

import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.merge.MergeRuleSet;
import org.apache.xmlgraphics.xmp.XMPSchema;

public class PDFUAXMPSchema extends XMPSchema
{
    public static final String NAMESPACE = "http://www.aiim.org/pdfua/ns/id/";
    private static MergeRuleSet mergeRuleSet;
    
    public PDFUAXMPSchema() {
        super("http://www.aiim.org/pdfua/ns/id/", "pdfuaid");
    }
    
    public static PDFUAAdapter getAdapter(final Metadata meta) {
        return new PDFUAAdapter(meta, "http://www.aiim.org/pdfua/ns/id/");
    }
    
    @Override
    public MergeRuleSet getDefaultMergeRuleSet() {
        return PDFUAXMPSchema.mergeRuleSet;
    }
    
    static {
        PDFUAXMPSchema.mergeRuleSet = new MergeRuleSet();
    }
}
