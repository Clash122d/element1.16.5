// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public abstract class XmlFragment extends AstNode
{
    public XmlFragment() {
        this.type = 146;
    }
    
    public XmlFragment(final int pos) {
        super(pos);
        this.type = 146;
    }
    
    public XmlFragment(final int pos, final int len) {
        super(pos, len);
        this.type = 146;
    }
}
