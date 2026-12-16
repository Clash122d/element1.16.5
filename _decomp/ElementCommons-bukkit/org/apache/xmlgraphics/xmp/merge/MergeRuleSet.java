// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp.merge;

import org.apache.xmlgraphics.util.QName;
import org.apache.xmlgraphics.xmp.XMPProperty;
import java.util.HashMap;
import java.util.Map;

public class MergeRuleSet
{
    private Map rules;
    private PropertyMerger defaultMerger;
    
    public MergeRuleSet() {
        this.rules = new HashMap();
        this.defaultMerger = new ReplacePropertyMerger();
    }
    
    public PropertyMerger getPropertyMergerFor(final XMPProperty prop) {
        final PropertyMerger merger = this.rules.get(prop.getName());
        return (merger != null) ? merger : this.defaultMerger;
    }
    
    public void addRule(final QName propName, final PropertyMerger merger) {
        this.rules.put(propName, merger);
    }
}
