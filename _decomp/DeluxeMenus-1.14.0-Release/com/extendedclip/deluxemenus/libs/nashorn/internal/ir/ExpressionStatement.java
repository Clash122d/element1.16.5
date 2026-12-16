// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.TokenType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.annotations.Immutable;

@Immutable
public final class ExpressionStatement extends Statement
{
    private static final long serialVersionUID = 1L;
    private final Expression expression;
    private final TokenType destructuringDecl;
    
    public ExpressionStatement(final int lineNumber, final long token, final int finish, final Expression expression, final TokenType destructuringDecl) {
        super(lineNumber, token, finish);
        this.expression = expression;
        this.destructuringDecl = destructuringDecl;
    }
    
    public ExpressionStatement(final int lineNumber, final long token, final int finish, final Expression expression) {
        this(lineNumber, token, finish, expression, null);
    }
    
    private ExpressionStatement(final ExpressionStatement expressionStatement, final Expression expression) {
        super(expressionStatement);
        this.expression = expression;
        this.destructuringDecl = null;
    }
    
    @Override
    public Node accept(final NodeVisitor<? extends LexicalContext> visitor) {
        if (visitor.enterExpressionStatement(this)) {
            return visitor.leaveExpressionStatement(this.setExpression((Expression)this.expression.accept(visitor)));
        }
        return this;
    }
    
    @Override
    public void toString(final StringBuilder sb, final boolean printTypes) {
        this.expression.toString(sb, printTypes);
    }
    
    public Expression getExpression() {
        return this.expression;
    }
    
    public TokenType destructuringDeclarationType() {
        return this.destructuringDecl;
    }
    
    public ExpressionStatement setExpression(final Expression expression) {
        if (this.expression == expression) {
            return this;
        }
        return new ExpressionStatement(this, expression);
    }
}
