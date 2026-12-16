// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.codegen;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ErrorManager;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Symbol;
import java.util.Collections;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LoopNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ClassNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.WithNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.WhileNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LexicalContextNode;
import java.util.Arrays;
import java.util.Collection;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.TryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.SimpleNodeVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ThrowNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.SwitchNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CaseNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ReturnNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LabelNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IfNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.JoinPredecessorExpression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ObjectNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ForNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BlockStatement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BinaryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LiteralNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.Token;
import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.TokenType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BaseNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.UnaryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.AccessNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IndexNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.EmptyNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.JumpToInlinedFinally;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ExpressionStatement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.RuntimeNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.DebuggerNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ContinueNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IdentNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CatchNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CallNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BreakNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import java.util.ListIterator;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LexicalContext;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.VarNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Block;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.JumpStatement;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import java.util.List;
import java.util.regex.Pattern;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Source;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging.DebugLogger;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging.Logger;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging.Loggable;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BlockLexicalContext;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeOperatorVisitor;

@Logger(name = "lower")
final class Lower extends NodeOperatorVisitor<BlockLexicalContext> implements Loggable
{
    private final DebugLogger log;
    private final boolean es6;
    private final Source source;
    private static final Pattern SAFE_PROPERTY_NAME;
    
    Lower(final Compiler compiler) {
        super(new BlockLexicalContext() {
            public List<Statement> popStatements() {
                final List<Statement> newStatements = new ArrayList<Statement>();
                boolean terminated = false;
                final List<Statement> statements = super.popStatements();
                for (final Statement statement : statements) {
                    if (!terminated) {
                        newStatements.add(statement);
                        if (!statement.isTerminal() && !(statement instanceof JumpStatement)) {
                            continue;
                        }
                        terminated = true;
                    }
                    else {
                        FoldConstants.extractVarNodesFromDeadCode(statement, newStatements);
                    }
                }
                return newStatements;
            }
            
            @Override
            protected Block afterSetStatements(final Block block) {
                final List<Statement> stmts = block.getStatements();
                final ListIterator<Statement> li = stmts.listIterator(stmts.size());
                while (li.hasPrevious()) {
                    final Statement stmt = li.previous();
                    if (!(stmt instanceof VarNode) || ((VarNode)stmt).getInit() != null) {
                        return block.setIsTerminal(this, stmt.isTerminal());
                    }
                }
                return block.setIsTerminal(this, false);
            }
        });
        this.log = this.initLogger(compiler.getContext());
        this.es6 = compiler.getScriptEnvironment()._es6;
        this.source = compiler.getSource();
    }
    
    @Override
    public DebugLogger getLogger() {
        return this.log;
    }
    
    @Override
    public DebugLogger initLogger(final Context context) {
        return context.getLogger(this.getClass());
    }
    
    @Override
    public boolean enterBreakNode(final BreakNode breakNode) {
        this.addStatement(breakNode);
        return false;
    }
    
    @Override
    public Node leaveCallNode(final CallNode callNode) {
        return this.checkEval(callNode.setFunction(markerFunction(callNode.getFunction())));
    }
    
    @Override
    public boolean enterCatchNode(final CatchNode catchNode) {
        final Expression exception = catchNode.getException();
        if (exception != null && !(exception instanceof IdentNode)) {
            this.throwNotImplementedYet("es6.destructuring", exception);
        }
        return true;
    }
    
    @Override
    public Node leaveCatchNode(final CatchNode catchNode) {
        return this.addStatement(catchNode);
    }
    
    @Override
    public boolean enterContinueNode(final ContinueNode continueNode) {
        this.addStatement(continueNode);
        return false;
    }
    
    @Override
    public boolean enterDebuggerNode(final DebuggerNode debuggerNode) {
        final int line = debuggerNode.getLineNumber();
        final long token = debuggerNode.getToken();
        final int finish = debuggerNode.getFinish();
        this.addStatement(new ExpressionStatement(line, token, finish, new RuntimeNode(token, finish, RuntimeNode.Request.DEBUGGER, new ArrayList<Expression>())));
        return false;
    }
    
    @Override
    public boolean enterJumpToInlinedFinally(final JumpToInlinedFinally jumpToInlinedFinally) {
        this.addStatement(jumpToInlinedFinally);
        return false;
    }
    
    @Override
    public boolean enterEmptyNode(final EmptyNode emptyNode) {
        return false;
    }
    
