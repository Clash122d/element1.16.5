// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class ObjectProperty extends InfixExpression
{
    public void setNodeType(final int nodeType) {
        if (nodeType != 104 && nodeType != 152 && nodeType != 153 && nodeType != 164) {
            throw new IllegalArgumentException("invalid node type: " + nodeType);
        }
        this.setType(nodeType);
    }
    
    public ObjectProperty() {
        this.type = 104;
    }
    
    public ObjectProperty(final int pos) {
        super(pos);
        this.type = 104;
    }
    
    public ObjectProperty(final int pos, final int len) {
        super(pos, len);
        this.type = 104;
    }
    
    public void setIsGetterMethod() {
        this.type = 152;
    }
    
    public boolean isGetterMethod() {
        return this.type == 152;
    }
    
    public void setIsSetterMethod() {
        this.type = 153;
    }
    
    public boolean isSetterMethod() {
        return this.type == 153;
    }
    
    public void setIsNormalMethod() {
        this.type = 164;
    }
    
    public boolean isNormalMethod() {
        return this.type == 164;
    }
    
    public boolean isMethod() {
        return this.isGetterMethod() || this.isSetterMethod() || this.isNormalMethod();
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append(this.makeIndent(depth + 1));
        if (this.isGetterMethod()) {
            sb.append("get ");
        }
        else if (this.isSetterMethod()) {
            sb.append("set ");
        }
        sb.append(this.left.toSource((this.getType() == 104) ? 0 : depth));
        if (this.type == 104) {
            sb.append(": ");
        }
        sb.append(this.right.toSource((this.getType() == 104) ? 0 : (depth + 1)));
        return sb.toString();
    }
}
