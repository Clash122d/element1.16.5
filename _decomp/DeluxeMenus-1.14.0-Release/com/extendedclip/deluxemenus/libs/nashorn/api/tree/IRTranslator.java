// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import java.util.Map;
import java.util.Comparator;
import java.util.Collection;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.WithNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.WhileNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ClassNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.VarNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.UnaryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.TryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ThrowNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.TernaryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.TemplateLiteral;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.SwitchNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.SplitNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.RuntimeNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ReturnNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.PropertyNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ObjectNode;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.Lexer;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LiteralNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LabelNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IndexNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IfNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IdentNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ForNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BlockStatement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ExpressionStatement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ErrorNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.EmptyNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.DebuggerNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ContinueNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CatchNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CaseNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LexicalContext;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CallNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BreakNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.TokenType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BinaryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.AccessNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Block;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.SimpleNodeVisitor;

final class IRTranslator extends SimpleNodeVisitor
{
    private StatementTreeImpl curStat;
    private ExpressionTreeImpl curExpr;
    
    public IRTranslator() {
    }
    
    CompilationUnitTree translate(final FunctionNode node) {
        if (node == null) {
            return null;
        }
        assert node.getKind() == FunctionNode.Kind.MODULE : "script or module function expected";
        final Block body = node.getBody();
        return new CompilationUnitTreeImpl(node, this.translateStats((body != null) ? this.getOrderedStatements(body.getStatements()) : null), this.translateModule(node));
    }
    
    @Override
    public boolean enterAccessNode(final AccessNode accessNode) {
        this.curExpr = new MemberSelectTreeImpl(accessNode, this.translateExpr(accessNode.getBase()));
        return false;
    }
    
    @Override
    public boolean enterBlock(final Block block) {
        return this.handleBlock(block, false);
    }
    
    @Override
    public boolean enterBinaryNode(final BinaryNode binaryNode) {
        if (binaryNode.isAssignment()) {
            final ExpressionTree srcTree = this.translateExpr(binaryNode.getAssignmentSource());
            final ExpressionTree destTree = this.translateExpr(binaryNode.getAssignmentDest());
            if (binaryNode.isTokenType(TokenType.ASSIGN)) {
                this.curExpr = new AssignmentTreeImpl(binaryNode, destTree, srcTree);
            }
            else {
                this.curExpr = new CompoundAssignmentTreeImpl(binaryNode, destTree, srcTree);
            }
        }
        else {
            final ExpressionTree leftTree = this.translateExpr(binaryNode.lhs());
            final ExpressionTree rightTree = this.translateExpr(binaryNode.rhs());
            if (binaryNode.isTokenType(TokenType.INSTANCEOF)) {
                this.curExpr = new InstanceOfTreeImpl(binaryNode, leftTree, rightTree);
            }
            else {
                this.curExpr = new BinaryTreeImpl(binaryNode, leftTree, rightTree);
            }
        }
        return false;
    }
    
    @Override
    public boolean enterBreakNode(final BreakNode breakNode) {
        this.curStat = new BreakTreeImpl(breakNode);
        return false;
    }
    
    @Override
    public boolean enterCallNode(final CallNode callNode) {
        this.curExpr = null;
        callNode.getFunction().accept(this);
        final ExpressionTree funcTree = this.curExpr;
        final List<? extends ExpressionTree> argTrees = this.translateExprs(callNode.getArgs());
        this.curExpr = new FunctionCallTreeImpl(callNode, funcTree, argTrees);
        return false;
    }
    
    @Override
    public boolean enterCaseNode(final CaseNode caseNode) {
        assert false : "should not reach here!";
        return false;
    }
    
    @Override
    public boolean enterCatchNode(final CatchNode catchNode) {
        assert false : "should not reach here";
        return false;
    }
    
    @Override
    public boolean enterContinueNode(final ContinueNode continueNode) {
        this.curStat = new ContinueTreeImpl(continueNode);
        return false;
    }
    
    @Override
    public boolean enterDebuggerNode(final DebuggerNode debuggerNode) {
        this.curStat = new DebuggerTreeImpl(debuggerNode);
        return false;
    }
    
