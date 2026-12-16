// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class TryStatement extends AstNode
{
    private static final List<CatchClause> NO_CATCHES;
    private AstNode tryBlock;
    private List<CatchClause> catchClauses;
    private AstNode finallyBlock;
    private int finallyPosition;
    
    static {
        NO_CATCHES = Collections.unmodifiableList((List<? extends CatchClause>)new ArrayList<CatchClause>());
    }
    
    public TryStatement() {
        this.finallyPosition = -1;
        this.type = 82;
    }
    
    public TryStatement(final int pos) {
        super(pos);
        this.finallyPosition = -1;
        this.type = 82;
    }
    
    public TryStatement(final int pos, final int len) {
        super(pos, len);
        this.finallyPosition = -1;
        this.type = 82;
    }
    
    public AstNode getTryBlock() {
        return this.tryBlock;
    }
    
    public void setTryBlock(final AstNode tryBlock) {
        this.assertNotNull(tryBlock);
        (this.tryBlock = tryBlock).setParent(this);
    }
    
    public List<CatchClause> getCatchClauses() {
        return (this.catchClauses != null) ? this.catchClauses : TryStatement.NO_CATCHES;
    }
    
    public void setCatchClauses(final List<CatchClause> catchClauses) {
        if (catchClauses == null) {
            this.catchClauses = null;
        }
        else {
            if (this.catchClauses != null) {
                this.catchClauses.clear();
            }
            for (final CatchClause cc : catchClauses) {
                this.addCatchClause(cc);
            }
        }
    }
    
    public void addCatchClause(final CatchClause clause) {
        this.assertNotNull(clause);
        if (this.catchClauses == null) {
            this.catchClauses = new ArrayList<CatchClause>();
        }
        this.catchClauses.add(clause);
        clause.setParent(this);
    }
    
    public AstNode getFinallyBlock() {
        return this.finallyBlock;
    }
    
    public void setFinallyBlock(final AstNode finallyBlock) {
        this.finallyBlock = finallyBlock;
        if (finallyBlock != null) {
            finallyBlock.setParent(this);
        }
    }
    
    public int getFinallyPosition() {
        return this.finallyPosition;
    }
    
    public void setFinallyPosition(final int finallyPosition) {
        this.finallyPosition = finallyPosition;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder(250);
        sb.append(this.makeIndent(depth));
        sb.append("try ");
        sb.append(this.tryBlock.toSource(depth).trim());
        for (final CatchClause cc : this.getCatchClauses()) {
            sb.append(cc.toSource(depth));
        }
        if (this.finallyBlock != null) {
            sb.append(" finally ");
            sb.append(this.finallyBlock.toSource(depth));
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            this.tryBlock.visit(v);
            for (final CatchClause cc : this.getCatchClauses()) {
                cc.visit(v);
            }
            if (this.finallyBlock != null) {
                this.finallyBlock.visit(v);
            }
        }
    }
}