    @Override
    public Node leaveIndexNode(final IndexNode indexNode) {
        final String name = getConstantPropertyName(indexNode.getIndex());
        if (name == null) {
            return super.leaveIndexNode(indexNode);
        }
        assert indexNode.isIndex();
        return new AccessNode(indexNode.getToken(), indexNode.getFinish(), indexNode.getBase(), name);
    }
    
    @Override
    public Node leaveDELETE(final UnaryNode delete) {
        final Expression expression = delete.getExpression();
        if (expression instanceof IdentNode || expression instanceof BaseNode) {
            return delete;
        }
        return new BinaryNode(Token.recast(delete.getToken(), TokenType.COMMARIGHT), expression, LiteralNode.newInstance(delete.getToken(), delete.getFinish(), true));
    }
    
    private static String getConstantPropertyName(final Expression expression) {
        if (expression instanceof LiteralNode.PrimitiveLiteralNode) {
            final Object value = ((LiteralNode)expression).getValue();
            if (value instanceof String && Lower.SAFE_PROPERTY_NAME.matcher((CharSequence)value).matches()) {
                return (String)value;
            }
        }
        return null;
    }
    
    @Override
    public Node leaveExpressionStatement(final ExpressionStatement expressionStatement) {
        final Expression expr = expressionStatement.getExpression();
        ExpressionStatement node = expressionStatement;
        final FunctionNode currentFunction = this.lc.getCurrentFunction();
        if (currentFunction.isProgram() && !isInternalExpression(expr) && !isEvalResultAssignment(expr)) {
            node = expressionStatement.setExpression(new BinaryNode(Token.recast(expressionStatement.getToken(), TokenType.ASSIGN), this.compilerConstant(CompilerConstants.RETURN), expr));
        }
        if (this.es6 && expressionStatement.destructuringDeclarationType() != null) {
            this.throwNotImplementedYet("es6.destructuring", expressionStatement);
        }
        return this.addStatement(node);
    }
    
    @Override
    public Node leaveBlockStatement(final BlockStatement blockStatement) {
        return this.addStatement(blockStatement);
    }
    
    @Override
    public boolean enterForNode(final ForNode forNode) {
        if (this.es6 && (forNode.getInit() instanceof ObjectNode || forNode.getInit() instanceof LiteralNode.ArrayLiteralNode)) {
            this.throwNotImplementedYet("es6.destructuring", forNode);
        }
        return super.enterForNode(forNode);
    }
    
    @Override
    public Node leaveForNode(final ForNode forNode) {
        ForNode newForNode = forNode;
        final Expression test = forNode.getTest();
        if (!forNode.isForInOrOf() && Expression.isAlwaysTrue(test)) {
            newForNode = forNode.setTest(this.lc, null);
        }
        newForNode = this.checkEscape(newForNode);
        if (!this.es6 && newForNode.isForInOrOf()) {
            this.addStatementEnclosedInBlock(newForNode);
        }
        else {
            this.addStatement(newForNode);
        }
        return newForNode;
    }
    
    @Override
    public boolean enterFunctionNode(final FunctionNode functionNode) {
        if (this.es6) {
            if (functionNode.getKind() == FunctionNode.Kind.MODULE) {
                this.throwNotImplementedYet("es6.module", functionNode);
            }
            if (functionNode.getKind() == FunctionNode.Kind.GENERATOR) {
                this.throwNotImplementedYet("es6.generator", functionNode);
            }
            if (functionNode.usesSuper()) {
                this.throwNotImplementedYet("es6.super", functionNode);
            }
            final int numParams = functionNode.getNumOfParams();
            if (numParams > 0) {
                final IdentNode lastParam = functionNode.getParameter(numParams - 1);
                if (lastParam.isRestParameter()) {
                    this.throwNotImplementedYet("es6.rest.param", lastParam);
                }
            }
            for (final IdentNode param : functionNode.getParameters()) {
                if (param.isDestructuredParameter()) {
                    this.throwNotImplementedYet("es6.destructuring", functionNode);
                }
            }
        }
        return super.enterFunctionNode(functionNode);
    }
    
    @Override
    public Node leaveFunctionNode(final FunctionNode functionNode) {
        this.log.info("END FunctionNode: ", functionNode.getName());
        return functionNode;
    }
    
    @Override
    public Node leaveIfNode(final IfNode ifNode) {
        return this.addStatement(ifNode);
    }
    
    @Override
    public Node leaveIN(final BinaryNode binaryNode) {
        return new RuntimeNode(binaryNode);
    }
    
    @Override
    public Node leaveINSTANCEOF(final BinaryNode binaryNode) {
        return new RuntimeNode(binaryNode);
    }
    