    @Override
    public boolean enterEmptyNode(final EmptyNode emptyNode) {
        this.curStat = new EmptyStatementTreeImpl(emptyNode);
        return false;
    }
    
    @Override
    public boolean enterErrorNode(final ErrorNode errorNode) {
        this.curExpr = new ErroneousTreeImpl(errorNode);
        return false;
    }
    
    @Override
    public boolean enterExpressionStatement(final ExpressionStatement expressionStatement) {
        if (expressionStatement.destructuringDeclarationType() != null) {
            final ExpressionTree expr = this.translateExpr(expressionStatement.getExpression());
            assert expr instanceof AssignmentTree : "destructuring decl. statement does not have assignment";
            final AssignmentTree assign = (AssignmentTree)expr;
            this.curStat = new DestructuringDeclTreeImpl(expressionStatement, assign.getVariable(), assign.getExpression());
        }
        else {
            this.curStat = new ExpressionStatementTreeImpl(expressionStatement, this.translateExpr(expressionStatement.getExpression()));
        }
        return false;
    }
    
    @Override
    public boolean enterBlockStatement(final BlockStatement blockStatement) {
        final Block block = blockStatement.getBlock();
        if (blockStatement.isSynthetic()) {
            assert block != null && block.getStatements() != null && block.getStatements().size() == 1;
            this.curStat = this.translateStat(block.getStatements().get(0));
        }
        else {
            this.curStat = new BlockTreeImpl(blockStatement, this.translateStats((block != null) ? block.getStatements() : null));
        }
        return false;
    }
    
    @Override
    public boolean enterForNode(final ForNode forNode) {
        if (forNode.isForIn()) {
            this.curStat = new ForInLoopTreeImpl(forNode, this.translateExpr(forNode.getInit()), this.translateExpr(forNode.getModify()), this.translateBlock(forNode.getBody()));
        }
        else if (forNode.isForOf()) {
            this.curStat = new ForOfLoopTreeImpl(forNode, this.translateExpr(forNode.getInit()), this.translateExpr(forNode.getModify()), this.translateBlock(forNode.getBody()));
        }
        else {
            this.curStat = new ForLoopTreeImpl(forNode, this.translateExpr(forNode.getInit()), this.translateExpr(forNode.getTest()), this.translateExpr(forNode.getModify()), this.translateBlock(forNode.getBody()));
        }
        return false;
    }
    
    @Override
    public boolean enterFunctionNode(final FunctionNode functionNode) {
        assert !(!functionNode.isAnonymous()) : "should not reach here for function declaration";
        final List<? extends ExpressionTree> paramTrees = this.translateParameters(functionNode);
        final BlockTree blockTree = (BlockTree)this.translateBlock(functionNode.getBody(), true);
        this.curExpr = new FunctionExpressionTreeImpl(functionNode, paramTrees, blockTree);
        return false;
    }
    
    @Override
    public boolean enterIdentNode(final IdentNode identNode) {
        this.curExpr = new IdentifierTreeImpl(identNode);
        return false;
    }
    
    @Override
    public boolean enterIfNode(final IfNode ifNode) {
        this.curStat = new IfTreeImpl(ifNode, this.translateExpr(ifNode.getTest()), this.translateBlock(ifNode.getPass()), this.translateBlock(ifNode.getFail()));
        return false;
    }
    
    @Override
    public boolean enterIndexNode(final IndexNode indexNode) {
        this.curExpr = new ArrayAccessTreeImpl(indexNode, this.translateExpr(indexNode.getBase()), this.translateExpr(indexNode.getIndex()));
        return false;
    }
    
    @Override
    public boolean enterLabelNode(final LabelNode labelNode) {
        this.curStat = new LabeledStatementTreeImpl(labelNode, this.translateBlock(labelNode.getBody()));
        return false;
    }
    
