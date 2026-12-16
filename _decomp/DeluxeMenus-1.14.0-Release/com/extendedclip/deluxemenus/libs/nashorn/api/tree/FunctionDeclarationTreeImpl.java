// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.VarNode;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;

final class FunctionDeclarationTreeImpl extends StatementTreeImpl implements FunctionDeclarationTree
{
    private final FunctionNode funcNode;
    private final IdentifierTree funcName;
    private final List<? extends ExpressionTree> params;
    private final BlockTree body;
    
    FunctionDeclarationTreeImpl(final VarNode node, final List<? extends ExpressionTree> params, final BlockTree body) {
        super(node);
        assert node.getInit() instanceof FunctionNode : "function expected";
        this.funcNode = (FunctionNode)node.getInit();
        assert this.funcNode.isDeclared() : "function declaration expected";
        this.funcName = (this.funcNode.isAnonymous() ? null : new IdentifierTreeImpl(node.getName()));
        this.params = params;
        this.body = body;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.FUNCTION;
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
    public BlockTree getBody() {
        return this.body;
    }
    
    @Override
    public boolean isStrict() {
        return this.funcNode.isStrict();
    }
    
    @Override
    public boolean isGenerator() {
        return this.funcNode.getKind() == FunctionNode.Kind.GENERATOR;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitFunctionDeclaration(this, data);
    }
}
