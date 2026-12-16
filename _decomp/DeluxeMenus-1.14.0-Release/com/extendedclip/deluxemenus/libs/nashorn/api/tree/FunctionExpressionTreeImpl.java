// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;

final class FunctionExpressionTreeImpl extends ExpressionTreeImpl implements FunctionExpressionTree
{
    private final FunctionNode funcNode;
    private final IdentifierTree funcName;
    private final List<? extends ExpressionTree> params;
    private final Tree body;
    
    FunctionExpressionTreeImpl(final FunctionNode node, final List<? extends ExpressionTree> params, final BlockTree body) {
        super(node);
        this.funcNode = node;
        assert !(!this.funcNode.isAnonymous()) : "function expression expected";
        final FunctionNode.Kind kind = node.getKind();
        if (node.isAnonymous() || kind == FunctionNode.Kind.GETTER || kind == FunctionNode.Kind.SETTER) {
            this.funcName = null;
        }
        else {
            this.funcName = new IdentifierTreeImpl(node.getIdent());
        }
        this.params = params;
        if (node.getFlag(67108864)) {
            final StatementTree first = (StatementTree)body.getStatements().get(0);
            assert first instanceof ReturnTree : "consise func. expression should have a return statement";
            this.body = ((ReturnTree)first).getExpression();
        }
        else {
            this.body = body;
        }
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.FUNCTION_EXPRESSION;
    }
    
    @Override
    public IdentifierTree getName() {
        return this.funcName;
    }
    
    @Override
    public List<? extends ExpressionTree> getParameters() {
        return this.params;
    }
    
    @Override
    public Tree getBody() {
        return this.body;
    }
    
    @Override
    public boolean isStrict() {
        return this.funcNode.isStrict();
    }
    
    @Override
    public boolean isArrow() {
        return this.funcNode.getKind() == FunctionNode.Kind.ARROW;
    }
    
    @Override
    public boolean isGenerator() {
        return this.funcNode.getKind() == FunctionNode.Kind.GENERATOR;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitFunctionExpression(this, data);
    }
}
