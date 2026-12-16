// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ExpressionStatement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.TokenType;

final class DestructuringDeclTreeImpl extends StatementTreeImpl implements VariableTree
{
    private final TokenType declType;
    private final ExpressionTree lhs;
    private final ExpressionTree init;
    
    DestructuringDeclTreeImpl(final ExpressionStatement exprStat, final ExpressionTree lhs, final ExpressionTree init) {
        super(exprStat);
        assert exprStat.destructuringDeclarationType() != null : "expecting a destructuring decl. statement";
        this.declType = exprStat.destructuringDeclarationType();
        this.lhs = lhs;
        this.init = init;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.VARIABLE;
    }
    
    @Override
    public ExpressionTree getBinding() {
        return this.lhs;
    }
    
    @Override
    public ExpressionTree getInitializer() {
        return this.init;
    }
    
    @Override
    public boolean isConst() {
        return this.declType == TokenType.CONST;
    }
    
    @Override
    public boolean isLet() {
        return this.declType == TokenType.LET;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitVariable(this, data);
    }
}
