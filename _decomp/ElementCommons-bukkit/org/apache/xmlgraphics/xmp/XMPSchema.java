// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import org.apache.xmlgraphics.util.QName;
import org.apache.xmlgraphics.xmp.merge.MergeRuleSet;

public class XMPSchema
{
    private static MergeRuleSet defaultMergeRuleSet;
    private String namespace;
    private String prefix;
    
    public XMPSchema(final String namespace, final String preferredPrefix) {
        this.namespace = namespace;
        this.prefix = preferredPrefix;
    }
    
    public String getNamespace() {
        return this.namespace;
    }
    
    public String getPreferredPrefix() {
        return this.prefix;
    }
    
    protected QName getQName(final String propName) {
        return new QName(this.getNamespace(), propName);
    }
    
    public MergeRuleSet getDefaultMergeRuleSet() {
        return XMPSchema.defaultMergeRuleSet;
    }
    
    static {
        XMPSchema.defaultMergeRuleSet = new MergeRuleSet();
    }
}
