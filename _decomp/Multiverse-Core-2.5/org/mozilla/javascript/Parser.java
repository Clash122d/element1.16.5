// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.io.BufferedReader;
import org.mozilla.javascript.ast.ErrorNode;
import org.mozilla.javascript.ast.ObjectProperty;
import org.mozilla.javascript.ast.GeneratorExpression;
import org.mozilla.javascript.ast.GeneratorExpressionLoop;
import org.mozilla.javascript.ast.ArrayComprehension;
import org.mozilla.javascript.ast.ArrayComprehensionLoop;
import org.mozilla.javascript.ast.RegExpLiteral;
import org.mozilla.javascript.ast.NumberLiteral;
import org.mozilla.javascript.ast.XmlElemRef;
import org.mozilla.javascript.ast.XmlPropRef;
import org.mozilla.javascript.ast.XmlMemberGet;
import org.mozilla.javascript.ast.XmlRef;
import org.mozilla.javascript.ast.PropertyGet;
import org.mozilla.javascript.ast.FunctionCall;
import org.mozilla.javascript.ast.ElementGet;
import org.mozilla.javascript.ast.XmlDotQuery;
import org.mozilla.javascript.ast.NewExpression;
import org.mozilla.javascript.ast.XmlExpression;
import org.mozilla.javascript.ast.XmlFragment;
import org.mozilla.javascript.ast.XmlString;
import org.mozilla.javascript.ast.XmlLiteral;
import org.mozilla.javascript.ast.ConditionalExpression;
import org.mozilla.javascript.ast.Symbol;
import org.mozilla.javascript.ast.LetNode;
import org.mozilla.javascript.ast.VariableInitializer;
import org.mozilla.javascript.ast.DestructuringForm;
import org.mozilla.javascript.ast.Label;
import org.mozilla.javascript.ast.UnaryExpression;
import org.mozilla.javascript.ast.Yield;
import org.mozilla.javascript.ast.WithStatement;
import org.mozilla.javascript.ast.ContinueStatement;
import org.mozilla.javascript.ast.BreakStatement;
import org.mozilla.javascript.ast.ThrowStatement;
import org.mozilla.javascript.ast.CatchClause;
import org.mozilla.javascript.ast.TryStatement;
import org.mozilla.javascript.ast.ForLoop;
import org.mozilla.javascript.ast.ForInLoop;
import org.mozilla.javascript.ast.DoLoop;
import org.mozilla.javascript.ast.WhileLoop;
import org.mozilla.javascript.ast.SwitchCase;
import org.mozilla.javascript.ast.IfStatement;
import org.mozilla.javascript.ast.KeywordLiteral;
import org.mozilla.javascript.ast.VariableDeclaration;
import org.mozilla.javascript.ast.EmptyStatement;
import org.mozilla.javascript.ast.Assignment;
import org.mozilla.javascript.ast.InfixExpression;
import org.mozilla.javascript.ast.ObjectLiteral;
import org.mozilla.javascript.ast.ArrayLiteral;
import org.mozilla.javascript.ast.EmptyExpression;
import org.mozilla.javascript.ast.ParenthesizedExpression;
import org.mozilla.javascript.ast.Name;
import java.util.Set;
import java.util.HashMap;
import java.util.HashSet;
import org.mozilla.javascript.ast.StringLiteral;
import org.mozilla.javascript.ast.ExpressionStatement;
import org.mozilla.javascript.ast.ReturnStatement;
import org.mozilla.javascript.ast.Block;
import org.mozilla.javascript.ast.FunctionNode;
import java.util.Iterator;
import java.io.Reader;
import org.mozilla.javascript.ast.AstRoot;
import org.mozilla.javascript.ast.SwitchStatement;
import java.io.IOException;
import java.util.ArrayList;
import org.mozilla.javascript.ast.AstNode;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.Loop;
import java.util.Map;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.ast.LabeledStatement;
import org.mozilla.javascript.ast.Comment;
import java.util.List;
import org.mozilla.javascript.ast.IdeErrorReporter;

public class Parser
{
    public static final int ARGC_LIMIT = 65536;
    static final int CLEAR_TI_MASK = 65535;
    static final int TI_AFTER_EOL = 65536;
    static final int TI_CHECK_LABEL = 131072;
    CompilerEnvirons compilerEnv;
    private ErrorReporter errorReporter;
    private IdeErrorReporter errorCollector;
    private String sourceURI;
    private char[] sourceChars;
    boolean calledByCompileFunction;
    private boolean parseFinished;
    private TokenStream ts;
    private int currentFlaggedToken;
    private int currentToken;
    private int syntaxErrorCount;
    private List<Comment> scannedComments;
    private Comment currentJsDocComment;
    protected int nestingOfFunction;
    private LabeledStatement currentLabel;
    private boolean inDestructuringAssignment;
    protected boolean inUseStrictDirective;
    ScriptNode currentScriptOrFn;
    Scope currentScope;
    private int endFlags;
    private boolean inForInit;
    private Map<String, LabeledStatement> labelSet;
    private List<Loop> loopSet;
    private List<Jump> loopAndSwitchSet;
    private int prevNameTokenStart;
    private String prevNameTokenString;
    private int prevNameTokenLineno;
    private boolean defaultUseStrictDirective;
    private static final int PROP_ENTRY = 1;
    private static final int GET_ENTRY = 2;
    private static final int SET_ENTRY = 4;
    private static final int METHOD_ENTRY = 8;
    
    public Parser() {
        this(new CompilerEnvirons());
    }
    
    public Parser(final CompilerEnvirons compilerEnv) {
        this(compilerEnv, compilerEnv.getErrorReporter());
    }
    
    public Parser(final CompilerEnvirons compilerEnv, final ErrorReporter errorReporter) {
        this.currentFlaggedToken = 0;
        this.prevNameTokenString = "";
        this.compilerEnv = compilerEnv;
        this.errorReporter = errorReporter;
        if (errorReporter instanceof IdeErrorReporter) {
            this.errorCollector = (IdeErrorReporter)errorReporter;
        }
    }
    
    void addStrictWarning(final String messageId, final String messageArg) {
        int beg = -1;
        int end = -1;
        if (this.ts != null) {
            beg = this.ts.tokenBeg;
            end = this.ts.tokenEnd - this.ts.tokenBeg;
        }
        this.addStrictWarning(messageId, messageArg, beg, end);
    }
    
    void addStrictWarning(final String messageId, final String messageArg, final int position, final int length) {
        if (this.compilerEnv.isStrictMode()) {
            this.addWarning(messageId, messageArg, position, length);
        }
    }
    
    void addWarning(final String messageId, final String messageArg) {
        int beg = -1;
        int end = -1;
        if (this.ts != null) {
            beg = this.ts.tokenBeg;
            end = this.ts.tokenEnd - this.ts.tokenBeg;
        }
        this.addWarning(messageId, messageArg, beg, end);
    }
    
    void addWarning(final String messageId, final int position, final int length) {
        this.addWarning(messageId, null, position, length);
    }
    
    void addWarning(final String messageId, final String messageArg, final int position, final int length) {
        final String message = this.lookupMessage(messageId, messageArg);
        if (this.compilerEnv.reportWarningAsError()) {
            this.addError(messageId, messageArg, position, length);
        }
        else if (this.errorCollector != null) {
            this.errorCollector.warning(message, this.sourceURI, position, length);
        }
        else {
            this.errorReporter.warning(message, this.sourceURI, this.ts.getLineno(), this.ts.getLine(), this.ts.getOffset());
        }
    }
    
