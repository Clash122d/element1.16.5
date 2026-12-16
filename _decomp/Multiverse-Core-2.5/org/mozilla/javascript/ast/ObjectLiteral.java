// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class ObjectLiteral extends AstNode implements DestructuringForm
{
    private static final List<ObjectProperty> NO_ELEMS;
    private List<ObjectProperty> elements;
    boolean isDestructuring;
    
    static {
        NO_ELEMS = Collections.unmodifiableList((List<? extends ObjectProperty>)new ArrayList<ObjectProperty>());
    }
    
    public ObjectLiteral() {
        this.type = 67;
    }
    
    public ObjectLiteral(final int pos) {
        super(pos);
        this.type = 67;
    }
    
    public ObjectLiteral(final int pos, final int len) {
        super(pos, len);
        this.type = 67;
    }
    
    public List<ObjectProperty> getElements() {
        return (this.elements != null) ? this.elements : ObjectLiteral.NO_ELEMS;
    }
    
    public void setElements(final List<ObjectProperty> elements) {
        if (elements == null) {
            this.elements = null;
        }
        else {
            if (this.elements != null) {
                this.elements.clear();
            }
            for (final ObjectProperty o : elements) {
                this.addElement(o);
            }
        }
    }
    
    public void addElement(final ObjectProperty element) {
        this.assertNotNull(element);
        if (this.elements == null) {
            this.elements = new ArrayList<ObjectProperty>();
        }
        this.elements.add(element);
        element.setParent(this);
    }
    
    @Override
    public void setIsDestructuring(final boolean destructuring) {
        this.isDestructuring = destructuring;
    }
    
    @Override
    public boolean isDestructuring() {
        return this.isDestructuring;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append("{");
        if (this.elements != null) {
            this.printList(this.elements, sb);
        }
        sb.append("}");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            for (final ObjectProperty prop : this.getElements()) {
                prop.visit(v);
            }
        }
    }
}
