// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import java.util.Iterator;
import org.mozilla.javascript.Node;

public class Block extends AstNode
{
    public Block() {
        this.type = 130;
    }
    
    public Block(final int pos) {
        super(pos);
        this.type = 130;
    }
    
    public Block(final int pos, final int len) {
        super(pos, len);
        this.type = 130;
    }
    
    public void addStatement(final AstNode statement) {
        this.addChild(statement);
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append("{\n");
        for (final Node kid : this) {
            sb.append(((AstNode)kid).toSource(depth + 1));
        }
        sb.append(this.makeIndent(depth));
        sb.append("}\n");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            for (final Node kid : this) {
                ((AstNode)kid).visit(v);
            }
        }
    }
}
