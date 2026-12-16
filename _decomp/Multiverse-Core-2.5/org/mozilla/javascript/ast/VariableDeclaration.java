// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import org.mozilla.javascript.Token;
import org.mozilla.javascript.Node;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class VariableDeclaration extends AstNode
{
    private List<VariableInitializer> variables;
    private boolean isStatement;
    
    public VariableDeclaration() {
        this.variables = new ArrayList<VariableInitializer>();
        this.type = 123;
    }
    
    public VariableDeclaration(final int pos) {
        super(pos);
        this.variables = new ArrayList<VariableInitializer>();
        this.type = 123;
    }
    
    public VariableDeclaration(final int pos, final int len) {
        super(pos, len);
        this.variables = new ArrayList<VariableInitializer>();
        this.type = 123;
    }
    
    public List<VariableInitializer> getVariables() {
        return this.variables;
    }
    
    public void setVariables(final List<VariableInitializer> variables) {
        this.assertNotNull(variables);
        this.variables.clear();
        for (final VariableInitializer vi : variables) {
            this.addVariable(vi);
        }
    }
    
    public void addVariable(final VariableInitializer v) {
        this.assertNotNull(v);
        this.variables.add(v);
        v.setParent(this);
    }
    
    @Override
    public Node setType(final int type) {
        if (type != 123 && type != 155 && type != 154) {
            throw new IllegalArgumentException("invalid decl type: " + type);
        }
        return super.setType(type);
    }
    
    public boolean isVar() {
        return this.type == 123;
    }
    
    public boolean isConst() {
        return this.type == 155;
    }
    
    public boolean isLet() {
        return this.type == 154;
    }
    
    public boolean isStatement() {
        return this.isStatement;
    }
    
    public void setIsStatement(final boolean isStatement) {
        this.isStatement = isStatement;
    }
    
    private String declTypeName() {
        return Token.typeToName(this.type).toLowerCase();
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.makeIndent(depth));
        sb.append(this.declTypeName());
        sb.append(" ");
        this.printList(this.variables, sb);
        if (this.isStatement()) {
            sb.append(";\n");
        }
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        if (v.visit(this)) {
            for (final AstNode var : this.variables) {
                var.visit(v);
            }
        }
    }
}
