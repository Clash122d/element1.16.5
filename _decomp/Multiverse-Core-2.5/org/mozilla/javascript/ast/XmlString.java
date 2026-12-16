// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class XmlString extends XmlFragment
{
    private String xml;
    
    public XmlString() {
    }
    
    public XmlString(final int pos) {
        super(pos);
    }
    
    public XmlString(final int pos, final String s) {
        super(pos);
        this.setXml(s);
    }
    
    public void setXml(final String s) {
        this.assertNotNull(s);
        this.xml = s;
        this.setLength(s.length());
    }
    
    public String getXml() {
        return this.xml;
    }
    
    @Override
    public String toSource(final int depth) {
        return String.valueOf(this.makeIndent(depth)) + this.xml;
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
