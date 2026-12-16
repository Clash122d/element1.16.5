// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface TreeVisitor<R, P>
{
    R visitAssignment(final AssignmentTree node, final P p);
    
    R visitCompoundAssignment(final CompoundAssignmentTree node, final P p);
    
    R visitBinary(final BinaryTree node, final P p);
    
    R visitBlock(final BlockTree node, final P p);
    
    R visitBreak(final BreakTree node, final P p);
    
    R visitCase(final CaseTree node, final P p);
    
    R visitCatch(final CatchTree node, final P p);
    
    R visitClassDeclaration(final ClassDeclarationTree node, final P p);
    
    R visitClassExpression(final ClassExpressionTree node, final P p);
    
    R visitConditionalExpression(final ConditionalExpressionTree node, final P p);
    
    R visitContinue(final ContinueTree node, final P p);
    
    R visitDebugger(final DebuggerTree node, final P p);
    
    R visitDoWhileLoop(final DoWhileLoopTree node, final P p);
    
    R visitErroneous(final ErroneousTree node, final P p);
    
    R visitExpressionStatement(final ExpressionStatementTree node, final P p);
    
    R visitForLoop(final ForLoopTree node, final P p);
    
    R visitForInLoop(final ForInLoopTree node, final P p);
    
    R visitForOfLoop(final ForOfLoopTree node, final P p);
    
    R visitFunctionCall(final FunctionCallTree node, final P p);
    
    R visitFunctionDeclaration(final FunctionDeclarationTree node, final P p);
    
    R visitFunctionExpression(final FunctionExpressionTree node, final P p);
    
    R visitIdentifier(final IdentifierTree node, final P p);
    
    R visitIf(final IfTree node, final P p);
    
    R visitArrayAccess(final ArrayAccessTree node, final P p);
    
    R visitArrayLiteral(final ArrayLiteralTree node, final P p);
    
    R visitLabeledStatement(final LabeledStatementTree node, final P p);
    
    R visitLiteral(final LiteralTree node, final P p);
    
    R visitParenthesized(final ParenthesizedTree node, final P p);
    
    R visitReturn(final ReturnTree node, final P p);
    
    R visitMemberSelect(final MemberSelectTree node, final P p);
    
    R visitNew(final NewTree node, final P p);
    
    R visitObjectLiteral(final ObjectLiteralTree node, final P p);
    
    R visitProperty(final PropertyTree node, final P p);
    
    R visitRegExpLiteral(final RegExpLiteralTree node, final P p);
    
    R visitTemplateLiteral(final TemplateLiteralTree node, final P p);
    
    R visitEmptyStatement(final EmptyStatementTree node, final P p);
    
    R visitSpread(final SpreadTree node, final P p);
    
    R visitSwitch(final SwitchTree node, final P p);
    
    R visitThrow(final ThrowTree node, final P p);
    
    R visitCompilationUnit(final CompilationUnitTree node, final P p);
    
    R visitModule(final ModuleTree node, final P p);
    
    R visitExportEntry(final ExportEntryTree node, final P p);
    
    R visitImportEntry(final ImportEntryTree node, final P p);
    
    R visitTry(final TryTree node, final P p);
    
    R visitInstanceOf(final InstanceOfTree node, final P p);
    
    R visitUnary(final UnaryTree node, final P p);
    
    R visitVariable(final VariableTree node, final P p);
    
    R visitWhileLoop(final WhileLoopTree node, final P p);
    
    R visitWith(final WithTree node, final P p);
    
    R visitYield(final YieldTree node, final P p);
    
    R visitUnknown(final Tree node, final P p);
}
