// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.SwitchNode;
import java.util.List;

final class SwitchTreeImpl extends StatementTreeImpl implements SwitchTree
{
    private final ExpressionTree expr;
    private final List<? extends CaseTree> cases;
    
    SwitchTreeImpl(final SwitchNode node, final ExpressionTree expr, final List<? extends CaseTree> cases) {
        super(node);
        this.expr = expr;
        this.cases = cases;
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.SWITCH;
    }
    
    @Override
    public ExpressionTree getExpression() {
        return this.expr;
    }
    
    @Override
    public List<? extends CaseTree> getCases() {
        return this.cases;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitSwitch(this, data);
    }
}