    @Override
    public Node leaveLabelNode(final LabelNode labelNode) {
        return this.addStatement(labelNode);
    }
    
    @Override
    public Node leaveReturnNode(final ReturnNode returnNode) {
        this.addStatement(returnNode);
        return returnNode;
    }
    
    @Override
    public Node leaveCaseNode(final CaseNode caseNode) {
        final Node test = caseNode.getTest();
        if (test instanceof LiteralNode) {
            final LiteralNode<?> lit = (LiteralNode<?>)test;
            if (lit.isNumeric() && !(lit.getValue() instanceof Integer) && JSType.isRepresentableAsInt(lit.getNumber())) {
                return caseNode.setTest((Expression)LiteralNode.newInstance(lit, lit.getInt32()).accept(this));
            }
        }
        return caseNode;
    }
    
    @Override
    public Node leaveSwitchNode(final SwitchNode switchNode) {
        if (!switchNode.isUniqueInteger()) {
            this.addStatementEnclosedInBlock(switchNode);
        }
        else {
            this.addStatement(switchNode);
        }
        return switchNode;
    }
    
    @Override
    public Node leaveThrowNode(final ThrowNode throwNode) {
        return this.addStatement(throwNode);
    }
    
    private static <T extends Node> T ensureUniqueNamesIn(final T node) {
        return (T)node.accept(new SimpleNodeVisitor() {
            @Override
            public Node leaveFunctionNode(final FunctionNode functionNode) {
                final String name = functionNode.getName();
                return functionNode.setName(this.lc, this.lc.getCurrentFunction().uniqueName(name));
            }
            
            public Node leaveDefault(final Node labelledNode) {
                return labelledNode.ensureUniqueLabels(this.lc);
            }
        });
    }
    
    private static Block createFinallyBlock(final Block finallyBody) {
        final List<Statement> newStatements = new ArrayList<Statement>();
        for (final Statement statement : finallyBody.getStatements()) {
            newStatements.add(statement);
            if (statement.hasTerminalFlags()) {
                break;
            }
        }
        return finallyBody.setStatements(null, newStatements);
    }
    
    private Block catchAllBlock(final TryNode tryNode) {
        final int lineNumber = tryNode.getLineNumber();
        final long token = tryNode.getToken();
        final int finish = tryNode.getFinish();
        final IdentNode exception = new IdentNode(token, finish, this.lc.getCurrentFunction().uniqueName(CompilerConstants.EXCEPTION_PREFIX.symbolName()));
        final Block catchBody = new Block(token, finish, new Statement[] { new ThrowNode(lineNumber, token, finish, new IdentNode(exception), true) });
        assert catchBody.isTerminal();
        final CatchNode catchAllNode = new CatchNode(lineNumber, token, finish, new IdentNode(exception), null, catchBody, true);
        final Block catchAllBlock = new Block(token, finish, new Statement[] { catchAllNode });
        return (Block)catchAllBlock.accept(this);
    }
    
    private IdentNode compilerConstant(final CompilerConstants cc) {
        final FunctionNode functionNode = this.lc.getCurrentFunction();
        return new IdentNode(functionNode.getToken(), functionNode.getFinish(), cc.symbolName());
    }
    
    private static boolean isTerminalFinally(final Block finallyBlock) {
        return finallyBlock.getLastStatement().hasTerminalFlags();
    }
    
    private TryNode spliceFinally(final TryNode tryNode, final ThrowNode rethrow, final Block finallyBody) {
        assert tryNode.getFinallyBody() == null;
        final Block finallyBlock = createFinallyBlock(finallyBody);
        final ArrayList<Block> inlinedFinallies = new ArrayList<Block>();
        final FunctionNode fn = this.lc.getCurrentFunction();
        final TryNode newTryNode = (TryNode)tryNode.accept();
        this.addStatement(inlinedFinallies.isEmpty() ? newTryNode : newTryNode.setInlinedFinallies(this.lc, inlinedFinallies));
        this.addStatement(new BlockStatement(finallyBlock));
        return newTryNode;
    }
    
    private static JumpToInlinedFinally createJumpToInlinedFinally(final FunctionNode fn, final List<Block> inlinedFinallies, final Block finallyBlock) {
        final String labelName = fn.uniqueName(":finally");
        final long token = finallyBlock.getToken();
        final int finish = finallyBlock.getFinish();
        inlinedFinallies.add(new Block(token, finish, new Statement[] { new LabelNode(finallyBlock.getFirstStatementLineNumber(), token, finish, labelName, finallyBlock) }));
        return new JumpToInlinedFinally(labelName);
    }
    
