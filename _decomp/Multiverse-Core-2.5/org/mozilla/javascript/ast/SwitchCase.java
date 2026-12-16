// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SwitchCase extends AstNode
{
    private AstNode expression;
    private List<AstNode> statements;
    
    public SwitchCase() {
        this.type = 116;
    }
    
    public SwitchCase(final int pos) {
        super(pos);
        this.type = 116;
    }
    
    public SwitchCase(final int pos, final int len) {
        super(pos, len);
        this.type = 116;
    }
    
    public AstNode getExpression() {
        return this.expression;
    }
    
    public void setExpression(final AstNode expression) {
        this.expression = expression;
        if (expression != null) {
            expression.setParent(this);
        }
    }
    
    public boolean isDefault() {
        return this.expression == null;
    }
    
    public List<AstNode> getStatements() {
        return this.statements;
    }
    
    public void setStatements(final List<AstNode> statements) {
        if (this.statements != null) {
            this.statements.clear();
        }
        for (final AstNode s : statements) {
            this.addStatement(s);
        }
    }
    
    public void addStatement(final AstNode statement) {
        this.assertNotNull(statement);
        if (this.statements == null) {
            this.statements = new ArrayList<AstNode>();
        }
        final int end = statement.getPosition() + statement.getLength();
        this.setLength(end - this.getPosition());
        this.statements.add(statement);
        statement.setParent(this);
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        if (this.expression == null) {
            sb.append("default:\n");
        }
        else {
            sb.append("case ");
            sb.append(this.expression.toSource(0));
            sb.append(":\n");
        }
        if (this.statements != null) {
            for (final AstNode s : this.statements) {
                sb.append(s.toSource(depth + 1));
            }
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            if (this.expression != null) {
                this.expression.visit(v);
            }
            if (this.statements != null) {
                for (final AstNode s : this.statements) {
                    s.visit(v);
                }
            }
        }
    }
}
