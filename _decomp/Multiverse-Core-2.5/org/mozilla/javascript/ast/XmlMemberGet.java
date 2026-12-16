// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class XmlMemberGet extends InfixExpression
{
    public XmlMemberGet() {
        this.type = 144;
    }
    
    public XmlMemberGet(final int pos) {
        super(pos);
        this.type = 144;
    }
    
    public XmlMemberGet(final int pos, final int len) {
        super(pos, len);
        this.type = 144;
    }
    
    public XmlMemberGet(final int pos, final int len, final AstNode target, final XmlRef ref) {
        super(pos, len, target, ref);
        this.type = 144;
    }
    
    public XmlMemberGet(final AstNode target, final XmlRef ref) {
        super(target, ref);
        this.type = 144;
    }
    
    public XmlMemberGet(final AstNode target, final XmlRef ref, final int opPos) {
        super(144, target, ref, opPos);
        this.type = 144;
    }
    
    public AstNode getTarget() {
        return this.getLeft();
    }
    
    public void setTarget(final AstNode target) {
        this.setLeft(target);
    }
    
    public XmlRef getMemberRef() {
        return (XmlRef)this.getRight();
    }
    
    public void setProperty(final XmlRef ref) {
        this.setRight(ref);
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append(this.getLeft().toSource(0));
        sb.append(AstNode.operatorToString(this.getType()));
        sb.append(this.getRight().toSource(0));
        return sb.toString();
    }
}
