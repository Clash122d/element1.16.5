// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class XmlLiteral extends AstNode
{
    private List<XmlFragment> fragments;
    
    public XmlLiteral() {
        this.fragments = new ArrayList<XmlFragment>();
        this.type = 146;
    }
    
    public XmlLiteral(final int pos) {
        super(pos);
        this.fragments = new ArrayList<XmlFragment>();
        this.type = 146;
    }
    
    public XmlLiteral(final int pos, final int len) {
        super(pos, len);
        this.fragments = new ArrayList<XmlFragment>();
        this.type = 146;
    }
    
    public List<XmlFragment> getFragments() {
        return this.fragments;
    }
    
    public void setFragments(final List<XmlFragment> fragments) {
        this.assertNotNull(fragments);
        this.fragments.clear();
        for (final XmlFragment fragment : fragments) {
            this.addFragment(fragment);
        }
    }
    
    public void addFragment(final XmlFragment fragment) {
        this.assertNotNull(fragment);
        this.fragments.add(fragment);
        fragment.setParent(this);
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder(250);
        for (final XmlFragment frag : this.fragments) {
            sb.append(frag.toSource(0));
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            for (final XmlFragment frag : this.fragments) {
                frag.visit(v);
            }
        }
    }
}
