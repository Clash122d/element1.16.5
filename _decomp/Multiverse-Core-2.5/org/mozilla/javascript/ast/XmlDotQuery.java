// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class XmlDotQuery extends InfixExpression
{
    private int rp;
    
    public XmlDotQuery() {
        this.rp = -1;
        this.type = 147;
    }
    
    public XmlDotQuery(final int pos) {
        super(pos);
        this.rp = -1;
        this.type = 147;
    }
    
    public XmlDotQuery(final int pos, final int len) {
        super(pos, len);
        this.rp = -1;
        this.type = 147;
    }
    
    public int getRp() {
        return this.rp;
    }
    
    public void setRp(final int rp) {
        this.rp = rp;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append(this.getLeft().toSource(0));
        sb.append(".(");
        sb.append(this.getRight().toSource(0));
        sb.append(")");
        return sb.toString();
    }
}
