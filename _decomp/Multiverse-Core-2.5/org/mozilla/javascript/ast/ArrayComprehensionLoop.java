// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class ArrayComprehensionLoop extends ForInLoop
{
    public ArrayComprehensionLoop() {
    }
    
    public ArrayComprehensionLoop(final int pos) {
        super(pos);
    }
    
    public ArrayComprehensionLoop(final int pos, final int len) {
        super(pos, len);
    }
    
    @Override
    public AstNode getBody() {
        return null;
    }
    
    @Override
    public void setBody(final AstNode body) {
        throw new UnsupportedOperationException("this node type has no body");
    }
    
    @Override
    public String toSource(final int depth) {
        return String.valueOf(this.makeIndent(depth)) + " for " + (this.isForEach() ? "each " : "") + "(" + this.iterator.toSource(0) + (this.isForOf() ? " of " : " in ") + this.iteratedObject.toSource(0) + ")";
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.iterator.visit(v);
            this.iteratedObject.visit(v);
        }
    }
}
