// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.w3c.dom.Text;

class TextNode extends CharNode implements Text
{
    TextNode(final Locale l) {
        super(l);
    }
    
    @Override
    public int nodeType() {
        return 3;
    }
    
    public String name() {
        return "#text";
    }
    
    @Override
    public Text splitText(final int offset) {
        return DomImpl._text_splitText(this, offset);
    }
    
    @Override
    public String getWholeText() {
        return DomImpl._text_getWholeText(this);
    }
    
    @Override
    public boolean isElementContentWhitespace() {
        return DomImpl._text_isElementContentWhitespace(this);
    }
    
    @Override
    public Text replaceWholeText(final String content) {
        return DomImpl._text_replaceWholeText(this, content);
    }
}
