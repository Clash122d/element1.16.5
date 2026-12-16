// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.w3c.dom.CDATASection;

class CdataNode extends TextNode implements CDATASection
{
    CdataNode(final Locale l) {
        super(l);
    }
    
    @Override
    public int nodeType() {
        return 4;
    }
    
    @Override
    public String name() {
        return "#cdata-section";
    }
}
