// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class XmlPropRef extends XmlRef
{
    private Name propName;
    
    public XmlPropRef() {
        this.type = 80;
    }
    
    public XmlPropRef(final int pos) {
        super(pos);
        this.type = 80;
    }
    
    public XmlPropRef(final int pos, final int len) {
        super(pos, len);
        this.type = 80;
    }
    
    public Name getPropName() {
        return this.propName;
    }
    
    public void setPropName(final Name propName) {
        this.assertNotNull(propName);
        (this.propName = propName).setParent(this);
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        if (this.isAttributeAccess()) {
            sb.append("@");
        }
        if (this.namespace != null) {
            sb.append(this.namespace.toSource(0));
            sb.append("::");
        }
        sb.append(this.propName.toSource(0));
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            if (this.namespace != null) {
                this.namespace.visit(v);
            }
            this.propName.visit(v);
        }
    }
}
