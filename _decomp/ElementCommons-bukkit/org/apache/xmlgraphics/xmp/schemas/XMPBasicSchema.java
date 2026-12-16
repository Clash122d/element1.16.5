// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.schemas;

import org.apache.xmlgraphics.xmp.merge.PropertyMerger;
import org.apache.xmlgraphics.xmp.merge.NoReplacePropertyMerger;
import org.apache.xmlgraphics.xmp.Metadata;
import org.apache.xmlgraphics.xmp.merge.MergeRuleSet;
import org.apache.xmlgraphics.util.QName;
import org.apache.xmlgraphics.xmp.XMPSchema;

public class XMPBasicSchema extends XMPSchema
{
    public static final String NAMESPACE = "http://ns.adobe.com/xap/1.0/";
    public static final String PREFERRED_PREFIX = "xmp";
    public static final String QUALIFIER_NAMESPACE = "http://ns.adobe.com/xmp/Identifier/qual/1.0/";
    public static final QName SCHEME_QUALIFIER;
    private static MergeRuleSet mergeRuleSet;
    
    public XMPBasicSchema() {
        super("http://ns.adobe.com/xap/1.0/", "xmp");
    }
    
    public static XMPBasicAdapter getAdapter(final Metadata meta) {
        return new XMPBasicAdapter(meta, "http://ns.adobe.com/xap/1.0/");
    }
    
    @Override
    public MergeRuleSet getDefaultMergeRuleSet() {
        return XMPBasicSchema.mergeRuleSet;
    }
    
    static {
        SCHEME_QUALIFIER = new QName("http://ns.adobe.com/xmp/Identifier/qual/1.0/", "xmpidq:Scheme");
        (XMPBasicSchema.mergeRuleSet = new MergeRuleSet()).addRule(new QName("http://ns.adobe.com/xap/1.0/", "CreateDate"), new NoReplacePropertyMerger());
    }
}