    private static Block prependFinally(final Block finallyBlock, final Statement statement) {
        final Block inlinedFinally = ensureUniqueNamesIn(finallyBlock);
        if (isTerminalFinally(finallyBlock)) {
            return inlinedFinally;
        }
        final List<Statement> stmts = inlinedFinally.getStatements();
        final List<Statement> newStmts = new ArrayList<Statement>(stmts.size() + 1);
        newStmts.addAll(stmts);
        newStmts.add(statement);
        return new Block(inlinedFinally.getToken(), statement.getFinish(), newStmts);
    }
    
    @Override
    public Node leaveTryNode(final TryNode tryNode) {
        final Block finallyBody = tryNode.getFinallyBody();
        TryNode newTryNode = tryNode.setFinallyBody(this.lc, null);
        if (finallyBody == null || finallyBody.getStatementCount() == 0) {
            final List<CatchNode> catches = newTryNode.getCatches();
            if (catches == null || catches.isEmpty()) {
                return this.addStatement(new BlockStatement(tryNode.getBody()));
            }
            return this.addStatement(this.ensureUnconditionalCatch(newTryNode));
        }
        else {
            final Block catchAll = this.catchAllBlock(tryNode);
            final List<ThrowNode> rethrows = new ArrayList<ThrowNode>(1);
            catchAll.accept(new SimpleNodeVisitor() {
                @Override
                public boolean enterThrowNode(final ThrowNode throwNode) {
                    rethrows.add(throwNode);
                    return true;
                }
            });
            assert rethrows.size() == 1;
            if (!tryNode.getCatchBlocks().isEmpty()) {
                final Block outerBody = new Block(newTryNode.getToken(), newTryNode.getFinish(), new Statement[] { this.ensureUnconditionalCatch(newTryNode) });
                newTryNode = newTryNode.setBody(this.lc, outerBody).setCatchBlocks(this.lc, null);
            }
            newTryNode = newTryNode.setCatchBlocks(this.lc, Arrays.asList(catchAll));
            return (TryNode)this.lc.replace(tryNode, this.spliceFinally(newTryNode, rethrows.get(0), finallyBody));
        }
    }
    
    private TryNode ensureUnconditionalCatch(final TryNode tryNode) {
        final List<CatchNode> catches = tryNode.getCatches();
        if (catches == null || catches.isEmpty() || catches.get(catches.size() - 1).getExceptionCondition() == null) {
            return tryNode;
        }
        final List<Block> newCatchBlocks = new ArrayList<Block>(tryNode.getCatchBlocks());
        newCatchBlocks.add(this.catchAllBlock(tryNode));
        return tryNode.setCatchBlocks(this.lc, newCatchBlocks);
    }
    
    @Override
    public boolean enterUnaryNode(final UnaryNode unaryNode) {
        if (this.es6) {
            if (unaryNode.isTokenType(TokenType.YIELD) || unaryNode.isTokenType(TokenType.YIELD_STAR)) {
                this.throwNotImplementedYet("es6.yield", unaryNode);
            }
            else if (unaryNode.isTokenType(TokenType.SPREAD_ARGUMENT) || unaryNode.isTokenType(TokenType.SPREAD_ARRAY)) {
                this.throwNotImplementedYet("es6.spread", unaryNode);
            }
        }
        return super.enterUnaryNode(unaryNode);
    }
    
    @Override
    public boolean enterASSIGN(final BinaryNode binaryNode) {
        if (this.es6 && (binaryNode.lhs() instanceof ObjectNode || binaryNode.lhs() instanceof LiteralNode.ArrayLiteralNode)) {
            this.throwNotImplementedYet("es6.destructuring", binaryNode);
        }
        return super.enterASSIGN(binaryNode);
    }
    
    @Override
    public Node leaveVarNode(final VarNode varNode) {
        this.addStatement(varNode);
        if (varNode.getFlag(4) && this.lc.getCurrentFunction().isProgram() && ((FunctionNode)varNode.getInit()).isAnonymous()) {
            new ExpressionStatement(varNode.getLineNumber(), varNode.getToken(), varNode.getFinish(), new IdentNode(varNode.getName())).accept(this);
        }
        return varNode;
    }
    