    @Override
    public boolean enterLiteralNode(final LiteralNode<?> literalNode) {
        final Object value = literalNode.getValue();
        if (value instanceof Lexer.RegexToken) {
            this.curExpr = new RegExpLiteralTreeImpl(literalNode);
        }
        else if (literalNode.isArray()) {
            final List<Expression> exprNodes = literalNode.getElementExpressions();
            final List<ExpressionTreeImpl> exprTrees = new ArrayList<ExpressionTreeImpl>(exprNodes.size());
            for (Node node : exprNodes) {
                if (node == null) {
                    exprTrees.add(null);
                }
                else {
                    this.curExpr = null;
                    node.accept(this);
                    assert this.curExpr != null : "null for " + node;
                    exprTrees.add(this.curExpr);
                }
            }
            this.curExpr = new ArrayLiteralTreeImpl(literalNode, exprTrees);
        }
        else {
            this.curExpr = new LiteralTreeImpl(literalNode);
        }
        return false;
    }
    
    @Override
    public boolean enterObjectNode(final ObjectNode objectNode) {
        final List<PropertyNode> propNodes = objectNode.getElements();
        final List<? extends PropertyTree> propTrees = this.translateProperties(propNodes);
        this.curExpr = new ObjectLiteralTreeImpl(objectNode, propTrees);
        return false;
    }
    
    @Override
    public boolean enterPropertyNode(final PropertyNode propertyNode) {
        assert false : "should not reach here!";
        return false;
    }
    
    @Override
    public boolean enterReturnNode(final ReturnNode returnNode) {
        this.curStat = new ReturnTreeImpl(returnNode, this.translateExpr(returnNode.getExpression()));
        return false;
    }
    
    @Override
    public boolean enterRuntimeNode(final RuntimeNode runtimeNode) {
        assert false : "should not reach here: RuntimeNode";
        return false;
    }
    
    @Override
    public boolean enterSplitNode(final SplitNode splitNode) {
        assert false : "should not reach here!";
        return false;
    }
    
    @Override
    public boolean enterSwitchNode(final SwitchNode switchNode) {
        final List<CaseNode> caseNodes = switchNode.getCases();
        final List<CaseTreeImpl> caseTrees = new ArrayList<CaseTreeImpl>(caseNodes.size());
        for (final CaseNode caseNode : caseNodes) {
            final Block body = caseNode.getBody();
            caseTrees.add(new CaseTreeImpl(caseNode, this.translateExpr(caseNode.getTest()), this.translateStats((body != null) ? body.getStatements() : null)));
        }
        this.curStat = new SwitchTreeImpl(switchNode, this.translateExpr(switchNode.getExpression()), caseTrees);
        return false;
    }
    
    @Override
    public boolean enterTemplateLiteral(final TemplateLiteral templateLiteral) {
        this.curExpr = new TemplateLiteralTreeImpl(templateLiteral, this.translateExprs(templateLiteral.getExpressions()));
        return false;
    }
    
    @Override
    public boolean enterTernaryNode(final TernaryNode ternaryNode) {
        this.curExpr = new ConditionalExpressionTreeImpl(ternaryNode, this.translateExpr(ternaryNode.getTest()), this.translateExpr(ternaryNode.getTrueExpression()), this.translateExpr(ternaryNode.getFalseExpression()));
        return false;
    }
    
    @Override
    public boolean enterThrowNode(final ThrowNode throwNode) {
        this.curStat = new ThrowTreeImpl(throwNode, this.translateExpr(throwNode.getExpression()));
        return false;
    }
    
    @Override
    public boolean enterTryNode(final TryNode tryNode) {
        final List<? extends CatchNode> catchNodes = tryNode.getCatches();
        final List<CatchTreeImpl> catchTrees = new ArrayList<CatchTreeImpl>(catchNodes.size());
        for (final CatchNode catchNode : catchNodes) {
            catchTrees.add(new CatchTreeImpl(catchNode, this.translateExpr(catchNode.getException()), (BlockTree)this.translateBlock(catchNode.getBody()), this.translateExpr(catchNode.getExceptionCondition())));
        }
        this.curStat = new TryTreeImpl(tryNode, (BlockTree)this.translateBlock(tryNode.getBody()), catchTrees, (BlockTree)this.translateBlock(tryNode.getFinallyBody()));
        return false;
    }
    
