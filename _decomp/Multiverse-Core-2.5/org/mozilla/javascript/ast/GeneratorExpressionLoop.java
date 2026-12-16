// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class GeneratorExpressionLoop extends ForInLoop
{
    public GeneratorExpressionLoop() {
    }
    
    public GeneratorExpressionLoop(final int pos) {
        super(pos);
    }
    
    public GeneratorExpressionLoop(final int pos, final int len) {
        super(pos, len);
    }
    
    @Override
    public boolean isForEach() {
        return false;
    }
    
    @Override
    public void setIsForEach(final boolean isForEach) {
        throw new UnsupportedOperationException("this node type does not support for each");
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
