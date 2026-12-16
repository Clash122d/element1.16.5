// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class Name extends AstNode
{
    private String identifier;
    private Scope scope;
    
    public Name() {
        this.type = 39;
    }
    
    public Name(final int pos) {
        super(pos);
        this.type = 39;
    }
    
    public Name(final int pos, final int len) {
        super(pos, len);
        this.type = 39;
    }
    
    public Name(final int pos, final int len, final String name) {
        super(pos, len);
        this.type = 39;
        this.setIdentifier(name);
    }
    
    public Name(final int pos, final String name) {
        super(pos);
        this.type = 39;
        this.setIdentifier(name);
        this.setLength(name.length());
    }
    
    public String getIdentifier() {
        return this.identifier;
    }
    
    public void setIdentifier(final String identifier) {
        this.assertNotNull(identifier);
        this.identifier = identifier;
        this.setLength(identifier.length());
    }
    
    @Override
    public void setScope(final Scope s) {
        this.scope = s;
    }
    
    @Override
    public Scope getScope() {
        return this.scope;
    }
    
    public Scope getDefiningScope() {
        final Scope enclosing = this.getEnclosingScope();
        final String name = this.getIdentifier();
        return (enclosing == null) ? null : enclosing.getDefiningScope(name);
    }
    
    public boolean isLocalName() {
        final Scope scope = this.getDefiningScope();
        return scope != null && scope.getParentScope() != null;
    }
    
    public int length() {
        return (this.identifier == null) ? 0 : this.identifier.length();
    }
    
    @Override
    public String toSource(final int depth) {
        return String.valueOf(this.makeIndent(depth)) + ((this.identifier == null) ? "<null>" : this.identifier);
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
