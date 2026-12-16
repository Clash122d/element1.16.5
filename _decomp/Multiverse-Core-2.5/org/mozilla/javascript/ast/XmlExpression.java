// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class XmlExpression extends XmlFragment
{
    private AstNode expression;
    private boolean isXmlAttribute;
    
    public XmlExpression() {
    }
    
    public XmlExpression(final int pos) {
        super(pos);
    }
    
    public XmlExpression(final int pos, final int len) {
        super(pos, len);
    }
    
    public XmlExpression(final int pos, final AstNode expr) {
        super(pos);
        this.setExpression(expr);
    }
    
    public AstNode getExpression() {
        return this.expression;
    }
    
    public void setExpression(final AstNode expression) {
        this.assertNotNull(expression);
        (this.expression = expression).setParent(this);
    }
    
    public boolean isXmlAttribute() {
        return this.isXmlAttribute;
    }
    
    public void setIsXmlAttribute(final boolean isXmlAttribute) {
        this.isXmlAttribute = isXmlAttribute;
    }
    
    @Override
    public String toSource(final int depth) {
        return String.valueOf(this.makeIndent(depth)) + "{" + this.expression.toSource(depth) + "}";
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.expression.visit(v);
        }
    }
}
