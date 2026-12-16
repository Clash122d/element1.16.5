// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas;

import org.apache.xmlgraphics.xmp.merge.PropertyMerger;
import org.apache.xmlgraphics.xmp.merge.ArrayAddPropertyMerger;
import org.apache.xmlgraphics.util.QName;
import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.merge.MergeRuleSet;
import org.apache.xmlgraphics.xmp.XMPSchema;

public class DublinCoreSchema extends XMPSchema
{
    public static final String NAMESPACE = "http://purl.org/dc/elements/1.1/";
    private static MergeRuleSet dcMergeRuleSet;
    
    public DublinCoreSchema() {
        super("http://purl.org/dc/elements/1.1/", "dc");
    }
    
    public static DublinCoreAdapter getAdapter(final Metadata meta) {
        return new DublinCoreAdapter(meta);
    }
    
    @Override
    public MergeRuleSet getDefaultMergeRuleSet() {
        return DublinCoreSchema.dcMergeRuleSet;
    }
    
    static {
        (DublinCoreSchema.dcMergeRuleSet = new MergeRuleSet()).addRule(new QName("http://purl.org/dc/elements/1.1/", "date"), new ArrayAddPropertyMerger());
    }
}
