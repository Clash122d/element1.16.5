// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class Label extends Jump
{
    private String name;
    
    public Label() {
        this.type = 131;
    }
    
    public Label(final int pos) {
        this(pos, -1);
    }
    
    public Label(final int pos, final int len) {
        this.type = 131;
        this.position = pos;
        this.length = len;
    }
    
    public Label(final int pos, final int len, final String name) {
        this(pos, len);
        this.setName(name);
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(String name) {
        name = ((name == null) ? null : name.trim());
        if (name == null || "".equals(name)) {
            throw new IllegalArgumentException("invalid label name");
        }
        this.name = name;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append(this.name);
        sb.append(":\n");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