    void addError(final String messageId) {
        this.addError(messageId, this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
    }
    
    void addError(final String messageId, final int position, final int length) {
        this.addError(messageId, null, position, length);
    }
    
    void addError(final String messageId, final String messageArg) {
        this.addError(messageId, messageArg, this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
    }
    
    void addError(final String messageId, final String messageArg, final int position, final int length) {
        ++this.syntaxErrorCount;
        final String message = this.lookupMessage(messageId, messageArg);
        if (this.errorCollector != null) {
            this.errorCollector.error(message, this.sourceURI, position, length);
        }
        else {
            int lineno = 1;
            int offset = 1;
            String line = "";
            if (this.ts != null) {
                lineno = this.ts.getLineno();
                line = this.ts.getLine();
                offset = this.ts.getOffset();
            }
            this.errorReporter.error(message, this.sourceURI, lineno, line, offset);
        }
    }
    
    private void addStrictWarning(final String messageId, final String messageArg, final int position, final int length, final int line, final String lineSource, final int lineOffset) {
        if (this.compilerEnv.isStrictMode()) {
            this.addWarning(messageId, messageArg, position, length, line, lineSource, lineOffset);
        }
    }
    
    private void addWarning(final String messageId, final String messageArg, final int position, final int length, final int line, final String lineSource, final int lineOffset) {
        final String message = this.lookupMessage(messageId, messageArg);
        if (this.compilerEnv.reportWarningAsError()) {
            this.addError(messageId, messageArg, position, length, line, lineSource, lineOffset);
        }
        else if (this.errorCollector != null) {
            this.errorCollector.warning(message, this.sourceURI, position, length);
        }
        else {
            this.errorReporter.warning(message, this.sourceURI, line, lineSource, lineOffset);
        }
    }
    
    private void addError(final String messageId, final String messageArg, final int position, final int length, final int line, final String lineSource, final int lineOffset) {
        ++this.syntaxErrorCount;
        final String message = this.lookupMessage(messageId, messageArg);
        if (this.errorCollector != null) {
            this.errorCollector.error(message, this.sourceURI, position, length);
        }
        else {
            this.errorReporter.error(message, this.sourceURI, line, lineSource, lineOffset);
        }
    }
    
    String lookupMessage(final String messageId) {
        return this.lookupMessage(messageId, null);
    }
    
    String lookupMessage(final String messageId, final String messageArg) {
        return (messageArg == null) ? ScriptRuntime.getMessage0(messageId) : ScriptRuntime.getMessage1(messageId, messageArg);
    }
    
    void reportError(final String messageId) {
        this.reportError(messageId, null);
    }
    
    void reportError(final String messageId, final String messageArg) {
        if (this.ts == null) {
            this.reportError(messageId, messageArg, 1, 1);
        }
        else {
            this.reportError(messageId, messageArg, this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
        }
    }
    
    void reportError(final String messageId, final int position, final int length) {
        this.reportError(messageId, null, position, length);
    }
    
    void reportError(final String messageId, final String messageArg, final int position, final int length) {
        this.addError(messageId, messageArg, position, length);
        if (!this.compilerEnv.recoverFromErrors()) {
            throw new ParserException((ParserException)null);
        }
    }
    
    private int getNodeEnd(final AstNode n) {
        return n.getPosition() + n.getLength();
    }
    
    private void recordComment(final int lineno, final String comment) {
        if (this.scannedComments == null) {
            this.scannedComments = new ArrayList<Comment>();
        }
        final Comment commentNode = new Comment(this.ts.tokenBeg, this.ts.getTokenLength(), this.ts.commentType, comment);
        if (this.ts.commentType == Token.CommentType.JSDOC && this.compilerEnv.isRecordingLocalJsDocComments()) {
            this.currentJsDocComment = commentNode;
        }
        commentNode.setLineno(lineno);
        this.scannedComments.add(commentNode);
    }
    
    private Comment getAndResetJsDoc() {
        final Comment saved = this.currentJsDocComment;
        this.currentJsDocComment = null;
        return saved;
    }
    
    private int getNumberOfEols(final String comment) {
        int lines = 0;
        for (int i = comment.length() - 1; i >= 0; --i) {
            if (comment.charAt(i) == '\n') {
                ++lines;
            }
        }
        return lines;
    }
    
    private int peekToken() throws IOException {
        if (this.currentFlaggedToken != 0) {
            return this.currentToken;
        }
        int lineno = this.ts.getLineno();
        int tt = this.ts.getToken();
        boolean sawEOL = false;
        while (tt == 1 || tt == 162) {
            if (tt == 1) {
                ++lineno;
                sawEOL = true;
            }
            else if (this.compilerEnv.isRecordingComments()) {
                final String comment = this.ts.getAndResetCurrentComment();
                this.recordComment(lineno, comment);
                lineno += this.getNumberOfEols(comment);
            }
            tt = this.ts.getToken();
        }
        this.currentToken = tt;
        this.currentFlaggedToken = (tt | (sawEOL ? 65536 : 0));
        return this.currentToken;
    }
    
    private int peekFlaggedToken() throws IOException {
        this.peekToken();
        return this.currentFlaggedToken;
    }
    
    private void consumeToken() {
        this.currentFlaggedToken = 0;
    }
    
    private int nextToken() throws IOException {
        final int tt = this.peekToken();
        this.consumeToken();
        return tt;
    }
    
    private int nextFlaggedToken() throws IOException {
        this.peekToken();
        final int ttFlagged = this.currentFlaggedToken;
        this.consumeToken();
        return ttFlagged;
    }
    
    private boolean matchToken(final int toMatch) throws IOException {
        if (this.peekToken() != toMatch) {
            return false;
        }
        this.consumeToken();
        return true;
    }
    
    private int peekTokenOrEOL() throws IOException {
        int tt = this.peekToken();
        if ((this.currentFlaggedToken & 0x10000) != 0x0) {
            tt = 1;
        }
        return tt;
    }
    
    private boolean mustMatchToken(final int toMatch, final String messageId) throws IOException {
        return this.mustMatchToken(toMatch, messageId, this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
    }
    
    private boolean mustMatchToken(final int toMatch, final String msgId, final int pos, final int len) throws IOException {
        if (this.matchToken(toMatch)) {
            return true;
        }
        this.reportError(msgId, pos, len);
        return false;
    }
    
    private void mustHaveXML() {
        if (!this.compilerEnv.isXmlAvailable()) {
            this.reportError("msg.XML.not.available");
        }
    }
    
    public boolean eof() {
        return this.ts.eof();
    }
    
    boolean insideFunction() {
        return this.nestingOfFunction != 0;
    }
    
    void pushScope(final Scope scope) {
        final Scope parent = scope.getParentScope();
        if (parent != null) {
            if (parent != this.currentScope) {
                this.codeBug();
            }
        }
        else {
            this.currentScope.addChildScope(scope);
        }
        this.currentScope = scope;
    }
    
    void popScope() {
        this.currentScope = this.currentScope.getParentScope();
    }
    
    private void enterLoop(final Loop loop) {
        if (this.loopSet == null) {
            this.loopSet = new ArrayList<Loop>();
        }
        this.loopSet.add(loop);
        if (this.loopAndSwitchSet == null) {
            this.loopAndSwitchSet = new ArrayList<Jump>();
        }
        this.loopAndSwitchSet.add(loop);
        this.pushScope(loop);
        if (this.currentLabel != null) {
            this.currentLabel.setStatement(loop);
            this.currentLabel.getFirstLabel().setLoop(loop);
            loop.setRelative(-this.currentLabel.getPosition());
        }
    }
    
    private void exitLoop() {
        final Loop loop = this.loopSet.remove(this.loopSet.size() - 1);
        this.loopAndSwitchSet.remove(this.loopAndSwitchSet.size() - 1);
        if (loop.getParent() != null) {
            loop.setRelative(loop.getParent().getPosition());
        }
        this.popScope();
    }
    
    private void enterSwitch(final SwitchStatement node) {
        if (this.loopAndSwitchSet == null) {
            this.loopAndSwitchSet = new ArrayList<Jump>();
        }
        this.loopAndSwitchSet.add(node);
    }
    
    private void exitSwitch() {
        this.loopAndSwitchSet.remove(this.loopAndSwitchSet.size() - 1);
    }
    
    public AstRoot parse(final String sourceString, final String sourceURI, final int lineno) {
        if (this.parseFinished) {
            throw new IllegalStateException("parser reused");
        }
        this.sourceURI = sourceURI;
        if (this.compilerEnv.isIdeMode()) {
            this.sourceChars = sourceString.toCharArray();
        }
        this.ts = new TokenStream(this, null, sourceString, lineno);
        try {
            return this.parse();
        }
        catch (final IOException iox) {
            throw new IllegalStateException();
        }
        finally {
            this.parseFinished = true;
        }
    }
    
    public AstRoot parse(final Reader sourceReader, final String sourceURI, final int lineno) throws IOException {
        if (this.parseFinished) {
            throw new IllegalStateException("parser reused");
        }
        if (this.compilerEnv.isIdeMode()) {
            return this.parse(this.readFully(sourceReader), sourceURI, lineno);
        }
        try {
            this.sourceURI = sourceURI;
            this.ts = new TokenStream(this, sourceReader, null, lineno);
            return this.parse();
        }
        finally {
            this.parseFinished = true;
        }
    }
    
    private AstRoot parse() throws IOException {
        final int pos = 0;
        final AstRoot astRoot;
        final AstRoot root = astRoot = new AstRoot(pos);
        this.currentScriptOrFn = astRoot;
        this.currentScope = astRoot;
        final int baseLineno = this.ts.lineno;
        int end = pos;
        boolean inDirectivePrologue = true;
        final boolean savedStrictMode = this.inUseStrictDirective;
        this.inUseStrictDirective = this.defaultUseStrictDirective;
        Label_0252: {
            Label_0061: {
                if (!this.inUseStrictDirective) {
                    break Label_0061;
                }
                root.setInStrictMode(true);
                try {
                    while (true) {
                        final int tt = this.peekToken();
                        if (tt <= 0) {
                            break;
                        }
                        AstNode n = null;
                        Label_0163: {
                            if (tt == 110) {
                                this.consumeToken();
                                try {
                                    n = this.function(this.calledByCompileFunction ? 2 : 1);
                                    break Label_0163;
                                }
                                catch (final ParserException e) {
                                    break;
                                }
                            }
                            n = this.statement();
                            if (inDirectivePrologue) {
                                final String directive = this.getDirective(n);
                                if (directive == null) {
                                    inDirectivePrologue = false;
                                }
                                else if (directive.equals("use strict")) {
                                    root.setInStrictMode(this.inUseStrictDirective = true);
                                }
                            }
                        }
                        end = this.getNodeEnd(n);
                        root.addChildToBack(n);
                        n.setParent(root);
                    }
                }
                catch (final StackOverflowError ex) {
                    final String msg = this.lookupMessage("msg.too.deep.parser.recursion");
                    if (!this.compilerEnv.isIdeMode()) {
                        throw Context.reportRuntimeError(msg, this.sourceURI, this.ts.lineno, null, 0);
                    }
                    break Label_0252;
                }
                finally {
                    this.inUseStrictDirective = savedStrictMode;
                }
            }
            this.inUseStrictDirective = savedStrictMode;
        }
        if (this.syntaxErrorCount != 0) {
            String msg2 = String.valueOf(this.syntaxErrorCount);
            msg2 = this.lookupMessage("msg.got.syntax.errors", msg2);
            if (!this.compilerEnv.isIdeMode()) {
                throw this.errorReporter.runtimeError(msg2, this.sourceURI, baseLineno, null, 0);
            }
        }
        if (this.scannedComments != null) {
            final int last = this.scannedComments.size() - 1;
            end = Math.max(end, this.getNodeEnd(this.scannedComments.get(last)));
            for (final Comment c : this.scannedComments) {
                root.addComment(c);
            }
        }
        root.setLength(end - pos);
        root.setSourceName(this.sourceURI);
        root.setBaseLineno(baseLineno);
        root.setEndLineno(this.ts.lineno);
        return root;
    }
    
    private AstNode parseFunctionBody(final int type, final FunctionNode fnNode) throws IOException {
        boolean isExpressionClosure = false;
        if (!this.matchToken(86)) {
            if (this.compilerEnv.getLanguageVersion() < 180 && type != 4) {
                this.reportError("msg.no.brace.body");
            }
            else {
                isExpressionClosure = true;
            }
        }
        final boolean isArrow = type == 4;
        ++this.nestingOfFunction;
        final int pos = this.ts.tokenBeg;
        final Block pn = new Block(pos);
        boolean inDirectivePrologue = true;
        final boolean savedStrictMode = this.inUseStrictDirective;
        pn.setLineno(this.ts.lineno);
        Label_0373: {
            try {
                if (isExpressionClosure) {
                    final ReturnStatement n = new ReturnStatement(this.ts.lineno);
                    n.setReturnValue(this.assignExpr());
                    n.putProp(25, Boolean.TRUE);
                    pn.putProp(25, Boolean.TRUE);
                    if (isArrow) {
                        n.putProp(27, Boolean.TRUE);
                    }
                    pn.addStatement(n);
                }
                else {
                Label_0228:
                    while (true) {
                        final int tt = this.peekToken();
                        AstNode n2 = null;
                        switch (tt) {
                            case -1:
                            case 0:
                            case 87: {
                                break Label_0228;
                            }
                            case 110: {
                                this.consumeToken();
                                n2 = this.function(1);
                                break;
                            }
                            default: {
                                n2 = this.statement();
                                if (!inDirectivePrologue) {
                                    break;
                                }
                                final String directive = this.getDirective(n2);
                                if (directive == null) {
                                    inDirectivePrologue = false;
                                    break;
                                }
                                if (!directive.equals("use strict")) {
                                    break;
                                }
                                fnNode.setInStrictMode(this.inUseStrictDirective = true);
                                if (!savedStrictMode) {
                                    this.setRequiresActivation();
                                    break;
                                }
                                break;
                            }
                        }
                        pn.addStatement(n2);
                    }
                }
            }
            catch (final ParserException ex) {
                break Label_0373;
            }
            finally {
                --this.nestingOfFunction;
                this.inUseStrictDirective = savedStrictMode;
            }
            --this.nestingOfFunction;
            this.inUseStrictDirective = savedStrictMode;
        }
        int end = this.ts.tokenEnd;
        this.getAndResetJsDoc();
        if (!isExpressionClosure && this.mustMatchToken(87, "msg.no.brace.after.body")) {
            end = this.ts.tokenEnd;
        }
        pn.setLength(end - pos);
        return pn;
    }
    
    private String getDirective(final AstNode n) {
        if (n instanceof ExpressionStatement) {
            final AstNode e = ((ExpressionStatement)n).getExpression();
            if (e instanceof StringLiteral) {
                return ((StringLiteral)e).getValue();
            }
        }
        return null;
    }
    
    private void parseFunctionParams(final FunctionNode fnNode) throws IOException {
        if (this.matchToken(89)) {
            fnNode.setRp(this.ts.tokenBeg - fnNode.getPosition());
            return;
        }
        Map<String, Node> destructuring = null;
        final Set<String> paramNames = new HashSet<String>();
        do {
            final int tt = this.peekToken();
            if (tt == 84 || tt == 86) {
                final AstNode expr = this.destructuringPrimaryExpr();
                this.markDestructuring(expr);
                fnNode.addParam(expr);
                if (destructuring == null) {
                    destructuring = new HashMap<String, Node>();
                }
                final String pname = this.currentScriptOrFn.getNextTempName();
                this.defineSymbol(88, pname, false);
                destructuring.put(pname, expr);
            }
            else if (this.mustMatchToken(39, "msg.no.parm")) {
                fnNode.addParam(this.createNameNode());
                final String paramName = this.ts.getString();
                this.defineSymbol(88, paramName);
                if (!this.inUseStrictDirective) {
                    continue;
                }
                if ("eval".equals(paramName) || "arguments".equals(paramName)) {
                    this.reportError("msg.bad.id.strict", paramName);
                }
                if (paramNames.contains(paramName)) {
                    this.addError("msg.dup.param.strict", paramName);
                }
                paramNames.add(paramName);
            }
            else {
                fnNode.addParam(this.makeErrorNode());
            }
        } while (this.matchToken(90));
        if (destructuring != null) {
            final Node destructuringNode = new Node(90);
            for (final Map.Entry<String, Node> param : destructuring.entrySet()) {
                final Node assign = this.createDestructuringAssignment(123, param.getValue(), this.createName(param.getKey()));
                destructuringNode.addChildToBack(assign);
            }
            fnNode.putProp(23, destructuringNode);
        }
        if (this.mustMatchToken(89, "msg.no.paren.after.parms")) {
            fnNode.setRp(this.ts.tokenBeg - fnNode.getPosition());
        }
    }
    
    private FunctionNode function(final int type) throws IOException {
        int syntheticType = type;
        final int baseLineno = this.ts.lineno;
        final int functionSourceStart = this.ts.tokenBeg;
        Name name = null;
        AstNode memberExprNode = null;
        if (this.matchToken(39)) {
            name = this.createNameNode(true, 39);
            if (this.inUseStrictDirective) {
                final String id = name.getIdentifier();
                if ("eval".equals(id) || "arguments".equals(id)) {
                    this.reportError("msg.bad.id.strict", id);
                }
            }
            if (!this.matchToken(88)) {
                if (this.compilerEnv.isAllowMemberExprAsFunctionName()) {
                    final AstNode memberExprHead = name;
                    name = null;
                    memberExprNode = this.memberExprTail(false, memberExprHead);
                }
                this.mustMatchToken(88, "msg.no.paren.parms");
            }
        }
        else if (!this.matchToken(88)) {
            if (this.compilerEnv.isAllowMemberExprAsFunctionName()) {
                memberExprNode = this.memberExpr(false);
            }
            this.mustMatchToken(88, "msg.no.paren.parms");
        }
        final int lpPos = (this.currentToken == 88) ? this.ts.tokenBeg : -1;
        if (memberExprNode != null) {
            syntheticType = 2;
        }
        if (syntheticType != 2 && name != null && name.length() > 0) {
            this.defineSymbol(110, name.getIdentifier());
        }
        final FunctionNode fnNode = new FunctionNode(functionSourceStart, name);
        fnNode.setFunctionType(type);
        if (lpPos != -1) {
            fnNode.setLp(lpPos - functionSourceStart);
        }
        fnNode.setJsDocNode(this.getAndResetJsDoc());
        final PerFunctionVariables savedVars = new PerFunctionVariables(fnNode);
        try {
            this.parseFunctionParams(fnNode);
            fnNode.setBody(this.parseFunctionBody(type, fnNode));
            fnNode.setEncodedSourceBounds(functionSourceStart, this.ts.tokenEnd);
            fnNode.setLength(this.ts.tokenEnd - functionSourceStart);
            if (this.compilerEnv.isStrictMode() && !fnNode.getBody().hasConsistentReturnUsage()) {
                final String msg = (name != null && name.length() > 0) ? "msg.no.return.value" : "msg.anon.no.return.value";
                this.addStrictWarning(msg, (name == null) ? "" : name.getIdentifier());
            }
        }
        finally {
            savedVars.restore();
        }
        savedVars.restore();
        if (memberExprNode != null) {
            Kit.codeBug();
            fnNode.setMemberExprNode(memberExprNode);
        }
        fnNode.setSourceName(this.sourceURI);
        fnNode.setBaseLineno(baseLineno);
        fnNode.setEndLineno(this.ts.lineno);
        if (this.compilerEnv.isIdeMode()) {
            fnNode.setParentScope(this.currentScope);
        }
        return fnNode;
    }
    
    private AstNode arrowFunction(final AstNode params) throws IOException {
        final int baseLineno = this.ts.lineno;
        final int functionSourceStart = (params != null) ? params.getPosition() : -1;
        final FunctionNode fnNode = new FunctionNode(functionSourceStart);
        fnNode.setFunctionType(4);
        fnNode.setJsDocNode(this.getAndResetJsDoc());
        final Map<String, Node> destructuring = new HashMap<String, Node>();
        final Set<String> paramNames = new HashSet<String>();
        final PerFunctionVariables savedVars = new PerFunctionVariables(fnNode);
        try {
            if (params instanceof ParenthesizedExpression) {
                fnNode.setParens(0, params.getLength());
                final AstNode p = ((ParenthesizedExpression)params).getExpression();
                if (!(p instanceof EmptyExpression)) {
                    this.arrowFunctionParams(fnNode, p, destructuring, paramNames);
                }
            }
            else {
                this.arrowFunctionParams(fnNode, params, destructuring, paramNames);
            }
            if (!destructuring.isEmpty()) {
                final Node destructuringNode = new Node(90);
                for (final Map.Entry<String, Node> param : destructuring.entrySet()) {
                    final Node assign = this.createDestructuringAssignment(123, param.getValue(), this.createName(param.getKey()));
                    destructuringNode.addChildToBack(assign);
                }
                fnNode.putProp(23, destructuringNode);
            }
            fnNode.setBody(this.parseFunctionBody(4, fnNode));
            fnNode.setEncodedSourceBounds(functionSourceStart, this.ts.tokenEnd);
            fnNode.setLength(this.ts.tokenEnd - functionSourceStart);
        }
        finally {
            savedVars.restore();
        }
        savedVars.restore();
        if (fnNode.isGenerator()) {
            this.reportError("msg.arrowfunction.generator");
            return this.makeErrorNode();
        }
        fnNode.setSourceName(this.sourceURI);
        fnNode.setBaseLineno(baseLineno);
        fnNode.setEndLineno(this.ts.lineno);
        return fnNode;
    }
    
    private void arrowFunctionParams(final FunctionNode fnNode, final AstNode params, final Map<String, Node> destructuring, final Set<String> paramNames) {
        if (params instanceof ArrayLiteral || params instanceof ObjectLiteral) {
            this.markDestructuring(params);
            fnNode.addParam(params);
            final String pname = this.currentScriptOrFn.getNextTempName();
            this.defineSymbol(88, pname, false);
            destructuring.put(pname, params);
        }
        else if (params instanceof InfixExpression && params.getType() == 90) {
            this.arrowFunctionParams(fnNode, ((InfixExpression)params).getLeft(), destructuring, paramNames);
            this.arrowFunctionParams(fnNode, ((InfixExpression)params).getRight(), destructuring, paramNames);
        }
        else if (params instanceof Name) {
            fnNode.addParam(params);
            final String paramName = ((Name)params).getIdentifier();
            this.defineSymbol(88, paramName);
            if (this.inUseStrictDirective) {
                if ("eval".equals(paramName) || "arguments".equals(paramName)) {
                    this.reportError("msg.bad.id.strict", paramName);
                }
                if (paramNames.contains(paramName)) {
                    this.addError("msg.dup.param.strict", paramName);
                }
                paramNames.add(paramName);
            }
        }
        else {
            this.reportError("msg.no.parm", params.getPosition(), params.getLength());
            fnNode.addParam(this.makeErrorNode());
        }
    }
    
    private AstNode statements(final AstNode parent) throws IOException {
        if (this.currentToken != 86 && !this.compilerEnv.isIdeMode()) {
            this.codeBug();
        }
        final int pos = this.ts.tokenBeg;
        final AstNode block = (parent != null) ? parent : new Block(pos);
        block.setLineno(this.ts.lineno);
        int tt;
        while ((tt = this.peekToken()) > 0 && tt != 87) {
            block.addChild(this.statement());
        }
        block.setLength(this.ts.tokenBeg - pos);
        return block;
    }
    
    private AstNode statements() throws IOException {
        return this.statements(null);
    }
    
    private ConditionData condition() throws IOException {
        final ConditionData data = new ConditionData(null);
        if (this.mustMatchToken(88, "msg.no.paren.cond")) {
            data.lp = this.ts.tokenBeg;
        }
        data.condition = this.expr();
        if (this.mustMatchToken(89, "msg.no.paren.after.cond")) {
            data.rp = this.ts.tokenBeg;
        }
        if (data.condition instanceof Assignment) {
            this.addStrictWarning("msg.equal.as.assign", "", data.condition.getPosition(), data.condition.getLength());
        }
        return data;
    }
    
    private AstNode statement() throws IOException {
        final int pos = this.ts.tokenBeg;
        try {
            final AstNode pn = this.statementHelper();
            if (pn != null) {
                if (this.compilerEnv.isStrictMode() && !pn.hasSideEffects()) {
                    int beg = pn.getPosition();
                    beg = Math.max(beg, this.lineBeginningFor(beg));
                    this.addStrictWarning((pn instanceof EmptyStatement) ? "msg.extra.trailing.semi" : "msg.no.side.effects", "", beg, this.nodeEnd(pn) - beg);
                }
                return pn;
            }
        }
        catch (final ParserException ex) {}
    Label_0136:
        while (true) {
            final int tt = this.peekTokenOrEOL();
            this.consumeToken();
            switch (tt) {
                case -1:
                case 0:
                case 1:
                case 83: {
                    break Label_0136;
                }
                default: {
                    continue;
                }
            }
        }
        return new EmptyStatement(pos, this.ts.tokenBeg - pos);
    }
    
    private AstNode statementHelper() throws IOException {
        if (this.currentLabel != null && this.currentLabel.getStatement() != null) {
            this.currentLabel = null;
        }
        AstNode pn = null;
        final int tt = this.peekToken();
        int pos = this.ts.tokenBeg;
        switch (tt) {
            case 113: {
                return this.ifStatement();
            }
            case 115: {
                return this.switchStatement();
            }
            case 118: {
                return this.whileLoop();
            }
            case 119: {
                return this.doLoop();
            }
            case 120: {
                return this.forLoop();
            }
            case 82: {
                return this.tryStatement();
            }
            case 50: {
                pn = this.throwStatement();
                break;
            }
            case 121: {
                pn = this.breakStatement();
                break;
            }
            case 122: {
                pn = this.continueStatement();
                break;
            }
            case 124: {
                if (this.inUseStrictDirective) {
                    this.reportError("msg.no.with.strict");
                }
                return this.withStatement();
            }
            case 123:
            case 155: {
                this.consumeToken();
                final int lineno = this.ts.lineno;
                pn = this.variables(this.currentToken, this.ts.tokenBeg, true);
                pn.setLineno(lineno);
                break;
            }
            case 154: {
                pn = this.letStatement();
                if (pn instanceof VariableDeclaration && this.peekToken() == 83) {
                    break;
                }
                return pn;
            }
            case 4:
            case 73: {
                pn = this.returnOrYield(tt, false);
                break;
            }
            case 161: {
                this.consumeToken();
                pn = new KeywordLiteral(this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg, tt);
                pn.setLineno(this.ts.lineno);
                break;
            }
            case 86: {
                return this.block();
            }
            case -1: {
                this.consumeToken();
                return this.makeErrorNode();
            }
            case 83: {
                this.consumeToken();
                pos = this.ts.tokenBeg;
                pn = new EmptyStatement(pos, this.ts.tokenEnd - pos);
                pn.setLineno(this.ts.lineno);
                return pn;
            }
            case 110: {
                this.consumeToken();
                return this.function(3);
            }
            case 117: {
                pn = this.defaultXmlNamespace();
                break;
            }
            case 39: {
                pn = this.nameOrLabel();
                if (pn instanceof ExpressionStatement) {
                    break;
                }
                return pn;
            }
            default: {
                final int lineno = this.ts.lineno;
                pn = new ExpressionStatement(this.expr(), !this.insideFunction());
                pn.setLineno(lineno);
                break;
            }
        }
        this.autoInsertSemicolon(pn);
        return pn;
    }
    
    private void autoInsertSemicolon(final AstNode pn) throws IOException {
        final int ttFlagged = this.peekFlaggedToken();
        final int pos = pn.getPosition();
        switch (ttFlagged & 0xFFFF) {
            case 83: {
                this.consumeToken();
                pn.setLength(this.ts.tokenEnd - pos);
                break;
            }
            case -1:
            case 0:
            case 87: {
                this.warnMissingSemi(pos, this.nodeEnd(pn));
                break;
            }
            default: {
                if ((ttFlagged & 0x10000) == 0x0) {
                    this.reportError("msg.no.semi.stmt");
                    break;
                }
                this.warnMissingSemi(pos, this.nodeEnd(pn));
                break;
            }
        }
    }
    
    private IfStatement ifStatement() throws IOException {
        if (this.currentToken != 113) {
            this.codeBug();
        }
        this.consumeToken();
        final int pos = this.ts.tokenBeg;
        final int lineno = this.ts.lineno;
        int elsePos = -1;
        final ConditionData data = this.condition();
        final AstNode ifTrue = this.statement();
        AstNode ifFalse = null;
        if (this.matchToken(114)) {
            elsePos = this.ts.tokenBeg - pos;
            ifFalse = this.statement();
        }
        final int end = this.getNodeEnd((ifFalse != null) ? ifFalse : ifTrue);
        final IfStatement pn = new IfStatement(pos, end - pos);
        pn.setCondition(data.condition);
        pn.setParens(data.lp - pos, data.rp - pos);
        pn.setThenPart(ifTrue);
        pn.setElsePart(ifFalse);
        pn.setElsePosition(elsePos);
        pn.setLineno(lineno);
        return pn;
    }
    
    private SwitchStatement switchStatement() throws IOException {
        if (this.currentToken != 115) {
            this.codeBug();
        }
        this.consumeToken();
        final int pos = this.ts.tokenBeg;
        final SwitchStatement pn = new SwitchStatement(pos);
        if (this.mustMatchToken(88, "msg.no.paren.switch")) {
            pn.setLp(this.ts.tokenBeg - pos);
        }
        pn.setLineno(this.ts.lineno);
        final AstNode discriminant = this.expr();
        pn.setExpression(discriminant);
        this.enterSwitch(pn);
        Label_0364: {
            try {
                if (this.mustMatchToken(89, "msg.no.paren.after.switch")) {
                    pn.setRp(this.ts.tokenBeg - pos);
                }
                this.mustMatchToken(86, "msg.no.brace.switch");
                boolean hasDefault = false;
                while (true) {
                    int tt = this.nextToken();
                    final int casePos = this.ts.tokenBeg;
                    final int caseLineno = this.ts.lineno;
                    AstNode caseExpression = null;
                    switch (tt) {
                        case 87: {
                            pn.setLength(this.ts.tokenEnd - pos);
                            break Label_0364;
                        }
                        case 116: {
                            caseExpression = this.expr();
                            this.mustMatchToken(104, "msg.no.colon.case");
                            break;
                        }
                        case 117: {
                            if (hasDefault) {
                                this.reportError("msg.double.switch.default");
                            }
                            hasDefault = true;
                            caseExpression = null;
                            this.mustMatchToken(104, "msg.no.colon.case");
                            break;
                        }
                        default: {
                            this.reportError("msg.bad.switch");
                            break Label_0364;
                        }
                    }
                    final SwitchCase caseNode = new SwitchCase(casePos);
                    caseNode.setExpression(caseExpression);
                    caseNode.setLength(this.ts.tokenEnd - pos);
                    caseNode.setLineno(caseLineno);
                    while ((tt = this.peekToken()) != 87 && tt != 116 && tt != 117 && tt != 0) {
                        caseNode.addStatement(this.statement());
                    }
                    pn.addCase(caseNode);
                }
            }
            finally {
                this.exitSwitch();
            }
        }
        this.exitSwitch();
        return pn;
    }
    
    private WhileLoop whileLoop() throws IOException {
        if (this.currentToken != 118) {
            this.codeBug();
        }
        this.consumeToken();
        final int pos = this.ts.tokenBeg;
        final WhileLoop pn = new WhileLoop(pos);
        pn.setLineno(this.ts.lineno);
        this.enterLoop(pn);
        try {
            final ConditionData data = this.condition();
            pn.setCondition(data.condition);
            pn.setParens(data.lp - pos, data.rp - pos);
            final AstNode body = this.statement();
            pn.setLength(this.getNodeEnd(body) - pos);
            pn.setBody(body);
        }
        finally {
            this.exitLoop();
        }
        this.exitLoop();
        return pn;
    }
    
    private DoLoop doLoop() throws IOException {
        if (this.currentToken != 119) {
            this.codeBug();
        }
        this.consumeToken();
        final int pos = this.ts.tokenBeg;
        final DoLoop pn = new DoLoop(pos);
        pn.setLineno(this.ts.lineno);
        this.enterLoop(pn);
        int end;
        try {
            final AstNode body = this.statement();
            this.mustMatchToken(118, "msg.no.while.do");
            pn.setWhilePosition(this.ts.tokenBeg - pos);
            final ConditionData data = this.condition();
            pn.setCondition(data.condition);
            pn.setParens(data.lp - pos, data.rp - pos);
            end = this.getNodeEnd(body);
            pn.setBody(body);
        }
        finally {
            this.exitLoop();
        }
        this.exitLoop();
        if (this.matchToken(83)) {
            end = this.ts.tokenEnd;
        }
        pn.setLength(end - pos);
        return pn;
    }
    
    private Loop forLoop() throws IOException {
        if (this.currentToken != 120) {
            this.codeBug();
        }
        this.consumeToken();
        final int forPos = this.ts.tokenBeg;
        final int lineno = this.ts.lineno;
        boolean isForEach = false;
        boolean isForIn = false;
        boolean isForOf = false;
        int eachPos = -1;
        int inPos = -1;
        int lp = -1;
        int rp = -1;
        AstNode init = null;
        AstNode cond = null;
        AstNode incr = null;
        Loop pn = null;
        final Scope tempScope = new Scope();
        this.pushScope(tempScope);
        try {
            if (this.matchToken(39)) {
                if ("each".equals(this.ts.getString())) {
                    isForEach = true;
                    eachPos = this.ts.tokenBeg - forPos;
                }
                else {
                    this.reportError("msg.no.paren.for");
                }
            }
            if (this.mustMatchToken(88, "msg.no.paren.for")) {
                lp = this.ts.tokenBeg - forPos;
            }
            final int tt = this.peekToken();
            init = this.forLoopInit(tt);
            if (this.matchToken(52)) {
                isForIn = true;
                inPos = this.ts.tokenBeg - forPos;
                cond = this.expr();
            }
            else if (this.compilerEnv.getLanguageVersion() >= 200 && this.matchToken(39) && "of".equals(this.ts.getString())) {
                isForOf = true;
                inPos = this.ts.tokenBeg - forPos;
                cond = this.expr();
            }
            else {
                this.mustMatchToken(83, "msg.no.semi.for");
                if (this.peekToken() == 83) {
                    cond = new EmptyExpression(this.ts.tokenBeg, 1);
                    cond.setLineno(this.ts.lineno);
                }
                else {
                    cond = this.expr();
                }
                this.mustMatchToken(83, "msg.no.semi.for.cond");
                final int tmpPos = this.ts.tokenEnd;
                if (this.peekToken() == 89) {
                    incr = new EmptyExpression(tmpPos, 1);
                    incr.setLineno(this.ts.lineno);
                }
                else {
                    incr = this.expr();
                }
            }
            if (this.mustMatchToken(89, "msg.no.paren.for.ctrl")) {
                rp = this.ts.tokenBeg - forPos;
            }
            if (isForIn || isForOf) {
                final ForInLoop fis = new ForInLoop(forPos);
                if (init instanceof VariableDeclaration && ((VariableDeclaration)init).getVariables().size() > 1) {
                    this.reportError("msg.mult.index");
                }
                if (isForOf && isForEach) {
                    this.reportError("msg.invalid.for.each");
                }
                fis.setIterator(init);
                fis.setIteratedObject(cond);
                fis.setInPosition(inPos);
                fis.setIsForEach(isForEach);
                fis.setEachPosition(eachPos);
                fis.setIsForOf(isForOf);
                pn = fis;
            }
            else {
                final ForLoop fl = new ForLoop(forPos);
                fl.setInitializer(init);
                fl.setCondition(cond);
                fl.setIncrement(incr);
                pn = fl;
            }
            this.currentScope.replaceWith(pn);
            this.popScope();
            this.enterLoop(pn);
            try {
                final AstNode body = this.statement();
                pn.setLength(this.getNodeEnd(body) - forPos);
                pn.setBody(body);
            }
            finally {
                this.exitLoop();
            }
            this.exitLoop();
        }
        finally {
            if (this.currentScope == tempScope) {
                this.popScope();
            }
        }
        if (this.currentScope == tempScope) {
            this.popScope();
        }
        pn.setParens(lp, rp);
        pn.setLineno(lineno);
        return pn;
    }
    
    private AstNode forLoopInit(final int tt) throws IOException {
        try {
            this.inForInit = true;
            AstNode init = null;
            if (tt == 83) {
                init = new EmptyExpression(this.ts.tokenBeg, 1);
                init.setLineno(this.ts.lineno);
            }
            else if (tt == 123 || tt == 154) {
                this.consumeToken();
                init = this.variables(tt, this.ts.tokenBeg, false);
            }
            else {
                init = this.expr();
                this.markDestructuring(init);
            }
            return init;
        }
        finally {
            this.inForInit = false;
        }
    }
    
    private TryStatement tryStatement() throws IOException {
        if (this.currentToken != 82) {
            this.codeBug();
        }
        this.consumeToken();
        final Comment jsdocNode = this.getAndResetJsDoc();
        final int tryPos = this.ts.tokenBeg;
        final int lineno = this.ts.lineno;
        int finallyPos = -1;
        if (this.peekToken() != 86) {
            this.reportError("msg.no.brace.try");
        }
        final AstNode tryBlock = this.statement();
        int tryEnd = this.getNodeEnd(tryBlock);
        List<CatchClause> clauses = null;
        boolean sawDefaultCatch = false;
        final int peek = this.peekToken();
        if (peek == 125) {
            while (this.matchToken(125)) {
                final int catchLineNum = this.ts.lineno;
                if (sawDefaultCatch) {
                    this.reportError("msg.catch.unreachable");
                }
                final int catchPos = this.ts.tokenBeg;
                int lp = -1;
                int rp = -1;
                int guardPos = -1;
                if (this.mustMatchToken(88, "msg.no.paren.catch")) {
                    lp = this.ts.tokenBeg;
                }
                this.mustMatchToken(39, "msg.bad.catchcond");
                final Name varName = this.createNameNode();
                final String varNameString = varName.getIdentifier();
                if (this.inUseStrictDirective && ("eval".equals(varNameString) || "arguments".equals(varNameString))) {
                    this.reportError("msg.bad.id.strict", varNameString);
                }
                AstNode catchCond = null;
                if (this.matchToken(113)) {
                    guardPos = this.ts.tokenBeg;
                    catchCond = this.expr();
                }
                else {
                    sawDefaultCatch = true;
                }
                if (this.mustMatchToken(89, "msg.bad.catchcond")) {
                    rp = this.ts.tokenBeg;
                }
                this.mustMatchToken(86, "msg.no.brace.catchblock");
                final Block catchBlock = (Block)this.statements();
                tryEnd = this.getNodeEnd(catchBlock);
                final CatchClause catchNode = new CatchClause(catchPos);
                catchNode.setVarName(varName);
                catchNode.setCatchCondition(catchCond);
                catchNode.setBody(catchBlock);
                if (guardPos != -1) {
                    catchNode.setIfPosition(guardPos - catchPos);
                }
                catchNode.setParens(lp, rp);
                catchNode.setLineno(catchLineNum);
                if (this.mustMatchToken(87, "msg.no.brace.after.body")) {
                    tryEnd = this.ts.tokenEnd;
                }
                catchNode.setLength(tryEnd - catchPos);
                if (clauses == null) {
                    clauses = new ArrayList<CatchClause>();
                }
                clauses.add(catchNode);
            }
        }
        else if (peek != 126) {
            this.mustMatchToken(126, "msg.try.no.catchfinally");
        }
        AstNode finallyBlock = null;
        if (this.matchToken(126)) {
            finallyPos = this.ts.tokenBeg;
            finallyBlock = this.statement();
            tryEnd = this.getNodeEnd(finallyBlock);
        }
        final TryStatement pn = new TryStatement(tryPos, tryEnd - tryPos);
        pn.setTryBlock(tryBlock);
        pn.setCatchClauses(clauses);
        pn.setFinallyBlock(finallyBlock);
        if (finallyPos != -1) {
            pn.setFinallyPosition(finallyPos - tryPos);
        }
        pn.setLineno(lineno);
        if (jsdocNode != null) {
            pn.setJsDocNode(jsdocNode);
        }
        return pn;
    }
    
    private ThrowStatement throwStatement() throws IOException {
        if (this.currentToken != 50) {
            this.codeBug();
        }
        this.consumeToken();
        final int pos = this.ts.tokenBeg;
        final int lineno = this.ts.lineno;
        if (this.peekTokenOrEOL() == 1) {
            this.reportError("msg.bad.throw.eol");
        }
        final AstNode expr = this.expr();
        final ThrowStatement pn = new ThrowStatement(pos, this.getNodeEnd(expr), expr);
        pn.setLineno(lineno);
        return pn;
    }
    
    private LabeledStatement matchJumpLabelName() throws IOException {
        LabeledStatement label = null;
        if (this.peekTokenOrEOL() == 39) {
            this.consumeToken();
            if (this.labelSet != null) {
                label = this.labelSet.get(this.ts.getString());
            }
            if (label == null) {
                this.reportError("msg.undef.label");
            }
        }
        return label;
    }
    
    private BreakStatement breakStatement() throws IOException {
        if (this.currentToken != 121) {
            this.codeBug();
        }
        this.consumeToken();
        final int lineno = this.ts.lineno;
        final int pos = this.ts.tokenBeg;
        int end = this.ts.tokenEnd;
        Name breakLabel = null;
        if (this.peekTokenOrEOL() == 39) {
            breakLabel = this.createNameNode();
            end = this.getNodeEnd(breakLabel);
        }
        final LabeledStatement labels = this.matchJumpLabelName();
        Jump breakTarget = (labels == null) ? null : labels.getFirstLabel();
        if (breakTarget == null && breakLabel == null) {
            if (this.loopAndSwitchSet == null || this.loopAndSwitchSet.size() == 0) {
                if (breakLabel == null) {
                    this.reportError("msg.bad.break", pos, end - pos);
                }
            }
            else {
                breakTarget = this.loopAndSwitchSet.get(this.loopAndSwitchSet.size() - 1);
            }
        }
        final BreakStatement pn = new BreakStatement(pos, end - pos);
        pn.setBreakLabel(breakLabel);
        if (breakTarget != null) {
            pn.setBreakTarget(breakTarget);
        }
        pn.setLineno(lineno);
        return pn;
    }
    
    private ContinueStatement continueStatement() throws IOException {
        if (this.currentToken != 122) {
            this.codeBug();
        }
        this.consumeToken();
        final int lineno = this.ts.lineno;
        final int pos = this.ts.tokenBeg;
        int end = this.ts.tokenEnd;
        Name label = null;
        if (this.peekTokenOrEOL() == 39) {
            label = this.createNameNode();
            end = this.getNodeEnd(label);
        }
        final LabeledStatement labels = this.matchJumpLabelName();
        Loop target = null;
        if (labels == null && label == null) {
            if (this.loopSet == null || this.loopSet.size() == 0) {
                this.reportError("msg.continue.outside");
            }
            else {
                target = this.loopSet.get(this.loopSet.size() - 1);
            }
        }
        else {
            if (labels == null || !(labels.getStatement() instanceof Loop)) {
                this.reportError("msg.continue.nonloop", pos, end - pos);
            }
            target = ((labels == null) ? null : ((Loop)labels.getStatement()));
        }
        final ContinueStatement pn = new ContinueStatement(pos, end - pos);
        if (target != null) {
            pn.setTarget(target);
        }
        pn.setLabel(label);
        pn.setLineno(lineno);
        return pn;
    }
    
    private WithStatement withStatement() throws IOException {
        if (this.currentToken != 124) {
            this.codeBug();
        }
        this.consumeToken();
        final Comment withComment = this.getAndResetJsDoc();
        final int lineno = this.ts.lineno;
        final int pos = this.ts.tokenBeg;
        int lp = -1;
        int rp = -1;
        if (this.mustMatchToken(88, "msg.no.paren.with")) {
            lp = this.ts.tokenBeg;
        }
        final AstNode obj = this.expr();
        if (this.mustMatchToken(89, "msg.no.paren.after.with")) {
            rp = this.ts.tokenBeg;
        }
        final AstNode body = this.statement();
        final WithStatement pn = new WithStatement(pos, this.getNodeEnd(body) - pos);
        pn.setJsDocNode(withComment);
        pn.setExpression(obj);
        pn.setStatement(body);
        pn.setParens(lp, rp);
        pn.setLineno(lineno);
        return pn;
    }
    
    private AstNode letStatement() throws IOException {
        if (this.currentToken != 154) {
            this.codeBug();
        }
        this.consumeToken();
        final int lineno = this.ts.lineno;
        final int pos = this.ts.tokenBeg;
        AstNode pn;
        if (this.peekToken() == 88) {
            pn = this.let(true, pos);
        }
        else {
            pn = this.variables(154, pos, true);
        }
        pn.setLineno(lineno);
        return pn;
    }
    
    private static final boolean nowAllSet(final int before, final int after, final int mask) {
        return (before & mask) != mask && (after & mask) == mask;
    }
    
    private AstNode returnOrYield(final int tt, final boolean exprContext) throws IOException {
        if (!this.insideFunction()) {
            this.reportError((tt == 4) ? "msg.bad.return" : "msg.bad.yield");
        }
        this.consumeToken();
        final int lineno = this.ts.lineno;
        final int pos = this.ts.tokenBeg;
        int end = this.ts.tokenEnd;
        AstNode e = null;
        switch (this.peekTokenOrEOL()) {
            case -1:
            case 0:
            case 1:
            case 73:
            case 83:
            case 85:
            case 87:
            case 89: {
                break;
            }
            default: {
                e = this.expr();
                end = this.getNodeEnd(e);
                break;
            }
        }
        final int before = this.endFlags;
        AstNode ret;
        if (tt == 4) {
            this.endFlags |= ((e == null) ? 2 : 4);
            ret = new ReturnStatement(pos, end - pos, e);
            if (nowAllSet(before, this.endFlags, 6)) {
                this.addStrictWarning("msg.return.inconsistent", "", pos, end - pos);
            }
        }
        else {
            if (!this.insideFunction()) {
                this.reportError("msg.bad.yield");
            }
            this.endFlags |= 0x8;
            ret = new Yield(pos, end - pos, e);
            this.setRequiresActivation();
            this.setIsGenerator();
            if (!exprContext) {
                ret = new ExpressionStatement(ret);
            }
        }
        if (this.insideFunction() && nowAllSet(before, this.endFlags, 12)) {
            final Name name = ((FunctionNode)this.currentScriptOrFn).getFunctionName();
            if (name == null || name.length() == 0) {
                this.addError("msg.anon.generator.returns", "");
            }
            else {
                this.addError("msg.generator.returns", name.getIdentifier());
            }
        }
        ret.setLineno(lineno);
        return ret;
    }
    
    private AstNode block() throws IOException {
        if (this.currentToken != 86) {
            this.codeBug();
        }
        this.consumeToken();
        final int pos = this.ts.tokenBeg;
        final Scope block = new Scope(pos);
        block.setLineno(this.ts.lineno);
        this.pushScope(block);
        try {
            this.statements(block);
            this.mustMatchToken(87, "msg.no.brace.block");
            block.setLength(this.ts.tokenEnd - pos);
            return block;
        }
        finally {
            this.popScope();
        }
    }
    
    private AstNode defaultXmlNamespace() throws IOException {
        if (this.currentToken != 117) {
            this.codeBug();
        }
        this.consumeToken();
        this.mustHaveXML();
        this.setRequiresActivation();
        final int lineno = this.ts.lineno;
        final int pos = this.ts.tokenBeg;
        if (!this.matchToken(39) || !"xml".equals(this.ts.getString())) {
            this.reportError("msg.bad.namespace");
        }
        if (!this.matchToken(39) || !"namespace".equals(this.ts.getString())) {
            this.reportError("msg.bad.namespace");
        }
        if (!this.matchToken(91)) {
            this.reportError("msg.bad.namespace");
        }
        final AstNode e = this.expr();
        final UnaryExpression dxmln = new UnaryExpression(pos, this.getNodeEnd(e) - pos);
        dxmln.setOperator(75);
        dxmln.setOperand(e);
        dxmln.setLineno(lineno);
        final ExpressionStatement es = new ExpressionStatement(dxmln, true);
        return es;
    }
    
    private void recordLabel(final Label label, final LabeledStatement bundle) throws IOException {
        if (this.peekToken() != 104) {
            this.codeBug();
        }
        this.consumeToken();
        final String name = label.getName();
        if (this.labelSet == null) {
            this.labelSet = new HashMap<String, LabeledStatement>();
        }
        else {
            final LabeledStatement ls = this.labelSet.get(name);
            if (ls != null) {
                if (this.compilerEnv.isIdeMode()) {
                    final Label dup = ls.getLabelByName(name);
                    this.reportError("msg.dup.label", dup.getAbsolutePosition(), dup.getLength());
                }
                this.reportError("msg.dup.label", label.getPosition(), label.getLength());
            }
        }
        bundle.addLabel(label);
        this.labelSet.put(name, bundle);
    }
    
    private AstNode nameOrLabel() throws IOException {
        if (this.currentToken != 39) {
            throw this.codeBug();
        }
        final int pos = this.ts.tokenBeg;
        this.currentFlaggedToken |= 0x20000;
        AstNode expr = this.expr();
        if (expr.getType() != 131) {
            final AstNode n = new ExpressionStatement(expr, !this.insideFunction());
            n.lineno = expr.lineno;
            return n;
        }
        final LabeledStatement bundle = new LabeledStatement(pos);
        this.recordLabel((Label)expr, bundle);
        bundle.setLineno(this.ts.lineno);
        AstNode stmt = null;
        while (this.peekToken() == 39) {
            this.currentFlaggedToken |= 0x20000;
            expr = this.expr();
            if (expr.getType() != 131) {
                stmt = new ExpressionStatement(expr, !this.insideFunction());
                this.autoInsertSemicolon(stmt);
                break;
            }
            this.recordLabel((Label)expr, bundle);
        }
        try {
            this.currentLabel = bundle;
            if (stmt == null) {
                stmt = this.statementHelper();
            }
        }
        finally {
            this.currentLabel = null;
            for (final Label lb : bundle.getLabels()) {
                this.labelSet.remove(lb.getName());
            }
        }
        this.currentLabel = null;
        for (final Label lb : bundle.getLabels()) {
            this.labelSet.remove(lb.getName());
        }
        bundle.setLength((stmt.getParent() == null) ? (this.getNodeEnd(stmt) - pos) : this.getNodeEnd(stmt));
        bundle.setStatement(stmt);
        return bundle;
    }
    
    private VariableDeclaration variables(final int declType, final int pos, final boolean isStatement) throws IOException {
        final VariableDeclaration pn = new VariableDeclaration(pos);
        pn.setType(declType);
        pn.setLineno(this.ts.lineno);
        final Comment varjsdocNode = this.getAndResetJsDoc();
        if (varjsdocNode != null) {
            pn.setJsDocNode(varjsdocNode);
        }
        int end;
        do {
            AstNode destructuring = null;
            Name name = null;
            final int tt = this.peekToken();
            final int kidPos = this.ts.tokenBeg;
            end = this.ts.tokenEnd;
            if (tt == 84 || tt == 86) {
                destructuring = this.destructuringPrimaryExpr();
                end = this.getNodeEnd(destructuring);
                if (!(destructuring instanceof DestructuringForm)) {
                    this.reportError("msg.bad.assign.left", kidPos, end - kidPos);
                }
                this.markDestructuring(destructuring);
            }
            else {
                this.mustMatchToken(39, "msg.bad.var");
                name = this.createNameNode();
                name.setLineno(this.ts.getLineno());
                if (this.inUseStrictDirective) {
                    final String id = this.ts.getString();
                    if ("eval".equals(id) || "arguments".equals(this.ts.getString())) {
                        this.reportError("msg.bad.id.strict", id);
                    }
                }
                this.defineSymbol(declType, this.ts.getString(), this.inForInit);
            }
            final int lineno = this.ts.lineno;
            final Comment jsdocNode = this.getAndResetJsDoc();
            AstNode init = null;
            if (this.matchToken(91)) {
                init = this.assignExpr();
                end = this.getNodeEnd(init);
            }
            final VariableInitializer vi = new VariableInitializer(kidPos, end - kidPos);
            if (destructuring != null) {
                if (init == null && !this.inForInit) {
                    this.reportError("msg.destruct.assign.no.init");
                }
                vi.setTarget(destructuring);
            }
            else {
                vi.setTarget(name);
            }
            vi.setInitializer(init);
            vi.setType(declType);
            vi.setJsDocNode(jsdocNode);
            vi.setLineno(lineno);
            pn.addVariable(vi);
        } while (this.matchToken(90));
        pn.setLength(end - pos);
        pn.setIsStatement(isStatement);
        return pn;
    }
    
    private AstNode let(final boolean isStatement, final int pos) throws IOException {
        final LetNode pn = new LetNode(pos);
        pn.setLineno(this.ts.lineno);
        if (this.mustMatchToken(88, "msg.no.paren.after.let")) {
            pn.setLp(this.ts.tokenBeg - pos);
        }
        this.pushScope(pn);
        try {
            final VariableDeclaration vars = this.variables(154, this.ts.tokenBeg, isStatement);
            pn.setVariables(vars);
            if (this.mustMatchToken(89, "msg.no.paren.let")) {
                pn.setRp(this.ts.tokenBeg - pos);
            }
            if (isStatement && this.peekToken() == 86) {
                this.consumeToken();
                final int beg = this.ts.tokenBeg;
                final AstNode stmt = this.statements();
                this.mustMatchToken(87, "msg.no.curly.let");
                stmt.setLength(this.ts.tokenEnd - beg);
                pn.setLength(this.ts.tokenEnd - pos);
                pn.setBody(stmt);
                pn.setType(154);
            }
            else {
                final AstNode expr = this.expr();
                pn.setLength(this.getNodeEnd(expr) - pos);
                pn.setBody(expr);
                if (isStatement) {
                    final ExpressionStatement es = new ExpressionStatement(pn, !this.insideFunction());
                    es.setLineno(pn.getLineno());
                    return es;
                }
            }
        }
        finally {
            this.popScope();
        }
        this.popScope();
        return pn;
    }
    
    void defineSymbol(final int declType, final String name) {
        this.defineSymbol(declType, name, false);
    }
    
    void defineSymbol(final int declType, final String name, final boolean ignoreNotInBlock) {
        if (name == null) {
            if (this.compilerEnv.isIdeMode()) {
                return;
            }
            this.codeBug();
        }
        final Scope definingScope = this.currentScope.getDefiningScope(name);
        final Symbol symbol = (definingScope != null) ? definingScope.getSymbol(name) : null;
        final int symDeclType = (symbol != null) ? symbol.getDeclType() : -1;
        if (symbol != null && (symDeclType == 155 || declType == 155 || (definingScope == this.currentScope && symDeclType == 154))) {
            this.addError((symDeclType == 155) ? "msg.const.redecl" : ((symDeclType == 154) ? "msg.let.redecl" : ((symDeclType == 123) ? "msg.var.redecl" : ((symDeclType == 110) ? "msg.fn.redecl" : "msg.parm.redecl"))), name);
            return;
        }
        switch (declType) {
            case 154: {
                if (!ignoreNotInBlock && (this.currentScope.getType() == 113 || this.currentScope instanceof Loop)) {
                    this.addError("msg.let.decl.not.in.block");
                    return;
                }
                this.currentScope.putSymbol(new Symbol(declType, name));
                return;
            }
            case 110:
            case 123:
            case 155: {
                if (symbol != null) {
                    if (symDeclType == 123) {
                        this.addStrictWarning("msg.var.redecl", name);
                    }
                    else if (symDeclType == 88) {
                        this.addStrictWarning("msg.var.hides.arg", name);
                    }
                }
                else {
                    this.currentScriptOrFn.putSymbol(new Symbol(declType, name));
                }
                return;
            }
            case 88: {
                if (symbol != null) {
                    this.addWarning("msg.dup.parms", name);
                }
                this.currentScriptOrFn.putSymbol(new Symbol(declType, name));
                return;
            }
            default: {
                throw this.codeBug();
            }
        }
    }
    
    private AstNode expr() throws IOException {
        AstNode pn = this.assignExpr();
        final int pos = pn.getPosition();
        while (this.matchToken(90)) {
            final int opPos = this.ts.tokenBeg;
            if (this.compilerEnv.isStrictMode() && !pn.hasSideEffects()) {
                this.addStrictWarning("msg.no.side.effects", "", pos, this.nodeEnd(pn) - pos);
            }
            if (this.peekToken() == 73) {
                this.reportError("msg.yield.parenthesized");
            }
            pn = new InfixExpression(90, pn, this.assignExpr(), opPos);
        }
        return pn;
    }
    
    private AstNode assignExpr() throws IOException {
        int tt = this.peekToken();
        if (tt == 73) {
            return this.returnOrYield(tt, true);
        }
        AstNode pn = this.condExpr();
        boolean hasEOL = false;
        tt = this.peekTokenOrEOL();
        if (tt == 1) {
            hasEOL = true;
            tt = this.peekToken();
        }
        if (91 <= tt && tt <= 102) {
            this.consumeToken();
            final Comment jsdocNode = this.getAndResetJsDoc();
            this.markDestructuring(pn);
            final int opPos = this.ts.tokenBeg;
            pn = new Assignment(tt, pn, this.assignExpr(), opPos);
            if (jsdocNode != null) {
                pn.setJsDocNode(jsdocNode);
            }
        }
        else if (tt == 83) {
            if (this.currentJsDocComment != null) {
                pn.setJsDocNode(this.getAndResetJsDoc());
            }
        }
        else if (!hasEOL && tt == 165) {
            this.consumeToken();
            pn = this.arrowFunction(pn);
        }
        return pn;
    }
    
    private AstNode condExpr() throws IOException {
        AstNode pn = this.orExpr();
        if (this.matchToken(103)) {
            final int line = this.ts.lineno;
            final int qmarkPos = this.ts.tokenBeg;
            int colonPos = -1;
            final boolean wasInForInit = this.inForInit;
            this.inForInit = false;
            AstNode ifTrue;
            try {
                ifTrue = this.assignExpr();
            }
            finally {
                this.inForInit = wasInForInit;
            }
            this.inForInit = wasInForInit;
            if (this.mustMatchToken(104, "msg.no.colon.cond")) {
                colonPos = this.ts.tokenBeg;
            }
            final AstNode ifFalse = this.assignExpr();
            final int beg = pn.getPosition();
            final int len = this.getNodeEnd(ifFalse) - beg;
            final ConditionalExpression ce = new ConditionalExpression(beg, len);
            ce.setLineno(line);
            ce.setTestExpression(pn);
            ce.setTrueExpression(ifTrue);
            ce.setFalseExpression(ifFalse);
            ce.setQuestionMarkPosition(qmarkPos - beg);
            ce.setColonPosition(colonPos - beg);
            pn = ce;
        }
        return pn;
    }
    
    private AstNode orExpr() throws IOException {
        AstNode pn = this.andExpr();
        if (this.matchToken(105)) {
            final int opPos = this.ts.tokenBeg;
            pn = new InfixExpression(105, pn, this.orExpr(), opPos);
        }
        return pn;
    }
    
    private AstNode andExpr() throws IOException {
        AstNode pn = this.bitOrExpr();
        if (this.matchToken(106)) {
            final int opPos = this.ts.tokenBeg;
            pn = new InfixExpression(106, pn, this.andExpr(), opPos);
        }
        return pn;
    }
    
    private AstNode bitOrExpr() throws IOException {
        AstNode pn = this.bitXorExpr();
        while (this.matchToken(9)) {
            final int opPos = this.ts.tokenBeg;
            pn = new InfixExpression(9, pn, this.bitXorExpr(), opPos);
        }
        return pn;
    }
    
    private AstNode bitXorExpr() throws IOException {
        AstNode pn = this.bitAndExpr();
        while (this.matchToken(10)) {
            final int opPos = this.ts.tokenBeg;
            pn = new InfixExpression(10, pn, this.bitAndExpr(), opPos);
        }
        return pn;
    }
    
    private AstNode bitAndExpr() throws IOException {
        AstNode pn = this.eqExpr();
        while (this.matchToken(11)) {
            final int opPos = this.ts.tokenBeg;
            pn = new InfixExpression(11, pn, this.eqExpr(), opPos);
        }
        return pn;
    }
    
    private AstNode eqExpr() throws IOException {
        AstNode pn = this.relExpr();
        while (true) {
            final int tt = this.peekToken();
            final int opPos = this.ts.tokenBeg;
            switch (tt) {
                case 12:
                case 13:
                case 46:
                case 47: {
                    this.consumeToken();
                    int parseToken = tt;
                    if (this.compilerEnv.getLanguageVersion() == 120) {
                        if (tt == 12) {
                            parseToken = 46;
                        }
                        else if (tt == 13) {
                            parseToken = 47;
                        }
                    }
                    pn = new InfixExpression(parseToken, pn, this.relExpr(), opPos);
                    continue;
                }
                default: {
                    return pn;
                }
            }
        }
    }
    
    private AstNode relExpr() throws IOException {
        AstNode pn = this.shiftExpr();
    Label_0108:
        while (true) {
            final int tt = this.peekToken();
            final int opPos = this.ts.tokenBeg;
            switch (tt) {
                case 52: {
                    if (this.inForInit) {
                        break Label_0108;
                    }
                }
                case 14:
                case 15:
                case 16:
                case 17:
                case 53: {
                    this.consumeToken();
                    pn = new InfixExpression(tt, pn, this.shiftExpr(), opPos);
                    continue;
                }
                default: {
                    break Label_0108;
                }
            }
        }
        return pn;
    }
    
    private AstNode shiftExpr() throws IOException {
        AstNode pn = this.addExpr();
        while (true) {
            final int tt = this.peekToken();
            final int opPos = this.ts.tokenBeg;
            switch (tt) {
                case 18:
                case 19:
                case 20: {
                    this.consumeToken();
                    pn = new InfixExpression(tt, pn, this.addExpr(), opPos);
                    continue;
                }
                default: {
                    return pn;
                }
            }
        }
    }
    
    private AstNode addExpr() throws IOException {
        AstNode pn = this.mulExpr();
        while (true) {
            final int tt = this.peekToken();
            final int opPos = this.ts.tokenBeg;
            if (tt != 21 && tt != 22) {
                break;
            }
            this.consumeToken();
            pn = new InfixExpression(tt, pn, this.mulExpr(), opPos);
        }
        return pn;
    }
    
    private AstNode mulExpr() throws IOException {
        AstNode pn = this.unaryExpr();
        while (true) {
            final int tt = this.peekToken();
            final int opPos = this.ts.tokenBeg;
            switch (tt) {
                case 23:
                case 24:
                case 25: {
                    this.consumeToken();
                    pn = new InfixExpression(tt, pn, this.unaryExpr(), opPos);
                    continue;
                }
                default: {
                    return pn;
                }
            }
        }
    }
    
    private AstNode unaryExpr() throws IOException {
        int tt = this.peekToken();
        final int line = this.ts.lineno;
        switch (tt) {
            case 26:
            case 27:
            case 32:
            case 127: {
                this.consumeToken();
                final AstNode node = new UnaryExpression(tt, this.ts.tokenBeg, this.unaryExpr());
                node.setLineno(line);
                return node;
            }
            case 21: {
                this.consumeToken();
                final AstNode node = new UnaryExpression(28, this.ts.tokenBeg, this.unaryExpr());
                node.setLineno(line);
                return node;
            }
            case 22: {
                this.consumeToken();
                final AstNode node = new UnaryExpression(29, this.ts.tokenBeg, this.unaryExpr());
                node.setLineno(line);
                return node;
            }
            case 107:
            case 108: {
                this.consumeToken();
                final UnaryExpression expr = new UnaryExpression(tt, this.ts.tokenBeg, this.memberExpr(true));
                expr.setLineno(line);
                this.checkBadIncDec(expr);
                return expr;
            }
            case 31: {
                this.consumeToken();
                final AstNode node = new UnaryExpression(tt, this.ts.tokenBeg, this.unaryExpr());
                node.setLineno(line);
                return node;
            }
            case -1: {
                this.consumeToken();
                return this.makeErrorNode();
            }
            case 14: {
                if (this.compilerEnv.isXmlAvailable()) {
                    this.consumeToken();
                    return this.memberExprTail(true, this.xmlInitializer());
                }
                break;
            }
        }
        final AstNode pn = this.memberExpr(true);
        tt = this.peekTokenOrEOL();
        if (tt != 107 && tt != 108) {
            return pn;
        }
        this.consumeToken();
        final UnaryExpression uexpr = new UnaryExpression(tt, this.ts.tokenBeg, pn, true);
        uexpr.setLineno(line);
        this.checkBadIncDec(uexpr);
        return uexpr;
    }
    
    private AstNode xmlInitializer() throws IOException {
        if (this.currentToken != 14) {
            this.codeBug();
        }
        final int pos = this.ts.tokenBeg;
        int tt = this.ts.getFirstXMLToken();
        if (tt != 146 && tt != 149) {
            this.reportError("msg.syntax");
            return this.makeErrorNode();
        }
        final XmlLiteral pn = new XmlLiteral(pos);
        pn.setLineno(this.ts.lineno);
        while (true) {
            switch (tt) {
                case 146: {
                    pn.addFragment(new XmlString(this.ts.tokenBeg, this.ts.getString()));
                    this.mustMatchToken(86, "msg.syntax");
                    final int beg = this.ts.tokenBeg;
                    final AstNode expr = (this.peekToken() == 87) ? new EmptyExpression(beg, this.ts.tokenEnd - beg) : this.expr();
                    this.mustMatchToken(87, "msg.syntax");
                    final XmlExpression xexpr = new XmlExpression(beg, expr);
                    xexpr.setIsXmlAttribute(this.ts.isXMLAttribute());
                    xexpr.setLength(this.ts.tokenEnd - beg);
                    pn.addFragment(xexpr);
                    tt = this.ts.getNextXMLToken();
                    continue;
                }
                case 149: {
                    pn.addFragment(new XmlString(this.ts.tokenBeg, this.ts.getString()));
                    return pn;
                }
                default: {
                    this.reportError("msg.syntax");
                    return this.makeErrorNode();
                }
            }
        }
    }
    
    private List<AstNode> argumentList() throws IOException {
        if (this.matchToken(89)) {
            return null;
        }
        final List<AstNode> result = new ArrayList<AstNode>();
        final boolean wasInForInit = this.inForInit;
        this.inForInit = false;
        try {
            do {
                if (this.peekToken() == 73) {
                    this.reportError("msg.yield.parenthesized");
                }
                final AstNode en = this.assignExpr();
                if (this.peekToken() == 120) {
                    try {
                        result.add(this.generatorExpression(en, 0, true));
                    }
                    catch (final IOException ex) {}
                }
                else {
                    result.add(en);
                }
            } while (this.matchToken(90));
        }
        finally {
            this.inForInit = wasInForInit;
        }
        this.inForInit = wasInForInit;
        this.mustMatchToken(89, "msg.no.paren.arg");
        return result;
    }
    
    private AstNode memberExpr(final boolean allowCallSyntax) throws IOException {
        final int tt = this.peekToken();
        final int lineno = this.ts.lineno;
        AstNode pn;
        if (tt != 30) {
            pn = this.primaryExpr();
        }
        else {
            this.consumeToken();
            final int pos = this.ts.tokenBeg;
            final NewExpression nx = new NewExpression(pos);
            final AstNode target = this.memberExpr(false);
            int end = this.getNodeEnd(target);
            nx.setTarget(target);
            int lp = -1;
            if (this.matchToken(88)) {
                lp = this.ts.tokenBeg;
                final List<AstNode> args = this.argumentList();
                if (args != null && args.size() > 65536) {
                    this.reportError("msg.too.many.constructor.args");
                }
                final int rp = this.ts.tokenBeg;
                end = this.ts.tokenEnd;
                if (args != null) {
                    nx.setArguments(args);
                }
                nx.setParens(lp - pos, rp - pos);
            }
            if (this.matchToken(86)) {
                final ObjectLiteral initializer = this.objectLiteral();
                end = this.getNodeEnd(initializer);
                nx.setInitializer(initializer);
            }
            nx.setLength(end - pos);
            pn = nx;
        }
        pn.setLineno(lineno);
        final AstNode tail = this.memberExprTail(allowCallSyntax, pn);
        return tail;
    }
    
    private AstNode memberExprTail(final boolean allowCallSyntax, AstNode pn) throws IOException {
        if (pn == null) {
            this.codeBug();
        }
        final int pos = pn.getPosition();
    Label_0482:
        while (true) {
            final int tt = this.peekToken();
            switch (tt) {
                case 109:
                case 144: {
                    final int lineno = this.ts.lineno;
                    pn = this.propertyAccess(tt, pn);
                    pn.setLineno(lineno);
                    continue;
                }
                case 147: {
                    this.consumeToken();
                    final int opPos = this.ts.tokenBeg;
                    int rp = -1;
                    final int lineno = this.ts.lineno;
                    this.mustHaveXML();
                    this.setRequiresActivation();
                    final AstNode filter = this.expr();
                    int end = this.getNodeEnd(filter);
                    if (this.mustMatchToken(89, "msg.no.paren")) {
                        rp = this.ts.tokenBeg;
                        end = this.ts.tokenEnd;
                    }
                    final XmlDotQuery q = new XmlDotQuery(pos, end - pos);
                    q.setLeft(pn);
                    q.setRight(filter);
                    q.setOperatorPosition(opPos);
                    q.setRp(rp - pos);
                    q.setLineno(lineno);
                    pn = q;
                    continue;
                }
                case 84: {
                    this.consumeToken();
                    final int lb = this.ts.tokenBeg;
                    int rb = -1;
                    final int lineno = this.ts.lineno;
                    final AstNode expr = this.expr();
                    int end = this.getNodeEnd(expr);
                    if (this.mustMatchToken(85, "msg.no.bracket.index")) {
                        rb = this.ts.tokenBeg;
                        end = this.ts.tokenEnd;
                    }
                    final ElementGet g = new ElementGet(pos, end - pos);
                    g.setTarget(pn);
                    g.setElement(expr);
                    g.setParens(lb, rb);
                    g.setLineno(lineno);
                    pn = g;
                    continue;
                }
                case 88: {
                    if (!allowCallSyntax) {
                        break Label_0482;
                    }
                    final int lineno = this.ts.lineno;
                    this.consumeToken();
                    this.checkCallRequiresActivation(pn);
                    final FunctionCall f = new FunctionCall(pos);
                    f.setTarget(pn);
                    f.setLineno(lineno);
                    f.setLp(this.ts.tokenBeg - pos);
                    final List<AstNode> args = this.argumentList();
                    if (args != null && args.size() > 65536) {
                        this.reportError("msg.too.many.function.args");
                    }
                    f.setArguments(args);
                    f.setRp(this.ts.tokenBeg - pos);
                    f.setLength(this.ts.tokenEnd - pos);
                    pn = f;
                    continue;
                }
                default: {
                    break Label_0482;
                }
            }
        }
        return pn;
    }
    
    private AstNode propertyAccess(final int tt, final AstNode pn) throws IOException {
        if (pn == null) {
            this.codeBug();
        }
        int memberTypeFlags = 0;
        final int lineno = this.ts.lineno;
        final int dotPos = this.ts.tokenBeg;
        this.consumeToken();
        if (tt == 144) {
            this.mustHaveXML();
            memberTypeFlags = 4;
        }
        if (!this.compilerEnv.isXmlAvailable()) {
            final int maybeName = this.nextToken();
            if (maybeName != 39 && (!this.compilerEnv.isReservedKeywordAsIdentifier() || !TokenStream.isKeyword(this.ts.getString(), this.compilerEnv.getLanguageVersion(), this.inUseStrictDirective))) {
                this.reportError("msg.no.name.after.dot");
            }
            final Name name = this.createNameNode(true, 33);
            final PropertyGet pg = new PropertyGet(pn, name, dotPos);
            pg.setLineno(lineno);
            return pg;
        }
        AstNode ref = null;
        final int token = this.nextToken();
        switch (token) {
            case 50: {
                this.saveNameTokenData(this.ts.tokenBeg, "throw", this.ts.lineno);
                ref = this.propertyName(-1, "throw", memberTypeFlags);
                break;
            }
            case 39: {
                ref = this.propertyName(-1, this.ts.getString(), memberTypeFlags);
                break;
            }
            case 23: {
                this.saveNameTokenData(this.ts.tokenBeg, "*", this.ts.lineno);
                ref = this.propertyName(-1, "*", memberTypeFlags);
                break;
            }
            case 148: {
                ref = this.attributeAccess();
                break;
            }
            case 128: {
                final String name2 = this.ts.getString();
                this.saveNameTokenData(this.ts.tokenBeg, name2, this.ts.lineno);
                ref = this.propertyName(-1, name2, memberTypeFlags);
                break;
            }
            default: {
                if (this.compilerEnv.isReservedKeywordAsIdentifier()) {
                    final String name2 = Token.keywordToName(token);
                    if (name2 != null) {
                        this.saveNameTokenData(this.ts.tokenBeg, name2, this.ts.lineno);
                        ref = this.propertyName(-1, name2, memberTypeFlags);
                        break;
                    }
                }
                this.reportError("msg.no.name.after.dot");
                return this.makeErrorNode();
            }
        }
        final boolean xml = ref instanceof XmlRef;
        final InfixExpression result = xml ? new XmlMemberGet() : new PropertyGet();
        if (xml && tt == 109) {
            result.setType(109);
        }
        final int pos = pn.getPosition();
        result.setPosition(pos);
        result.setLength(this.getNodeEnd(ref) - pos);
        result.setOperatorPosition(dotPos - pos);
        result.setLineno(pn.getLineno());
        result.setLeft(pn);
        result.setRight(ref);
        return result;
    }
    
    private AstNode attributeAccess() throws IOException {
        final int tt = this.nextToken();
        final int atPos = this.ts.tokenBeg;
        switch (tt) {
            case 39: {
                return this.propertyName(atPos, this.ts.getString(), 0);
            }
            case 23: {
                this.saveNameTokenData(this.ts.tokenBeg, "*", this.ts.lineno);
                return this.propertyName(atPos, "*", 0);
            }
            case 84: {
                return this.xmlElemRef(atPos, null, -1);
            }
            default: {
                this.reportError("msg.no.name.after.xmlAttr");
                return this.makeErrorNode();
            }
        }
    }
    
    private AstNode propertyName(final int atPos, final String s, final int memberTypeFlags) throws IOException {
        final int pos = (atPos != -1) ? atPos : this.ts.tokenBeg;
        final int lineno = this.ts.lineno;
        int colonPos = -1;
        Name name = this.createNameNode(true, this.currentToken);
        Name ns = null;
        if (this.matchToken(145)) {
            ns = name;
            colonPos = this.ts.tokenBeg;
            switch (this.nextToken()) {
                case 39: {
                    name = this.createNameNode();
                    break;
                }
                case 23: {
                    this.saveNameTokenData(this.ts.tokenBeg, "*", this.ts.lineno);
                    name = this.createNameNode(false, -1);
                    break;
                }
                case 84: {
                    return this.xmlElemRef(atPos, ns, colonPos);
                }
                default: {
                    this.reportError("msg.no.name.after.coloncolon");
                    return this.makeErrorNode();
                }
            }
        }
        if (ns == null && memberTypeFlags == 0 && atPos == -1) {
            return name;
        }
        final XmlPropRef ref = new XmlPropRef(pos, this.getNodeEnd(name) - pos);
        ref.setAtPos(atPos);
        ref.setNamespace(ns);
        ref.setColonPos(colonPos);
        ref.setPropName(name);
        ref.setLineno(lineno);
        return ref;
    }
    
    private XmlElemRef xmlElemRef(final int atPos, final Name namespace, final int colonPos) throws IOException {
        final int lb = this.ts.tokenBeg;
        int rb = -1;
        final int pos = (atPos != -1) ? atPos : lb;
        final AstNode expr = this.expr();
        int end = this.getNodeEnd(expr);
        if (this.mustMatchToken(85, "msg.no.bracket.index")) {
            rb = this.ts.tokenBeg;
            end = this.ts.tokenEnd;
        }
        final XmlElemRef ref = new XmlElemRef(pos, end - pos);
        ref.setNamespace(namespace);
        ref.setColonPos(colonPos);
        ref.setAtPos(atPos);
        ref.setExpression(expr);
        ref.setBrackets(lb, rb);
        return ref;
    }
    
    private AstNode destructuringPrimaryExpr() throws IOException, ParserException {
        try {
            this.inDestructuringAssignment = true;
            return this.primaryExpr();
        }
        finally {
            this.inDestructuringAssignment = false;
        }
    }
    
    private AstNode primaryExpr() throws IOException {
        final int ttFlagged = this.peekFlaggedToken();
        final int tt = ttFlagged & 0xFFFF;
        switch (tt) {
            case 110: {
                this.consumeToken();
                return this.function(2);
            }
            case 84: {
                this.consumeToken();
                return this.arrayLiteral();
            }
            case 86: {
                this.consumeToken();
                return this.objectLiteral();
            }
            case 154: {
                this.consumeToken();
                return this.let(false, this.ts.tokenBeg);
            }
            case 88: {
                this.consumeToken();
                return this.parenExpr();
            }
            case 148: {
                this.consumeToken();
                this.mustHaveXML();
                return this.attributeAccess();
            }
            case 39: {
                this.consumeToken();
                return this.name(ttFlagged, tt);
            }
            case 40: {
                this.consumeToken();
                String s = this.ts.getString();
                if (this.inUseStrictDirective && this.ts.isNumberOldOctal()) {
                    this.reportError("msg.no.old.octal.strict");
                }
                if (this.ts.isNumberBinary()) {
                    s = "0b" + s;
                }
                if (this.ts.isNumberOldOctal()) {
                    s = "0" + s;
                }
                if (this.ts.isNumberOctal()) {
                    s = "0o" + s;
                }
                if (this.ts.isNumberHex()) {
                    s = "0x" + s;
                }
                return new NumberLiteral(this.ts.tokenBeg, s, this.ts.getNumber());
            }
            case 41: {
                this.consumeToken();
                return this.createStringLiteral();
            }
            case 24:
            case 101: {
                this.consumeToken();
                this.ts.readRegExp(tt);
                final int pos = this.ts.tokenBeg;
                final int end = this.ts.tokenEnd;
                final RegExpLiteral re = new RegExpLiteral(pos, end - pos);
                re.setValue(this.ts.getString());
                re.setFlags(this.ts.readAndClearRegExpFlags());
                return re;
            }
            case 42:
            case 43:
            case 44:
            case 45: {
                this.consumeToken();
                final int pos = this.ts.tokenBeg;
                final int end = this.ts.tokenEnd;
                return new KeywordLiteral(pos, end - pos, tt);
            }
            case 89: {
                return new EmptyExpression();
            }
            case 128: {
                this.consumeToken();
                this.reportError("msg.reserved.id");
                break;
            }
            case -1: {
                this.consumeToken();
                break;
            }
            case 0: {
                this.consumeToken();
                this.reportError("msg.unexpected.eof");
                break;
            }
            default: {
                this.consumeToken();
                this.reportError("msg.syntax");
                break;
            }
        }
        this.consumeToken();
        return this.makeErrorNode();
    }
    
    private AstNode parenExpr() throws IOException {
        final boolean wasInForInit = this.inForInit;
        this.inForInit = false;
        try {
            Comment jsdocNode = this.getAndResetJsDoc();
            final int lineno = this.ts.lineno;
            final int begin = this.ts.tokenBeg;
            final AstNode e = this.expr();
            if (this.peekToken() == 120) {
                return this.generatorExpression(e, begin);
            }
            final ParenthesizedExpression pn = new ParenthesizedExpression(e);
            if (jsdocNode == null) {
                jsdocNode = this.getAndResetJsDoc();
            }
            if (jsdocNode != null) {
                pn.setJsDocNode(jsdocNode);
            }
            this.mustMatchToken(89, "msg.no.paren");
            if (e.getType() == 129 && this.peekToken() != 165) {
                this.reportError("msg.syntax");
                return this.makeErrorNode();
            }
            pn.setLength(this.ts.tokenEnd - pn.getPosition());
            pn.setLineno(lineno);
            return pn;
        }
        finally {
            this.inForInit = wasInForInit;
        }
    }
    
    private AstNode name(final int ttFlagged, final int tt) throws IOException {
        final String nameString = this.ts.getString();
        final int namePos = this.ts.tokenBeg;
        final int nameLineno = this.ts.lineno;
        if ((ttFlagged & 0x20000) != 0x0 && this.peekToken() == 104) {
            final Label label = new Label(namePos, this.ts.tokenEnd - namePos);
            label.setName(nameString);
            label.setLineno(this.ts.lineno);
            return label;
        }
        this.saveNameTokenData(namePos, nameString, nameLineno);
        if (this.compilerEnv.isXmlAvailable()) {
            return this.propertyName(-1, nameString, 0);
        }
        return this.createNameNode(true, 39);
    }
    
    private AstNode arrayLiteral() throws IOException {
        if (this.currentToken != 84) {
            this.codeBug();
        }
        final int pos = this.ts.tokenBeg;
        int end = this.ts.tokenEnd;
        final List<AstNode> elements = new ArrayList<AstNode>();
        final ArrayLiteral pn = new ArrayLiteral(pos);
        boolean after_lb_or_comma = true;
        int afterComma = -1;
        int skipCount = 0;
        while (true) {
            final int tt = this.peekToken();
            if (tt == 90) {
                this.consumeToken();
                afterComma = this.ts.tokenEnd;
                if (!after_lb_or_comma) {
                    after_lb_or_comma = true;
                }
                else {
                    elements.add(new EmptyExpression(this.ts.tokenBeg, 1));
                    ++skipCount;
                }
            }
            else if (tt == 85) {
                this.consumeToken();
                end = this.ts.tokenEnd;
                pn.setDestructuringLength(elements.size() + (after_lb_or_comma ? 1 : 0));
                pn.setSkipCount(skipCount);
                if (afterComma != -1) {
                    this.warnTrailingComma(pos, elements, afterComma);
                    break;
                }
                break;
            }
            else {
                if (tt == 120 && !after_lb_or_comma && elements.size() == 1) {
                    return this.arrayComprehension(elements.get(0), pos);
                }
                if (tt == 0) {
                    this.reportError("msg.no.bracket.arg");
                    break;
                }
                if (!after_lb_or_comma) {
                    this.reportError("msg.no.bracket.arg");
                }
                elements.add(this.assignExpr());
                after_lb_or_comma = (0 != 0);
                afterComma = -1;
            }
        }
        for (final AstNode e : elements) {
            pn.addElement(e);
        }
        pn.setLength(end - pos);
        return pn;
    }
    
    private AstNode arrayComprehension(final AstNode result, final int pos) throws IOException {
        final List<ArrayComprehensionLoop> loops = new ArrayList<ArrayComprehensionLoop>();
        while (this.peekToken() == 120) {
            loops.add(this.arrayComprehensionLoop());
        }
        int ifPos = -1;
        ConditionData data = null;
        if (this.peekToken() == 113) {
            this.consumeToken();
            ifPos = this.ts.tokenBeg - pos;
            data = this.condition();
        }
        this.mustMatchToken(85, "msg.no.bracket.arg");
        final ArrayComprehension pn = new ArrayComprehension(pos, this.ts.tokenEnd - pos);
        pn.setResult(result);
        pn.setLoops(loops);
        if (data != null) {
            pn.setIfPosition(ifPos);
            pn.setFilter(data.condition);
            pn.setFilterLp(data.lp - pos);
            pn.setFilterRp(data.rp - pos);
        }
        return pn;
    }
    
    private ArrayComprehensionLoop arrayComprehensionLoop() throws IOException {
        if (this.nextToken() != 120) {
            this.codeBug();
        }
        final int pos = this.ts.tokenBeg;
        int eachPos = -1;
        int lp = -1;
        int rp = -1;
        int inPos = -1;
        boolean isForIn = false;
        boolean isForOf = false;
        final ArrayComprehensionLoop pn = new ArrayComprehensionLoop(pos);
        this.pushScope(pn);
        try {
            if (this.matchToken(39)) {
                if (this.ts.getString().equals("each")) {
                    eachPos = this.ts.tokenBeg - pos;
                }
                else {
                    this.reportError("msg.no.paren.for");
                }
            }
            if (this.mustMatchToken(88, "msg.no.paren.for")) {
                lp = this.ts.tokenBeg - pos;
            }
            AstNode iter = null;
            switch (this.peekToken()) {
                case 84:
                case 86: {
                    iter = this.destructuringPrimaryExpr();
                    this.markDestructuring(iter);
                    break;
                }
                case 39: {
                    this.consumeToken();
                    iter = this.createNameNode();
                    break;
                }
                default: {
                    this.reportError("msg.bad.var");
                    break;
                }
            }
            if (iter.getType() == 39) {
                this.defineSymbol(154, this.ts.getString(), true);
            }
            Label_0325: {
                switch (this.nextToken()) {
                    case 52: {
                        inPos = this.ts.tokenBeg - pos;
                        isForIn = true;
                        break Label_0325;
                    }
                    case 39: {
                        if ("of".equals(this.ts.getString())) {
                            if (eachPos != -1) {
                                this.reportError("msg.invalid.for.each");
                            }
                            inPos = this.ts.tokenBeg - pos;
                            isForOf = true;
                            break Label_0325;
                        }
                        break;
                    }
                }
                this.reportError("msg.in.after.for.name");
            }
            final AstNode obj = this.expr();
            if (this.mustMatchToken(89, "msg.no.paren.for.ctrl")) {
                rp = this.ts.tokenBeg - pos;
            }
            pn.setLength(this.ts.tokenEnd - pos);
            pn.setIterator(iter);
            pn.setIteratedObject(obj);
            pn.setInPosition(inPos);
            pn.setEachPosition(eachPos);
            pn.setIsForEach(eachPos != -1);
            pn.setParens(lp, rp);
            pn.setIsForOf(isForOf);
            return pn;
        }
        finally {
            this.popScope();
        }
    }
    
    private AstNode generatorExpression(final AstNode result, final int pos) throws IOException {
        return this.generatorExpression(result, pos, false);
    }
    
    private AstNode generatorExpression(final AstNode result, final int pos, final boolean inFunctionParams) throws IOException {
        final List<GeneratorExpressionLoop> loops = new ArrayList<GeneratorExpressionLoop>();
        while (this.peekToken() == 120) {
            loops.add(this.generatorExpressionLoop());
        }
        int ifPos = -1;
        ConditionData data = null;
        if (this.peekToken() == 113) {
            this.consumeToken();
            ifPos = this.ts.tokenBeg - pos;
            data = this.condition();
        }
        if (!inFunctionParams) {
            this.mustMatchToken(89, "msg.no.paren.let");
        }
        final GeneratorExpression pn = new GeneratorExpression(pos, this.ts.tokenEnd - pos);
        pn.setResult(result);
        pn.setLoops(loops);
        if (data != null) {
            pn.setIfPosition(ifPos);
            pn.setFilter(data.condition);
            pn.setFilterLp(data.lp - pos);
            pn.setFilterRp(data.rp - pos);
        }
        return pn;
    }
    
    private GeneratorExpressionLoop generatorExpressionLoop() throws IOException {
        if (this.nextToken() != 120) {
            this.codeBug();
        }
        final int pos = this.ts.tokenBeg;
        int lp = -1;
        int rp = -1;
        int inPos = -1;
        final GeneratorExpressionLoop pn = new GeneratorExpressionLoop(pos);
        this.pushScope(pn);
        try {
            if (this.mustMatchToken(88, "msg.no.paren.for")) {
                lp = this.ts.tokenBeg - pos;
            }
            AstNode iter = null;
            switch (this.peekToken()) {
                case 84:
                case 86: {
                    iter = this.destructuringPrimaryExpr();
                    this.markDestructuring(iter);
                    break;
                }
                case 39: {
                    this.consumeToken();
                    iter = this.createNameNode();
                    break;
                }
                default: {
                    this.reportError("msg.bad.var");
                    break;
                }
            }
            if (iter.getType() == 39) {
                this.defineSymbol(154, this.ts.getString(), true);
            }
            if (this.mustMatchToken(52, "msg.in.after.for.name")) {
                inPos = this.ts.tokenBeg - pos;
            }
            final AstNode obj = this.expr();
            if (this.mustMatchToken(89, "msg.no.paren.for.ctrl")) {
                rp = this.ts.tokenBeg - pos;
            }
            pn.setLength(this.ts.tokenEnd - pos);
            pn.setIterator(iter);
            pn.setIteratedObject(obj);
            pn.setInPosition(inPos);
            pn.setParens(lp, rp);
            return pn;
        }
        finally {
            this.popScope();
        }
    }
    
    private ObjectLiteral objectLiteral() throws IOException {
        final int pos = this.ts.tokenBeg;
        final int lineno = this.ts.lineno;
        int afterComma = -1;
        final List<ObjectProperty> elems = new ArrayList<ObjectProperty>();
        Set<String> getterNames = null;
        Set<String> setterNames = null;
        if (this.inUseStrictDirective) {
            getterNames = new HashSet<String>();
            setterNames = new HashSet<String>();
        }
        final Comment objJsdocNode = this.getAndResetJsDoc();
        while (true) {
            String propertyName = null;
            int entryKind = 1;
            final int tt = this.peekToken();
            final Comment jsdocNode = this.getAndResetJsDoc();
            if (tt == 87) {
                if (afterComma != -1) {
                    this.warnTrailingComma(pos, elems, afterComma);
                    break;
                }
                break;
            }
            else {
                AstNode pname = this.objliteralProperty();
                if (pname == null) {
                    propertyName = null;
                    this.reportError("msg.bad.prop");
                }
                else {
                    propertyName = this.ts.getString();
                    final int ppos = this.ts.tokenBeg;
                    this.consumeToken();
                    final int peeked = this.peekToken();
                    if (peeked != 90 && peeked != 104 && peeked != 87) {
                        if (peeked == 88) {
                            entryKind = 8;
                        }
                        else if (pname.getType() == 39) {
                            if ("get".equals(propertyName)) {
                                entryKind = 2;
                            }
                            else if ("set".equals(propertyName)) {
                                entryKind = 4;
                            }
                        }
                        if (entryKind == 2 || entryKind == 4) {
                            pname = this.objliteralProperty();
                            if (pname == null) {
                                this.reportError("msg.bad.prop");
                            }
                            this.consumeToken();
                        }
                        if (pname == null) {
                            propertyName = null;
                        }
                        else {
                            propertyName = this.ts.getString();
                            final ObjectProperty objectProp = this.methodDefinition(ppos, pname, entryKind);
                            pname.setJsDocNode(jsdocNode);
                            elems.add(objectProp);
                        }
                    }
                    else {
                        pname.setJsDocNode(jsdocNode);
                        elems.add(this.plainProperty(pname, tt));
                    }
                }
                if (this.inUseStrictDirective && propertyName != null) {
                    switch (entryKind) {
                        case 1:
                        case 8: {
                            if (getterNames.contains(propertyName) || setterNames.contains(propertyName)) {
                                this.addError("msg.dup.obj.lit.prop.strict", propertyName);
                            }
                            getterNames.add(propertyName);
                            setterNames.add(propertyName);
                            break;
                        }
                        case 2: {
                            if (getterNames.contains(propertyName)) {
                                this.addError("msg.dup.obj.lit.prop.strict", propertyName);
                            }
                            getterNames.add(propertyName);
                            break;
                        }
                        case 4: {
                            if (setterNames.contains(propertyName)) {
                                this.addError("msg.dup.obj.lit.prop.strict", propertyName);
                            }
                            setterNames.add(propertyName);
                            break;
                        }
                    }
                }
                this.getAndResetJsDoc();
                if (!this.matchToken(90)) {
                    break;
                }
                afterComma = this.ts.tokenEnd;
            }
        }
        this.mustMatchToken(87, "msg.no.brace.prop");
        final ObjectLiteral pn = new ObjectLiteral(pos, this.ts.tokenEnd - pos);
        if (objJsdocNode != null) {
            pn.setJsDocNode(objJsdocNode);
        }
        pn.setElements(elems);
        pn.setLineno(lineno);
        return pn;
    }
    
    private AstNode objliteralProperty() throws IOException {
        final int tt = this.peekToken();
        AstNode pname = null;
        switch (tt) {
            case 39: {
                pname = this.createNameNode();
                break;
            }
            case 41: {
                pname = this.createStringLiteral();
                break;
            }
            case 40: {
                pname = new NumberLiteral(this.ts.tokenBeg, this.ts.getString(), this.ts.getNumber());
                break;
            }
            default: {
                if (this.compilerEnv.isReservedKeywordAsIdentifier() && TokenStream.isKeyword(this.ts.getString(), this.compilerEnv.getLanguageVersion(), this.inUseStrictDirective)) {
                    pname = this.createNameNode();
                    break;
                }
                return null;
            }
        }
        return pname;
    }
    
    private ObjectProperty plainProperty(final AstNode property, final int ptt) throws IOException {
        final int tt = this.peekToken();
        if ((tt == 90 || tt == 87) && ptt == 39 && this.compilerEnv.getLanguageVersion() >= 180) {
            if (!this.inDestructuringAssignment) {
                this.reportError("msg.bad.object.init");
            }
            final AstNode nn = new Name(property.getPosition(), property.getString());
            final ObjectProperty pn = new ObjectProperty();
            pn.putProp(26, Boolean.TRUE);
            pn.setLeftAndRight(property, nn);
            return pn;
        }
        this.mustMatchToken(104, "msg.no.colon.prop");
        final ObjectProperty pn2 = new ObjectProperty();
        pn2.setOperatorPosition(this.ts.tokenBeg);
        pn2.setLeftAndRight(property, this.assignExpr());
        return pn2;
    }
    
    private ObjectProperty methodDefinition(final int pos, final AstNode propName, final int entryKind) throws IOException {
        final FunctionNode fn = this.function(2);
        final Name name = fn.getFunctionName();
        if (name != null && name.length() != 0) {
            this.reportError("msg.bad.prop");
        }
        final ObjectProperty pn = new ObjectProperty(pos);
        switch (entryKind) {
            case 2: {
                pn.setIsGetterMethod();
                fn.setFunctionIsGetterMethod();
                break;
            }
            case 4: {
                pn.setIsSetterMethod();
                fn.setFunctionIsSetterMethod();
                break;
            }
            case 8: {
                pn.setIsNormalMethod();
                fn.setFunctionIsNormalMethod();
                break;
            }
        }
        final int end = this.getNodeEnd(fn);
        pn.setLeft(propName);
        pn.setRight(fn);
        pn.setLength(end - pos);
        return pn;
    }
    
    private Name createNameNode() {
        return this.createNameNode(false, 39);
    }
    
    private Name createNameNode(final boolean checkActivation, final int token) {
        int beg = this.ts.tokenBeg;
        String s = this.ts.getString();
        int lineno = this.ts.lineno;
        if (!"".equals(this.prevNameTokenString)) {
            beg = this.prevNameTokenStart;
            s = this.prevNameTokenString;
            lineno = this.prevNameTokenLineno;
            this.prevNameTokenStart = 0;
            this.prevNameTokenString = "";
            this.prevNameTokenLineno = 0;
        }
        if (s == null) {
            if (this.compilerEnv.isIdeMode()) {
                s = "";
            }
            else {
                this.codeBug();
            }
        }
        final Name name = new Name(beg, s);
        name.setLineno(lineno);
        if (checkActivation) {
            this.checkActivationName(s, token);
        }
        return name;
    }
    
    private StringLiteral createStringLiteral() {
        final int pos = this.ts.tokenBeg;
        final int end = this.ts.tokenEnd;
        final StringLiteral s = new StringLiteral(pos, end - pos);
        s.setLineno(this.ts.lineno);
        s.setValue(this.ts.getString());
        s.setQuoteCharacter(this.ts.getQuoteChar());
        return s;
    }
    
    protected void checkActivationName(final String name, final int token) {
        if (!this.insideFunction()) {
            return;
        }
        boolean activation = false;
        if ("arguments".equals(name) && ((FunctionNode)this.currentScriptOrFn).getFunctionType() != 4) {
            activation = true;
        }
        else if (this.compilerEnv.getActivationNames() != null && this.compilerEnv.getActivationNames().contains(name)) {
            activation = true;
        }
        else if ("length".equals(name) && token == 33 && this.compilerEnv.getLanguageVersion() == 120) {
            activation = true;
        }
        if (activation) {
            this.setRequiresActivation();
        }
    }
    
    protected void setRequiresActivation() {
        if (this.insideFunction()) {
            ((FunctionNode)this.currentScriptOrFn).setRequiresActivation();
        }
    }
    
    private void checkCallRequiresActivation(final AstNode pn) {
        if ((pn.getType() == 39 && "eval".equals(((Name)pn).getIdentifier())) || (pn.getType() == 33 && "eval".equals(((PropertyGet)pn).getProperty().getIdentifier()))) {
            this.setRequiresActivation();
        }
    }
    
    protected void setIsGenerator() {
        if (this.insideFunction()) {
            ((FunctionNode)this.currentScriptOrFn).setIsGenerator();
        }
    }
    
    private void checkBadIncDec(final UnaryExpression expr) {
        final AstNode op = this.removeParens(expr.getOperand());
        final int tt = op.getType();
        if (tt != 39 && tt != 33 && tt != 36 && tt != 68 && tt != 38) {
            this.reportError((expr.getType() == 107) ? "msg.bad.incr" : "msg.bad.decr");
        }
    }
    
    private ErrorNode makeErrorNode() {
        final ErrorNode pn = new ErrorNode(this.ts.tokenBeg, this.ts.tokenEnd - this.ts.tokenBeg);
        pn.setLineno(this.ts.lineno);
        return pn;
    }
    
    private int nodeEnd(final AstNode node) {
        return node.getPosition() + node.getLength();
    }
    
    private void saveNameTokenData(final int pos, final String name, final int lineno) {
        this.prevNameTokenStart = pos;
        this.prevNameTokenString = name;
        this.prevNameTokenLineno = lineno;
    }
    
    private int lineBeginningFor(int pos) {
        if (this.sourceChars == null) {
            return -1;
        }
        if (pos <= 0) {
            return 0;
        }
        final char[] buf = this.sourceChars;
        if (pos >= buf.length) {
            pos = buf.length - 1;
        }
        while (--pos >= 0) {
            final char c = buf[pos];
            if (ScriptRuntime.isJSLineTerminator(c)) {
                return pos + 1;
            }
        }
        return 0;
    }
    
    private void warnMissingSemi(final int pos, final int end) {
        if (this.compilerEnv.isStrictMode()) {
            final int[] linep = new int[2];
            final String line = this.ts.getLine(end, linep);
            final int beg = this.compilerEnv.isIdeMode() ? Math.max(pos, end - linep[1]) : pos;
            if (line != null) {
                this.addStrictWarning("msg.missing.semi", "", beg, end - beg, linep[0], line, linep[1]);
            }
            else {
                this.addStrictWarning("msg.missing.semi", "", beg, end - beg);
            }
        }
    }
    
    private void warnTrailingComma(int pos, final List<?> elems, final int commaPos) {
        if (this.compilerEnv.getWarnTrailingComma()) {
            if (!elems.isEmpty()) {
                pos = ((AstNode)elems.get(0)).getPosition();
            }
            pos = Math.max(pos, this.lineBeginningFor(commaPos));
            this.addWarning("msg.extra.trailing.comma", pos, commaPos - pos);
        }
    }
    
    private String readFully(final Reader reader) throws IOException {
        final BufferedReader in = new BufferedReader(reader);
        try {
            final char[] cbuf = new char[1024];
            final StringBuilder sb = new StringBuilder(1024);
            int bytes_read;
            while ((bytes_read = in.read(cbuf, 0, 1024)) != -1) {
                sb.append(cbuf, 0, bytes_read);
            }
            return sb.toString();
        }
        finally {
            in.close();
        }
    }
    
    Node createDestructuringAssignment(final int type, final Node left, final Node right) {
        final String tempName = this.currentScriptOrFn.getNextTempName();
        final Node result = this.destructuringAssignmentHelper(type, left, right, tempName);
        final Node comma = result.getLastChild();
        comma.addChildToBack(this.createName(tempName));
        return result;
    }
    
    Node destructuringAssignmentHelper(final int variableType, final Node left, final Node right, final String tempName) {
        final Scope result = this.createScopeNode(159, left.getLineno());
        result.addChildToFront(new Node(154, this.createName(39, tempName, right)));
        try {
            this.pushScope(result);
            this.defineSymbol(154, tempName, true);
        }
        finally {
            this.popScope();
        }
        this.popScope();
        final Node comma = new Node(90);
        result.addChildToBack(comma);
        final List<String> destructuringNames = new ArrayList<String>();
        boolean empty = true;
        switch (left.getType()) {
            case 66: {
                empty = this.destructuringArray((ArrayLiteral)left, variableType, tempName, comma, destructuringNames);
                break;
            }
            case 67: {
                empty = this.destructuringObject((ObjectLiteral)left, variableType, tempName, comma, destructuringNames);
                break;
            }
            case 33:
            case 36: {
                switch (variableType) {
                    case 123:
                    case 154:
                    case 155: {
                        this.reportError("msg.bad.assign.left");
                        break;
                    }
                }
                comma.addChildToBack(this.simpleAssignment(left, this.createName(tempName)));
                break;
            }
            default: {
                this.reportError("msg.bad.assign.left");
                break;
            }
        }
        if (empty) {
            comma.addChildToBack(this.createNumber(0.0));
        }
        result.putProp(22, destructuringNames);
        return result;
    }
    
    boolean destructuringArray(final ArrayLiteral array, final int variableType, final String tempName, final Node parent, final List<String> destructuringNames) {
        boolean empty = true;
        final int setOp = (variableType == 155) ? 156 : 8;
        int index = 0;
        for (final AstNode n : array.getElements()) {
            if (n.getType() == 129) {
                ++index;
            }
            else {
                final Node rightElem = new Node(36, this.createName(tempName), this.createNumber(index));
                if (n.getType() == 39) {
                    final String name = n.getString();
                    parent.addChildToBack(new Node(setOp, this.createName(49, name, null), rightElem));
                    if (variableType != -1) {
                        this.defineSymbol(variableType, name, true);
                        destructuringNames.add(name);
                    }
                }
                else {
                    parent.addChildToBack(this.destructuringAssignmentHelper(variableType, n, rightElem, this.currentScriptOrFn.getNextTempName()));
                }
                ++index;
                empty = false;
            }
        }
        return empty;
    }
    
    boolean destructuringObject(final ObjectLiteral node, final int variableType, final String tempName, final Node parent, final List<String> destructuringNames) {
        boolean empty = true;
        final int setOp = (variableType == 155) ? 156 : 8;
        for (final ObjectProperty prop : node.getElements()) {
            int lineno = 0;
            if (this.ts != null) {
                lineno = this.ts.lineno;
            }
            final AstNode id = prop.getLeft();
            Node rightElem = null;
            if (id instanceof Name) {
                final Node s = Node.newString(((Name)id).getIdentifier());
                rightElem = new Node(33, this.createName(tempName), s);
            }
            else if (id instanceof StringLiteral) {
                final Node s = Node.newString(((StringLiteral)id).getValue());
                rightElem = new Node(33, this.createName(tempName), s);
            }
            else {
                if (!(id instanceof NumberLiteral)) {
                    throw this.codeBug();
                }
                final Node s = this.createNumber((int)((NumberLiteral)id).getNumber());
                rightElem = new Node(36, this.createName(tempName), s);
            }
            rightElem.setLineno(lineno);
            final AstNode value = prop.getRight();
            if (value.getType() == 39) {
                final String name = ((Name)value).getIdentifier();
                parent.addChildToBack(new Node(setOp, this.createName(49, name, null), rightElem));
                if (variableType != -1) {
                    this.defineSymbol(variableType, name, true);
                    destructuringNames.add(name);
                }
            }
            else {
                parent.addChildToBack(this.destructuringAssignmentHelper(variableType, value, rightElem, this.currentScriptOrFn.getNextTempName()));
            }
            empty = false;
        }
        return empty;
    }
    
    protected Node createName(final String name) {
        this.checkActivationName(name, 39);
        return Node.newString(39, name);
    }
    
    protected Node createName(final int type, final String name, final Node child) {
        final Node result = this.createName(name);
        result.setType(type);
        if (child != null) {
            result.addChildToBack(child);
        }
        return result;
    }
    
    protected Node createNumber(final double number) {
        return Node.newNumber(number);
    }
    
    protected Scope createScopeNode(final int token, final int lineno) {
        final Scope scope = new Scope();
        scope.setType(token);
        scope.setLineno(lineno);
        return scope;
    }
    
    protected Node simpleAssignment(final Node left, final Node right) {
        final int nodeType = left.getType();
        switch (nodeType) {
            case 39: {
                final String name = ((Name)left).getIdentifier();
                if (this.inUseStrictDirective && ("eval".equals(name) || "arguments".equals(name))) {
                    this.reportError("msg.bad.id.strict", name);
                }
                left.setType(49);
                return new Node(8, left, right);
            }
            case 33:
            case 36: {
                Node obj;
                Node id;
                if (left instanceof PropertyGet) {
                    obj = ((PropertyGet)left).getTarget();
                    id = ((PropertyGet)left).getProperty();
                }
                else if (left instanceof ElementGet) {
                    obj = ((ElementGet)left).getTarget();
                    id = ((ElementGet)left).getElement();
                }
                else {
                    obj = left.getFirstChild();
                    id = left.getLastChild();
                }
                int type;
                if (nodeType == 33) {
                    type = 35;
                    id.setType(41);
                }
                else {
                    type = 37;
                }
                return new Node(type, obj, id, right);
            }
            case 68: {
                final Node ref = left.getFirstChild();
                this.checkMutableReference(ref);
                return new Node(69, ref, right);
            }
            default: {
                throw this.codeBug();
            }
        }
    }
    
    protected void checkMutableReference(final Node n) {
        final int memberTypeFlags = n.getIntProp(16, 0);
        if ((memberTypeFlags & 0x4) != 0x0) {
            this.reportError("msg.bad.assign.left");
        }
    }
    
    protected AstNode removeParens(AstNode node) {
        while (node instanceof ParenthesizedExpression) {
            node = ((ParenthesizedExpression)node).getExpression();
        }
        return node;
    }
    
    void markDestructuring(final AstNode node) {
        if (node instanceof DestructuringForm) {
            ((DestructuringForm)node).setIsDestructuring(true);
        }
        else if (node instanceof ParenthesizedExpression) {
            this.markDestructuring(((ParenthesizedExpression)node).getExpression());
        }
    }
    
    private RuntimeException codeBug() throws RuntimeException {
        throw Kit.codeBug("ts.cursor=" + this.ts.cursor + ", ts.tokenBeg=" + this.ts.tokenBeg + ", currentToken=" + this.currentToken);
    }
    
    public void setDefaultUseStrictDirective(final boolean useStrict) {
        this.defaultUseStrictDirective = useStrict;
    }
    
    public boolean inUseStrictDirective() {
        return this.inUseStrictDirective;
    }
    
    static /* synthetic */ void access$1(final Parser parser, final Map labelSet) {
        parser.labelSet = labelSet;
    }
    
    static /* synthetic */ void access$3(final Parser parser, final List loopSet) {
        parser.loopSet = loopSet;
    }
    
    static /* synthetic */ void access$5(final Parser parser, final List loopAndSwitchSet) {
        parser.loopAndSwitchSet = loopAndSwitchSet;
    }
    
    static /* synthetic */ void access$7(final Parser parser, final int endFlags) {
        parser.endFlags = endFlags;
    }
    
    static /* synthetic */ void access$9(final Parser parser, final boolean inForInit) {
        parser.inForInit = inForInit;
    }
    
    private static class ParserException extends RuntimeException
    {
        static final long serialVersionUID = 5882582646773765630L;
    }
    
    private static class ConditionData
    {
        AstNode condition;
        int lp;
        int rp;
        
        private ConditionData() {
            this.lp = -1;
            this.rp = -1;
        }
    }
    
    protected class PerFunctionVariables
    {
        private ScriptNode savedCurrentScriptOrFn;
        private Scope savedCurrentScope;
        private int savedEndFlags;
        private boolean savedInForInit;
        private Map<String, LabeledStatement> savedLabelSet;
        private List<Loop> savedLoopSet;
        private List<Jump> savedLoopAndSwitchSet;
        
        PerFunctionVariables(final FunctionNode fnNode) {
            this.savedCurrentScriptOrFn = Parser.this.currentScriptOrFn;
            Parser.this.currentScriptOrFn = fnNode;
            this.savedCurrentScope = Parser.this.currentScope;
            Parser.this.currentScope = fnNode;
            this.savedLabelSet = Parser.this.labelSet;
            Parser.access$1(Parser.this, null);
            this.savedLoopSet = Parser.this.loopSet;
            Parser.access$3(Parser.this, null);
            this.savedLoopAndSwitchSet = Parser.this.loopAndSwitchSet;
            Parser.access$5(Parser.this, null);
            this.savedEndFlags = Parser.this.endFlags;
            Parser.access$7(Parser.this, 0);
            this.savedInForInit = Parser.this.inForInit;
            Parser.access$9(Parser.this, false);
        }
        
        void restore() {
            Parser.this.currentScriptOrFn = this.savedCurrentScriptOrFn;
            Parser.this.currentScope = this.savedCurrentScope;
            Parser.access$1(Parser.this, this.savedLabelSet);
            Parser.access$3(Parser.this, this.savedLoopSet);
            Parser.access$5(Parser.this, this.savedLoopAndSwitchSet);
            Parser.access$7(Parser.this, this.savedEndFlags);
            Parser.access$9(Parser.this, this.savedInForInit);
        }
    }
}
