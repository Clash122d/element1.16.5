// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class ArrayComprehension extends Scope
{
    private AstNode result;
    private List<ArrayComprehensionLoop> loops;
    private AstNode filter;
    private int ifPosition;
    private int lp;
    private int rp;
    
    public ArrayComprehension() {
        this.loops = new ArrayList<ArrayComprehensionLoop>();
        this.ifPosition = -1;
        this.lp = -1;
        this.rp = -1;
        this.type = 158;
    }
    
    public ArrayComprehension(final int pos) {
        super(pos);
        this.loops = new ArrayList<ArrayComprehensionLoop>();
        this.ifPosition = -1;
        this.lp = -1;
        this.rp = -1;
        this.type = 158;
    }
    
    public ArrayComprehension(final int pos, final int len) {
        super(pos, len);
        this.loops = new ArrayList<ArrayComprehensionLoop>();
        this.ifPosition = -1;
        this.lp = -1;
        this.rp = -1;
        this.type = 158;
    }
    
    public AstNode getResult() {
        return this.result;
    }
    
    public void setResult(final AstNode result) {
        this.assertNotNull(result);
        (this.result = result).setParent(this);
    }
    
    public List<ArrayComprehensionLoop> getLoops() {
        return this.loops;
    }
    
    public void setLoops(final List<ArrayComprehensionLoop> loops) {
        this.assertNotNull(loops);
        this.loops.clear();
        for (final ArrayComprehensionLoop acl : loops) {
            this.addLoop(acl);
        }
    }
    
    public void addLoop(final ArrayComprehensionLoop acl) {
        this.assertNotNull(acl);
        this.loops.add(acl);
        acl.setParent(this);
    }
    
    public AstNode getFilter() {
        return this.filter;
    }
    
    public void setFilter(final AstNode filter) {
        this.filter = filter;
        if (filter != null) {
            filter.setParent(this);
        }
    }
    
    public int getIfPosition() {
        return this.ifPosition;
    }
    
    public void setIfPosition(final int ifPosition) {
        this.ifPosition = ifPosition;
    }
    
    public int getFilterLp() {
        return this.lp;
    }
    
    public void setFilterLp(final int lp) {
        this.lp = lp;
    }
    
    public int getFilterRp() {
        return this.rp;
    }
    
    public void setFilterRp(final int rp) {
        this.rp = rp;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder(250);
        sb.append("[");
        sb.append(this.result.toSource(0));
        for (final ArrayComprehensionLoop loop : this.loops) {
            sb.append(loop.toSource(0));
        }
        if (this.filter != null) {
            sb.append(" if (");
            sb.append(this.filter.toSource(0));
            sb.append(")");
        }
        sb.append("]");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (!v.visit(this)) {
            return;
        }
        this.result.visit(v);
        for (final ArrayComprehensionLoop loop : this.loops) {
            loop.visit(v);
        }
        if (this.filter != null) {
            this.filter.visit(v);
        }
    }
}
