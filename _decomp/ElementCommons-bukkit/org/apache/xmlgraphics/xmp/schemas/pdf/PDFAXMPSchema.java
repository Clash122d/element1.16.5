// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas.pdf;

import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.merge.MergeRuleSet;
import org.apache.xmlgraphics.xmp.XMPSchema;

public class PDFAXMPSchema extends XMPSchema
{
    public static final String NAMESPACE = "http://www.aiim.org/pdfa/ns/id/";
    private static MergeRuleSet mergeRuleSet;
    
    public PDFAXMPSchema() {
        super("http://www.aiim.org/pdfa/ns/id/", "pdfaid");
    }
    
    public static PDFAAdapter getAdapter(final Metadata meta) {
        return new PDFAAdapter(meta, "http://www.aiim.org/pdfa/ns/id/");
    }
    
    @Override
    public MergeRuleSet getDefaultMergeRuleSet() {
        return PDFAXMPSchema.mergeRuleSet;
    }
    
    static {
        PDFAXMPSchema.mergeRuleSet = new MergeRuleSet();
    }
}