    @Override
    public boolean enterUnaryNode(final UnaryNode unaryNode) {
        if (unaryNode.isTokenType(TokenType.NEW)) {
            this.curExpr = new NewTreeImpl(unaryNode, this.translateExpr(unaryNode.getExpression()));
        }
        else if (unaryNode.isTokenType(TokenType.YIELD) || unaryNode.isTokenType(TokenType.YIELD_STAR)) {
            this.curExpr = new YieldTreeImpl(unaryNode, this.translateExpr(unaryNode.getExpression()));
        }
        else if (unaryNode.isTokenType(TokenType.SPREAD_ARGUMENT) || unaryNode.isTokenType(TokenType.SPREAD_ARRAY)) {
            this.curExpr = new SpreadTreeImpl(unaryNode, this.translateExpr(unaryNode.getExpression()));
        }
        else {
            this.curExpr = new UnaryTreeImpl(unaryNode, this.translateExpr(unaryNode.getExpression()));
        }
        return false;
    }
    
    @Override
    public boolean enterVarNode(final VarNode varNode) {
        final Expression initNode = varNode.getInit();
        if (initNode instanceof FunctionNode && ((FunctionNode)initNode).isDeclared()) {
            final FunctionNode funcNode = (FunctionNode)initNode;
            final List<? extends ExpressionTree> paramTrees = this.translateParameters(funcNode);
            final BlockTree blockTree = (BlockTree)this.translateBlock(funcNode.getBody(), true);
            this.curStat = new FunctionDeclarationTreeImpl(varNode, paramTrees, blockTree);
        }
        else if (initNode instanceof ClassNode && ((ClassNode)initNode).isStatement()) {
            final ClassNode classNode = (ClassNode)initNode;
            this.curStat = new ClassDeclarationTreeImpl(varNode, translateIdent(classNode.getIdent()), this.translateExpr(classNode.getClassHeritage()), this.translateProperty(classNode.getConstructor()), this.translateProperties(classNode.getClassElements()));
        }
        else {
            this.curStat = new VariableTreeImpl(varNode, translateIdent(varNode.getName()), this.translateExpr(initNode));
        }
        return false;
    }
    
    @Override
    public boolean enterWhileNode(final WhileNode whileNode) {
        final ExpressionTree condTree = this.translateExpr(whileNode.getTest());
        final StatementTree statTree = this.translateBlock(whileNode.getBody());
        if (whileNode.isDoWhile()) {
            this.curStat = new DoWhileLoopTreeImpl(whileNode, condTree, statTree);
        }
        else {
            this.curStat = new WhileLoopTreeImpl(whileNode, condTree, statTree);
        }
        return false;
    }
    
    @Override
    public boolean enterWithNode(final WithNode withNode) {
        this.curStat = new WithTreeImpl(withNode, this.translateExpr(withNode.getExpression()), this.translateBlock(withNode.getBody()));
        return false;
    }
    
    @Override
    public boolean enterClassNode(final ClassNode classNode) {
        assert !classNode.isStatement() : "should not reach here for class declaration";
        final IdentNode className = classNode.getIdent();
        this.curExpr = new ClassExpressionTreeImpl(classNode, (className != null) ? translateIdent(className) : null, this.translateExpr(classNode.getClassHeritage()), this.translateProperty(classNode.getConstructor()), this.translateProperties(classNode.getClassElements()));
        return false;
    }
    
    private StatementTree translateBlock(final Block blockNode) {
        return this.translateBlock(blockNode, false);
    }
    
    private StatementTree translateBlock(final Block blockNode, final boolean sortStats) {
        if (blockNode == null) {
            return null;
        }
        this.curStat = null;
        this.handleBlock(blockNode, sortStats);
        return this.curStat;
    }
    
