// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import org.mozilla.javascript.Node;

public class KeywordLiteral extends AstNode
{
    public KeywordLiteral() {
    }
    
    public KeywordLiteral(final int pos) {
        super(pos);
    }
    
    public KeywordLiteral(final int pos, final int len) {
        super(pos, len);
    }
    
    public KeywordLiteral(final int pos, final int len, final int nodeType) {
        super(pos, len);
        this.setType(nodeType);
    }
    
    @Override
    public KeywordLiteral setType(final int nodeType) {
        if (nodeType != 43 && nodeType != 42 && nodeType != 45 && nodeType != 44 && nodeType != 161) {
            throw new IllegalArgumentException("Invalid node type: " + nodeType);
        }
        this.type = nodeType;
        return this;
    }
    
    public boolean isBooleanLiteral() {
        return this.type == 45 || this.type == 44;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        switch (this.getType()) {
            case 43: {
                sb.append("this");
                break;
            }
            case 42: {
                sb.append("null");
                break;
            }
            case 45: {
                sb.append("true");
                break;
            }
            case 44: {
                sb.append("false");
                break;
            }
            case 161: {
                sb.append("debugger;\n");
                break;
            }
            default: {
                throw new IllegalStateException("Invalid keyword literal type: " + this.getType());
            }
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
