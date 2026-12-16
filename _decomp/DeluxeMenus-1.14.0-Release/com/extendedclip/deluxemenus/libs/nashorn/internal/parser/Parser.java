// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.parser;

import java.io.Serializable;
import java.util.Objects;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Module;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.TemplateLiteral;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.RuntimeNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.debug.PrintVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.debug.ASTWriter;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.TernaryNode;
import java.util.HashSet;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSErrorType;
import java.util.Collection;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BaseNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker.NameCodec;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ExpressionList;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.DebuggerNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.TryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CatchNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ThrowNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LabelNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.SwitchNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CaseNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.WithNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ReturnNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BreakNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ContinueNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.WhileNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ForNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IfNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.EmptyNode;
import java.util.function.Consumer;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BlockStatement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.PropertyKey;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.CallNode;
import java.util.Map;
import java.util.HashMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.PropertyNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.VarNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ClassNode;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ErrorNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ExpressionStatement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.UnaryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LexicalContext;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LiteralNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.ObjectNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.JoinPredecessorExpression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BinaryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IndexNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.AccessNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ParserException;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Block;
import java.util.ArrayList;
import java.util.Collections;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IdentNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Timing;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.CompilerConstants;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import java.util.ArrayDeque;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ErrorManager;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Source;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.RecompilableScriptFunctionData;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging.DebugLogger;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.Namespace;
import java.util.Deque;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptEnvironment;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging.Logger;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging.Loggable;

@Logger(name = "parser")
public class Parser extends AbstractParser implements Loggable
{
    private static final String ARGUMENTS_NAME;
    private static final String CONSTRUCTOR_NAME = "constructor";
    private static final String GET_NAME = "get";
    private static final String SET_NAME = "set";
    private final ScriptEnvironment env;
    private final boolean scripting;
    private List<Statement> functionDeclarations;
    private final ParserContext lc;
    private final Deque<Object> defaultNames;
    private final Namespace namespace;
    private final DebugLogger log;
    protected final Lexer.LineInfoReceiver lineInfoReceiver;
    private RecompilableScriptFunctionData reparsedFunction;
    
    public Parser(final ScriptEnvironment env, final Source source, final ErrorManager errors) {
        this(env, source, errors, env._strict, null);
    }
    
    public Parser(final ScriptEnvironment env, final Source source, final ErrorManager errors, final boolean strict, final DebugLogger log) {
        this(env, source, errors, strict, 0, log);
    }
    
    public Parser(final ScriptEnvironment env, final Source source, final ErrorManager errors, final boolean strict, final int lineOffset, final DebugLogger log) {
        super(source, errors, strict, lineOffset);
        this.lc = new ParserContext();
        this.defaultNames = new ArrayDeque<Object>();
        this.env = env;
        this.namespace = new Namespace(env.getNamespace());
        this.scripting = env._scripting;
        if (this.scripting) {
            this.lineInfoReceiver = ((receiverLine, receiverLinePosition) -> {
                this.line = receiverLine;
                this.linePosition = receiverLinePosition;
                return;
            });
        }
        else {
            this.lineInfoReceiver = null;
        }
        this.log = ((log == null) ? DebugLogger.DISABLED_LOGGER : log);
    }
    
    @Override
    public DebugLogger getLogger() {
        return this.log;
    }
    
    @Override
    public DebugLogger initLogger(final Context context) {
        return context.getLogger(this.getClass());
    }
    
    public void setFunctionName(final String name) {
        this.defaultNames.push(this.createIdentNode(0L, 0, name));
    }
    
    public void setReparsedFunction(final RecompilableScriptFunctionData reparsedFunction) {
        this.reparsedFunction = reparsedFunction;
    }
    
    public FunctionNode parse() {
        return this.parse(CompilerConstants.PROGRAM.symbolName(), 0, this.source.getLength(), 0);
    }
    
    private void scanFirstToken() {
        this.k = -1;
        this.next();
    }
    
    public FunctionNode parse(final String scriptName, final int startPos, final int len, final int reparseFlags) {
        final boolean isTimingEnabled = this.env.isTimingEnabled();
        final long t0 = isTimingEnabled ? System.nanoTime() : 0L;
        this.log.info(this, " begin for '", scriptName, "'");
        try {
            this.stream = new TokenStream();
            this.lexer = new Lexer(this.source, startPos, len, this.stream, this.scripting && !this.env._no_syntax_extensions, this.isES6(), this.reparsedFunction != null);
            final Lexer lexer = this.lexer;
            final Lexer lexer2 = this.lexer;
            final int n = this.lineOffset + 1;
            lexer2.pendingLine = n;
            lexer.line = n;
            this.line = this.lineOffset;
            this.scanFirstToken();
            return this.program(scriptName, reparseFlags);
        }
        catch (final Exception e) {
            this.handleParseException(e);
            return null;
        }
        finally {
            final String end = this + " end '" + scriptName;
            if (isTimingEnabled) {
                this.env._timing.accumulateTime(this.toString(), System.nanoTime() - t0);
                this.log.info(end, "' in ", Timing.toMillisPrint(System.nanoTime() - t0), " ms");
            }
            else {
                this.log.info(end);
            }
        }
    }
    
    public FunctionNode parseModule(final String moduleName, final int startPos, final int len) {
        try {
            this.stream = new TokenStream();
            this.lexer = new Lexer(this.source, startPos, len, this.stream, this.scripting && !this.env._no_syntax_extensions, this.isES6(), this.reparsedFunction != null);
            final Lexer lexer = this.lexer;
            final Lexer lexer2 = this.lexer;
            final int n = this.lineOffset + 1;
            lexer2.pendingLine = n;
            lexer.line = n;
            this.line = this.lineOffset;
            this.scanFirstToken();
            return this.module(moduleName);
        }
        catch (final Exception e) {
            this.handleParseException(e);
            return null;
        }
    }
    
    public FunctionNode parseModule(final String moduleName) {
        return this.parseModule(moduleName, 0, this.source.getLength());
    }
    
    public void parseFormalParameterList() {
        try {
            this.stream = new TokenStream();
            this.lexer = new Lexer(this.source, this.stream, this.scripting && !this.env._no_syntax_extensions, this.isES6());
            this.scanFirstToken();
            this.formalParameterList(TokenType.EOF, false);
        }
        catch (final Exception e) {
            this.handleParseException(e);
        }
    }
    
    public void parseFunctionBody() {
        try {
            this.stream = new TokenStream();
            this.lexer = new Lexer(this.source, this.stream, this.scripting && !this.env._no_syntax_extensions, this.isES6());
            final int functionLine = this.line;
            this.scanFirstToken();
            final long functionToken = Token.toDesc(TokenType.FUNCTION, 0, this.source.getLength());
            final IdentNode ident = new IdentNode(functionToken, Token.descPosition(functionToken), CompilerConstants.PROGRAM.symbolName());
            final ParserContextFunctionNode function = this.createParserContextFunctionNode(ident, functionToken, FunctionNode.Kind.NORMAL, functionLine, Collections.emptyList());
            this.lc.push(function);
            final ParserContextBlockNode body = this.newBlock();
            this.functionDeclarations = new ArrayList<Statement>();
            this.sourceElements(0);
            this.addFunctionDeclarations(function);
            this.functionDeclarations = null;
            this.restoreBlock(body);
            body.setFlag(1);
            final Block functionBody = new Block(functionToken, this.source.getLength() - 1, body.getFlags() | 0x10, body.getStatements());
            this.lc.pop(function);
            this.expect(TokenType.EOF);
            final FunctionNode functionNode = this.createFunctionNode(function, functionToken, ident, Collections.emptyList(), FunctionNode.Kind.NORMAL, functionLine, functionBody);
            this.printAST(functionNode);
        }
        catch (final Exception e) {
            this.handleParseException(e);
        }
    }
    
    private void handleParseException(final Exception e) {
        String message = e.getMessage();
        if (message == null) {
            message = e.toString();
        }
        if (e instanceof ParserException) {
            this.errors.error((ParserException)e);
        }
        else {
            this.errors.error(message);
        }
        if (this.env._dump_on_error) {
            e.printStackTrace(this.env.getErr());
        }
    }
    
