// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas.pdf;

import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.merge.MergeRuleSet;
import org.apache.xmlgraphics.xmp.XMPSchema;

public class AdobePDFSchema extends XMPSchema
{
    public static final String NAMESPACE = "http://ns.adobe.com/pdf/1.3/";
    private static MergeRuleSet mergeRuleSet;
    
    public AdobePDFSchema() {
        super("http://ns.adobe.com/pdf/1.3/", "pdf");
    }
    
    public static AdobePDFAdapter getAdapter(final Metadata meta) {
        return new AdobePDFAdapter(meta, "http://ns.adobe.com/pdf/1.3/");
    }
    
    @Override
    public MergeRuleSet getDefaultMergeRuleSet() {
        return AdobePDFSchema.mergeRuleSet;
    }
    
    static {
        AdobePDFSchema.mergeRuleSet = new MergeRuleSet();
    }
}
