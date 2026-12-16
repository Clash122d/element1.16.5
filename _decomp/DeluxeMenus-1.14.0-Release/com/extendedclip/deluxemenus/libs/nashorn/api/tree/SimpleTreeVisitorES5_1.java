// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public class SimpleTreeVisitorES5_1<R, P> implements TreeVisitor<R, P>
{
    @Override
    public R visitAssignment(final AssignmentTree node, final P r) {
        node.getVariable().accept((TreeVisitor<Object, P>)this, r);
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitCompoundAssignment(final CompoundAssignmentTree node, final P r) {
        node.getVariable().accept((TreeVisitor<Object, P>)this, r);
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitModule(final ModuleTree node, final P p) {
        return this.visitUnknown(node, p);
    }
    
    @Override
    public R visitExportEntry(final ExportEntryTree node, final P p) {
        return this.visitUnknown(node, p);
    }
    
    @Override
    public R visitImportEntry(final ImportEntryTree node, final P p) {
        return this.visitUnknown(node, p);
    }
    
    @Override
    public R visitBinary(final BinaryTree node, final P r) {
        node.getLeftOperand().accept((TreeVisitor<Object, P>)this, r);
        node.getRightOperand().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitBlock(final BlockTree node, final P r) {
        node.getStatements().forEach(tree -> tree.accept((TreeVisitor<Object, Object>)this, r));
        return null;
    }
    
    @Override
    public R visitBreak(final BreakTree node, final P r) {
        return null;
    }
    
    @Override
    public R visitCase(final CaseTree node, final P r) {
        final Tree caseVal = node.getExpression();
        if (caseVal != null) {
            caseVal.accept((TreeVisitor<Object, P>)this, r);
        }
        node.getStatements().forEach(tree -> tree.accept((TreeVisitor<Object, Object>)this, r));
        return null;
    }
    
    @Override
    public R visitCatch(final CatchTree node, final P r) {
        final Tree cond = node.getCondition();
        if (cond != null) {
            cond.accept((TreeVisitor<Object, P>)this, r);
        }
        node.getParameter().accept((TreeVisitor<Object, P>)this, r);
        node.getBlock().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitClassDeclaration(final ClassDeclarationTree node, final P p) {
        return this.visitUnknown(node, p);
    }
    
    @Override
    public R visitClassExpression(final ClassExpressionTree node, final P p) {
        return this.visitUnknown(node, p);
    }
    
    @Override
    public R visitConditionalExpression(final ConditionalExpressionTree node, final P r) {
        node.getCondition().accept((TreeVisitor<Object, P>)this, r);
        node.getTrueExpression().accept((TreeVisitor<Object, P>)this, r);
        node.getFalseExpression().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitContinue(final ContinueTree node, final P r) {
        return null;
    }
    
    @Override
    public R visitDebugger(final DebuggerTree node, final P r) {
        return null;
    }
    
    @Override
    public R visitDoWhileLoop(final DoWhileLoopTree node, final P r) {
        node.getStatement().accept((TreeVisitor<Object, P>)this, r);
        node.getCondition().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitErroneous(final ErroneousTree node, final P r) {
        return null;
    }
    
    @Override
    public R visitExpressionStatement(final ExpressionStatementTree node, final P r) {
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitForLoop(final ForLoopTree node, final P r) {
        final Tree init = node.getInitializer();
        if (init != null) {
            init.accept((TreeVisitor<Object, P>)this, r);
        }
        final Tree cond = node.getCondition();
        if (cond != null) {
            cond.accept((TreeVisitor<Object, P>)this, r);
        }
        final Tree update = node.getUpdate();
        if (update != null) {
            update.accept((TreeVisitor<Object, P>)this, r);
        }
        node.getStatement().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitForInLoop(final ForInLoopTree node, final P r) {
        node.getVariable().accept((TreeVisitor<Object, P>)this, r);
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        final StatementTree stat = node.getStatement();
        if (stat != null) {
            stat.accept((TreeVisitor<Object, P>)this, r);
        }
        return null;
    }
    
    @Override
    public R visitForOfLoop(final ForOfLoopTree node, final P p) {
        return this.visitUnknown(node, p);
    }
    
    @Override
    public R visitFunctionCall(final FunctionCallTree node, final P r) {
        node.getFunctionSelect().accept((TreeVisitor<Object, P>)this, r);
        node.getArguments().forEach(tree -> tree.accept((TreeVisitor<Object, Object>)this, r));
        return null;
    }
    
    @Override
    public R visitFunctionDeclaration(final FunctionDeclarationTree node, final P r) {
        node.getParameters().forEach(tree -> tree.accept((TreeVisitor<Object, Object>)this, r));
        node.getBody().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitFunctionExpression(final FunctionExpressionTree node, final P r) {
        node.getParameters().forEach(tree -> tree.accept((TreeVisitor<Object, Object>)this, r));
        node.getBody().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitIdentifier(final IdentifierTree node, final P r) {
        return null;
    }
    
    @Override
    public R visitIf(final IfTree node, final P r) {
        node.getCondition().accept((TreeVisitor<Object, P>)this, r);
        node.getThenStatement().accept((TreeVisitor<Object, P>)this, r);
        final Tree elseStat = node.getElseStatement();
        if (elseStat != null) {
            elseStat.accept((TreeVisitor<Object, P>)this, r);
        }
        return null;
    }
    
    @Override
    public R visitArrayAccess(final ArrayAccessTree node, final P r) {
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        node.getIndex().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitArrayLiteral(final ArrayLiteralTree node, final P r) {
        node.getElements().stream().filter(tree -> tree != null).forEach(tree -> tree.accept((TreeVisitor<Object, Object>)this, r));
        return null;
    }
    
    @Override
    public R visitLabeledStatement(final LabeledStatementTree node, final P r) {
        node.getStatement().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitLiteral(final LiteralTree node, final P r) {
        return null;
    }
    
    @Override
    public R visitParenthesized(final ParenthesizedTree node, final P r) {
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitReturn(final ReturnTree node, final P r) {
        final Tree retExpr = node.getExpression();
        if (retExpr != null) {
            retExpr.accept((TreeVisitor<Object, P>)this, r);
        }
        return null;
    }
    
    @Override
    public R visitMemberSelect(final MemberSelectTree node, final P r) {
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitNew(final NewTree node, final P r) {
        node.getConstructorExpression().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitObjectLiteral(final ObjectLiteralTree node, final P r) {
        node.getProperties().forEach(tree -> tree.accept((TreeVisitor<Object, Object>)this, r));
        return null;
    }
    
    @Override
    public R visitProperty(final PropertyTree node, final P r) {
        final FunctionExpressionTree getter = node.getGetter();
        if (getter != null) {
            getter.accept((TreeVisitor<Object, P>)this, r);
        }
        final ExpressionTree key = node.getKey();
        if (key != null) {
            key.accept((TreeVisitor<Object, P>)this, r);
        }
        final FunctionExpressionTree setter = node.getSetter();
        if (setter != null) {
            setter.accept((TreeVisitor<Object, P>)this, r);
        }
        final ExpressionTree value = node.getValue();
        if (value != null) {
            value.accept((TreeVisitor<Object, P>)this, r);
        }
        return null;
    }
    
    @Override
    public R visitRegExpLiteral(final RegExpLiteralTree node, final P r) {
        return null;
    }
    
    @Override
    public R visitTemplateLiteral(final TemplateLiteralTree node, final P p) {
        return this.visitUnknown(node, p);
    }
    
    @Override
    public R visitEmptyStatement(final EmptyStatementTree node, final P r) {
        return null;
    }
    
    @Override
    public R visitSpread(final SpreadTree node, final P p) {
        return this.visitUnknown(node, p);
    }
    
    @Override
    public R visitSwitch(final SwitchTree node, final P r) {
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        node.getCases().forEach(tree -> tree.accept((TreeVisitor<Object, Object>)this, r));
        return null;
    }
    
    @Override
    public R visitThrow(final ThrowTree node, final P r) {
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitCompilationUnit(final CompilationUnitTree node, final P r) {
        node.getSourceElements().forEach(tree -> tree.accept((TreeVisitor<Object, Object>)this, r));
        return null;
    }
    
    @Override
    public R visitTry(final TryTree node, final P r) {
        node.getBlock().accept((TreeVisitor<Object, P>)this, r);
        node.getCatches().forEach(tree -> tree.accept((TreeVisitor<Object, Object>)this, r));
        final Tree finallyBlock = node.getFinallyBlock();
        if (finallyBlock != null) {
            finallyBlock.accept((TreeVisitor<Object, P>)this, r);
        }
        return null;
    }
    
    @Override
    public R visitInstanceOf(final InstanceOfTree node, final P r) {
        node.getType().accept((TreeVisitor<Object, P>)this, r);
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitUnary(final UnaryTree node, final P r) {
        node.getExpression().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitVariable(final VariableTree node, final P r) {
        if (node.getInitializer() != null) {
            node.getInitializer().accept((TreeVisitor<Object, P>)this, r);
        }
        return null;
    }
    
    @Override
    public R visitWhileLoop(final WhileLoopTree node, final P r) {
        node.getCondition().accept((TreeVisitor<Object, P>)this, r);
        node.getStatement().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitWith(final WithTree node, final P r) {
        node.getScope().accept((TreeVisitor<Object, P>)this, r);
        node.getStatement().accept((TreeVisitor<Object, P>)this, r);
        return null;
    }
    
    @Override
    public R visitYield(final YieldTree node, final P p) {
        return this.visitUnknown(node, p);
    }
    
    @Override
    public R visitUnknown(final Tree node, final P p) {
        throw new UnknownTreeException(node, p);
    }
}