    private void recover(final Exception e) {
        if (e != null) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            if (e instanceof ParserException) {
                this.errors.error((ParserException)e);
            }
            else {
                this.errors.error(message);
            }
            if (this.env._dump_on_error) {
                e.printStackTrace(this.env.getErr());
            }
        }
    Label_0127:
        while (true) {
            switch (this.type) {
                case EOF: {
                    break Label_0127;
                }
                case EOL:
                case SEMICOLON:
                case RBRACE: {
                    this.next();
                    break Label_0127;
                }
                default: {
                    this.nextOrEOL();
                    continue;
                }
            }
        }
    }
    
    private ParserContextBlockNode newBlock() {
        return this.lc.push(new ParserContextBlockNode(this.token));
    }
    
    private ParserContextFunctionNode createParserContextFunctionNode(final IdentNode ident, final long functionToken, final FunctionNode.Kind kind, final int functionLine, final List<IdentNode> parameters) {
        final StringBuilder sb = new StringBuilder();
        final ParserContextFunctionNode parentFunction = this.lc.getCurrentFunction();
        if (parentFunction != null && !parentFunction.isProgram()) {
            sb.append(parentFunction.getName()).append(CompilerConstants.NESTED_FUNCTION_SEPARATOR.symbolName());
        }
        assert ident.getName() != null;
        sb.append(ident.getName());
        final String name = this.namespace.uniqueName(sb.toString());
        assert !(!name.equals(CompilerConstants.PROGRAM.symbolName())) : "name = " + name;
        int flags = 0;
        if (this.isStrictMode) {
            flags |= 0x4;
        }
        if (parentFunction == null) {
            flags |= 0x2000;
        }
        final ParserContextFunctionNode functionNode = new ParserContextFunctionNode(functionToken, ident, name, this.namespace, functionLine, kind, parameters);
        functionNode.setFlag(flags);
        return functionNode;
    }
    
    private FunctionNode createFunctionNode(final ParserContextFunctionNode function, final long startToken, final IdentNode ident, final List<IdentNode> parameters, final FunctionNode.Kind kind, final int functionLine, final Block body) {
        final FunctionNode functionNode = new FunctionNode(this.source, functionLine, body.getToken(), Token.descPosition(body.getToken()), startToken, function.getLastToken(), this.namespace, ident, function.getName(), parameters, function.getParameterExpressions(), kind, function.getFlags(), body, function.getEndParserState(), function.getModule(), function.getDebugFlags());
        this.printAST(functionNode);
        return functionNode;
    }
    
    private void restoreBlock(final ParserContextBlockNode block) {
        this.lc.pop(block);
    }
    
    private Block getBlock(final boolean needsBraces) {
        final long blockToken = this.token;
        final ParserContextBlockNode newBlock = this.newBlock();
        try {
            if (needsBraces) {
                this.expect(TokenType.LBRACE);
            }
            this.statementList();
        }
        finally {
            this.restoreBlock(newBlock);
        }
        if (needsBraces) {
            this.expect(TokenType.RBRACE);
        }
        final int flags = newBlock.getFlags() | (needsBraces ? 0 : 16);
        return new Block(blockToken, this.finish, flags, newBlock.getStatements());
    }
    
    private Block getStatement() {
        return this.getStatement(false);
    }
    
    private Block getStatement(final boolean labelledStatement) {
        if (this.type == TokenType.LBRACE) {
            return this.getBlock(true);
        }
        final ParserContextBlockNode newBlock = this.newBlock();
        try {
            this.statement(false, 0, true, labelledStatement);
        }
        finally {
            this.restoreBlock(newBlock);
        }
        return new Block(newBlock.getToken(), this.finish, newBlock.getFlags() | 0x10, newBlock.getStatements());
    }
    
    private void detectSpecialFunction(final IdentNode ident) {
        final String name = ident.getName();
        if (CompilerConstants.EVAL.symbolName().equals(name)) {
            markEval(this.lc);
        }
        else if (TokenType.SUPER.getName().equals(name)) {
            assert ident.isDirectSuper();
            markSuperCall(this.lc);
        }
    }
    
    private void detectSpecialProperty(final IdentNode ident) {
        if (isArguments(ident)) {
            this.getCurrentNonArrowFunction().setFlag(8);
        }
    }
    
    private boolean useBlockScope() {
        return this.isES6();
    }
    
    private boolean isES6() {
        return this.env._es6;
    }
    
    private static boolean isArguments(final String name) {
        return Parser.ARGUMENTS_NAME.equals(name);
    }
    
    static boolean isArguments(final IdentNode ident) {
        return isArguments(ident.getName());
    }
    
    private static boolean checkIdentLValue(final IdentNode ident) {
        return ident.tokenType().getKind() != TokenKind.KEYWORD;
    }
    
    private Expression verifyAssignment(final long op, final Expression lhs, final Expression rhs) {
        final TokenType opType = Token.descType(op);
        switch (opType) {
            case ASSIGN:
            case ASSIGN_ADD:
            case ASSIGN_BIT_AND:
            case ASSIGN_BIT_OR:
            case ASSIGN_BIT_XOR:
            case ASSIGN_DIV:
            case ASSIGN_MOD:
            case ASSIGN_MUL:
            case ASSIGN_SAR:
            case ASSIGN_SHL:
            case ASSIGN_SHR:
            case ASSIGN_SUB: {
                if (lhs instanceof IdentNode) {
                    if (!checkIdentLValue((IdentNode)lhs)) {
                        return this.referenceError(lhs, rhs, false);
                    }
                    this.verifyIdent((IdentNode)lhs, "assignment");
                    break;
                }
                else {
                    if (lhs instanceof AccessNode) {
                        break;
                    }
                    if (lhs instanceof IndexNode) {
                        break;
                    }
                    if (opType == TokenType.ASSIGN && this.isDestructuringLhs(lhs)) {
                        this.verifyDestructuringAssignmentPattern(lhs, "assignment");
                        break;
                    }
                    return this.referenceError(lhs, rhs, this.env._early_lvalue_error);
                }
                break;
            }
        }
        if (BinaryNode.isLogical(opType)) {
            return new BinaryNode(op, new JoinPredecessorExpression(lhs), new JoinPredecessorExpression(rhs));
        }
        return new BinaryNode(op, lhs, rhs);
    }
    
    private boolean isDestructuringLhs(final Expression lhs) {
        return (lhs instanceof ObjectNode || lhs instanceof LiteralNode.ArrayLiteralNode) && this.isES6();
    }
    
    private void verifyDestructuringAssignmentPattern(final Expression pattern, final String contextString) {
        assert pattern instanceof ObjectNode || pattern instanceof LiteralNode.ArrayLiteralNode;
        pattern.accept(new VerifyDestructuringPatternNodeVisitor(new LexicalContext()) {
            @Override
            protected void verifySpreadElement(final Expression lvalue) {
                if (!Parser.this.checkValidLValue(lvalue, contextString)) {
                    throw Parser.this.error(AbstractParser.message("invalid.lvalue", new String[0]), lvalue.getToken());
                }
            }
            
            @Override
            public boolean enterIdentNode(final IdentNode identNode) {
                Parser.this.verifyIdent(identNode, contextString);
                if (!Parser.checkIdentLValue(identNode)) {
                    Parser.this.referenceError(identNode, null, true);
                    return false;
                }
                return false;
            }
            
            @Override
            public boolean enterAccessNode(final AccessNode accessNode) {
                return false;
            }
            
            @Override
            public boolean enterIndexNode(final IndexNode indexNode) {
                return false;
            }
            
            @Override
            protected boolean enterDefault(final Node node) {
                throw Parser.this.error(String.format("unexpected node in AssignmentPattern: %s", node));
            }
        });
    }
    
    private static UnaryNode incDecExpression(final long firstToken, final TokenType tokenType, final Expression expression, final boolean isPostfix) {
        if (isPostfix) {
            return new UnaryNode(Token.recast(firstToken, (tokenType == TokenType.DECPREFIX) ? TokenType.DECPOSTFIX : TokenType.INCPOSTFIX), expression.getStart(), Token.descPosition(firstToken) + Token.descLength(firstToken), expression);
        }
        return new UnaryNode(firstToken, expression);
    }
    
    private FunctionNode program(final String scriptName, final int reparseFlags) {
        final long functionToken = Token.toDesc(TokenType.FUNCTION, Token.descPosition(Token.withDelimiter(this.token)), this.source.getLength());
        final int functionLine = this.line;
        final IdentNode ident = new IdentNode(functionToken, Token.descPosition(functionToken), scriptName);
        final ParserContextFunctionNode script = this.createParserContextFunctionNode(ident, functionToken, FunctionNode.Kind.SCRIPT, functionLine, Collections.emptyList());
        this.lc.push(script);
        final ParserContextBlockNode body = this.newBlock();
        this.functionDeclarations = new ArrayList<Statement>();
        this.sourceElements(reparseFlags);
        this.addFunctionDeclarations(script);
        this.functionDeclarations = null;
        this.restoreBlock(body);
        body.setFlag(1);
        final Block programBody = new Block(functionToken, this.finish, body.getFlags() | 0x10 | 0x20, body.getStatements());
        this.lc.pop(script);
        script.setLastToken(this.token);
        this.expect(TokenType.EOF);
        return this.createFunctionNode(script, functionToken, ident, Collections.emptyList(), FunctionNode.Kind.SCRIPT, functionLine, programBody);
    }
    
    private String getDirective(final Node stmt) {
        if (stmt instanceof ExpressionStatement) {
            final Node expr = ((ExpressionStatement)stmt).getExpression();
            if (expr instanceof LiteralNode) {
                final LiteralNode<?> lit = (LiteralNode<?>)expr;
                final long litToken = lit.getToken();
                final TokenType tt = Token.descType(litToken);
                if (tt == TokenType.STRING || tt == TokenType.ESCSTRING) {
                    return this.source.getString(lit.getStart(), Token.descLength(litToken));
                }
            }
        }
        return null;
    }
    
    private void sourceElements(final int reparseFlags) {
        List<Node> directiveStmts = null;
        boolean checkDirective = true;
        int functionFlags = reparseFlags;
        final boolean oldStrictMode = this.isStrictMode;
        try {
            while (this.type != TokenType.EOF && this.type != TokenType.RBRACE) {
                try {
                    this.statement(true, functionFlags, false, false);
                    functionFlags = 0;
                    if (checkDirective) {
                        final Statement lastStatement = this.lc.getLastStatement();
                        final String directive = this.getDirective(lastStatement);
                        checkDirective = (directive != null);
                        if (checkDirective) {
                            if (!oldStrictMode) {
                                if (directiveStmts == null) {
                                    directiveStmts = new ArrayList<Node>();
                                }
                                directiveStmts.add(lastStatement);
                            }
                            if ("use strict".equals(directive)) {
                                this.isStrictMode = true;
                                final ParserContextFunctionNode function = this.lc.getCurrentFunction();
                                function.setFlag(4);
                                if (!oldStrictMode) {
                                    for (final Node statement : directiveStmts) {
                                        this.getValue(statement.getToken());
                                    }
                                    this.verifyIdent(function.getIdent(), "function name");
                                    for (final IdentNode param : function.getParameters()) {
                                        this.verifyIdent(param, "function parameter");
                                    }
                                }
                            }
                            else if (Context.DEBUG) {
                                final int debugFlag = FunctionNode.getDirectiveFlag(directive);
                                if (debugFlag != 0) {
                                    final ParserContextFunctionNode function2 = this.lc.getCurrentFunction();
                                    function2.setDebugFlag(debugFlag);
                                }
                            }
                        }
                    }
                }
                catch (final Exception e) {
                    final int errorLine = this.line;
                    final long errorToken = this.token;
                    this.recover(e);
                    final ErrorNode errorExpr = new ErrorNode(errorToken, this.finish);
                    final ExpressionStatement expressionStatement = new ExpressionStatement(errorLine, errorToken, this.finish, errorExpr);
                    this.appendStatement(expressionStatement);
                }
                this.stream.commit(this.k);
            }
        }
        finally {
            this.isStrictMode = oldStrictMode;
        }
    }
    
    private void statement() {
        this.statement(false, 0, false, false);
    }
    
    private void statement(final boolean topLevel, final int reparseFlags, final boolean singleStatement, final boolean labelledStatement) {
        switch (this.type) {
            case LBRACE: {
                this.block();
                break;
            }
            case VAR: {
                this.variableStatement(this.type);
                break;
            }
            case SEMICOLON: {
                this.emptyStatement();
                break;
            }
            case IF: {
                this.ifStatement();
                break;
            }
            case FOR: {
                this.forStatement();
                break;
            }
            case WHILE: {
                this.whileStatement();
                break;
            }
            case DO: {
                this.doStatement();
                break;
            }
            case CONTINUE: {
                this.continueStatement();
                break;
            }
            case BREAK: {
                this.breakStatement();
                break;
            }
            case RETURN: {
                this.returnStatement();
                break;
            }
            case WITH: {
                this.withStatement();
                break;
            }
            case SWITCH: {
                this.switchStatement();
                break;
            }
            case THROW: {
                this.throwStatement();
                break;
            }
            case TRY: {
                this.tryStatement();
                break;
            }
            case DEBUGGER: {
                this.debuggerStatement();
                break;
            }
            case EOF:
            case RPAREN:
            case RBRACKET: {
                this.expect(TokenType.SEMICOLON);
                break;
            }
            case FUNCTION: {
                if (singleStatement && (!labelledStatement || this.isStrictMode)) {
                    throw this.error(AbstractParser.message("expected.stmt", "function declaration"), this.token);
                }
                this.functionExpression(true, topLevel || labelledStatement);
                return;
            }
            default: {
                if (this.useBlockScope() && ((this.type == TokenType.LET && this.lookaheadIsLetDeclaration(false)) || this.type == TokenType.CONST)) {
                    if (singleStatement) {
                        throw this.error(AbstractParser.message("expected.stmt", this.type.getName() + " declaration"), this.token);
                    }
                    this.variableStatement(this.type);
                    break;
                }
                else if (this.type == TokenType.CLASS && this.isES6()) {
                    if (singleStatement) {
                        throw this.error(AbstractParser.message("expected.stmt", "class declaration"), this.token);
                    }
                    this.classDeclaration(false);
                    break;
                }
                else {
                    if (this.env._const_as_var && this.type == TokenType.CONST) {
                        this.variableStatement(TokenType.VAR);
                        break;
                    }
                    if (this.type == TokenType.IDENT || this.isNonStrictModeIdent()) {
                        if (this.T(this.k + 1) == TokenType.COLON) {
                            this.labelStatement();
                            return;
                        }
                        if ((reparseFlags & 0x40) != 0x0) {
                            final String ident = (String)this.getValue();
                            final long propertyToken = this.token;
                            final int propertyLine = this.line;
                            if ("get".equals(ident)) {
                                this.next();
                                this.addPropertyFunctionStatement(this.propertyGetterFunction(propertyToken, propertyLine));
                                return;
                            }
                            if ("set".equals(ident)) {
                                this.next();
                                this.addPropertyFunctionStatement(this.propertySetterFunction(propertyToken, propertyLine));
                                return;
                            }
                        }
                    }
                    if ((reparseFlags & 0x80) != 0x0 && (this.type == TokenType.IDENT || this.type == TokenType.LBRACKET || this.isNonStrictModeIdent())) {
                        final String ident = (String)this.getValue();
                        final long propertyToken = this.token;
                        final int propertyLine = this.line;
                        final Expression propertyKey = this.propertyName();
                        final int flags = "constructor".equals(ident) ? 4194304 : 2097152;
                        this.addPropertyFunctionStatement(this.propertyMethodFunction(propertyKey, propertyToken, propertyLine, false, flags, false));
                        return;
                    }
                    this.expressionStatement();
                    break;
                }
                break;
            }
        }
    }
    
    private void addPropertyFunctionStatement(final PropertyFunction propertyFunction) {
        final FunctionNode fn = propertyFunction.functionNode;
        this.functionDeclarations.add(new ExpressionStatement(fn.getLineNumber(), fn.getToken(), this.finish, fn));
    }
    
    private ClassNode classDeclaration(final boolean isDefault) {
        final int classLineNumber = this.line;
        final ClassNode classExpression = this.classExpression(!isDefault);
        if (!isDefault) {
            final VarNode classVar = new VarNode(classLineNumber, classExpression.getToken(), classExpression.getIdent().getFinish(), classExpression.getIdent(), classExpression, 2);
            this.appendStatement(classVar);
        }
        return classExpression;
    }
    
    private ClassNode classExpression(final boolean isStatement) {
        assert this.type == TokenType.CLASS;
        final int classLineNumber = this.line;
        final long classToken = this.token;
        this.next();
        IdentNode className = null;
        if (isStatement || this.type == TokenType.IDENT) {
            className = this.getIdent();
        }
        return this.classTail(classLineNumber, classToken, className, isStatement);
    }
    
    private ClassNode classTail(final int classLineNumber, final long classToken, final IdentNode className, final boolean isStatement) {
        final boolean oldStrictMode = this.isStrictMode;
        this.isStrictMode = true;
        try {
            Expression classHeritage = null;
            if (this.type == TokenType.EXTENDS) {
                this.next();
                classHeritage = this.leftHandSideExpression();
            }
            this.expect(TokenType.LBRACE);
            PropertyNode constructor = null;
            final ArrayList<PropertyNode> classElements = new ArrayList<PropertyNode>();
            final Map<ClassElementKey, Integer> keyToIndexMap = new HashMap<ClassElementKey, Integer>();
            while (true) {
                if (this.type == TokenType.SEMICOLON) {
                    this.next();
                }
                else {
                    if (this.type == TokenType.RBRACE) {
                        final long lastToken = this.token;
                        this.expect(TokenType.RBRACE);
                        if (constructor == null) {
                            constructor = this.createDefaultClassConstructor(classLineNumber, classToken, lastToken, className, classHeritage != null);
                        }
                        classElements.trimToSize();
                        return new ClassNode(classLineNumber, classToken, this.finish, className, classHeritage, constructor, classElements, isStatement);
                    }
                    final long classElementToken = this.token;
                    boolean isStatic = false;
                    if (this.type == TokenType.STATIC) {
                        isStatic = true;
                        this.next();
                    }
                    boolean generator = false;
                    if (this.isES6() && this.type == TokenType.MUL) {
                        generator = true;
                        this.next();
                    }
                    final PropertyNode classElement = this.methodDefinition(isStatic, classHeritage != null, generator);
                    if (classElement.isComputed()) {
                        classElements.add(classElement);
                    }
                    else if (!classElement.isStatic() && "constructor".equals(classElement.getKeyName())) {
                        if (constructor != null) {
                            throw this.error(AbstractParser.message("multiple.constructors", new String[0]), classElementToken);
                        }
                        constructor = classElement;
                    }
                    else {
                        final ClassElementKey key = new ClassElementKey(classElement.isStatic(), classElement.getKeyName());
                        final Integer existing = keyToIndexMap.get(key);
                        if (existing == null) {
                            keyToIndexMap.put(key, classElements.size());
                            classElements.add(classElement);
                        }
                        else {
                            final PropertyNode existingProperty = classElements.get(existing);
                            final Expression value = classElement.getValue();
                            final FunctionNode getter = classElement.getGetter();
                            final FunctionNode setter = classElement.getSetter();
                            if (value != null || existingProperty.getValue() != null) {
                                keyToIndexMap.put(key, classElements.size());
                                classElements.add(classElement);
                            }
                            else if (getter != null) {
                                assert existingProperty.getSetter() != null;
                                classElements.set(existing, existingProperty.setGetter(getter));
                            }
                            else {
                                if (setter == null) {
                                    continue;
                                }
                                assert existingProperty.getSetter() != null;
                                classElements.set(existing, existingProperty.setSetter(setter));
                            }
                        }
                    }
                }
            }
        }
        finally {
            this.isStrictMode = oldStrictMode;
        }
    }
    
    private PropertyNode createDefaultClassConstructor(final int classLineNumber, final long classToken, final long lastToken, final IdentNode className, final boolean subclass) {
        final int ctorFinish = this.finish;
        final long identToken = Token.recast(classToken, TokenType.IDENT);
        List<Statement> statements;
        List<IdentNode> parameters;
        if (subclass) {
            final IdentNode superIdent = this.createIdentNode(identToken, ctorFinish, TokenType.SUPER.getName()).setIsDirectSuper();
            final IdentNode argsIdent = this.createIdentNode(identToken, ctorFinish, "args").setIsRestParameter();
            final Expression spreadArgs = new UnaryNode(Token.recast(classToken, TokenType.SPREAD_ARGUMENT), argsIdent);
            final CallNode superCall = new CallNode(classLineNumber, classToken, ctorFinish, superIdent, Collections.singletonList(spreadArgs), false);
            statements = (List<Statement>)Collections.singletonList(new ExpressionStatement(classLineNumber, classToken, ctorFinish, superCall));
            parameters = Collections.singletonList(argsIdent);
        }
        else {
            statements = Collections.emptyList();
            parameters = Collections.emptyList();
        }
        final Block body = new Block(classToken, ctorFinish, 32, statements);
        final IdentNode ctorName = (className != null) ? className : this.createIdentNode(identToken, ctorFinish, "constructor");
        final ParserContextFunctionNode function = this.createParserContextFunctionNode(ctorName, classToken, FunctionNode.Kind.NORMAL, classLineNumber, parameters);
        function.setLastToken(lastToken);
        function.setFlag(2097152);
        function.setFlag(4194304);
        if (subclass) {
            function.setFlag(8388608);
            function.setFlag(524288);
        }
        if (className == null) {
            function.setFlag(1);
        }
        return new PropertyNode(classToken, ctorFinish, ctorName, this.createFunctionNode(function, classToken, ctorName, parameters, FunctionNode.Kind.NORMAL, classLineNumber, body), null, null, false, false);
    }
    
    private PropertyNode methodDefinition(final boolean isStatic, final boolean subclass, final boolean generator) {
        final long methodToken = this.token;
        final int methodLine = this.line;
        final boolean computed = this.type == TokenType.LBRACKET;
        final boolean isIdent = this.type == TokenType.IDENT;
        final Expression propertyName = this.propertyName();
        int flags = 2097152;
        if (!computed) {
            final String name = ((PropertyKey)propertyName).getPropertyName();
            if (!generator && isIdent && this.type != TokenType.LPAREN && name.equals("get")) {
                final PropertyFunction methodDefinition = this.propertyGetterFunction(methodToken, methodLine, flags);
                this.verifyAllowedMethodName(methodDefinition.key, isStatic, methodDefinition.computed, false, true);
                return new PropertyNode(methodToken, this.finish, methodDefinition.key, null, methodDefinition.functionNode, null, isStatic, methodDefinition.computed);
            }
            if (!generator && isIdent && this.type != TokenType.LPAREN && name.equals("set")) {
                final PropertyFunction methodDefinition = this.propertySetterFunction(methodToken, methodLine, flags);
                this.verifyAllowedMethodName(methodDefinition.key, isStatic, methodDefinition.computed, false, true);
                return new PropertyNode(methodToken, this.finish, methodDefinition.key, null, null, methodDefinition.functionNode, isStatic, methodDefinition.computed);
            }
            if (!isStatic && !generator && name.equals("constructor")) {
                flags |= 0x400000;
                if (subclass) {
                    flags |= 0x800000;
                }
            }
            this.verifyAllowedMethodName(propertyName, isStatic, false, generator, false);
        }
        final PropertyFunction methodDefinition2 = this.propertyMethodFunction(propertyName, methodToken, methodLine, generator, flags, computed);
        return new PropertyNode(methodToken, this.finish, methodDefinition2.key, methodDefinition2.functionNode, null, null, isStatic, computed);
    }
    
    private void verifyAllowedMethodName(final Expression key, final boolean isStatic, final boolean computed, final boolean generator, final boolean accessor) {
        if (!computed) {
            if (!isStatic && generator && ((PropertyKey)key).getPropertyName().equals("constructor")) {
                throw this.error(AbstractParser.message("generator.constructor", new String[0]), key.getToken());
            }
            if (!isStatic && accessor && ((PropertyKey)key).getPropertyName().equals("constructor")) {
                throw this.error(AbstractParser.message("accessor.constructor", new String[0]), key.getToken());
            }
            if (isStatic && ((PropertyKey)key).getPropertyName().equals("prototype")) {
                throw this.error(AbstractParser.message("static.prototype.method", new String[0]), key.getToken());
            }
        }
    }
    
    private void block() {
        this.appendStatement(new BlockStatement(this.line, this.getBlock(true)));
    }
    
    private void statementList() {
    Label_0066:
        while (this.type != TokenType.EOF) {
            switch (this.type) {
                case RBRACE:
                case CASE:
                case DEFAULT: {
                    break Label_0066;
                }
                default: {
                    this.statement();
                    continue;
                }
            }
        }
    }
    
    private void verifyIdent(final IdentNode ident, final String contextString) {
        this.verifyStrictIdent(ident, contextString);
        this.checkEscapedKeyword(ident);
    }
    
    private void verifyStrictIdent(final IdentNode ident, final String contextString) {
        if (this.isStrictMode) {
            final String name = ident.getName();
            switch (name) {
                case "eval":
                case "arguments": {
                    throw this.error(AbstractParser.message("strict.name", ident.getName(), contextString), ident.getToken());
                }
                default: {
                    if (ident.isFutureStrictName()) {
                        throw this.error(AbstractParser.message("strict.name", ident.getName(), contextString), ident.getToken());
                    }
                    break;
                }
            }
        }
    }
    
    private void checkEscapedKeyword(final IdentNode ident) {
        if (this.isES6() && ident.containsEscapes()) {
            final TokenType tokenType = TokenLookup.lookupKeyword(ident.getName().toCharArray(), 0, ident.getName().length());
            if (tokenType != TokenType.IDENT && (tokenType.getKind() != TokenKind.FUTURESTRICT || this.isStrictMode)) {
                throw this.error(AbstractParser.message("keyword.escaped.character", new String[0]), ident.getToken());
            }
        }
    }
    
    private void variableStatement(final TokenType varType) {
        this.variableDeclarationList(varType, true, -1);
    }
    
    private ForVariableDeclarationListResult variableDeclarationList(final TokenType varType, final boolean isStatement, final int sourceOrder) {
        assert varType == TokenType.CONST;
        final int varLine = this.line;
        final long varToken = this.token;
        this.next();
        int varFlags = 0;
        if (varType == TokenType.LET) {
            varFlags |= 0x1;
        }
        else if (varType == TokenType.CONST) {
            varFlags |= 0x2;
        }
        final ForVariableDeclarationListResult forResult = isStatement ? null : new ForVariableDeclarationListResult();
        while (true) {
            if (this.type == TokenType.YIELD && this.inGeneratorFunction()) {
                this.expect(TokenType.IDENT);
            }
            final String contextString = "variable name";
            final Expression binding = this.bindingIdentifierOrPattern("variable name");
            final boolean isDestructuring = !(binding instanceof IdentNode);
            if (isDestructuring) {
                final int finalVarFlags = varFlags;
                this.verifyDestructuringBindingPattern(binding, identNode -> {
                    this.verifyIdent(identNode, "variable name");
                    if (!this.env._parse_only) {
                        final VarNode var2 = new VarNode(varLine, varToken, sourceOrder, identNode.getFinish(), identNode.setIsDeclaredHere(), null, finalVarFlags);
                        this.appendStatement(var2);
                    }
                    return;
                });
            }
            Expression init = null;
            if (this.type == TokenType.ASSIGN) {
                if (!isStatement) {
                    forResult.recordDeclarationWithInitializer(varToken);
                }
                this.next();
                if (!isDestructuring) {
                    this.defaultNames.push(binding);
                }
                try {
                    init = this.assignmentExpression(!isStatement);
                }
                finally {
                    if (!isDestructuring) {
                        this.defaultNames.pop();
                    }
                }
            }
            else if (isStatement) {
                if (isDestructuring) {
                    throw this.error(AbstractParser.message("missing.destructuring.assignment", new String[0]), this.token);
                }
                if (varType == TokenType.CONST) {
                    throw this.error(AbstractParser.message("missing.const.assignment", ((IdentNode)binding).getName()));
                }
            }
            if (!isDestructuring) {
                assert !isStatement;
                final IdentNode ident = (IdentNode)binding;
                if (!isStatement && ident.getName().equals("let")) {
                    throw this.error(AbstractParser.message("let.binding.for", new String[0]));
                }
                final IdentNode name = (varType == TokenType.LET || varType == TokenType.CONST) ? ident.setIsDeclaredHere() : ident;
                if (!isStatement) {
                    if (init == null && varType == TokenType.CONST) {
                        forResult.recordMissingAssignment(name);
                    }
                    forResult.addBinding(new IdentNode(name));
                }
                final VarNode var = new VarNode(varLine, varToken, sourceOrder, this.finish, name, init, varFlags);
                this.appendStatement(var);
            }
            else {
                assert !isStatement;
                if (init != null) {
                    final Expression assignment = this.verifyAssignment(Token.recast(varToken, TokenType.ASSIGN), binding, init);
                    if (isStatement) {
                        this.appendStatement(new ExpressionStatement(varLine, assignment.getToken(), this.finish, assignment, varType));
                    }
                    else {
                        forResult.addAssignment(assignment);
                        forResult.addBinding(assignment);
                    }
                }
                else if (!isStatement) {
                    forResult.recordMissingAssignment(binding);
                    forResult.addBinding(binding);
                }
            }
            if (this.type != TokenType.COMMARIGHT) {
                if (isStatement) {
                    this.endOfLine();
                }
                return forResult;
            }
            this.next();
        }
    }
    
    private boolean isBindingIdentifier() {
        return this.type == TokenType.IDENT || this.isNonStrictModeIdent();
    }
    
    private IdentNode bindingIdentifier(final String contextString) {
        final IdentNode name = this.getIdent();
        this.verifyIdent(name, contextString);
        return name;
    }
    
    private Expression bindingPattern() {
        if (this.type == TokenType.LBRACKET) {
            return this.arrayLiteral();
        }
        if (this.type == TokenType.LBRACE) {
            return this.objectLiteral();
        }
        throw this.error(AbstractParser.message("expected.binding", new String[0]));
    }
    
    private Expression bindingIdentifierOrPattern(final String contextString) {
        if (this.isBindingIdentifier() || !this.isES6()) {
            return this.bindingIdentifier(contextString);
        }
        return this.bindingPattern();
    }
    
    private void verifyDestructuringBindingPattern(final Expression pattern, final Consumer<IdentNode> identifierCallback) {
        assert (pattern instanceof BinaryNode && pattern.isTokenType(TokenType.ASSIGN)) || pattern instanceof LiteralNode.ArrayLiteralNode;
        pattern.accept(new VerifyDestructuringPatternNodeVisitor(new LexicalContext()) {
            @Override
            protected void verifySpreadElement(final Expression lvalue) {
                if (!(lvalue instanceof IdentNode)) {
                    if (!Parser.this.isDestructuringLhs(lvalue)) {
                        throw Parser.this.error("Expected a valid binding identifier", lvalue.getToken());
                    }
                    Parser.this.verifyDestructuringBindingPattern(lvalue, identifierCallback);
                }
            }
            
            @Override
            public boolean enterIdentNode(final IdentNode identNode) {
                identifierCallback.accept(identNode);
                return false;
            }
            
            @Override
            protected boolean enterDefault(final Node node) {
                throw Parser.this.error(String.format("unexpected node in BindingPattern: %s", node));
            }
        });
    }
    
    private void emptyStatement() {
        if (this.env._empty_statements) {
            this.appendStatement(new EmptyNode(this.line, this.token, Token.descPosition(this.token) + Token.descLength(this.token)));
        }
        this.next();
    }
    
    private void expressionStatement() {
        final int expressionLine = this.line;
        final long expressionToken = this.token;
        final Expression expression = this.expression();
        if (expression != null) {
            final ExpressionStatement expressionStatement = new ExpressionStatement(expressionLine, expressionToken, this.finish, expression);
            this.appendStatement(expressionStatement);
        }
        else {
            this.expect(null);
        }
        this.endOfLine();
    }
    
    private void ifStatement() {
        final int ifLine = this.line;
        final long ifToken = this.token;
        this.next();
        this.expect(TokenType.LPAREN);
        final Expression test = this.expression();
        this.expect(TokenType.RPAREN);
        final Block pass = this.getStatement();
        Block fail = null;
        if (this.type == TokenType.ELSE) {
            this.next();
            fail = this.getStatement();
        }
        this.appendStatement(new IfNode(ifLine, ifToken, (fail != null) ? fail.getFinish() : pass.getFinish(), test, pass, fail));
    }
    
    private void forStatement() {
        final long forToken = this.token;
        final int forLine = this.line;
        final int forStart = Token.descPosition(forToken);
        final ParserContextBlockNode outer = this.useBlockScope() ? this.newBlock() : null;
        final ParserContextLoopNode forNode = new ParserContextLoopNode();
        this.lc.push(forNode);
        Block body = null;
        Expression init = null;
        JoinPredecessorExpression test = null;
        JoinPredecessorExpression modify = null;
        ForVariableDeclarationListResult varDeclList = null;
        int flags = 0;
        boolean isForOf = false;
        try {
            this.next();
            if (!this.env._no_syntax_extensions && this.type == TokenType.IDENT && "each".equals(this.getValue())) {
                flags |= 0x2;
                this.next();
            }
            this.expect(TokenType.LPAREN);
            TokenType varType = null;
            switch (this.type) {
                case VAR: {
                    varDeclList = this.variableDeclarationList(varType = this.type, false, forStart);
                    break;
                }
                case SEMICOLON: {
                    break;
                }
                default: {
                    if (this.useBlockScope() && ((this.type == TokenType.LET && this.lookaheadIsLetDeclaration(true)) || this.type == TokenType.CONST)) {
                        flags |= 0x8;
                        varDeclList = this.variableDeclarationList(varType = this.type, false, forStart);
                        break;
                    }
                    if (this.env._const_as_var && this.type == TokenType.CONST) {
                        varDeclList = this.variableDeclarationList(varType = TokenType.VAR, false, forStart);
                        break;
                    }
                    init = this.expression(this.unaryExpression(), TokenType.COMMARIGHT.getPrecedence(), true);
                    break;
                }
            }
            switch (this.type) {
                case SEMICOLON: {
                    if (varDeclList != null) {
                        assert init == null;
                        init = varDeclList.init;
                        if (varDeclList.missingAssignment != null) {
                            if (varDeclList.missingAssignment instanceof IdentNode) {
                                throw this.error(AbstractParser.message("missing.const.assignment", ((IdentNode)varDeclList.missingAssignment).getName()));
                            }
                            throw this.error(AbstractParser.message("missing.destructuring.assignment", new String[0]), varDeclList.missingAssignment.getToken());
                        }
                    }
                    if ((flags & 0x2) != 0x0) {
                        throw this.error(AbstractParser.message("for.each.without.in", new String[0]), this.token);
                    }
                    this.expect(TokenType.SEMICOLON);
                    if (this.type != TokenType.SEMICOLON) {
                        test = this.joinPredecessorExpression();
                    }
                    this.expect(TokenType.SEMICOLON);
                    if (this.type != TokenType.RPAREN) {
                        modify = this.joinPredecessorExpression();
                        break;
                    }
                    break;
                }
                case IDENT: {
                    if (this.isES6() && "of".equals(this.getValue())) {
                        isForOf = true;
                    }
                    this.expect(TokenType.SEMICOLON);
                    break;
                }
                case IN: {
                    flags |= (isForOf ? 4 : 1);
                    test = new JoinPredecessorExpression();
                    if (varDeclList != null) {
                        if (varDeclList.secondBinding != null) {
                            throw this.error(AbstractParser.message("many.vars.in.for.in.loop", isForOf ? "of" : "in"), varDeclList.secondBinding.getToken());
                        }
                        if (varDeclList.declarationWithInitializerToken != 0L && (this.isStrictMode || this.type != TokenType.IN || varType != TokenType.VAR || varDeclList.init != null)) {
                            throw this.error(AbstractParser.message("for.in.loop.initializer", isForOf ? "of" : "in"), varDeclList.declarationWithInitializerToken);
                        }
                        init = varDeclList.firstBinding;
                        assert init instanceof IdentNode || this.isDestructuringLhs(init);
                    }
                    else {
                        assert init != null : "for..in/of init expression can not be null here";
                        if (!this.checkValidLValue(init, isForOf ? "for-of iterator" : "for-in iterator")) {
                            throw this.error(AbstractParser.message("not.lvalue.for.in.loop", isForOf ? "of" : "in"), init.getToken());
                        }
                    }
                    this.next();
                    modify = (isForOf ? new JoinPredecessorExpression(this.assignmentExpression(false)) : this.joinPredecessorExpression());
                    break;
                }
                default: {
                    this.expect(TokenType.SEMICOLON);
                    break;
                }
            }
            this.expect(TokenType.RPAREN);
            body = this.getStatement();
        }
        finally {
            this.lc.pop(forNode);
            for (final Statement var : forNode.getStatements()) {
                assert var instanceof VarNode;
                this.appendStatement(var);
            }
            if (body != null) {
                this.appendStatement(new ForNode(forLine, forToken, body.getFinish(), body, forNode.getFlags() | flags, init, test, modify));
            }
            if (outer != null) {
                this.restoreBlock(outer);
                if (body != null) {
                    final List<Statement> statements = new ArrayList<Statement>();
                    for (final Statement var2 : outer.getStatements()) {
                        if (var2 instanceof VarNode && !((VarNode)var2).isBlockScoped()) {
                            this.appendStatement(var2);
                        }
                        else {
                            statements.add(var2);
                        }
                    }
                    this.appendStatement(new BlockStatement(forLine, new Block(outer.getToken(), body.getFinish(), statements)));
                }
            }
        }
    }
    
    private boolean checkValidLValue(final Expression init, final String contextString) {
        if (init instanceof IdentNode) {
            if (!checkIdentLValue((IdentNode)init)) {
                return false;
            }
            this.verifyIdent((IdentNode)init, contextString);
            return true;
        }
        else {
            if (init instanceof AccessNode || init instanceof IndexNode) {
                return true;
            }
            if (this.isDestructuringLhs(init)) {
                this.verifyDestructuringAssignmentPattern(init, contextString);
                return true;
            }
            return false;
        }
    }
    
    private boolean lookaheadIsLetDeclaration(final boolean ofContextualKeyword) {
        assert this.type == TokenType.LET;
        int i = 1;
    Label_0135:
        while (true) {
            final TokenType t = this.T(this.k + i);
            switch (t) {
                case EOL:
                case COMMENT: {
                    ++i;
                    continue;
                }
                case IDENT: {
                    if (ofContextualKeyword && this.isES6() && "of".equals(this.getValue(this.getToken(this.k + i)))) {
                        return false;
                    }
                    break Label_0135;
                }
                case LBRACE:
                case LBRACKET: {
                    break Label_0135;
                }
                default: {
                    return !this.isStrictMode && t.getKind() == TokenKind.FUTURESTRICT;
                }
            }
        }
        return true;
    }
    
    private void whileStatement() {
        final long whileToken = this.token;
        final int whileLine = this.line;
        this.next();
        final ParserContextLoopNode whileNode = new ParserContextLoopNode();
        this.lc.push(whileNode);
        JoinPredecessorExpression test;
        Block body;
        try {
            this.expect(TokenType.LPAREN);
            test = this.joinPredecessorExpression();
            this.expect(TokenType.RPAREN);
            body = this.getStatement();
        }
        finally {
            this.lc.pop(whileNode);
        }
        this.appendStatement(new WhileNode(whileLine, whileToken, body.getFinish(), false, test, body));
    }
    
    private void doStatement() {
        final long doToken = this.token;
        this.next();
        final ParserContextLoopNode doWhileNode = new ParserContextLoopNode();
        this.lc.push(doWhileNode);
        Block body;
        int doLine;
        JoinPredecessorExpression test;
        try {
            body = this.getStatement();
            this.expect(TokenType.WHILE);
            this.expect(TokenType.LPAREN);
            doLine = this.line;
            test = this.joinPredecessorExpression();
            this.expect(TokenType.RPAREN);
            if (this.type == TokenType.SEMICOLON) {
                this.endOfLine();
            }
        }
        finally {
            this.lc.pop(doWhileNode);
        }
        this.appendStatement(new WhileNode(doLine, doToken, this.finish, true, test, body));
    }
    
    private void continueStatement() {
        final int continueLine = this.line;
        final long continueToken = this.token;
        this.nextOrEOL();
        ParserContextLabelNode labelNode = null;
        switch (this.type) {
            case EOF:
            case EOL:
            case SEMICOLON:
            case RBRACE: {
                break;
            }
            default: {
                final IdentNode ident = this.getIdent();
                labelNode = this.lc.findLabel(ident.getName());
                if (labelNode == null) {
                    throw this.error(AbstractParser.message("undefined.label", ident.getName()), ident.getToken());
                }
                break;
            }
        }
        final String labelName = (labelNode == null) ? null : labelNode.getLabelName();
        final ParserContextLoopNode targetNode = this.lc.getContinueTo(labelName);
        if (targetNode == null) {
            throw this.error(AbstractParser.message("illegal.continue.stmt", new String[0]), continueToken);
        }
        this.endOfLine();
        this.appendStatement(new ContinueNode(continueLine, continueToken, this.finish, labelName));
    }
    
    private void breakStatement() {
        final int breakLine = this.line;
        final long breakToken = this.token;
        this.nextOrEOL();
        ParserContextLabelNode labelNode = null;
        switch (this.type) {
            case EOF:
            case EOL:
            case SEMICOLON:
            case RBRACE: {
                break;
            }
            default: {
                final IdentNode ident = this.getIdent();
                labelNode = this.lc.findLabel(ident.getName());
                if (labelNode == null) {
                    throw this.error(AbstractParser.message("undefined.label", ident.getName()), ident.getToken());
                }
                break;
            }
        }
        final String labelName = (labelNode == null) ? null : labelNode.getLabelName();
        final ParserContextBreakableNode targetNode = this.lc.getBreakable(labelName);
        if (targetNode instanceof ParserContextBlockNode) {
            targetNode.setFlag(256);
        }
        if (targetNode == null) {
            throw this.error(AbstractParser.message("illegal.break.stmt", new String[0]), breakToken);
        }
        this.endOfLine();
        this.appendStatement(new BreakNode(breakLine, breakToken, this.finish, labelName));
    }
    
    private void returnStatement() {
        if (this.lc.getCurrentFunction().getKind() == FunctionNode.Kind.SCRIPT || this.lc.getCurrentFunction().getKind() == FunctionNode.Kind.MODULE) {
            throw this.error(AbstractParser.message("invalid.return", new String[0]));
        }
        final int returnLine = this.line;
        final long returnToken = this.token;
        this.nextOrEOL();
        Expression expression = null;
        switch (this.type) {
            case EOF:
            case EOL:
            case SEMICOLON:
            case RBRACE: {
                break;
            }
            default: {
                expression = this.expression();
                break;
            }
        }
        this.endOfLine();
        this.appendStatement(new ReturnNode(returnLine, returnToken, this.finish, expression));
    }
    
    private Expression yieldExpression(final boolean noIn) {
        assert this.inGeneratorFunction();
        long yieldToken = this.token;
        assert this.type == TokenType.YIELD;
        this.nextOrEOL();
        boolean yieldAsterisk = false;
        if (this.type == TokenType.MUL) {
            yieldAsterisk = true;
            yieldToken = Token.recast(yieldToken, TokenType.YIELD_STAR);
            this.next();
        }
        switch (this.type) {
            case EOF:
            case EOL:
            case SEMICOLON:
            case RBRACE:
            case RPAREN:
            case RBRACKET:
            case COMMARIGHT:
            case COLON: {
                if (yieldAsterisk) {
                    break;
                }
                final Expression expression = newUndefinedLiteral(yieldToken, this.finish);
                if (this.type == TokenType.EOL) {
                    this.next();
                    return new UnaryNode(yieldToken, expression);
                }
                return new UnaryNode(yieldToken, expression);
            }
        }
        final Expression expression = this.assignmentExpression(noIn);
        return new UnaryNode(yieldToken, expression);
    }
    
    private static UnaryNode newUndefinedLiteral(final long token, final int finish) {
        return new UnaryNode(Token.recast(token, TokenType.VOID), LiteralNode.newInstance(token, finish, 0));
    }
    
    private void withStatement() {
        final int withLine = this.line;
        final long withToken = this.token;
        this.next();
        if (this.isStrictMode) {
            throw this.error(AbstractParser.message("strict.no.with", new String[0]), withToken);
        }
        this.expect(TokenType.LPAREN);
        final Expression expression = this.expression();
        this.expect(TokenType.RPAREN);
        final Block body = this.getStatement();
        this.appendStatement(new WithNode(withLine, withToken, this.finish, expression, body));
    }
    
    private void switchStatement() {
        final int switchLine = this.line;
        final long switchToken = this.token;
        final ParserContextBlockNode switchBlock = this.newBlock();
        this.next();
        final ParserContextSwitchNode switchNode = new ParserContextSwitchNode();
        this.lc.push(switchNode);
        CaseNode defaultCase = null;
        final List<CaseNode> cases = new ArrayList<CaseNode>();
        Expression expression;
        try {
            this.expect(TokenType.LPAREN);
            expression = this.expression();
            this.expect(TokenType.RPAREN);
            this.expect(TokenType.LBRACE);
            while (this.type != TokenType.RBRACE) {
                Expression caseExpression = null;
                final long caseToken = this.token;
                switch (this.type) {
                    case CASE: {
                        this.next();
                        caseExpression = this.expression();
                        break;
                    }
                    case DEFAULT: {
                        if (defaultCase != null) {
                            throw this.error(AbstractParser.message("duplicate.default.in.switch", new String[0]));
                        }
                        this.next();
                        break;
                    }
                    default: {
                        this.expect(TokenType.CASE);
                        break;
                    }
                }
                this.expect(TokenType.COLON);
                final Block statements = this.getBlock(false);
                final CaseNode caseNode = new CaseNode(caseToken, this.finish, caseExpression, statements);
                if (caseExpression == null) {
                    defaultCase = caseNode;
                }
                cases.add(caseNode);
            }
            this.next();
        }
        finally {
            this.lc.pop(switchNode);
            this.restoreBlock(switchBlock);
        }
        final SwitchNode switchStatement = new SwitchNode(switchLine, switchToken, this.finish, expression, cases, defaultCase);
        this.appendStatement(new BlockStatement(switchLine, new Block(switchToken, this.finish, switchBlock.getFlags() | 0x10 | 0x80, new Statement[] { switchStatement })));
    }
    
    private void labelStatement() {
        final long labelToken = this.token;
        final IdentNode ident = this.getIdent();
        this.expect(TokenType.COLON);
        if (this.lc.findLabel(ident.getName()) != null) {
            throw this.error(AbstractParser.message("duplicate.label", ident.getName()), labelToken);
        }
        final ParserContextLabelNode labelNode = new ParserContextLabelNode(ident.getName());
        Block body;
        try {
            this.lc.push(labelNode);
            body = this.getStatement(true);
        }
        finally {
            assert this.lc.peek() instanceof ParserContextLabelNode;
            this.lc.pop(labelNode);
        }
        this.appendStatement(new LabelNode(this.line, labelToken, this.finish, ident.getName(), body));
    }
    
    private void throwStatement() {
        final int throwLine = this.line;
        final long throwToken = this.token;
        this.nextOrEOL();
        Expression expression = null;
        switch (this.type) {
            case EOL:
            case SEMICOLON:
            case RBRACE: {
                break;
            }
            default: {
                expression = this.expression();
                break;
            }
        }
        if (expression == null) {
            throw this.error(AbstractParser.message("expected.operand", this.type.getNameOrType()));
        }
        this.endOfLine();
        this.appendStatement(new ThrowNode(throwLine, throwToken, this.finish, expression, false));
    }
    
    private void tryStatement() {
        final int tryLine = this.line;
        final long tryToken = this.token;
        this.next();
        final int startLine = this.line;
        final ParserContextBlockNode outer = this.newBlock();
        try {
            final Block tryBody = this.getBlock(true);
            final List<Block> catchBlocks = new ArrayList<Block>();
            while (this.type == TokenType.CATCH) {
                final int catchLine = this.line;
                final long catchToken = this.token;
                this.next();
                this.expect(TokenType.LPAREN);
                final String contextString = "catch argument";
                final Expression exception = this.bindingIdentifierOrPattern("catch argument");
                final boolean isDestructuring = !(exception instanceof IdentNode);
                if (isDestructuring) {
                    this.verifyDestructuringBindingPattern(exception, identNode -> this.verifyIdent(identNode, "catch argument"));
                }
                else {
                    this.verifyIdent((IdentNode)exception, "catch argument");
                }
                Expression ifExpression;
                if (!this.env._no_syntax_extensions && this.type == TokenType.IF) {
                    this.next();
                    ifExpression = this.expression();
                }
                else {
                    ifExpression = null;
                }
                this.expect(TokenType.RPAREN);
                final ParserContextBlockNode catchBlock = this.newBlock();
                try {
                    final Block catchBody = this.getBlock(true);
                    final CatchNode catchNode = new CatchNode(catchLine, catchToken, this.finish, exception, ifExpression, catchBody, false);
                    this.appendStatement(catchNode);
                }
                finally {
                    this.restoreBlock(catchBlock);
                    catchBlocks.add(new Block(catchBlock.getToken(), this.finish, catchBlock.getFlags() | 0x10, catchBlock.getStatements()));
                }
                if (ifExpression == null) {
                    break;
                }
            }
            Block finallyStatements = null;
            if (this.type == TokenType.FINALLY) {
                this.next();
                finallyStatements = this.getBlock(true);
            }
            if (catchBlocks.isEmpty() && finallyStatements == null) {
                throw this.error(AbstractParser.message("missing.catch.or.finally", new String[0]), tryToken);
            }
            final TryNode tryNode = new TryNode(tryLine, tryToken, this.finish, tryBody, catchBlocks, finallyStatements);
            assert this.lc.peek() == outer;
            this.appendStatement(tryNode);
        }
        finally {
            this.restoreBlock(outer);
        }
        this.appendStatement(new BlockStatement(startLine, new Block(tryToken, this.finish, outer.getFlags() | 0x10, outer.getStatements())));
    }
    
    private void debuggerStatement() {
        final int debuggerLine = this.line;
        final long debuggerToken = this.token;
        this.next();
        this.endOfLine();
        this.appendStatement(new DebuggerNode(debuggerLine, debuggerToken, this.finish));
    }
    
    private Expression primaryExpression() {
        final int primaryLine = this.line;
        final long primaryToken = this.token;
        switch (this.type) {
            case THIS: {
                final String name = this.type.getName();
                this.next();
                markThis(this.lc);
                return new IdentNode(primaryToken, this.finish, name);
            }
            case IDENT: {
                final IdentNode ident = this.getIdent();
                if (ident == null) {
                    break;
                }
                this.detectSpecialProperty(ident);
                this.checkEscapedKeyword(ident);
                return ident;
            }
            case OCTAL_LEGACY: {
                if (this.isStrictMode) {
                    throw this.error(AbstractParser.message("strict.no.octal", new String[0]), this.token);
                }
                return this.getLiteral();
            }
            case STRING:
            case ESCSTRING:
            case DECIMAL:
            case HEXADECIMAL:
            case OCTAL:
            case BINARY_NUMBER:
            case FLOATING:
            case REGEX:
            case XML: {
                return this.getLiteral();
            }
            case EXECSTRING: {
                return this.execString(primaryLine, primaryToken);
            }
            case FALSE: {
                this.next();
                return LiteralNode.newInstance(primaryToken, this.finish, false);
            }
            case TRUE: {
                this.next();
                return LiteralNode.newInstance(primaryToken, this.finish, true);
            }
            case NULL: {
                this.next();
                return LiteralNode.newInstance(primaryToken, this.finish);
            }
            case LBRACKET: {
                return this.arrayLiteral();
            }
            case LBRACE: {
                return this.objectLiteral();
            }
            case LPAREN: {
                this.next();
                if (this.isES6()) {
                    if (this.type == TokenType.RPAREN) {
                        this.nextOrEOL();
                        this.expectDontAdvance(TokenType.ARROW);
                        return new ExpressionList(primaryToken, this.finish, Collections.emptyList());
                    }
                    if (this.type == TokenType.ELLIPSIS) {
                        final IdentNode restParam = this.formalParameterList(false).get(0);
                        this.expectDontAdvance(TokenType.RPAREN);
                        this.nextOrEOL();
                        this.expectDontAdvance(TokenType.ARROW);
                        return new ExpressionList(primaryToken, this.finish, (List<Expression>)Collections.singletonList(restParam));
                    }
                }
                final Expression expression = this.expression();
                this.expect(TokenType.RPAREN);
                return expression;
            }
            case TEMPLATE:
            case TEMPLATE_HEAD: {
                return this.templateLiteral();
            }
            default: {
                if (this.lexer.scanLiteral(primaryToken, this.type, this.lineInfoReceiver)) {
                    this.next();
                    return this.getLiteral();
                }
                if (this.isNonStrictModeIdent()) {
                    return this.getIdent();
                }
                break;
            }
        }
        return null;
    }
    
    CallNode execString(final int primaryLine, final long primaryToken) {
        final IdentNode execIdent = new IdentNode(primaryToken, this.finish, "$EXEC");
        this.next();
        this.expect(TokenType.LBRACE);
        final List<Expression> arguments = Collections.singletonList(this.expression());
        this.expect(TokenType.RBRACE);
        return new CallNode(primaryLine, primaryToken, this.finish, execIdent, arguments, false);
    }
    
    private LiteralNode<Expression[]> arrayLiteral() {
        final long arrayToken = this.token;
        this.next();
        final List<Expression> elements = new ArrayList<Expression>();
        boolean elision = true;
        boolean hasSpread = false;
        while (true) {
            long spreadToken = 0L;
            switch (this.type) {
                case RBRACKET: {
                    this.next();
                    return LiteralNode.newInstance(arrayToken, this.finish, elements, hasSpread, elision);
                }
                case COMMARIGHT: {
                    this.next();
                    if (elision) {
                        elements.add(null);
                    }
                    elision = true;
                    continue;
                }
                case ELLIPSIS: {
                    if (this.isES6()) {
                        hasSpread = true;
                        spreadToken = this.token;
                        this.next();
                        break;
                    }
                    break;
                }
            }
            if (!elision) {
                throw this.error(AbstractParser.message("expected.comma", this.type.getNameOrType()));
            }
            Expression expression = this.assignmentExpression(false);
            if (expression != null) {
                if (spreadToken != 0L) {
                    expression = new UnaryNode(Token.recast(spreadToken, TokenType.SPREAD_ARRAY), expression);
                }
                elements.add(expression);
            }
            else {
                this.expect(TokenType.RBRACKET);
            }
            elision = false;
        }
    }
    
    private ObjectNode objectLiteral() {
        final long objectToken = this.token;
        this.next();
        final List<PropertyNode> elements = new ArrayList<PropertyNode>();
        final Map<String, Integer> map = new HashMap<String, Integer>();
        boolean commaSeen = true;
        while (true) {
            switch (this.type) {
                case RBRACE: {
                    this.next();
                    return new ObjectNode(objectToken, this.finish, elements);
                }
                case COMMARIGHT: {
                    if (commaSeen) {
                        throw this.error(AbstractParser.message("expected.property.id", this.type.getNameOrType()));
                    }
                    this.next();
                    commaSeen = true;
                    continue;
                }
                default: {
                    if (!commaSeen) {
                        throw this.error(AbstractParser.message("expected.comma", this.type.getNameOrType()));
                    }
                    commaSeen = false;
                    final PropertyNode property = this.propertyAssignment();
                    if (property.isComputed()) {
                        elements.add(property);
                        continue;
                    }
                    final String key = property.getKeyName();
                    final Integer existing = map.get(key);
                    if (existing == null) {
                        map.put(key, elements.size());
                        elements.add(property);
                        continue;
                    }
                    final PropertyNode existingProperty = elements.get(existing);
                    final Expression value = property.getValue();
                    final FunctionNode getter = property.getGetter();
                    final FunctionNode setter = property.getSetter();
                    final Expression prevValue = existingProperty.getValue();
                    final FunctionNode prevGetter = existingProperty.getGetter();
                    final FunctionNode prevSetter = existingProperty.getSetter();
                    if (!this.isES6()) {
                        this.checkPropertyRedefinition(property, value, getter, setter, prevValue, prevGetter, prevSetter);
                    }
                    else if (property.getKey() instanceof IdentNode && ((IdentNode)property.getKey()).isProtoPropertyName() && existingProperty.getKey() instanceof IdentNode && ((IdentNode)existingProperty.getKey()).isProtoPropertyName()) {
                        throw this.error(AbstractParser.message("multiple.proto.key", new String[0]), property.getToken());
                    }
                    if (value != null || prevValue != null) {
                        map.put(key, elements.size());
                        elements.add(property);
                        continue;
                    }
                    if (getter != null) {
                        assert prevSetter != null;
                        elements.set(existing, existingProperty.setGetter(getter));
                        continue;
                    }
                    else {
                        if (setter == null) {
                            continue;
                        }
                        assert prevSetter != null;
                        elements.set(existing, existingProperty.setSetter(setter));
                        continue;
                    }
                    break;
                }
            }
        }
    }
    
    private void checkPropertyRedefinition(final PropertyNode property, final Expression value, final FunctionNode getter, final FunctionNode setter, final Expression prevValue, final FunctionNode prevGetter, final FunctionNode prevSetter) {
        if (this.isStrictMode && value != null && prevValue != null) {
            throw this.error(AbstractParser.message("property.redefinition", property.getKeyName()), property.getToken());
        }
        final boolean isPrevAccessor = prevGetter != null || prevSetter != null;
        final boolean isAccessor = getter != null || setter != null;
        if (prevValue != null && isAccessor) {
            throw this.error(AbstractParser.message("property.redefinition", property.getKeyName()), property.getToken());
        }
        if (isPrevAccessor && value != null) {
            throw this.error(AbstractParser.message("property.redefinition", property.getKeyName()), property.getToken());
        }
        if (isAccessor && isPrevAccessor && ((getter != null && prevGetter != null) || (setter != null && prevSetter != null))) {
            throw this.error(AbstractParser.message("property.redefinition", property.getKeyName()), property.getToken());
        }
    }
    
    private PropertyKey literalPropertyName() {
        switch (this.type) {
            case IDENT: {
                return this.getIdent().setIsPropertyName();
            }
            case OCTAL_LEGACY: {
                if (this.isStrictMode) {
                    throw this.error(AbstractParser.message("strict.no.octal", new String[0]), this.token);
                }
                return this.getLiteral();
            }
            case STRING:
            case ESCSTRING:
            case DECIMAL:
            case HEXADECIMAL:
            case OCTAL:
            case BINARY_NUMBER:
            case FLOATING: {
                return this.getLiteral();
            }
            default: {
                return this.getIdentifierName().setIsPropertyName();
            }
        }
    }
    
    private Expression computedPropertyName() {
        this.expect(TokenType.LBRACKET);
        final Expression expression = this.assignmentExpression(false);
        this.expect(TokenType.RBRACKET);
        return expression;
    }
    
    private Expression propertyName() {
        if (this.type == TokenType.LBRACKET && this.isES6()) {
            return this.computedPropertyName();
        }
        return (Expression)this.literalPropertyName();
    }
    
    private PropertyNode propertyAssignment() {
        final long propertyToken = this.token;
        final int functionLine = this.line;
        boolean generator = false;
        if (this.type == TokenType.MUL && this.isES6()) {
            generator = true;
            this.next();
        }
        final boolean computed = this.type == TokenType.LBRACKET;
        boolean isIdentifier;
        Expression propertyName;
        if (this.type == TokenType.IDENT) {
            final String ident = (String)this.expectValue(TokenType.IDENT);
            if (this.type != TokenType.COLON && (this.type != TokenType.LPAREN || !this.isES6())) {
                final String s = ident;
                switch (s) {
                    case "get": {
                        final PropertyFunction getter = this.propertyGetterFunction(propertyToken, functionLine);
                        return new PropertyNode(propertyToken, this.finish, getter.key, null, getter.functionNode, null, false, getter.computed);
                    }
                    case "set": {
                        final PropertyFunction setter = this.propertySetterFunction(propertyToken, functionLine);
                        return new PropertyNode(propertyToken, this.finish, setter.key, null, null, setter.functionNode, false, setter.computed);
                    }
                }
            }
            isIdentifier = true;
            IdentNode identNode = this.createIdentNode(propertyToken, this.finish, ident).setIsPropertyName();
            if (this.type == TokenType.COLON && ident.equals("__proto__")) {
                identNode = identNode.setIsProtoPropertyName();
            }
            propertyName = identNode;
        }
        else {
            isIdentifier = this.isNonStrictModeIdent();
            propertyName = this.propertyName();
        }
        if (generator) {
            this.expectDontAdvance(TokenType.LPAREN);
        }
        Expression propertyValue;
        if (this.type == TokenType.LPAREN && this.isES6()) {
            propertyValue = this.propertyMethodFunction(propertyName, propertyToken, functionLine, generator, 2097152, computed).functionNode;
        }
        else if (isIdentifier && (this.type == TokenType.COMMARIGHT || this.type == TokenType.RBRACE || this.type == TokenType.ASSIGN) && this.isES6()) {
            propertyValue = this.createIdentNode(propertyToken, this.finish, ((IdentNode)propertyName).getPropertyName());
            if (this.type == TokenType.ASSIGN) {
                final long assignToken = this.token;
                this.next();
                final Expression rhs = this.assignmentExpression(false);
                propertyValue = this.verifyAssignment(assignToken, propertyValue, rhs);
            }
        }
        else {
            this.expect(TokenType.COLON);
            this.defaultNames.push(propertyName);
            try {
                propertyValue = this.assignmentExpression(false);
            }
            finally {
                this.defaultNames.pop();
            }
        }
        return new PropertyNode(propertyToken, this.finish, propertyName, propertyValue, null, null, false, computed);
    }
    
    private PropertyFunction propertyGetterFunction(final long getSetToken, final int functionLine) {
        return this.propertyGetterFunction(getSetToken, functionLine, 2097152);
    }
    
    private PropertyFunction propertyGetterFunction(final long getSetToken, final int functionLine, final int flags) {
        final boolean computed = this.type == TokenType.LBRACKET;
        final Expression propertyName = this.propertyName();
        final String getterName = (propertyName instanceof PropertyKey) ? ((PropertyKey)propertyName).getPropertyName() : this.getDefaultValidFunctionName(functionLine, false);
        final IdentNode getNameNode = this.createIdentNode(propertyName.getToken(), this.finish, NameCodec.encode("get " + getterName));
        this.expect(TokenType.LPAREN);
        this.expect(TokenType.RPAREN);
        final ParserContextFunctionNode functionNode = this.createParserContextFunctionNode(getNameNode, getSetToken, FunctionNode.Kind.GETTER, functionLine, Collections.emptyList());
        functionNode.setFlag(flags);
        if (computed) {
            functionNode.setFlag(1);
        }
        this.lc.push(functionNode);
        Block functionBody;
        try {
            functionBody = this.functionBody(functionNode);
        }
        finally {
            this.lc.pop(functionNode);
        }
        final FunctionNode function = this.createFunctionNode(functionNode, getSetToken, getNameNode, Collections.emptyList(), FunctionNode.Kind.GETTER, functionLine, functionBody);
        return new PropertyFunction(propertyName, function, computed);
    }
    
    private PropertyFunction propertySetterFunction(final long getSetToken, final int functionLine) {
        return this.propertySetterFunction(getSetToken, functionLine, 2097152);
    }
    
    private PropertyFunction propertySetterFunction(final long getSetToken, final int functionLine, final int flags) {
        final boolean computed = this.type == TokenType.LBRACKET;
        final Expression propertyName = this.propertyName();
        final String setterName = (propertyName instanceof PropertyKey) ? ((PropertyKey)propertyName).getPropertyName() : this.getDefaultValidFunctionName(functionLine, false);
        final IdentNode setNameNode = this.createIdentNode(propertyName.getToken(), this.finish, NameCodec.encode("set " + setterName));
        this.expect(TokenType.LPAREN);
        IdentNode argIdent;
        if (this.isBindingIdentifier()) {
            argIdent = this.getIdent();
            this.verifyIdent(argIdent, "setter argument");
        }
        else {
            argIdent = null;
        }
        this.expect(TokenType.RPAREN);
        final List<IdentNode> parameters = new ArrayList<IdentNode>();
        if (argIdent != null) {
            parameters.add(argIdent);
        }
        final ParserContextFunctionNode functionNode = this.createParserContextFunctionNode(setNameNode, getSetToken, FunctionNode.Kind.SETTER, functionLine, parameters);
        functionNode.setFlag(flags);
        if (computed) {
            functionNode.setFlag(1);
        }
        this.lc.push(functionNode);
        Block functionBody;
        try {
            functionBody = this.functionBody(functionNode);
        }
        finally {
            this.lc.pop(functionNode);
        }
        final FunctionNode function = this.createFunctionNode(functionNode, getSetToken, setNameNode, parameters, FunctionNode.Kind.SETTER, functionLine, functionBody);
        return new PropertyFunction(propertyName, function, computed);
    }
    
    private PropertyFunction propertyMethodFunction(final Expression key, final long methodToken, final int methodLine, final boolean generator, final int flags, final boolean computed) {
        final String methodName = (key instanceof PropertyKey) ? ((PropertyKey)key).getPropertyName() : this.getDefaultValidFunctionName(methodLine, false);
        final IdentNode methodNameNode = this.createIdentNode(key.getToken(), this.finish, methodName);
        final FunctionNode.Kind functionKind = generator ? FunctionNode.Kind.GENERATOR : FunctionNode.Kind.NORMAL;
        final ParserContextFunctionNode functionNode = this.createParserContextFunctionNode(methodNameNode, methodToken, functionKind, methodLine, null);
        functionNode.setFlag(flags);
        if (computed) {
            functionNode.setFlag(1);
        }
        this.lc.push(functionNode);
        try {
            final ParserContextBlockNode parameterBlock = this.newBlock();
            List<IdentNode> parameters;
            try {
                this.expect(TokenType.LPAREN);
                parameters = this.formalParameterList(generator);
                functionNode.setParameters(parameters);
                this.expect(TokenType.RPAREN);
            }
            finally {
                this.restoreBlock(parameterBlock);
            }
            Block functionBody = this.functionBody(functionNode);
            functionBody = maybeWrapBodyInParameterBlock(functionBody, parameterBlock);
            final FunctionNode function = this.createFunctionNode(functionNode, methodToken, methodNameNode, parameters, functionKind, methodLine, functionBody);
            return new PropertyFunction(key, function, computed);
        }
        finally {
            this.lc.pop(functionNode);
        }
    }
    
    private Expression leftHandSideExpression() {
        int callLine = this.line;
        long callToken = this.token;
        Expression lhs = this.memberExpression();
        if (this.type == TokenType.LPAREN) {
            final List<Expression> arguments = optimizeList(this.argumentList());
            if (lhs instanceof IdentNode) {
                this.detectSpecialFunction((IdentNode)lhs);
                this.checkEscapedKeyword((IdentNode)lhs);
            }
            lhs = new CallNode(callLine, callToken, this.finish, lhs, arguments, false);
        }
        while (true) {
            callLine = this.line;
            callToken = this.token;
            switch (this.type) {
                case LPAREN: {
                    final List<Expression> arguments = optimizeList(this.argumentList());
                    lhs = new CallNode(callLine, callToken, this.finish, lhs, arguments, false);
                    continue;
                }
                case LBRACKET: {
                    this.next();
                    final Expression rhs = this.expression();
                    this.expect(TokenType.RBRACKET);
                    lhs = new IndexNode(callToken, this.finish, lhs, rhs);
                    continue;
                }
                case PERIOD: {
                    this.next();
                    final IdentNode property = this.getIdentifierName();
                    lhs = new AccessNode(callToken, this.finish, lhs, property.getName());
                    continue;
                }
                case TEMPLATE:
                case TEMPLATE_HEAD: {
                    final List<Expression> arguments = this.templateLiteralArgumentList();
                    lhs = new CallNode(callLine, callToken, this.finish, lhs, arguments, false);
                    continue;
                }
                default: {
                    return lhs;
                }
            }
        }
    }
    
    private Expression newExpression() {
        final long newToken = this.token;
        this.next();
        if (this.type == TokenType.PERIOD && this.isES6()) {
            this.next();
            if (this.type != TokenType.IDENT || !"target".equals(this.getValue())) {
                throw this.error(AbstractParser.message("expected.target", new String[0]), this.token);
            }
            if (this.lc.getCurrentFunction().isProgram()) {
                throw this.error(AbstractParser.message("new.target.in.function", new String[0]), this.token);
            }
            this.next();
            markNewTarget(this.lc);
            return new IdentNode(newToken, this.finish, "new.target");
        }
        else {
            final int callLine = this.line;
            final Expression constructor = this.memberExpression();
            if (constructor == null) {
                return null;
            }
            ArrayList<Expression> arguments;
            if (this.type == TokenType.LPAREN) {
                arguments = this.argumentList();
            }
            else {
                arguments = new ArrayList<Expression>();
            }
            if (!this.env._no_syntax_extensions && this.type == TokenType.LBRACE) {
                arguments.add(this.objectLiteral());
            }
            final CallNode callNode = new CallNode(callLine, constructor.getToken(), this.finish, constructor, optimizeList(arguments), true);
            return new UnaryNode(newToken, callNode);
        }
    }
    
    private Expression memberExpression() {
        boolean isSuper = false;
        while (true) {
            Label_0239: {
                Expression lhs = null;
                switch (this.type) {
                    case NEW: {
                        lhs = this.newExpression();
                        break;
                    }
                    case FUNCTION: {
                        lhs = this.functionExpression(false, false);
                        break;
                    }
                    case CLASS: {
                        if (this.isES6()) {
                            lhs = this.classExpression(false);
                            break;
                        }
                    }
                    case SUPER: {
                        if (!this.isES6()) {
                            break Label_0239;
                        }
                        final ParserContextFunctionNode currentFunction = this.getCurrentNonArrowFunction();
                        if (currentFunction.isMethod()) {
                            final long identToken = Token.recast(this.token, TokenType.IDENT);
                            this.next();
                            lhs = this.createIdentNode(identToken, this.finish, TokenType.SUPER.getName());
                            switch (this.type) {
                                case LBRACKET:
                                case PERIOD: {
                                    this.getCurrentNonArrowFunction().setFlag(1048576);
                                    isSuper = true;
                                    break Label_0244;
                                }
                                case LPAREN: {
                                    if (currentFunction.isSubclassConstructor()) {
                                        lhs = ((IdentNode)lhs).setIsDirectSuper();
                                        break Label_0244;
                                    }
                                    break;
                                }
                            }
                            throw this.error(AbstractParser.message("invalid.super", new String[0]), identToken);
                        }
                        break Label_0239;
                    }
                }
                while (true) {
                    final long callToken = this.token;
                    switch (this.type) {
                        case LBRACKET: {
                            this.next();
                            final Expression index = this.expression();
                            this.expect(TokenType.RBRACKET);
                            lhs = new IndexNode(callToken, this.finish, lhs, index);
                            if (isSuper) {
                                isSuper = false;
                                lhs = ((BaseNode)lhs).setIsSuper();
                                continue;
                            }
                            continue;
                        }
                        case PERIOD: {
                            if (lhs == null) {
                                throw this.error(AbstractParser.message("expected.operand", this.type.getNameOrType()));
                            }
                            this.next();
                            final IdentNode property = this.getIdentifierName();
                            lhs = new AccessNode(callToken, this.finish, lhs, property.getName());
                            if (isSuper) {
                                isSuper = false;
                                lhs = ((BaseNode)lhs).setIsSuper();
                                continue;
                            }
                            continue;
                        }
                        case TEMPLATE:
                        case TEMPLATE_HEAD: {
                            final int callLine = this.line;
                            final List<Expression> arguments = this.templateLiteralArgumentList();
                            lhs = new CallNode(callLine, callToken, this.finish, lhs, arguments, false);
                            continue;
                        }
                        default: {
                            return lhs;
                        }
                    }
                }
            }
            Expression lhs = this.primaryExpression();
            continue;
        }
    }
    
    private ArrayList<Expression> argumentList() {
        final ArrayList<Expression> nodeList = new ArrayList<Expression>();
        this.next();
        boolean first = true;
        while (this.type != TokenType.RPAREN) {
            if (!first) {
                this.expect(TokenType.COMMARIGHT);
            }
            else {
                first = false;
            }
            long spreadToken = 0L;
            if (this.type == TokenType.ELLIPSIS && this.isES6()) {
                spreadToken = this.token;
                this.next();
            }
            Expression expression = this.assignmentExpression(false);
            if (spreadToken != 0L) {
                expression = new UnaryNode(Token.recast(spreadToken, TokenType.SPREAD_ARGUMENT), expression);
            }
            nodeList.add(expression);
        }
        this.expect(TokenType.RPAREN);
        return nodeList;
    }
    
    private static <T> List<T> optimizeList(final ArrayList<T> list) {
        return List.copyOf((Collection<? extends T>)list);
    }
    
    private Expression functionExpression(final boolean isStatement, final boolean topLevel) {
        final long functionToken = this.token;
        final int functionLine = this.line;
        assert this.type == TokenType.FUNCTION;
        this.next();
        boolean generator = false;
        if (this.type == TokenType.MUL && this.isES6()) {
            generator = true;
            this.next();
        }
        IdentNode name = null;
        if (this.isBindingIdentifier()) {
            if (this.type == TokenType.YIELD && ((!isStatement && generator) || (isStatement && this.inGeneratorFunction()))) {
                this.expect(TokenType.IDENT);
            }
            name = this.getIdent();
            this.verifyIdent(name, "function name");
        }
        else if (isStatement && this.env._no_syntax_extensions && this.reparsedFunction == null) {
            this.expect(TokenType.IDENT);
        }
        boolean isAnonymous = false;
        if (name == null) {
            final String tmpName = this.getDefaultValidFunctionName(functionLine, isStatement);
            name = new IdentNode(functionToken, Token.descPosition(functionToken), tmpName);
            isAnonymous = true;
        }
        final FunctionNode.Kind functionKind = generator ? FunctionNode.Kind.GENERATOR : FunctionNode.Kind.NORMAL;
        List<IdentNode> parameters = Collections.emptyList();
        final ParserContextFunctionNode functionNode = this.createParserContextFunctionNode(name, functionToken, functionKind, functionLine, parameters);
        this.lc.push(functionNode);
        this.hideDefaultName();
        Block functionBody;
        try {
            final ParserContextBlockNode parameterBlock = this.newBlock();
            try {
                this.expect(TokenType.LPAREN);
                parameters = this.formalParameterList(generator);
                functionNode.setParameters(parameters);
                this.expect(TokenType.RPAREN);
            }
            finally {
                this.restoreBlock(parameterBlock);
            }
            functionBody = maybeWrapBodyInParameterBlock(this.functionBody(functionNode), parameterBlock);
        }
        finally {
            this.defaultNames.pop();
            this.lc.pop(functionNode);
        }
        if (isStatement) {
            if (topLevel || this.useBlockScope() || (!this.isStrictMode && this.env._function_statement == ScriptEnvironment.FunctionStatementBehavior.ACCEPT)) {
                functionNode.setFlag(2);
            }
            else {
                if (this.isStrictMode) {
                    throw this.error(JSErrorType.SYNTAX_ERROR, AbstractParser.message("strict.no.func.decl.here", new String[0]), functionToken);
                }
                if (this.env._function_statement == ScriptEnvironment.FunctionStatementBehavior.ERROR) {
                    throw this.error(JSErrorType.SYNTAX_ERROR, AbstractParser.message("no.func.decl.here", new String[0]), functionToken);
                }
                if (this.env._function_statement == ScriptEnvironment.FunctionStatementBehavior.WARNING) {
                    this.warning(JSErrorType.SYNTAX_ERROR, AbstractParser.message("no.func.decl.here.warn", new String[0]), functionToken);
                }
            }
            if (isArguments(name)) {
                this.lc.getCurrentFunction().setFlag(256);
            }
        }
        if (isAnonymous) {
            functionNode.setFlag(1);
        }
        this.verifyParameterList(parameters, functionNode);
        final FunctionNode function = this.createFunctionNode(functionNode, functionToken, name, parameters, functionKind, functionLine, functionBody);
        if (isStatement) {
            if (isAnonymous) {
                this.appendStatement(new ExpressionStatement(functionLine, functionToken, this.finish, function));
                return function;
            }
            final int varFlags = (!topLevel && this.useBlockScope()) ? 1 : 0;
            final VarNode varNode = new VarNode(functionLine, functionToken, this.finish, name, function, varFlags);
            if (topLevel) {
                this.functionDeclarations.add(varNode);
            }
            else if (this.useBlockScope()) {
                this.prependStatement(varNode);
            }
            else {
                this.appendStatement(varNode);
            }
        }
        return function;
    }
    
    private void verifyParameterList(final List<IdentNode> parameters, final ParserContextFunctionNode functionNode) {
        final IdentNode duplicateParameter = functionNode.getDuplicateParameterBinding();
        if (duplicateParameter != null) {
            if (functionNode.isStrict() || functionNode.getKind() == FunctionNode.Kind.ARROW || !functionNode.isSimpleParameterList()) {
                throw this.error(AbstractParser.message("strict.param.redefinition", duplicateParameter.getName()), duplicateParameter.getToken());
            }
            final int arity = parameters.size();
            final HashSet<String> parametersSet = new HashSet<String>(arity);
            for (int i = arity - 1; i >= 0; --i) {
                final IdentNode parameter = parameters.get(i);
                String parameterName = parameter.getName();
                if (parametersSet.contains(parameterName)) {
                    parameterName = functionNode.uniqueName(parameterName);
                    final long parameterToken = parameter.getToken();
                    parameters.set(i, new IdentNode(parameterToken, Token.descPosition(parameterToken), functionNode.uniqueName(parameterName)));
                }
                parametersSet.add(parameterName);
            }
        }
    }
    
    private static Block maybeWrapBodyInParameterBlock(final Block functionBody, final ParserContextBlockNode parameterBlock) {
        assert functionBody.isFunctionBody();
        if (!parameterBlock.getStatements().isEmpty()) {
            parameterBlock.appendStatement(new BlockStatement(functionBody));
            return new Block(parameterBlock.getToken(), functionBody.getFinish(), (functionBody.getFlags() | 0x40) & 0xFFFFFFDF, parameterBlock.getStatements());
        }
        return functionBody;
    }
    
    private String getDefaultValidFunctionName(final int functionLine, final boolean isStatement) {
        final String defaultFunctionName = this.getDefaultFunctionName();
        if (!isValidIdentifier(defaultFunctionName)) {
            return CompilerConstants.ANON_FUNCTION_PREFIX.symbolName() + functionLine;
        }
        if (isStatement) {
            return CompilerConstants.ANON_FUNCTION_PREFIX.symbolName() + defaultFunctionName;
        }
        return defaultFunctionName;
    }
    
    private static boolean isValidIdentifier(final String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (!Character.isJavaIdentifierStart(name.charAt(0))) {
            return false;
        }
        for (int i = 1; i < name.length(); ++i) {
            if (!Character.isJavaIdentifierPart(name.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    private String getDefaultFunctionName() {
        if (!this.defaultNames.isEmpty()) {
            final Object nameExpr = this.defaultNames.peek();
            if (nameExpr instanceof PropertyKey) {
                this.markDefaultNameUsed();
                return ((PropertyKey)nameExpr).getPropertyName();
            }
            if (nameExpr instanceof AccessNode) {
                this.markDefaultNameUsed();
                return ((AccessNode)nameExpr).getProperty();
            }
        }
        return null;
    }
    
    private void markDefaultNameUsed() {
        this.defaultNames.pop();
        this.hideDefaultName();
    }
    
    private void hideDefaultName() {
        this.defaultNames.push("");
    }
    
    private List<IdentNode> formalParameterList(final boolean yield) {
        return this.formalParameterList(TokenType.RPAREN, yield);
    }
    
    private List<IdentNode> formalParameterList(final TokenType endType, final boolean yield) {
        final ArrayList<IdentNode> parameters = new ArrayList<IdentNode>();
        boolean first = true;
        while (this.type != endType) {
            if (!first) {
                this.expect(TokenType.COMMARIGHT);
            }
            else {
                first = false;
            }
            boolean restParameter = false;
            if (this.type == TokenType.ELLIPSIS && this.isES6()) {
                this.next();
                restParameter = true;
            }
            if (this.type == TokenType.YIELD && yield) {
                this.expect(TokenType.IDENT);
            }
            final long paramToken = this.token;
            final int paramLine = this.line;
            final String contextString = "function parameter";
            IdentNode ident;
            if (this.isBindingIdentifier() || restParameter || !this.isES6()) {
                ident = this.bindingIdentifier("function parameter");
                if (restParameter) {
                    ident = ident.setIsRestParameter();
                    this.expectDontAdvance(endType);
                    parameters.add(ident);
                    break;
                }
                if (this.type == TokenType.ASSIGN && this.isES6()) {
                    this.next();
                    ident = ident.setIsDefaultParameter();
                    if (this.type == TokenType.YIELD && yield) {
                        this.expect(TokenType.IDENT);
                    }
                    final Expression initializer = this.assignmentExpression(false);
                    final ParserContextFunctionNode currentFunction = this.lc.getCurrentFunction();
                    if (currentFunction != null) {
                        if (this.env._parse_only) {
                            final BinaryNode assignment = new BinaryNode(Token.recast(paramToken, TokenType.ASSIGN), ident, initializer);
                            currentFunction.addParameterExpression(ident, assignment);
                        }
                        else {
                            final BinaryNode test = new BinaryNode(Token.recast(paramToken, TokenType.EQ_STRICT), ident, newUndefinedLiteral(paramToken, this.finish));
                            final TernaryNode value = new TernaryNode(Token.recast(paramToken, TokenType.TERNARY), test, new JoinPredecessorExpression(initializer), new JoinPredecessorExpression(ident));
                            final BinaryNode assignment2 = new BinaryNode(Token.recast(paramToken, TokenType.ASSIGN), ident, value);
                            this.lc.getFunctionBody(currentFunction).appendStatement(new ExpressionStatement(paramLine, assignment2.getToken(), assignment2.getFinish(), assignment2));
                        }
                    }
                }
                final ParserContextFunctionNode currentFunction2 = this.lc.getCurrentFunction();
                if (currentFunction2 != null) {
                    currentFunction2.addParameterBinding(ident);
                    if (ident.isRestParameter() || ident.isDefaultParameter()) {
                        currentFunction2.setSimpleParameterList(false);
                    }
                }
            }
            else {
                final Expression pattern = this.bindingPattern();
                ident = this.createIdentNode(paramToken, pattern.getFinish(), String.format("arguments[%d]", parameters.size())).setIsDestructuredParameter();
                this.verifyDestructuringParameterBindingPattern(pattern, paramToken, paramLine, "function parameter");
                Expression value2 = ident;
                if (this.type == TokenType.ASSIGN) {
                    this.next();
                    ident = ident.setIsDefaultParameter();
                    final Expression initializer2 = this.assignmentExpression(false);
                    if (this.env._parse_only) {
                        value2 = initializer2;
                    }
                    else {
                        final BinaryNode test2 = new BinaryNode(Token.recast(paramToken, TokenType.EQ_STRICT), ident, newUndefinedLiteral(paramToken, this.finish));
                        value2 = new TernaryNode(Token.recast(paramToken, TokenType.TERNARY), test2, new JoinPredecessorExpression(initializer2), new JoinPredecessorExpression(ident));
                    }
                }
                final ParserContextFunctionNode currentFunction3 = this.lc.getCurrentFunction();
                if (currentFunction3 != null) {
                    final BinaryNode assignment3 = new BinaryNode(Token.recast(paramToken, TokenType.ASSIGN), pattern, value2);
                    if (this.env._parse_only) {
                        if (ident.isDefaultParameter()) {
                            currentFunction3.addParameterExpression(ident, assignment3);
                        }
                        else {
                            currentFunction3.addParameterExpression(ident, pattern);
                        }
                    }
                    else {
                        this.lc.getFunctionBody(currentFunction3).appendStatement(new ExpressionStatement(paramLine, assignment3.getToken(), assignment3.getFinish(), assignment3));
                    }
                }
            }
            parameters.add(ident);
        }
        parameters.trimToSize();
        return parameters;
    }
    
    private void verifyDestructuringParameterBindingPattern(final Expression pattern, final long paramToken, final int paramLine, final String contextString) {
        this.verifyDestructuringBindingPattern(pattern, identNode -> {
            this.verifyIdent(identNode, contextString);
            final ParserContextFunctionNode currentFunction = this.lc.getCurrentFunction();
            if (currentFunction != null) {
                if (!this.env._parse_only) {
                    this.lc.getFunctionBody(currentFunction).appendStatement(new VarNode(paramLine, Token.recast(paramToken, TokenType.VAR), pattern.getFinish(), identNode, null));
                }
                currentFunction.addParameterBinding(identNode);
                currentFunction.setSimpleParameterList(false);
            }
        });
    }
    
    private Block functionBody(final ParserContextFunctionNode functionNode) {
        ParserContextBlockNode body = null;
        final long bodyToken = this.token;
        int bodyFinish = 0;
        Object endParserState = null;
        boolean parseBody;
        try {
            body = this.newBlock();
            if (this.env._debug_scopes) {
                markEval(this.lc);
            }
            assert functionNode != null;
            final int functionId = functionNode.getId();
            parseBody = (this.reparsedFunction == null || functionId <= this.reparsedFunction.getFunctionNodeId());
            if ((!this.env._no_syntax_extensions || functionNode.getKind() == FunctionNode.Kind.ARROW) && this.type != TokenType.LBRACE) {
                final Expression expr = this.assignmentExpression(false);
                final long lastToken = this.previousToken;
                functionNode.setLastToken(this.previousToken);
                assert this.lc.getCurrentBlock() == this.lc.getFunctionBody(functionNode);
                final int lastFinish = Token.descPosition(lastToken) + ((Token.descType(lastToken) == TokenType.EOL) ? 0 : Token.descLength(lastToken));
                if (parseBody) {
                    functionNode.setFlag(67108864);
                    final ReturnNode returnNode = new ReturnNode(functionNode.getLineNumber(), expr.getToken(), lastFinish, expr);
                    this.appendStatement(returnNode);
                }
            }
            else {
                this.expectDontAdvance(TokenType.LBRACE);
                if (parseBody || !this.skipFunctionBody(functionNode)) {
                    this.next();
                    final List<Statement> prevFunctionDecls = this.functionDeclarations;
                    this.functionDeclarations = new ArrayList<Statement>();
                    try {
                        this.sourceElements(0);
                        this.addFunctionDeclarations(functionNode);
                    }
                    finally {
                        this.functionDeclarations = prevFunctionDecls;
                    }
                    if (parseBody) {
                        endParserState = new ParserState(Token.descPosition(this.token), this.line, this.linePosition);
                    }
                }
                bodyFinish = this.finish;
                functionNode.setLastToken(this.token);
                this.expect(TokenType.RBRACE);
            }
        }
        finally {
            this.restoreBlock(body);
        }
        if (parseBody) {
            functionNode.setEndParserState(endParserState);
        }
        else if (!body.getStatements().isEmpty()) {
            body.setStatements(Collections.emptyList());
        }
        if (this.reparsedFunction != null) {
            final RecompilableScriptFunctionData data = this.reparsedFunction.getScriptFunctionData(functionNode.getId());
            if (data != null) {
                functionNode.setFlag(data.getFunctionFlags());
                if (functionNode.hasNestedEval()) {
                    assert functionNode.hasScopeBlock();
                    body.setFlag(1);
                }
            }
        }
        final Block functionBody = new Block(bodyToken, bodyFinish, body.getFlags() | 0x20, body.getStatements());
        return functionBody;
    }
    
    private boolean skipFunctionBody(final ParserContextFunctionNode functionNode) {
        if (this.reparsedFunction == null) {
            return false;
        }
        final RecompilableScriptFunctionData data = this.reparsedFunction.getScriptFunctionData(functionNode.getId());
        if (data == null) {
            return false;
        }
        final ParserState parserState = (ParserState)data.getEndParserState();
        assert parserState != null;
        if (this.k < this.stream.last() && this.start < parserState.position && parserState.position <= Token.descPosition(this.stream.get(this.stream.last()))) {
            while (this.k < this.stream.last()) {
                final long nextToken = this.stream.get(this.k + 1);
                if (Token.descPosition(nextToken) == parserState.position && Token.descType(nextToken) == TokenType.RBRACE) {
                    this.token = this.stream.get(this.k);
                    this.type = Token.descType(this.token);
                    this.next();
                    assert this.type == TokenType.RBRACE && this.start == parserState.position;
                    return true;
                }
                else {
                    ++this.k;
                }
            }
        }
        this.stream.reset();
        this.lexer = parserState.createLexer(this.source, this.lexer, this.stream, this.scripting && !this.env._no_syntax_extensions, this.isES6());
        this.line = parserState.line;
        this.linePosition = parserState.linePosition;
        this.type = TokenType.SEMICOLON;
        this.scanFirstToken();
        return true;
    }
    
    private void printAST(final FunctionNode functionNode) {
        if (functionNode.getDebugFlag(4)) {
            this.env.getErr().println(new ASTWriter(functionNode));
        }
        if (functionNode.getDebugFlag(1)) {
            this.env.getErr().println(new PrintVisitor(functionNode, true, false));
        }
    }
    
    private void addFunctionDeclarations(final ParserContextFunctionNode functionNode) {
        VarNode lastDecl = null;
        for (int i = this.functionDeclarations.size() - 1; i >= 0; --i) {
            Statement decl = this.functionDeclarations.get(i);
            if (lastDecl == null && decl instanceof VarNode) {
                lastDecl = (VarNode)(decl = ((VarNode)decl).setFlag(4));
                functionNode.setFlag(1024);
            }
            this.prependStatement(decl);
        }
    }
    
    private RuntimeNode referenceError(final Expression lhs, final Expression rhs, final boolean earlyError) {
        if (this.env._parse_only || earlyError) {
            throw this.error(JSErrorType.REFERENCE_ERROR, AbstractParser.message("invalid.lvalue", new String[0]), lhs.getToken());
        }
        final ArrayList<Expression> args = new ArrayList<Expression>();
        args.add(lhs);
        if (rhs == null) {
            args.add(LiteralNode.newInstance(lhs.getToken(), lhs.getFinish()));
        }
        else {
            args.add(rhs);
        }
        args.add(LiteralNode.newInstance(lhs.getToken(), lhs.getFinish(), lhs.toString()));
        return new RuntimeNode(lhs.getToken(), lhs.getFinish(), RuntimeNode.Request.REFERENCE_ERROR, args);
    }
    
    private Expression unaryExpression() {
        final long unaryToken = this.token;
        switch (this.type) {
            case ADD:
            case SUB: {
                final TokenType opType = this.type;
                this.next();
                final Expression expr = this.unaryExpression();
                return new UnaryNode(Token.recast(unaryToken, (opType == TokenType.ADD) ? TokenType.POS : TokenType.NEG), expr);
            }
            case DELETE:
            case VOID:
            case TYPEOF:
            case BIT_NOT:
            case NOT: {
                this.next();
                final Expression expr2 = this.unaryExpression();
                return new UnaryNode(unaryToken, expr2);
            }
            case INCPREFIX:
            case DECPREFIX: {
                final TokenType opType2 = this.type;
                this.next();
                final Expression lhs = this.leftHandSideExpression();
                if (lhs == null) {
                    throw this.error(AbstractParser.message("expected.lvalue", this.type.getNameOrType()));
                }
                return this.verifyIncDecExpression(unaryToken, opType2, lhs, false);
            }
            default: {
                final Expression expression = this.leftHandSideExpression();
                if (this.last != TokenType.EOL) {
                    switch (this.type) {
                        case INCPREFIX:
                        case DECPREFIX: {
                            final long opToken = this.token;
                            final TokenType opType3 = this.type;
                            if (expression == null) {
                                throw this.error(AbstractParser.message("expected.lvalue", this.type.getNameOrType()));
                            }
                            this.next();
                            return this.verifyIncDecExpression(opToken, opType3, expression, true);
                        }
                    }
                }
                if (expression == null) {
                    throw this.error(AbstractParser.message("expected.operand", this.type.getNameOrType()));
                }
                return expression;
            }
        }
    }
    
    private Expression verifyIncDecExpression(final long unaryToken, final TokenType opType, final Expression lhs, final boolean isPostfix) {
        assert lhs != null;
        if (!(lhs instanceof AccessNode) && !(lhs instanceof IndexNode) && !(lhs instanceof IdentNode)) {
            return this.referenceError(lhs, null, this.env._early_lvalue_error);
        }
        if (lhs instanceof IdentNode) {
            if (!checkIdentLValue((IdentNode)lhs)) {
                return this.referenceError(lhs, null, false);
            }
            this.verifyIdent((IdentNode)lhs, "operand for " + opType.getName() + " operator");
        }
        return incDecExpression(unaryToken, opType, lhs, isPostfix);
    }
    
    protected Expression expression() {
        Expression assignmentExpression = this.assignmentExpression(false);
        while (this.type == TokenType.COMMARIGHT) {
            final long commaToken = this.token;
            this.next();
            boolean rhsRestParameter = false;
            if (this.type == TokenType.ELLIPSIS && this.isES6() && this.isRestParameterEndOfArrowFunctionParameterList()) {
                this.next();
                rhsRestParameter = true;
            }
            Expression rhs = this.assignmentExpression(false);
            if (rhsRestParameter) {
                rhs = ((IdentNode)rhs).setIsRestParameter();
                assert this.type == TokenType.RPAREN;
            }
            assignmentExpression = new BinaryNode(commaToken, assignmentExpression, rhs);
        }
        return assignmentExpression;
    }
    
    private Expression expression(final int minPrecedence, final boolean noIn) {
        return this.expression(this.unaryExpression(), minPrecedence, noIn);
    }
    
    private JoinPredecessorExpression joinPredecessorExpression() {
        return new JoinPredecessorExpression(this.expression());
    }
    
    private Expression expression(final Expression exprLhs, final int minPrecedence, final boolean noIn) {
        int precedence = this.type.getPrecedence();
        Expression lhs = exprLhs;
        while (this.type.isOperator(noIn) && precedence >= minPrecedence) {
            final long op = this.token;
            if (this.type == TokenType.TERNARY) {
                this.next();
                final Expression trueExpr = this.expression(this.unaryExpression(), TokenType.ASSIGN.getPrecedence(), false);
                this.expect(TokenType.COLON);
                final Expression falseExpr = this.expression(this.unaryExpression(), TokenType.ASSIGN.getPrecedence(), noIn);
                lhs = new TernaryNode(op, lhs, new JoinPredecessorExpression(trueExpr), new JoinPredecessorExpression(falseExpr));
            }
            else {
                this.next();
                final boolean isAssign = Token.descType(op) == TokenType.ASSIGN;
                if (isAssign) {
                    this.defaultNames.push(lhs);
                }
                Expression rhs;
                try {
                    rhs = this.unaryExpression();
                    for (int nextPrecedence = this.type.getPrecedence(); this.type.isOperator(noIn) && (nextPrecedence > precedence || (nextPrecedence == precedence && !this.type.isLeftAssociative())); nextPrecedence = this.type.getPrecedence()) {
                        rhs = this.expression(rhs, nextPrecedence, noIn);
                    }
                }
                finally {
                    if (isAssign) {
                        this.defaultNames.pop();
                    }
                }
                lhs = this.verifyAssignment(op, lhs, rhs);
            }
            precedence = this.type.getPrecedence();
        }
        return lhs;
    }
    
    protected Expression assignmentExpression(final boolean noIn) {
        if (this.type == TokenType.YIELD && this.inGeneratorFunction() && this.isES6()) {
            return this.yieldExpression(noIn);
        }
        final long startToken = this.token;
        final int startLine = this.line;
        final Expression exprLhs = this.conditionalExpression(noIn);
        if (this.type == TokenType.ARROW && this.isES6() && this.checkNoLineTerminator()) {
            Expression paramListExpr;
            if (exprLhs instanceof ExpressionList) {
                paramListExpr = (((ExpressionList)exprLhs).getExpressions().isEmpty() ? null : ((ExpressionList)exprLhs).getExpressions().get(0));
            }
            else {
                paramListExpr = exprLhs;
            }
            return this.arrowFunction(startToken, startLine, paramListExpr);
        }
        assert !(exprLhs instanceof ExpressionList);
        if (isAssignmentOperator(this.type)) {
            final boolean isAssign = this.type == TokenType.ASSIGN;
            if (isAssign) {
                this.defaultNames.push(exprLhs);
            }
            try {
                final long assignToken = this.token;
                this.next();
                final Expression exprRhs = this.assignmentExpression(noIn);
                return this.verifyAssignment(assignToken, exprLhs, exprRhs);
            }
            finally {
                if (isAssign) {
                    this.defaultNames.pop();
                }
            }
        }
        return exprLhs;
    }
    
    private static boolean isAssignmentOperator(final TokenType type) {
        switch (type) {
            case ASSIGN:
            case ASSIGN_ADD:
            case ASSIGN_BIT_AND:
            case ASSIGN_BIT_OR:
            case ASSIGN_BIT_XOR:
            case ASSIGN_DIV:
            case ASSIGN_MOD:
            case ASSIGN_MUL:
            case ASSIGN_SAR:
            case ASSIGN_SHL:
            case ASSIGN_SHR:
            case ASSIGN_SUB: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private Expression conditionalExpression(final boolean noIn) {
        return this.expression(TokenType.TERNARY.getPrecedence(), noIn);
    }
    
    private Expression arrowFunction(final long startToken, final int functionLine, final Expression paramListExpr) {
        assert !(!this.checkNoLineTerminator());
        this.expect(TokenType.ARROW);
        final long functionToken = Token.recast(startToken, TokenType.ARROW);
        final IdentNode name = new IdentNode(functionToken, Token.descPosition(functionToken), NameCodec.encode("=>:") + functionLine);
        final ParserContextFunctionNode functionNode = this.createParserContextFunctionNode(name, functionToken, FunctionNode.Kind.ARROW, functionLine, null);
        functionNode.setFlag(1);
        this.lc.push(functionNode);
        try {
            final ParserContextBlockNode parameterBlock = this.newBlock();
            List<IdentNode> parameters;
            try {
                parameters = this.convertArrowFunctionParameterList(paramListExpr, functionLine);
                functionNode.setParameters(parameters);
                if (!functionNode.isSimpleParameterList()) {
                    this.markEvalInArrowParameterList(parameterBlock);
                }
            }
            finally {
                this.restoreBlock(parameterBlock);
            }
            Block functionBody = this.functionBody(functionNode);
            functionBody = maybeWrapBodyInParameterBlock(functionBody, parameterBlock);
            this.verifyParameterList(parameters, functionNode);
            return this.createFunctionNode(functionNode, functionToken, name, parameters, FunctionNode.Kind.ARROW, functionLine, functionBody);
        }
        finally {
            this.lc.pop(functionNode);
        }
    }
    
    private void markEvalInArrowParameterList(final ParserContextBlockNode parameterBlock) {
        final Iterator<ParserContextFunctionNode> iter = this.lc.getFunctions();
        final ParserContextFunctionNode current = iter.next();
        final ParserContextFunctionNode parent = iter.next();
        if (parent.getFlag(32) != 0) {
            for (final Statement st : parameterBlock.getStatements()) {
                st.accept(new NodeVisitor<LexicalContext>(new LexicalContext()) {
                    @Override
                    public boolean enterCallNode(final CallNode callNode) {
                        if (callNode.getFunction() instanceof IdentNode && ((IdentNode)callNode.getFunction()).getName().equals("eval")) {
                            current.setFlag(32);
                        }
                        return true;
                    }
                });
            }
        }
    }
    
    private List<IdentNode> convertArrowFunctionParameterList(final Expression paramListExpr, final int functionLine) {
        List<IdentNode> parameters;
        if (paramListExpr == null) {
            parameters = Collections.emptyList();
        }
        else if (paramListExpr instanceof IdentNode || paramListExpr.isTokenType(TokenType.ASSIGN) || this.isDestructuringLhs(paramListExpr)) {
            parameters = Collections.singletonList(this.verifyArrowParameter(paramListExpr, 0, functionLine));
        }
        else {
            if (!(paramListExpr instanceof BinaryNode) || Token.descType(paramListExpr.getToken()) != TokenType.COMMARIGHT) {
                throw this.error(AbstractParser.message("expected.arrow.parameter", new String[0]), paramListExpr.getToken());
            }
            parameters = new ArrayList<IdentNode>();
            Expression car = paramListExpr;
            do {
                final Expression cdr = ((BinaryNode)car).rhs();
                parameters.add(0, this.verifyArrowParameter(cdr, parameters.size(), functionLine));
                car = ((BinaryNode)car).lhs();
            } while (car instanceof BinaryNode && Token.descType(car.getToken()) == TokenType.COMMARIGHT);
            parameters.add(0, this.verifyArrowParameter(car, parameters.size(), functionLine));
        }
        return parameters;
    }
    
    private IdentNode verifyArrowParameter(final Expression param, final int index, final int paramLine) {
        final String contextString = "function parameter";
        if (param instanceof IdentNode) {
            final IdentNode ident = (IdentNode)param;
            this.verifyIdent(ident, "function parameter");
            final ParserContextFunctionNode currentFunction = this.lc.getCurrentFunction();
            if (currentFunction != null) {
                currentFunction.addParameterBinding(ident);
            }
            return ident;
        }
        if (param.isTokenType(TokenType.ASSIGN)) {
            final Expression lhs = ((BinaryNode)param).lhs();
            final long paramToken = lhs.getToken();
            final Expression initializer = ((BinaryNode)param).rhs();
            if (lhs instanceof IdentNode) {
                final IdentNode ident2 = (IdentNode)lhs;
                final ParserContextFunctionNode currentFunction2 = this.lc.getCurrentFunction();
                if (currentFunction2 != null) {
                    if (this.env._parse_only) {
                        currentFunction2.addParameterExpression(ident2, param);
                    }
                    else {
                        final BinaryNode test = new BinaryNode(Token.recast(paramToken, TokenType.EQ_STRICT), ident2, newUndefinedLiteral(paramToken, this.finish));
                        final TernaryNode value = new TernaryNode(Token.recast(paramToken, TokenType.TERNARY), test, new JoinPredecessorExpression(initializer), new JoinPredecessorExpression(ident2));
                        final BinaryNode assignment = new BinaryNode(Token.recast(paramToken, TokenType.ASSIGN), ident2, value);
                        this.lc.getFunctionBody(currentFunction2).appendStatement(new ExpressionStatement(paramLine, assignment.getToken(), assignment.getFinish(), assignment));
                    }
                    currentFunction2.addParameterBinding(ident2);
                    currentFunction2.setSimpleParameterList(false);
                }
                return ident2;
            }
            if (this.isDestructuringLhs(lhs)) {
                final IdentNode ident2 = this.createIdentNode(paramToken, param.getFinish(), String.format("arguments[%d]", index)).setIsDestructuredParameter().setIsDefaultParameter();
                this.verifyDestructuringParameterBindingPattern(param, paramToken, paramLine, "function parameter");
                final ParserContextFunctionNode currentFunction2 = this.lc.getCurrentFunction();
                if (currentFunction2 != null) {
                    if (this.env._parse_only) {
                        currentFunction2.addParameterExpression(ident2, param);
                    }
                    else {
                        final BinaryNode test = new BinaryNode(Token.recast(paramToken, TokenType.EQ_STRICT), ident2, newUndefinedLiteral(paramToken, this.finish));
                        final TernaryNode value = new TernaryNode(Token.recast(paramToken, TokenType.TERNARY), test, new JoinPredecessorExpression(initializer), new JoinPredecessorExpression(ident2));
                        final BinaryNode assignment = new BinaryNode(Token.recast(paramToken, TokenType.ASSIGN), param, value);
                        this.lc.getFunctionBody(currentFunction2).appendStatement(new ExpressionStatement(paramLine, assignment.getToken(), assignment.getFinish(), assignment));
                    }
                }
                return ident2;
            }
        }
        else if (this.isDestructuringLhs(param)) {
            final long paramToken2 = param.getToken();
            final IdentNode ident3 = this.createIdentNode(paramToken2, param.getFinish(), String.format("arguments[%d]", index)).setIsDestructuredParameter();
            this.verifyDestructuringParameterBindingPattern(param, paramToken2, paramLine, "function parameter");
            final ParserContextFunctionNode currentFunction3 = this.lc.getCurrentFunction();
            if (currentFunction3 != null) {
                if (this.env._parse_only) {
                    currentFunction3.addParameterExpression(ident3, param);
                }
                else {
                    final BinaryNode assignment2 = new BinaryNode(Token.recast(paramToken2, TokenType.ASSIGN), param, ident3);
                    this.lc.getFunctionBody(currentFunction3).appendStatement(new ExpressionStatement(paramLine, assignment2.getToken(), assignment2.getFinish(), assignment2));
                }
            }
            return ident3;
        }
        throw this.error(AbstractParser.message("invalid.arrow.parameter", new String[0]), param.getToken());
    }
    
    private boolean checkNoLineTerminator() {
        assert this.type == TokenType.ARROW;
        if (this.last == TokenType.RPAREN) {
            return true;
        }
        if (this.last == TokenType.IDENT) {
            return true;
        }
        int i = this.k - 1;
        while (i >= 0) {
            final TokenType t = this.T(i);
            switch (t) {
                case RPAREN:
                case IDENT: {
                    return true;
                }
                case EOL: {
                    return false;
                }
                case COMMENT: {
                    --i;
                    continue;
                }
                default: {
                    return t.getKind() == TokenKind.FUTURESTRICT;
                }
            }
        }
        return false;
    }
    
    private boolean isRestParameterEndOfArrowFunctionParameterList() {
        assert this.type == TokenType.ELLIPSIS;
        int i = 1;
        while (true) {
            TokenType t = this.T(this.k + i++);
            if (t == TokenType.IDENT) {
                while (true) {
                    t = this.T(this.k + i++);
                    if (t == TokenType.RPAREN) {
                        while (true) {
                            t = this.T(this.k + i++);
                            if (t == TokenType.ARROW) {
                                return true;
                            }
                            if (t != TokenType.COMMENT) {
                                return false;
                            }
                        }
                    }
                    else {
                        if (t != TokenType.EOL && t != TokenType.COMMENT) {
                            return false;
                        }
                        continue;
                    }
                }
            }
            else {
                if (t != TokenType.EOL && t != TokenType.COMMENT) {
                    return false;
                }
                continue;
            }
        }
    }
    
    private void endOfLine() {
        switch (this.type) {
            case EOL:
            case SEMICOLON: {
                this.next();
                break;
            }
            case EOF:
            case RBRACE:
            case RPAREN:
            case RBRACKET: {
                break;
            }
            default: {
                if (this.last != TokenType.EOL) {
                    this.expect(TokenType.SEMICOLON);
                    break;
                }
                break;
            }
        }
    }
    
    private Expression templateLiteral() {
        assert this.type == TokenType.TEMPLATE_HEAD;
        final boolean noSubstitutionTemplate = this.type == TokenType.TEMPLATE;
        long lastLiteralToken = this.token;
        LiteralNode<?> literal = this.getLiteral();
        if (noSubstitutionTemplate) {
            return literal;
        }
        if (this.env._parse_only) {
            final List<Expression> exprs = new ArrayList<Expression>();
            exprs.add(literal);
            TokenType lastLiteralType;
            do {
                final Expression expression = this.expression();
                if (this.type != TokenType.TEMPLATE_MIDDLE && this.type != TokenType.TEMPLATE_TAIL) {
                    throw this.error(AbstractParser.message("unterminated.template.expression", new String[0]), this.token);
                }
                exprs.add(expression);
                lastLiteralType = this.type;
                literal = this.getLiteral();
                exprs.add(literal);
            } while (lastLiteralType == TokenType.TEMPLATE_MIDDLE);
            return new TemplateLiteral(exprs);
        }
        Expression concat = literal;
        TokenType lastLiteralType;
        do {
            final Expression expression = this.expression();
            if (this.type != TokenType.TEMPLATE_MIDDLE && this.type != TokenType.TEMPLATE_TAIL) {
                throw this.error(AbstractParser.message("unterminated.template.expression", new String[0]), this.token);
            }
            concat = new BinaryNode(Token.recast(lastLiteralToken, TokenType.ADD), concat, expression);
            lastLiteralType = this.type;
            lastLiteralToken = this.token;
            literal = this.getLiteral();
            concat = new BinaryNode(Token.recast(lastLiteralToken, TokenType.ADD), concat, literal);
        } while (lastLiteralType == TokenType.TEMPLATE_MIDDLE);
        return concat;
    }
    
    private List<Expression> templateLiteralArgumentList() {
        assert this.type == TokenType.TEMPLATE_HEAD;
        final ArrayList<Expression> argumentList = new ArrayList<Expression>();
        final ArrayList<Expression> rawStrings = new ArrayList<Expression>();
        final ArrayList<Expression> cookedStrings = new ArrayList<Expression>();
        argumentList.add(null);
        final long templateToken = this.token;
        final boolean hasSubstitutions = this.type == TokenType.TEMPLATE_HEAD;
        this.addTemplateLiteralString(rawStrings, cookedStrings);
        if (hasSubstitutions) {
            TokenType lastLiteralType;
            do {
                final Expression expression = this.expression();
                if (this.type != TokenType.TEMPLATE_MIDDLE && this.type != TokenType.TEMPLATE_TAIL) {
                    throw this.error(AbstractParser.message("unterminated.template.expression", new String[0]), this.token);
                }
                argumentList.add(expression);
                lastLiteralType = this.type;
                this.addTemplateLiteralString(rawStrings, cookedStrings);
            } while (lastLiteralType == TokenType.TEMPLATE_MIDDLE);
        }
        final LiteralNode<Expression[]> rawStringArray = LiteralNode.newInstance(templateToken, this.finish, rawStrings);
        final LiteralNode<Expression[]> cookedStringArray = LiteralNode.newInstance(templateToken, this.finish, cookedStrings);
        if (!this.env._parse_only) {
            final RuntimeNode templateObject = new RuntimeNode(templateToken, this.finish, RuntimeNode.Request.GET_TEMPLATE_OBJECT, new Expression[] { rawStringArray, cookedStringArray });
            argumentList.set(0, templateObject);
        }
        else {
            argumentList.set(0, rawStringArray);
        }
        return optimizeList(argumentList);
    }
    
    private void addTemplateLiteralString(final ArrayList<Expression> rawStrings, final ArrayList<Expression> cookedStrings) {
        final long stringToken = this.token;
        final String rawString = this.lexer.valueOfRawString(stringToken);
        final String cookedString = (String)this.getValue();
        this.next();
        rawStrings.add(LiteralNode.newInstance(stringToken, this.finish, rawString));
        cookedStrings.add(LiteralNode.newInstance(stringToken, this.finish, cookedString));
    }
    
    private FunctionNode module(final String moduleName) {
        final boolean oldStrictMode = this.isStrictMode;
        try {
            this.isStrictMode = true;
            final int functionStart = Math.min(Token.descPosition(Token.withDelimiter(this.token)), this.finish);
            final long functionToken = Token.toDesc(TokenType.FUNCTION, functionStart, this.source.getLength() - functionStart);
            final int functionLine = this.line;
            final IdentNode ident = new IdentNode(functionToken, Token.descPosition(functionToken), moduleName);
            final ParserContextFunctionNode script = this.createParserContextFunctionNode(ident, functionToken, FunctionNode.Kind.MODULE, functionLine, Collections.emptyList());
            this.lc.push(script);
            final ParserContextModuleNode module = new ParserContextModuleNode(moduleName);
            this.lc.push(module);
            final ParserContextBlockNode body = this.newBlock();
            this.functionDeclarations = new ArrayList<Statement>();
            this.moduleBody();
            this.addFunctionDeclarations(script);
            this.functionDeclarations = null;
            this.restoreBlock(body);
            body.setFlag(1);
            final Block programBody = new Block(functionToken, this.finish, body.getFlags() | 0x10 | 0x20, body.getStatements());
            this.lc.pop(module);
            this.lc.pop(script);
            script.setLastToken(this.token);
            this.expect(TokenType.EOF);
            script.setModule(module.createModule());
            return this.createFunctionNode(script, functionToken, ident, Collections.emptyList(), FunctionNode.Kind.MODULE, functionLine, programBody);
        }
        finally {
            this.isStrictMode = oldStrictMode;
        }
    }
    
    private void moduleBody() {
        while (this.type != TokenType.EOF) {
            switch (this.type) {
                case IMPORT: {
                    this.importDeclaration();
                    continue;
                }
                case EXPORT: {
                    this.exportDeclaration();
                    continue;
                }
                default: {
                    this.statement(true, 0, false, false);
                    continue;
                }
            }
        }
    }
    
    private void importDeclaration() {
        final int startPosition = this.start;
        this.expect(TokenType.IMPORT);
        final ParserContextModuleNode module = this.lc.getCurrentModule();
        if (this.type == TokenType.STRING || this.type == TokenType.ESCSTRING) {
            final IdentNode moduleSpecifier = this.createIdentNode(this.token, this.finish, (String)this.getValue());
            this.next();
            module.addModuleRequest(moduleSpecifier);
        }
        else {
            List<Module.ImportEntry> importEntries;
            if (this.type == TokenType.MUL) {
                importEntries = Collections.singletonList(this.nameSpaceImport(startPosition));
            }
            else if (this.type == TokenType.LBRACE) {
                importEntries = this.namedImports(startPosition);
            }
            else {
                if (!this.isBindingIdentifier()) {
                    throw this.error(AbstractParser.message("expected.import", new String[0]));
                }
                final IdentNode importedDefaultBinding = this.bindingIdentifier("ImportedBinding");
                final Module.ImportEntry defaultImport = Module.ImportEntry.importSpecifier(importedDefaultBinding, startPosition, this.finish);
                if (this.type == TokenType.COMMARIGHT) {
                    this.next();
                    importEntries = new ArrayList<Module.ImportEntry>();
                    if (this.type == TokenType.MUL) {
                        importEntries.add(this.nameSpaceImport(startPosition));
                    }
                    else {
                        if (this.type != TokenType.LBRACE) {
                            throw this.error(AbstractParser.message("expected.named.import", new String[0]));
                        }
                        importEntries.addAll(this.namedImports(startPosition));
                    }
                }
                else {
                    importEntries = Collections.singletonList(defaultImport);
                }
            }
            final IdentNode moduleSpecifier2 = this.fromClause();
            module.addModuleRequest(moduleSpecifier2);
            for (final Module.ImportEntry importEntry : importEntries) {
                module.addImportEntry(importEntry.withFrom(moduleSpecifier2, this.finish));
            }
        }
        this.expect(TokenType.SEMICOLON);
    }
    
    private Module.ImportEntry nameSpaceImport(final int startPosition) {
        assert this.type == TokenType.MUL;
        final IdentNode starName = this.createIdentNode(Token.recast(this.token, TokenType.IDENT), this.finish, "*");
        this.next();
        final long asToken = this.token;
        final String as = (String)this.expectValue(TokenType.IDENT);
        if (!"as".equals(as)) {
            throw this.error(AbstractParser.message("expected.as", new String[0]), asToken);
        }
        final IdentNode localNameSpace = this.bindingIdentifier("ImportedBinding");
        return Module.ImportEntry.importSpecifier(starName, localNameSpace, startPosition, this.finish);
    }
    
    private List<Module.ImportEntry> namedImports(final int startPosition) {
        assert this.type == TokenType.LBRACE;
        this.next();
        final List<Module.ImportEntry> importEntries = new ArrayList<Module.ImportEntry>();
        while (this.type != TokenType.RBRACE) {
            final boolean bindingIdentifier = this.isBindingIdentifier();
            final long nameToken = this.token;
            final IdentNode importName = this.getIdentifierName();
            if (this.type == TokenType.IDENT && "as".equals(this.getValue())) {
                this.next();
                final IdentNode localName = this.bindingIdentifier("ImportedBinding");
                importEntries.add(Module.ImportEntry.importSpecifier(importName, localName, startPosition, this.finish));
            }
            else {
                if (!bindingIdentifier) {
                    throw this.error(AbstractParser.message("expected.binding.identifier", new String[0]), nameToken);
                }
                importEntries.add(Module.ImportEntry.importSpecifier(importName, startPosition, this.finish));
            }
            if (this.type != TokenType.COMMARIGHT) {
                break;
            }
            this.next();
        }
        this.expect(TokenType.RBRACE);
        return importEntries;
    }
    
    private IdentNode fromClause() {
        final long fromToken = this.token;
        final String name = (String)this.expectValue(TokenType.IDENT);
        if (!"from".equals(name)) {
            throw this.error(AbstractParser.message("expected.from", new String[0]), fromToken);
        }
        if (this.type == TokenType.STRING || this.type == TokenType.ESCSTRING) {
            final IdentNode moduleSpecifier = this.createIdentNode(Token.recast(this.token, TokenType.IDENT), this.finish, (String)this.getValue());
            this.next();
            return moduleSpecifier;
        }
        throw this.error(this.expectMessage(TokenType.STRING));
    }
    
    private void exportDeclaration() {
        this.expect(TokenType.EXPORT);
        final int startPosition = this.start;
        final ParserContextModuleNode module = this.lc.getCurrentModule();
        switch (this.type) {
            case MUL: {
                final IdentNode starName = this.createIdentNode(Token.recast(this.token, TokenType.IDENT), this.finish, "*");
                this.next();
                final IdentNode moduleRequest = this.fromClause();
                this.expect(TokenType.SEMICOLON);
                module.addModuleRequest(moduleRequest);
                module.addStarExportEntry(Module.ExportEntry.exportStarFrom(starName, moduleRequest, startPosition, this.finish));
                break;
            }
            case LBRACE: {
                final List<Module.ExportEntry> exportEntries = this.exportClause(startPosition);
                if (this.type == TokenType.IDENT && "from".equals(this.getValue())) {
                    final IdentNode moduleRequest = this.fromClause();
                    module.addModuleRequest(moduleRequest);
                    for (final Module.ExportEntry exportEntry : exportEntries) {
                        module.addIndirectExportEntry(exportEntry.withFrom(moduleRequest, this.finish));
                    }
                }
                else {
                    for (final Module.ExportEntry exportEntry2 : exportEntries) {
                        module.addLocalExportEntry(exportEntry2);
                    }
                }
                this.expect(TokenType.SEMICOLON);
                break;
            }
            case DEFAULT: {
                final IdentNode defaultName = this.createIdentNode(Token.recast(this.token, TokenType.IDENT), this.finish, "default");
                this.next();
                final int lineNumber = this.line;
                final long rhsToken = this.token;
                Expression assignmentExpression = null;
                IdentNode ident = null;
                boolean declaration = false;
                switch (this.type) {
                    case FUNCTION: {
                        assignmentExpression = this.functionExpression(false, true);
                        ident = ((FunctionNode)assignmentExpression).getIdent();
                        declaration = true;
                        break;
                    }
                    case CLASS: {
                        assignmentExpression = this.classDeclaration(true);
                        ident = ((ClassNode)assignmentExpression).getIdent();
                        declaration = true;
                        break;
                    }
                    default: {
                        assignmentExpression = this.assignmentExpression(false);
                        ident = null;
                        declaration = false;
                        break;
                    }
                }
                if (ident != null) {
                    module.addLocalExportEntry(Module.ExportEntry.exportDefault(defaultName, ident, startPosition, this.finish));
                    break;
                }
                ident = this.createIdentNode(Token.recast(rhsToken, TokenType.IDENT), this.finish, "*default*");
                this.lc.appendStatementToCurrentNode(new VarNode(lineNumber, Token.recast(rhsToken, TokenType.LET), this.finish, ident, assignmentExpression));
                if (!declaration) {
                    this.expect(TokenType.SEMICOLON);
                }
                module.addLocalExportEntry(Module.ExportEntry.exportDefault(defaultName, ident, startPosition, this.finish));
                break;
            }
            case VAR:
            case LET:
            case CONST: {
                final List<Statement> statements = this.lc.getCurrentBlock().getStatements();
                final int previousEnd = statements.size();
                this.variableStatement(this.type);
                for (final Statement statement : statements.subList(previousEnd, statements.size())) {
                    if (statement instanceof VarNode) {
                        module.addLocalExportEntry(Module.ExportEntry.exportSpecifier(((VarNode)statement).getName(), startPosition, this.finish));
                    }
                }
                break;
            }
            case CLASS: {
                final ClassNode classDeclaration = this.classDeclaration(false);
                module.addLocalExportEntry(Module.ExportEntry.exportSpecifier(classDeclaration.getIdent(), startPosition, this.finish));
                break;
            }
            case FUNCTION: {
                final FunctionNode functionDeclaration = (FunctionNode)this.functionExpression(true, true);
                module.addLocalExportEntry(Module.ExportEntry.exportSpecifier(functionDeclaration.getIdent(), startPosition, this.finish));
                break;
            }
            default: {
                throw this.error(AbstractParser.message("invalid.export", new String[0]), this.token);
            }
        }
    }
    
    private List<Module.ExportEntry> exportClause(final int startPosition) {
        assert this.type == TokenType.LBRACE;
        this.next();
        final List<Module.ExportEntry> exports = new ArrayList<Module.ExportEntry>();
        while (this.type != TokenType.RBRACE) {
            final IdentNode localName = this.getIdentifierName();
            if (this.type == TokenType.IDENT && "as".equals(this.getValue())) {
                this.next();
                final IdentNode exportName = this.getIdentifierName();
                exports.add(Module.ExportEntry.exportSpecifier(exportName, localName, startPosition, this.finish));
            }
            else {
                exports.add(Module.ExportEntry.exportSpecifier(localName, startPosition, this.finish));
            }
            if (this.type != TokenType.COMMARIGHT) {
                break;
            }
            this.next();
        }
        this.expect(TokenType.RBRACE);
        return exports;
    }
    
    @Override
    public String toString() {
        return "'JavaScript Parsing'";
    }
    
    private static void markEval(final ParserContext lc) {
        final Iterator<ParserContextFunctionNode> iter = lc.getFunctions();
        boolean flaggedCurrentFn = false;
        while (iter.hasNext()) {
            final ParserContextFunctionNode fn = iter.next();
            if (!flaggedCurrentFn) {
                fn.setFlag(32);
                flaggedCurrentFn = true;
                if (fn.getKind() == FunctionNode.Kind.ARROW) {
                    markThis(lc);
                    markNewTarget(lc);
                }
            }
            else {
                fn.setFlag(64);
            }
            final ParserContextBlockNode body = lc.getFunctionBody(fn);
            body.setFlag(1);
            fn.setFlag(128);
        }
    }
    
    private void prependStatement(final Statement statement) {
        this.lc.prependStatementToCurrentNode(statement);
    }
    
    private void appendStatement(final Statement statement) {
        this.lc.appendStatementToCurrentNode(statement);
    }
    
    private static void markSuperCall(final ParserContext lc) {
        final Iterator<ParserContextFunctionNode> iter = lc.getFunctions();
        while (iter.hasNext()) {
            final ParserContextFunctionNode fn = iter.next();
            if (fn.getKind() != FunctionNode.Kind.ARROW) {
                assert fn.isSubclassConstructor();
                fn.setFlag(524288);
                break;
            }
        }
    }
    
    private ParserContextFunctionNode getCurrentNonArrowFunction() {
        final Iterator<ParserContextFunctionNode> iter = this.lc.getFunctions();
        while (iter.hasNext()) {
            final ParserContextFunctionNode fn = iter.next();
            if (fn.getKind() != FunctionNode.Kind.ARROW) {
                return fn;
            }
        }
        return null;
    }
    
    private static void markThis(final ParserContext lc) {
        final Iterator<ParserContextFunctionNode> iter = lc.getFunctions();
        while (iter.hasNext()) {
            final ParserContextFunctionNode fn = iter.next();
            fn.setFlag(32768);
            if (fn.getKind() != FunctionNode.Kind.ARROW) {
                break;
            }
        }
    }
    
    private static void markNewTarget(final ParserContext lc) {
        final Iterator<ParserContextFunctionNode> iter = lc.getFunctions();
        while (iter.hasNext()) {
            final ParserContextFunctionNode fn = iter.next();
            if (fn.getKind() != FunctionNode.Kind.ARROW) {
                if (!fn.isProgram()) {
                    fn.setFlag(33554432);
                    break;
                }
                break;
            }
        }
    }
    
    private boolean inGeneratorFunction() {
        return this.lc.getCurrentFunction().getKind() == FunctionNode.Kind.GENERATOR;
    }
    
    static {
        ARGUMENTS_NAME = CompilerConstants.ARGUMENTS_VAR.symbolName();
    }
    
    private static final class ClassElementKey
    {
        private final boolean isStatic;
        private final String propertyName;
        
        private ClassElementKey(final boolean isStatic, final String propertyName) {
            this.isStatic = isStatic;
            this.propertyName = propertyName;
        }
        
        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = 31 * result + (this.isStatic ? 1231 : 1237);
            result = 31 * result + ((this.propertyName == null) ? 0 : this.propertyName.hashCode());
            return result;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj instanceof ClassElementKey) {
                final ClassElementKey other = (ClassElementKey)obj;
                return this.isStatic == other.isStatic && Objects.equals(this.propertyName, other.propertyName);
            }
            return false;
        }
    }
    
    private static final class ForVariableDeclarationListResult
    {
        Expression missingAssignment;
        long declarationWithInitializerToken;
        Expression init;
        Expression firstBinding;
        Expression secondBinding;
        
        void recordMissingAssignment(final Expression binding) {
            if (this.missingAssignment == null) {
                this.missingAssignment = binding;
            }
        }
        
        void recordDeclarationWithInitializer(final long token) {
            if (this.declarationWithInitializerToken == 0L) {
                this.declarationWithInitializerToken = token;
            }
        }
        
        void addBinding(final Expression binding) {
            if (this.firstBinding == null) {
                this.firstBinding = binding;
            }
            else if (this.secondBinding == null) {
                this.secondBinding = binding;
            }
        }
        
        void addAssignment(final Expression assignment) {
            if (this.init == null) {
                this.init = assignment;
            }
            else {
                this.init = new BinaryNode(Token.recast(this.init.getToken(), TokenType.COMMARIGHT), this.init, assignment);
            }
        }
    }
    
    private abstract class VerifyDestructuringPatternNodeVisitor extends NodeVisitor<LexicalContext>
    {
        VerifyDestructuringPatternNodeVisitor(final LexicalContext lc) {
            super(lc);
        }
        
        @Override
        public boolean enterLiteralNode(final LiteralNode<?> literalNode) {
            if (!literalNode.isArray()) {
                return this.enterDefault(literalNode);
            }
            if (((LiteralNode.ArrayLiteralNode)literalNode).hasSpread() && ((LiteralNode.ArrayLiteralNode)literalNode).hasTrailingComma()) {
                throw Parser.this.error("Rest element must be last", literalNode.getElementExpressions().get(literalNode.getElementExpressions().size() - 1).getToken());
            }
            boolean restElement = false;
            for (final Expression element : literalNode.getElementExpressions()) {
                if (element != null) {
                    if (restElement) {
                        throw Parser.this.error("Unexpected element after rest element", element.getToken());
                    }
                    if (element.isTokenType(TokenType.SPREAD_ARRAY)) {
                        restElement = true;
                        final Expression lvalue = ((UnaryNode)element).getExpression();
                        this.verifySpreadElement(lvalue);
                    }
                    element.accept(this);
                }
            }
            return false;
        }
        
        protected abstract void verifySpreadElement(final Expression lvalue);
        
        @Override
        public boolean enterObjectNode(final ObjectNode objectNode) {
            return true;
        }
        
        @Override
        public boolean enterPropertyNode(final PropertyNode propertyNode) {
            if (propertyNode.getValue() != null) {
                propertyNode.getValue().accept(this);
                return false;
            }
            return this.enterDefault(propertyNode);
        }
        
        @Override
        public boolean enterBinaryNode(final BinaryNode binaryNode) {
            if (binaryNode.isTokenType(TokenType.ASSIGN)) {
                binaryNode.lhs().accept(this);
                return false;
            }
            return this.enterDefault(binaryNode);
        }
        
        @Override
        public boolean enterUnaryNode(final UnaryNode unaryNode) {
            return unaryNode.isTokenType(TokenType.SPREAD_ARRAY) || this.enterDefault(unaryNode);
        }
    }
    
    private static class PropertyFunction
    {
        final Expression key;
        final FunctionNode functionNode;
        final boolean computed;
        
        PropertyFunction(final Expression key, final FunctionNode function, final boolean computed) {
            this.key = key;
            this.functionNode = function;
            this.computed = computed;
        }
    }
    
    private static class ParserState implements Serializable
    {
        private final int position;
        private final int line;
        private final int linePosition;
        private static final long serialVersionUID = -2382565130754093694L;
        
        ParserState(final int position, final int line, final int linePosition) {
            this.position = position;
            this.line = line;
            this.linePosition = linePosition;
        }
        
        Lexer createLexer(final Source source, final Lexer lexer, final TokenStream stream, final boolean scripting, final boolean es6) {
            final Lexer newLexer = new Lexer(source, this.position, lexer.limit - this.position, stream, scripting, es6, true);
            newLexer.restoreState(new Lexer.State(this.position, Integer.MAX_VALUE, this.line, -1, this.linePosition, TokenType.SEMICOLON));
            return newLexer;
        }
    }
}