    private boolean handleBlock(final Block block, final boolean sortStats) {
        if (block.isSynthetic()) {
            final int statCount = block.getStatementCount();
            switch (statCount) {
                case 0: {
                    final EmptyNode emptyNode = new EmptyNode(-1, block.getToken(), block.getFinish());
                    this.curStat = new EmptyStatementTreeImpl(emptyNode);
                    return false;
                }
                case 1: {
                    this.curStat = this.translateStat(block.getStatements().get(0));
                    return false;
                }
            }
        }
        final List<? extends Statement> stats = block.getStatements();
        this.curStat = new BlockTreeImpl(block, this.translateStats(sortStats ? this.getOrderedStatements(stats) : stats));
        return false;
    }
    
    private List<? extends Statement> getOrderedStatements(final List<? extends Statement> stats) {
        final List<? extends Statement> statList = new ArrayList<Statement>(stats);
        statList.sort(Comparator.comparingInt(Node::getSourceOrder));
        return statList;
    }
    
    private List<? extends StatementTree> translateStats(final List<? extends Statement> stats) {
        if (stats == null) {
            return null;
        }
        final List<StatementTreeImpl> statTrees = new ArrayList<StatementTreeImpl>(stats.size());
        for (final Statement stat : stats) {
            this.curStat = null;
            stat.accept(this);
            assert this.curStat != null;
            statTrees.add(this.curStat);
        }
        return statTrees;
    }
    
    private List<? extends ExpressionTree> translateParameters(final FunctionNode func) {
        final Map<IdentNode, Expression> paramExprs = func.getParameterExpressions();
        if (paramExprs != null) {
            final List<IdentNode> params = func.getParameters();
            final List<ExpressionTreeImpl> exprTrees = new ArrayList<ExpressionTreeImpl>(params.size());
            for (final IdentNode ident : params) {
                final Expression expr = paramExprs.containsKey(ident) ? paramExprs.get(ident) : ident;
                this.curExpr = null;
                expr.accept(this);
                assert this.curExpr != null;
                exprTrees.add(this.curExpr);
            }
            return exprTrees;
        }
        return this.translateExprs(func.getParameters());
    }
    
    private List<? extends ExpressionTree> translateExprs(final List<? extends Expression> exprs) {
        if (exprs == null) {
            return null;
        }
        final List<ExpressionTreeImpl> exprTrees = new ArrayList<ExpressionTreeImpl>(exprs.size());
        for (final Expression expr : exprs) {
            this.curExpr = null;
            expr.accept(this);
            assert this.curExpr != null;
            exprTrees.add(this.curExpr);
        }
        return exprTrees;
    }
    
    private ExpressionTreeImpl translateExpr(final Expression expr) {
        if (expr == null) {
            return null;
        }
        this.curExpr = null;
        expr.accept(this);
        assert this.curExpr != null : "null for " + expr;
        return this.curExpr;
    }
    
    private StatementTreeImpl translateStat(final Statement stat) {
        if (stat == null) {
            return null;
        }
        this.curStat = null;
        stat.accept(this);
        assert this.curStat != null : "null for " + stat;
        return this.curStat;
    }
    
    private static IdentifierTree translateIdent(final IdentNode ident) {
        return new IdentifierTreeImpl(ident);
    }
    
    private List<? extends PropertyTree> translateProperties(final List<PropertyNode> propNodes) {
        final List<PropertyTree> propTrees = new ArrayList<PropertyTree>(propNodes.size());
        for (final PropertyNode propNode : propNodes) {
            propTrees.add(this.translateProperty(propNode));
        }
        return propTrees;
    }
    
    private PropertyTree translateProperty(final PropertyNode propNode) {
        return new PropertyTreeImpl(propNode, this.translateExpr(propNode.getKey()), this.translateExpr(propNode.getValue()), (FunctionExpressionTree)this.translateExpr(propNode.getGetter()), (FunctionExpressionTree)this.translateExpr(propNode.getSetter()));
    }
    
    private ModuleTree translateModule(final FunctionNode func) {
        return (func.getKind() == FunctionNode.Kind.MODULE) ? ModuleTreeImpl.create(func) : null;
    }
}
