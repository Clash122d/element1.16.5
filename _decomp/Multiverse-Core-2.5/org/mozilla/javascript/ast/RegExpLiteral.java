// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class RegExpLiteral extends AstNode
{
    private String value;
    private String flags;
    
    public RegExpLiteral() {
        this.type = 48;
    }
    
    public RegExpLiteral(final int pos) {
        super(pos);
        this.type = 48;
    }
    
    public RegExpLiteral(final int pos, final int len) {
        super(pos, len);
        this.type = 48;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public void setValue(final String value) {
        this.assertNotNull(value);
        this.value = value;
    }
    
    public String getFlags() {
        return this.flags;
    }
    
    public void setFlags(final String flags) {
        this.flags = flags;
    }
    
    @Override
    public String toSource(final int depth) {
        return String.valueOf(this.makeIndent(depth)) + "/" + this.value + "/" + ((this.flags == null) ? "" : this.flags);
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