    @Override
    public Node leaveWhileNode(final WhileNode whileNode) {
        final Expression test = whileNode.getTest();
        final Block body = whileNode.getBody();
        if (Expression.isAlwaysTrue(test)) {
            final ForNode forNode = (ForNode)new ForNode(whileNode.getLineNumber(), whileNode.getToken(), whileNode.getFinish(), body, 0).accept();
            this.lc.replace(whileNode, forNode);
            return forNode;
        }
        return this.addStatement(this.checkEscape(whileNode));
    }
    
    @Override
    public Node leaveWithNode(final WithNode withNode) {
        return this.addStatement(withNode);
    }
    
    @Override
    public boolean enterClassNode(final ClassNode classNode) {
        this.throwNotImplementedYet("es6.class", classNode);
        return super.enterClassNode(classNode);
    }
    
    private static Expression markerFunction(final Expression function) {
        if (function instanceof IdentNode) {
            return ((IdentNode)function).setIsFunction();
        }
        if (function instanceof BaseNode) {
            return ((BaseNode)function).setIsFunction();
        }
        return function;
    }
    
    private String evalLocation(final IdentNode node) {
        final Source source = this.lc.getCurrentFunction().getSource();
        final int pos = node.position();
        return source.getName() + '#' + source.getLine(pos) + ':' + source.getColumn(pos) + "<eval>";
    }
    
    private CallNode checkEval(final CallNode callNode) {
        if (callNode.getFunction() instanceof IdentNode) {
            final List<Expression> args = callNode.getArgs();
            final IdentNode callee = (IdentNode)callNode.getFunction();
            if (args.size() >= 1 && CompilerConstants.EVAL.symbolName().equals(callee.getName())) {
                final List<Expression> evalArgs = new ArrayList<Expression>(args.size());
                for (final Expression arg : args) {
                    evalArgs.add((Expression)ensureUniqueNamesIn(arg).accept(this));
                }
                return callNode.setEvalArgs(new CallNode.EvalArgs(evalArgs, this.evalLocation(callee)));
            }
        }
        return callNode;
    }
    
    private static boolean controlFlowEscapes(final LexicalContext lex, final Block loopBody) {
        final List<Node> escapes = new ArrayList<Node>();
        loopBody.accept(new SimpleNodeVisitor() {
            @Override
            public Node leaveBreakNode(final BreakNode node) {
                escapes.add(node);
                return node;
            }
            
            @Override
            public Node leaveContinueNode(final ContinueNode node) {
                if (lex.contains(node.getTarget(lex))) {
                    escapes.add(node);
                }
                return node;
            }
        });
        return !escapes.isEmpty();
    }
    
    private <T extends LoopNode> T checkEscape(final T loopNode) {
        final boolean escapes = controlFlowEscapes(this.lc, loopNode.getBody());
        if (escapes) {
            return (T)loopNode.setBody(this.lc, loopNode.getBody().setIsTerminal(this.lc, false)).setControlFlowEscapes(this.lc, escapes);
        }
        return loopNode;
    }
    
    private Node addStatement(final Statement statement) {
        ((BlockLexicalContext)this.lc).appendStatement(statement);
        return statement;
    }
    
    private void addStatementEnclosedInBlock(final Statement stmt) {
        BlockStatement b = BlockStatement.createReplacement(stmt, Collections.singletonList(stmt));
        if (stmt.isTerminal()) {
            b = b.setBlock(b.getBlock().setIsTerminal(null, true));
        }
        this.addStatement(b);
    }
    
    private static boolean isInternalExpression(final Expression expression) {
        if (!(expression instanceof IdentNode)) {
            return false;
        }
        final Symbol symbol = ((IdentNode)expression).getSymbol();
        return symbol != null && symbol.isInternal();
    }
    
    private static boolean isEvalResultAssignment(final Node expression) {
        final Node e = expression;
        if (e instanceof BinaryNode) {
            final Node lhs = ((BinaryNode)e).lhs();
            if (lhs instanceof IdentNode) {
                return ((IdentNode)lhs).getName().equals(CompilerConstants.RETURN.symbolName());
            }
        }
        return false;
    }
    
    private void throwNotImplementedYet(final String msgId, final Node node) {
        final long token = node.getToken();
        final int line = this.source.getLine(node.getStart());
        final int column = this.source.getColumn(node.getStart());
        final String message = ECMAErrors.getMessage("unimplemented." + msgId, new String[0]);
        final String formatted = ErrorManager.format(message, this.source, line, column, token);
        throw new RuntimeException(formatted);
    }
    
    static {
        SAFE_PROPERTY_NAME = Pattern.compile("[a-zA-Z_$][\\w$]*");
    }
}
