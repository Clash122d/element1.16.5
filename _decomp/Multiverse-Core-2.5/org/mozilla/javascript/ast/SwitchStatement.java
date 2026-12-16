// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class SwitchStatement extends Jump
{
    private static final List<SwitchCase> NO_CASES;
    private AstNode expression;
    private List<SwitchCase> cases;
    private int lp;
    private int rp;
    
    static {
        NO_CASES = Collections.unmodifiableList((List<? extends SwitchCase>)new ArrayList<SwitchCase>());
    }
    
    public SwitchStatement() {
        this.lp = -1;
        this.rp = -1;
        this.type = 115;
    }
    
    public SwitchStatement(final int pos) {
        this.lp = -1;
        this.rp = -1;
        this.type = 115;
        this.position = pos;
    }
    
    public SwitchStatement(final int pos, final int len) {
        this.lp = -1;
        this.rp = -1;
        this.type = 115;
        this.position = pos;
        this.length = len;
    }
    
    public AstNode getExpression() {
        return this.expression;
    }
    
    public void setExpression(final AstNode expression) {
        this.assertNotNull(expression);
        (this.expression = expression).setParent(this);
    }
    
    public List<SwitchCase> getCases() {
        return (this.cases != null) ? this.cases : SwitchStatement.NO_CASES;
    }
    
    public void setCases(final List<SwitchCase> cases) {
        if (cases == null) {
            this.cases = null;
        }
        else {
            if (this.cases != null) {
                this.cases.clear();
            }
            for (final SwitchCase sc : cases) {
                this.addCase(sc);
            }
        }
    }
    
    public void addCase(final SwitchCase switchCase) {
        this.assertNotNull(switchCase);
        if (this.cases == null) {
            this.cases = new ArrayList<SwitchCase>();
        }
        this.cases.add(switchCase);
        switchCase.setParent(this);
    }
    
    public int getLp() {
        return this.lp;
    }
    
    public void setLp(final int lp) {
        this.lp = lp;
    }
    
    public int getRp() {
        return this.rp;
    }
    
    public void setRp(final int rp) {
        this.rp = rp;
    }
    
    public void setParens(final int lp, final int rp) {
        this.lp = lp;
        this.rp = rp;
    }
    
    @Override
    public String toSource(final int depth) {
        final String pad = this.makeIndent(depth);
        final StringBuilder sb = new StringBuilder();
        sb.append(pad);
        sb.append("switch (");
        sb.append(this.expression.toSource(0));
        sb.append(") {\n");
        if (this.cases != null) {
            for (final SwitchCase sc : this.cases) {
                sb.append(sc.toSource(depth + 1));
            }
        }
        sb.append(pad);
        sb.append("}\n");
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.expression.visit(v);
            for (final SwitchCase sc : this.getCases()) {
                sc.visit(v);
            }
        }
    }
}
