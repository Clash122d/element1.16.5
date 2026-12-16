// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CallNode;
import java.util.List;

class FunctionCallTreeImpl extends ExpressionTreeImpl implements FunctionCallTree
{
    private final List<? extends ExpressionTree> arguments;
    private final ExpressionTree function;
    
    FunctionCallTreeImpl(final CallNode node, final ExpressionTree function, final List<? extends ExpressionTree> arguments) {
        super(node);
        this.function = function;
        this.arguments = arguments;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.FUNCTION_INVOCATION;
    }
    
    @Override
    public ExpressionTree getFunctionSelect() {
        return this.function;
    }
    
    @Override
    public List<? extends ExpressionTree> getArguments() {
        return this.arguments;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitFunctionCall(this, data);
    }
}
