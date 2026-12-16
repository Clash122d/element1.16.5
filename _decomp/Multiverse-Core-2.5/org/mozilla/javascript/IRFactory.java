// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import org.mozilla.javascript.ast.DestructuringForm;
import org.mozilla.javascript.ast.Symbol;
import org.mozilla.javascript.ast.XmlElemRef;
import org.mozilla.javascript.ast.XmlPropRef;
import org.mozilla.javascript.ast.XmlExpression;
import org.mozilla.javascript.ast.XmlFragment;
import org.mozilla.javascript.ast.XmlString;
import org.mozilla.javascript.ast.VariableInitializer;
import org.mozilla.javascript.ast.Loop;
import org.mozilla.javascript.ast.EmptyExpression;
import org.mozilla.javascript.ast.CatchClause;
import org.mozilla.javascript.ast.Block;
import org.mozilla.javascript.ast.SwitchCase;
import org.mozilla.javascript.ast.ObjectProperty;
import org.mozilla.javascript.ast.Label;
import org.mozilla.javascript.ast.XmlDotQuery;
import org.mozilla.javascript.ast.GeneratorExpressionLoop;
import org.mozilla.javascript.ast.Jump;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.ast.ArrayComprehensionLoop;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.XmlLiteral;
import org.mozilla.javascript.ast.XmlRef;
import org.mozilla.javascript.ast.LetNode;
import org.mozilla.javascript.ast.LabeledStatement;
import org.mozilla.javascript.ast.ParenthesizedExpression;
import org.mozilla.javascript.ast.VariableDeclaration;
import org.mozilla.javascript.ast.InfixExpression;
import org.mozilla.javascript.ast.XmlMemberGet;
import org.mozilla.javascript.ast.UnaryExpression;
import org.mozilla.javascript.ast.Assignment;
import org.mozilla.javascript.ast.ExpressionStatement;
import org.mozilla.javascript.ast.Yield;
import org.mozilla.javascript.ast.WithStatement;
import org.mozilla.javascript.ast.WhileLoop;
import org.mozilla.javascript.ast.TryStatement;
import org.mozilla.javascript.ast.ThrowStatement;
import org.mozilla.javascript.ast.SwitchStatement;
import org.mozilla.javascript.ast.StringLiteral;
import org.mozilla.javascript.ast.ReturnStatement;
import org.mozilla.javascript.ast.RegExpLiteral;
import org.mozilla.javascript.ast.ObjectLiteral;
import org.mozilla.javascript.ast.NewExpression;
import org.mozilla.javascript.ast.NumberLiteral;
import org.mozilla.javascript.ast.Name;
import org.mozilla.javascript.ast.IfStatement;
import org.mozilla.javascript.ast.ConditionalExpression;
import org.mozilla.javascript.ast.PropertyGet;
import org.mozilla.javascript.ast.ElementGet;
import org.mozilla.javascript.ast.GeneratorExpression;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.ForLoop;
import org.mozilla.javascript.ast.ForInLoop;
import org.mozilla.javascript.ast.DoLoop;
import org.mozilla.javascript.ast.ContinueStatement;
import org.mozilla.javascript.ast.FunctionCall;
import org.mozilla.javascript.ast.BreakStatement;
import org.mozilla.javascript.ast.ArrayLiteral;
import org.mozilla.javascript.ast.ArrayComprehension;
import org.mozilla.javascript.ast.AstNode;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.ast.AstRoot;

public final class IRFactory extends Parser
{
    private static final int LOOP_DO_WHILE = 0;
    private static final int LOOP_WHILE = 1;
    private static final int LOOP_FOR = 2;
    private static final int ALWAYS_TRUE_BOOLEAN = 1;
    private static final int ALWAYS_FALSE_BOOLEAN = -1;
    private Decompiler decompiler;
    
    public IRFactory() {
        this.decompiler = new Decompiler();
    }
    
    public IRFactory(final CompilerEnvirons env) {
        this(env, env.getErrorReporter());
    }
    
    public IRFactory(final CompilerEnvirons env, final ErrorReporter errorReporter) {
        super(env, errorReporter);
        this.decompiler = new Decompiler();
    }
    
    public ScriptNode transformTree(final AstRoot root) {
        this.currentScriptOrFn = root;
        this.inUseStrictDirective = root.isInStrictMode();
        final int sourceStartOffset = this.decompiler.getCurrentOffset();
        final ScriptNode script = (ScriptNode)this.transform(root);
        final int sourceEndOffset = this.decompiler.getCurrentOffset();
        script.setEncodedSourceBounds(sourceStartOffset, sourceEndOffset);
        if (this.compilerEnv.isGeneratingSource()) {
            script.setEncodedSource(this.decompiler.getEncodedSource());
        }
        this.decompiler = null;
        return script;
    }
    
    public Node transform(final AstNode node) {
        switch (node.getType()) {
            case 158: {
                return this.transformArrayComp((ArrayComprehension)node);
            }
            case 66: {
                return this.transformArrayLiteral((ArrayLiteral)node);
            }
            case 130: {
                return this.transformBlock(node);
            }
            case 121: {
                return this.transformBreak((BreakStatement)node);
            }
            case 38: {
                return this.transformFunctionCall((FunctionCall)node);
            }
            case 122: {
                return this.transformContinue((ContinueStatement)node);
            }
            case 119: {
                return this.transformDoLoop((DoLoop)node);
            }
            case 129: {
                return node;
            }
            case 120: {
                if (node instanceof ForInLoop) {
                    return this.transformForInLoop((ForInLoop)node);
                }
                return this.transformForLoop((ForLoop)node);
            }
            case 110: {
                return this.transformFunction((FunctionNode)node);
            }
            case 163: {
                return this.transformGenExpr((GeneratorExpression)node);
            }
            case 36: {
                return this.transformElementGet((ElementGet)node);
            }
            case 33: {
                return this.transformPropertyGet((PropertyGet)node);
            }
            case 103: {
                return this.transformCondExpr((ConditionalExpression)node);
            }
            case 113: {
                return this.transformIf((IfStatement)node);
            }
            case 42:
            case 43:
            case 44:
            case 45:
            case 161: {
                return this.transformLiteral(node);
            }
            case 39: {
                return this.transformName((Name)node);
            }
            case 40: {
                return this.transformNumber((NumberLiteral)node);
            }
            case 30: {
                return this.transformNewExpr((NewExpression)node);
            }
            case 67: {
                return this.transformObjectLiteral((ObjectLiteral)node);
            }
            case 48: {
                return this.transformRegExp((RegExpLiteral)node);
            }
            case 4: {
                return this.transformReturn((ReturnStatement)node);
            }
            case 137: {
                return this.transformScript((ScriptNode)node);
            }
            case 41: {
                return this.transformString((StringLiteral)node);
            }
            case 115: {
                return this.transformSwitch((SwitchStatement)node);
            }
            case 50: {
                return this.transformThrow((ThrowStatement)node);
            }
            case 82: {
                return this.transformTry((TryStatement)node);
            }
            case 118: {
                return this.transformWhileLoop((WhileLoop)node);
            }
            case 124: {
                return this.transformWith((WithStatement)node);
            }
            case 73: {
                return this.transformYield((Yield)node);
            }
            default: {
                if (node instanceof ExpressionStatement) {
                    return this.transformExprStmt((ExpressionStatement)node);
                }
                if (node instanceof Assignment) {
                    return this.transformAssignment((Assignment)node);
                }
                if (node instanceof UnaryExpression) {
                    return this.transformUnary((UnaryExpression)node);
                }
                if (node instanceof XmlMemberGet) {
                    return this.transformXmlMemberGet((XmlMemberGet)node);
                }
                if (node instanceof InfixExpression) {
                    return this.transformInfix((InfixExpression)node);
                }
                if (node instanceof VariableDeclaration) {
                    return this.transformVariables((VariableDeclaration)node);
                }
                if (node instanceof ParenthesizedExpression) {
                    return this.transformParenExpr((ParenthesizedExpression)node);
                }
                if (node instanceof LabeledStatement) {
                    return this.transformLabeledStatement((LabeledStatement)node);
                }
                if (node instanceof LetNode) {
                    return this.transformLetNode((LetNode)node);
                }
                if (node instanceof XmlRef) {
                    return this.transformXmlRef((XmlRef)node);
                }
                if (node instanceof XmlLiteral) {
                    return this.transformXmlLiteral((XmlLiteral)node);
                }
                throw new IllegalArgumentException("Can't transform: " + node);
            }
        }
    }
    
    private Node transformArrayComp(final ArrayComprehension node) {
        final int lineno = node.getLineno();
        final Scope scopeNode = this.createScopeNode(158, lineno);
        final String arrayName = this.currentScriptOrFn.getNextTempName();
        this.pushScope(scopeNode);
        try {
            this.defineSymbol(154, arrayName, false);
            final Node block = new Node(130, lineno);
            final Node newArray = this.createCallOrNew(30, this.createName("Array"));
            final Node init = new Node(134, this.createAssignment(91, this.createName(arrayName), newArray), lineno);
            block.addChildToBack(init);
            block.addChildToBack(this.arrayCompTransformHelper(node, arrayName));
            scopeNode.addChildToBack(block);
            scopeNode.addChildToBack(this.createName(arrayName));
            return scopeNode;
        }
        finally {
            this.popScope();
        }
    }
    
    private Node arrayCompTransformHelper(final ArrayComprehension node, final String arrayName) {
        this.decompiler.addToken(84);
        final int lineno = node.getLineno();
        Node expr = this.transform(node.getResult());
        final List<ArrayComprehensionLoop> loops = node.getLoops();
        final int numLoops = loops.size();
        final Node[] iterators = new Node[numLoops];
        final Node[] iteratedObjs = new Node[numLoops];
        for (int i = 0; i < numLoops; ++i) {
            final ArrayComprehensionLoop acl = loops.get(i);
            this.decompiler.addName(" ");
            this.decompiler.addToken(120);
            if (acl.isForEach()) {
                this.decompiler.addName("each ");
            }
            this.decompiler.addToken(88);
            final AstNode iter = acl.getIterator();
            String name = null;
            if (iter.getType() == 39) {
                name = iter.getString();
                this.decompiler.addName(name);
            }
            else {
                this.decompile(iter);
                name = this.currentScriptOrFn.getNextTempName();
                this.defineSymbol(88, name, false);
                expr = this.createBinary(90, this.createAssignment(91, iter, this.createName(name)), expr);
            }
            final Node init = this.createName(name);
            this.defineSymbol(154, name, false);
            iterators[i] = init;
            if (acl.isForOf()) {
                this.decompiler.addName("of ");
            }
            else {
                this.decompiler.addToken(52);
            }
            iteratedObjs[i] = this.transform(acl.getIteratedObject());
            this.decompiler.addToken(89);
        }
        final Node call = this.createCallOrNew(38, this.createPropertyGet(this.createName(arrayName), null, "push", 0));
        Node body = new Node(134, call, lineno);
        if (node.getFilter() != null) {
            this.decompiler.addName(" ");
            this.decompiler.addToken(113);
            this.decompiler.addToken(88);
            body = this.createIf(this.transform(node.getFilter()), body, null, lineno);
            this.decompiler.addToken(89);
        }
        int pushed = 0;
        try {
            for (int j = numLoops - 1; j >= 0; --j) {
                final ArrayComprehensionLoop acl2 = loops.get(j);
                final Scope loop = this.createLoopNode(null, acl2.getLineno());
                this.pushScope(loop);
                ++pushed;
                body = this.createForIn(154, loop, iterators[j], iteratedObjs[j], body, acl2.isForEach(), acl2.isForOf());
            }
        }
        finally {
            for (int k = 0; k < pushed; ++k) {
                this.popScope();
            }
        }
        for (int k = 0; k < pushed; ++k) {
            this.popScope();
        }
        this.decompiler.addToken(85);
        call.addChildToBack(expr);
        return body;
    }
    
    private Node transformArrayLiteral(final ArrayLiteral node) {
        if (node.isDestructuring()) {
            return node;
        }
        this.decompiler.addToken(84);
        final List<AstNode> elems = node.getElements();
        final Node array = new Node(66);
        List<Integer> skipIndexes = null;
        for (int i = 0; i < elems.size(); ++i) {
            final AstNode elem = elems.get(i);
            if (elem.getType() != 129) {
                array.addChildToBack(this.transform(elem));
            }
            else {
                if (skipIndexes == null) {
                    skipIndexes = new ArrayList<Integer>();
                }
                skipIndexes.add(i);
            }
            if (i < elems.size() - 1) {
                this.decompiler.addToken(90);
            }
        }
        this.decompiler.addToken(85);
        array.putIntProp(21, node.getDestructuringLength());
        if (skipIndexes != null) {
            final int[] skips = new int[skipIndexes.size()];
            for (int j = 0; j < skipIndexes.size(); ++j) {
                skips[j] = skipIndexes.get(j);
            }
            array.putProp(11, skips);
        }
        return array;
    }
    
    private Node transformAssignment(final Assignment node) {
        final AstNode left = this.removeParens(node.getLeft());
        Node target = null;
        if (this.isDestructuring(left)) {
            this.decompile(left);
            target = left;
        }
        else {
            target = this.transform(left);
        }
        this.decompiler.addToken(node.getType());
        return this.createAssignment(node.getType(), target, this.transform(node.getRight()));
    }
    
    private Node transformBlock(final AstNode node) {
        if (node instanceof Scope) {
            this.pushScope((Scope)node);
        }
        try {
            final List<Node> kids = new ArrayList<Node>();
            for (final Node kid : node) {
                kids.add(this.transform((AstNode)kid));
            }
            node.removeChildren();
            for (final Node kid : kids) {
                node.addChildToBack(kid);
            }
            return node;
        }
        finally {
            if (node instanceof Scope) {
                this.popScope();
            }
        }
    }
    
    private Node transformBreak(final BreakStatement node) {
        this.decompiler.addToken(121);
        if (node.getBreakLabel() != null) {
            this.decompiler.addName(node.getBreakLabel().getIdentifier());
        }
        this.decompiler.addEOL(83);
        return node;
    }
    
    private Node transformCondExpr(final ConditionalExpression node) {
        final Node test = this.transform(node.getTestExpression());
        this.decompiler.addToken(103);
        final Node ifTrue = this.transform(node.getTrueExpression());
        this.decompiler.addToken(104);
        final Node ifFalse = this.transform(node.getFalseExpression());
        return this.createCondExpr(test, ifTrue, ifFalse);
    }
    
    private Node transformContinue(final ContinueStatement node) {
        this.decompiler.addToken(122);
        if (node.getLabel() != null) {
            this.decompiler.addName(node.getLabel().getIdentifier());
        }
        this.decompiler.addEOL(83);
        return node;
    }
    
    private Node transformDoLoop(final DoLoop loop) {
        loop.setType(133);
        this.pushScope(loop);
        try {
            this.decompiler.addToken(119);
            this.decompiler.addEOL(86);
            final Node body = this.transform(loop.getBody());
            this.decompiler.addToken(87);
            this.decompiler.addToken(118);
            this.decompiler.addToken(88);
            final Node cond = this.transform(loop.getCondition());
            this.decompiler.addToken(89);
            this.decompiler.addEOL(83);
            return this.createLoop(loop, 0, body, cond, null, null);
        }
        finally {
            this.popScope();
        }
    }
    
    private Node transformElementGet(final ElementGet node) {
        final Node target = this.transform(node.getTarget());
        this.decompiler.addToken(84);
        final Node element = this.transform(node.getElement());
        this.decompiler.addToken(85);
        return new Node(36, target, element);
    }
    
    private Node transformExprStmt(final ExpressionStatement node) {
        final Node expr = this.transform(node.getExpression());
        this.decompiler.addEOL(83);
        return new Node(node.getType(), expr, node.getLineno());
    }
    
    private Node transformForInLoop(final ForInLoop loop) {
        this.decompiler.addToken(120);
        if (loop.isForEach()) {
            this.decompiler.addName("each ");
        }
        this.decompiler.addToken(88);
        loop.setType(133);
        this.pushScope(loop);
        try {
            int declType = -1;
            final AstNode iter = loop.getIterator();
            if (iter instanceof VariableDeclaration) {
                declType = iter.getType();
            }
            final Node lhs = this.transform(iter);
            if (loop.isForOf()) {
                this.decompiler.addName("of ");
            }
            else {
                this.decompiler.addToken(52);
            }
            final Node obj = this.transform(loop.getIteratedObject());
            this.decompiler.addToken(89);
            this.decompiler.addEOL(86);
            final Node body = this.transform(loop.getBody());
            this.decompiler.addEOL(87);
            return this.createForIn(declType, loop, lhs, obj, body, loop.isForEach(), loop.isForOf());
        }
        finally {
            this.popScope();
        }
    }
    
    private Node transformForLoop(final ForLoop loop) {
        this.decompiler.addToken(120);
        this.decompiler.addToken(88);
        loop.setType(133);
        final Scope savedScope = this.currentScope;
        this.currentScope = loop;
        try {
            final Node init = this.transform(loop.getInitializer());
            this.decompiler.addToken(83);
            final Node test = this.transform(loop.getCondition());
            this.decompiler.addToken(83);
            final Node incr = this.transform(loop.getIncrement());
            this.decompiler.addToken(89);
            this.decompiler.addEOL(86);
            final Node body = this.transform(loop.getBody());
            this.decompiler.addEOL(87);
            return this.createFor(loop, init, test, incr, body);
        }
        finally {
            this.currentScope = savedScope;
        }
    }
    
    private Node transformFunction(final FunctionNode fn) {
        final int functionType = fn.getFunctionType();
        final int start = this.decompiler.markFunctionStart(functionType);
        final Node mexpr = this.decompileFunctionHeader(fn);
        final int index = this.currentScriptOrFn.addFunction(fn);
        final PerFunctionVariables savedVars = new PerFunctionVariables(fn);
        try {
            final Node destructuring = (Node)fn.getProp(23);
            fn.removeProp(23);
            final int lineno = fn.getBody().getLineno();
            ++this.nestingOfFunction;
            final Node body = this.transform(fn.getBody());
            if (!fn.isExpressionClosure()) {
                this.decompiler.addToken(87);
            }
            fn.setEncodedSourceBounds(start, this.decompiler.markFunctionEnd(start));
            if (functionType != 2 && !fn.isExpressionClosure()) {
                this.decompiler.addToken(1);
            }
            if (destructuring != null) {
                body.addChildToFront(new Node(134, destructuring, lineno));
            }
            final int syntheticType = fn.getFunctionType();
            Node pn = this.initFunction(fn, index, body, syntheticType);
            if (mexpr != null) {
                pn = this.createAssignment(91, mexpr, pn);
                if (syntheticType != 2) {
                    pn = this.createExprStatementNoReturn(pn, fn.getLineno());
                }
            }
            return pn;
        }
        finally {
            --this.nestingOfFunction;
            savedVars.restore();
        }
    }
    
    private Node transformFunctionCall(final FunctionCall node) {
        final Node call = this.createCallOrNew(38, this.transform(node.getTarget()));
        call.setLineno(node.getLineno());
        this.decompiler.addToken(88);
        final List<AstNode> args = node.getArguments();
        for (int i = 0; i < args.size(); ++i) {
            final AstNode arg = args.get(i);
            call.addChildToBack(this.transform(arg));
            if (i < args.size() - 1) {
                this.decompiler.addToken(90);
            }
        }
        this.decompiler.addToken(89);
        return call;
    }
    
    private Node transformGenExpr(final GeneratorExpression node) {
        final FunctionNode fn = new FunctionNode();
        fn.setSourceName(this.currentScriptOrFn.getNextTempName());
        fn.setIsGenerator();
        fn.setFunctionType(2);
        fn.setRequiresActivation();
        final int functionType = fn.getFunctionType();
        final int start = this.decompiler.markFunctionStart(functionType);
        final Node mexpr = this.decompileFunctionHeader(fn);
        final int index = this.currentScriptOrFn.addFunction(fn);
        final PerFunctionVariables savedVars = new PerFunctionVariables(fn);
        Node pn;
        try {
            final Node destructuring = (Node)fn.getProp(23);
            fn.removeProp(23);
            final int lineno = node.lineno;
            ++this.nestingOfFunction;
            final Node body = this.genExprTransformHelper(node);
            if (!fn.isExpressionClosure()) {
                this.decompiler.addToken(87);
            }
            fn.setEncodedSourceBounds(start, this.decompiler.markFunctionEnd(start));
            if (functionType != 2 && !fn.isExpressionClosure()) {
                this.decompiler.addToken(1);
            }
            if (destructuring != null) {
                body.addChildToFront(new Node(134, destructuring, lineno));
            }
            final int syntheticType = fn.getFunctionType();
            pn = this.initFunction(fn, index, body, syntheticType);
            if (mexpr != null) {
                pn = this.createAssignment(91, mexpr, pn);
                if (syntheticType != 2) {
                    pn = this.createExprStatementNoReturn(pn, fn.getLineno());
                }
            }
        }
        finally {
            --this.nestingOfFunction;
            savedVars.restore();
        }
        --this.nestingOfFunction;
        savedVars.restore();
        final Node call = this.createCallOrNew(38, pn);
        call.setLineno(node.getLineno());
        this.decompiler.addToken(88);
        this.decompiler.addToken(89);
        return call;
    }
    
    private Node genExprTransformHelper(final GeneratorExpression node) {
        this.decompiler.addToken(88);
        final int lineno = node.getLineno();
        Node expr = this.transform(node.getResult());
        final List<GeneratorExpressionLoop> loops = node.getLoops();
        final int numLoops = loops.size();
        final Node[] iterators = new Node[numLoops];
        final Node[] iteratedObjs = new Node[numLoops];
        for (int i = 0; i < numLoops; ++i) {
            final GeneratorExpressionLoop acl = loops.get(i);
            this.decompiler.addName(" ");
            this.decompiler.addToken(120);
            this.decompiler.addToken(88);
            final AstNode iter = acl.getIterator();
            String name = null;
            if (iter.getType() == 39) {
                name = iter.getString();
                this.decompiler.addName(name);
            }
            else {
                this.decompile(iter);
                name = this.currentScriptOrFn.getNextTempName();
                this.defineSymbol(88, name, false);
                expr = this.createBinary(90, this.createAssignment(91, iter, this.createName(name)), expr);
            }
            final Node init = this.createName(name);
            this.defineSymbol(154, name, false);
            iterators[i] = init;
            if (acl.isForOf()) {
                this.decompiler.addName("of ");
            }
            else {
                this.decompiler.addToken(52);
            }
            iteratedObjs[i] = this.transform(acl.getIteratedObject());
            this.decompiler.addToken(89);
        }
        final Node yield = new Node(73, expr, node.getLineno());
        Node body = new Node(134, yield, lineno);
        if (node.getFilter() != null) {
            this.decompiler.addName(" ");
            this.decompiler.addToken(113);
            this.decompiler.addToken(88);
            body = this.createIf(this.transform(node.getFilter()), body, null, lineno);
            this.decompiler.addToken(89);
        }
        int pushed = 0;
        try {
            for (int j = numLoops - 1; j >= 0; --j) {
                final GeneratorExpressionLoop acl2 = loops.get(j);
                final Scope loop = this.createLoopNode(null, acl2.getLineno());
                this.pushScope(loop);
                ++pushed;
                body = this.createForIn(154, loop, iterators[j], iteratedObjs[j], body, acl2.isForEach(), acl2.isForOf());
            }
        }
        finally {
            for (int k = 0; k < pushed; ++k) {
                this.popScope();
            }
        }
        for (int k = 0; k < pushed; ++k) {
            this.popScope();
        }
        this.decompiler.addToken(89);
        return body;
    }
    
    private Node transformIf(final IfStatement n) {
        this.decompiler.addToken(113);
        this.decompiler.addToken(88);
        final Node cond = this.transform(n.getCondition());
        this.decompiler.addToken(89);
        this.decompiler.addEOL(86);
        final Node ifTrue = this.transform(n.getThenPart());
        Node ifFalse = null;
        if (n.getElsePart() != null) {
            this.decompiler.addToken(87);
            this.decompiler.addToken(114);
            this.decompiler.addEOL(86);
            ifFalse = this.transform(n.getElsePart());
        }
        this.decompiler.addEOL(87);
        return this.createIf(cond, ifTrue, ifFalse, n.getLineno());
    }
    
    private Node transformInfix(final InfixExpression node) {
        final Node left = this.transform(node.getLeft());
        this.decompiler.addToken(node.getType());
        final Node right = this.transform(node.getRight());
        if (node instanceof XmlDotQuery) {
            this.decompiler.addToken(89);
        }
        return this.createBinary(node.getType(), left, right);
    }
    
    private Node transformLabeledStatement(final LabeledStatement ls) {
        final Label label = ls.getFirstLabel();
        final List<Label> labels = ls.getLabels();
        this.decompiler.addName(label.getName());
        if (labels.size() > 1) {
            for (final Label lb : labels.subList(1, labels.size())) {
                this.decompiler.addEOL(104);
                this.decompiler.addName(lb.getName());
            }
        }
        if (ls.getStatement().getType() == 130) {
            this.decompiler.addToken(67);
            this.decompiler.addEOL(86);
        }
        else {
            this.decompiler.addEOL(104);
        }
        final Node statement = this.transform(ls.getStatement());
        if (ls.getStatement().getType() == 130) {
            this.decompiler.addEOL(87);
        }
        final Node breakTarget = Node.newTarget();
        final Node block = new Node(130, label, statement, breakTarget);
        label.target = breakTarget;
        return block;
    }
    
    private Node transformLetNode(final LetNode node) {
        this.pushScope(node);
        try {
            this.decompiler.addToken(154);
            this.decompiler.addToken(88);
            final Node vars = this.transformVariableInitializers(node.getVariables());
            this.decompiler.addToken(89);
            node.addChildToBack(vars);
            final boolean letExpr = node.getType() == 159;
            if (node.getBody() != null) {
                if (letExpr) {
                    this.decompiler.addName(" ");
                }
                else {
                    this.decompiler.addEOL(86);
                }
                node.addChildToBack(this.transform(node.getBody()));
                if (!letExpr) {
                    this.decompiler.addEOL(87);
                }
            }
            return node;
        }
        finally {
            this.popScope();
        }
    }
    
    private Node transformLiteral(final AstNode node) {
        this.decompiler.addToken(node.getType());
        return node;
    }
    
    private Node transformName(final Name node) {
        this.decompiler.addName(node.getIdentifier());
        return node;
    }
    
    private Node transformNewExpr(final NewExpression node) {
        this.decompiler.addToken(30);
        final Node nx = this.createCallOrNew(30, this.transform(node.getTarget()));
        nx.setLineno(node.getLineno());
        final List<AstNode> args = node.getArguments();
        this.decompiler.addToken(88);
        for (int i = 0; i < args.size(); ++i) {
            final AstNode arg = args.get(i);
            nx.addChildToBack(this.transform(arg));
            if (i < args.size() - 1) {
                this.decompiler.addToken(90);
            }
        }
        this.decompiler.addToken(89);
        if (node.getInitializer() != null) {
            nx.addChildToBack(this.transformObjectLiteral(node.getInitializer()));
        }
        return nx;
    }
    
    private Node transformNumber(final NumberLiteral node) {
        this.decompiler.addNumber(node.getNumber());
        return node;
    }
    
    private Node transformObjectLiteral(final ObjectLiteral node) {
        if (node.isDestructuring()) {
            return node;
        }
        this.decompiler.addToken(86);
        final List<ObjectProperty> elems = node.getElements();
        final Node object = new Node(67);
        Object[] properties;
        if (elems.isEmpty()) {
            properties = ScriptRuntime.emptyArgs;
        }
        else {
            final int size = elems.size();
            int i = 0;
            properties = new Object[size];
            for (final ObjectProperty prop : elems) {
                if (prop.isGetterMethod()) {
                    this.decompiler.addToken(152);
                }
                else if (prop.isSetterMethod()) {
                    this.decompiler.addToken(153);
                }
                else if (prop.isNormalMethod()) {
                    this.decompiler.addToken(164);
                }
                properties[i++] = this.getPropKey(prop.getLeft());
                if (!prop.isMethod()) {
                    this.decompiler.addToken(67);
                }
                Node right = this.transform(prop.getRight());
                if (prop.isGetterMethod()) {
                    right = this.createUnary(152, right);
                }
                else if (prop.isSetterMethod()) {
                    right = this.createUnary(153, right);
                }
                else if (prop.isNormalMethod()) {
                    right = this.createUnary(164, right);
                }
                object.addChildToBack(right);
                if (i < size) {
                    this.decompiler.addToken(90);
                }
            }
        }
        this.decompiler.addToken(87);
        object.putProp(12, properties);
        return object;
    }
    
    private Object getPropKey(final Node id) {
        Object key;
        if (id instanceof Name) {
            final String s = ((Name)id).getIdentifier();
            this.decompiler.addName(s);
            key = ScriptRuntime.getIndexObject(s);
        }
        else if (id instanceof StringLiteral) {
            final String s = ((StringLiteral)id).getValue();
            this.decompiler.addString(s);
            key = ScriptRuntime.getIndexObject(s);
        }
        else {
            if (!(id instanceof NumberLiteral)) {
                throw Kit.codeBug();
            }
            final double n = ((NumberLiteral)id).getNumber();
            this.decompiler.addNumber(n);
            key = ScriptRuntime.getIndexObject(n);
        }
        return key;
    }
    
    private Node transformParenExpr(final ParenthesizedExpression node) {
        AstNode expr = node.getExpression();
        this.decompiler.addToken(88);
        int count = 1;
        while (expr instanceof ParenthesizedExpression) {
            this.decompiler.addToken(88);
            ++count;
            expr = ((ParenthesizedExpression)expr).getExpression();
        }
        final Node result = this.transform(expr);
        for (int i = 0; i < count; ++i) {
            this.decompiler.addToken(89);
        }
        result.putProp(19, Boolean.TRUE);
        return result;
    }
    
    private Node transformPropertyGet(final PropertyGet node) {
        final Node target = this.transform(node.getTarget());
        final String name = node.getProperty().getIdentifier();
        this.decompiler.addToken(109);
        this.decompiler.addName(name);
        return this.createPropertyGet(target, null, name, 0);
    }
    
    private Node transformRegExp(final RegExpLiteral node) {
        this.decompiler.addRegexp(node.getValue(), node.getFlags());
        this.currentScriptOrFn.addRegExp(node);
        return node;
    }
    
    private Node transformReturn(final ReturnStatement node) {
        final boolean expClosure = Boolean.TRUE.equals(node.getProp(25));
        final boolean isArrow = Boolean.TRUE.equals(node.getProp(27));
        if (expClosure) {
            if (!isArrow) {
                this.decompiler.addName(" ");
            }
        }
        else {
            this.decompiler.addToken(4);
        }
        final AstNode rv = node.getReturnValue();
        final Node value = (rv == null) ? null : this.transform(rv);
        if (!expClosure) {
            this.decompiler.addEOL(83);
        }
        return (rv == null) ? new Node(4, node.getLineno()) : new Node(4, value, node.getLineno());
    }
    
    private Node transformScript(final ScriptNode node) {
        this.decompiler.addToken(137);
        if (this.currentScope != null) {
            Kit.codeBug();
        }
        this.currentScope = node;
        final Node body = new Node(130);
        for (final Node kid : node) {
            body.addChildToBack(this.transform((AstNode)kid));
        }
        node.removeChildren();
        final Node children = body.getFirstChild();
        if (children != null) {
            node.addChildrenToBack(children);
        }
        return node;
    }
    
    private Node transformString(final StringLiteral node) {
        this.decompiler.addString(node.getValue());
        return Node.newString(node.getValue());
    }
    
    private Node transformSwitch(final SwitchStatement node) {
        this.decompiler.addToken(115);
        this.decompiler.addToken(88);
        final Node switchExpr = this.transform(node.getExpression());
        this.decompiler.addToken(89);
        node.addChildToBack(switchExpr);
        final Node block = new Node(130, node, node.getLineno());
        this.decompiler.addEOL(86);
        for (final SwitchCase sc : node.getCases()) {
            final AstNode expr = sc.getExpression();
            Node caseExpr = null;
            if (expr != null) {
                this.decompiler.addToken(116);
                caseExpr = this.transform(expr);
            }
            else {
                this.decompiler.addToken(117);
            }
            this.decompiler.addEOL(104);
            final List<AstNode> stmts = sc.getStatements();
            final Node body = new Block();
            if (stmts != null) {
                for (final AstNode kid : stmts) {
                    body.addChildToBack(this.transform(kid));
                }
            }
            this.addSwitchCase(block, caseExpr, body);
        }
        this.decompiler.addEOL(87);
        this.closeSwitch(block);
        return block;
    }
    
    private Node transformThrow(final ThrowStatement node) {
        this.decompiler.addToken(50);
        final Node value = this.transform(node.getExpression());
        this.decompiler.addEOL(83);
        return new Node(50, value, node.getLineno());
    }
    
    private Node transformTry(final TryStatement node) {
        this.decompiler.addToken(82);
        this.decompiler.addEOL(86);
        final Node tryBlock = this.transform(node.getTryBlock());
        this.decompiler.addEOL(87);
        final Node catchBlocks = new Block();
        for (final CatchClause cc : node.getCatchClauses()) {
            this.decompiler.addToken(125);
            this.decompiler.addToken(88);
            final String varName = cc.getVarName().getIdentifier();
            this.decompiler.addName(varName);
            Node catchCond = null;
            final AstNode ccc = cc.getCatchCondition();
            if (ccc != null) {
                this.decompiler.addName(" ");
                this.decompiler.addToken(113);
                catchCond = this.transform(ccc);
            }
            else {
                catchCond = new EmptyExpression();
            }
            this.decompiler.addToken(89);
            this.decompiler.addEOL(86);
            final Node body = this.transform(cc.getBody());
            this.decompiler.addEOL(87);
            catchBlocks.addChildToBack(this.createCatch(varName, catchCond, body, cc.getLineno()));
        }
        Node finallyBlock = null;
        if (node.getFinallyBlock() != null) {
            this.decompiler.addToken(126);
            this.decompiler.addEOL(86);
            finallyBlock = this.transform(node.getFinallyBlock());
            this.decompiler.addEOL(87);
        }
        return this.createTryCatchFinally(tryBlock, catchBlocks, finallyBlock, node.getLineno());
    }
    
    private Node transformUnary(final UnaryExpression node) {
        final int type = node.getType();
        if (type == 75) {
            return this.transformDefaultXmlNamepace(node);
        }
        if (node.isPrefix()) {
            this.decompiler.addToken(type);
        }
        final Node child = this.transform(node.getOperand());
        if (node.isPostfix()) {
            this.decompiler.addToken(type);
        }
        if (type == 107 || type == 108) {
            return this.createIncDec(type, node.isPostfix(), child);
        }
        return this.createUnary(type, child);
    }
    
    private Node transformVariables(final VariableDeclaration node) {
        this.decompiler.addToken(node.getType());
        this.transformVariableInitializers(node);
        final AstNode parent = node.getParent();
        if (!(parent instanceof Loop) && !(parent instanceof LetNode)) {
            this.decompiler.addEOL(83);
        }
        return node;
    }
    
    private Node transformVariableInitializers(final VariableDeclaration node) {
        final List<VariableInitializer> vars = node.getVariables();
        final int size = vars.size();
        int i = 0;
        for (final VariableInitializer var : vars) {
            final AstNode target = var.getTarget();
            final AstNode init = var.getInitializer();
            Node left = null;
            if (var.isDestructuring()) {
                this.decompile(target);
                left = target;
            }
            else {
                left = this.transform(target);
            }
            Node right = null;
            if (init != null) {
                this.decompiler.addToken(91);
                right = this.transform(init);
            }
            if (var.isDestructuring()) {
                if (right == null) {
                    node.addChildToBack(left);
                }
                else {
                    final Node d = this.createDestructuringAssignment(node.getType(), left, right);
                    node.addChildToBack(d);
                }
            }
            else {
                if (right != null) {
                    left.addChildToBack(right);
                }
                node.addChildToBack(left);
            }
            if (i++ < size - 1) {
                this.decompiler.addToken(90);
            }
        }
        return node;
    }
    
    private Node transformWhileLoop(final WhileLoop loop) {
        this.decompiler.addToken(118);
        loop.setType(133);
        this.pushScope(loop);
        try {
            this.decompiler.addToken(88);
            final Node cond = this.transform(loop.getCondition());
            this.decompiler.addToken(89);
            this.decompiler.addEOL(86);
            final Node body = this.transform(loop.getBody());
            this.decompiler.addEOL(87);
            return this.createLoop(loop, 1, body, cond, null, null);
        }
        finally {
            this.popScope();
        }
    }
    
    private Node transformWith(final WithStatement node) {
        this.decompiler.addToken(124);
        this.decompiler.addToken(88);
        final Node expr = this.transform(node.getExpression());
        this.decompiler.addToken(89);
        this.decompiler.addEOL(86);
        final Node stmt = this.transform(node.getStatement());
        this.decompiler.addEOL(87);
        return this.createWith(expr, stmt, node.getLineno());
    }
    
    private Node transformYield(final Yield node) {
        this.decompiler.addToken(73);
        final Node kid = (node.getValue() == null) ? null : this.transform(node.getValue());
        if (kid != null) {
            return new Node(73, kid, node.getLineno());
        }
        return new Node(73, node.getLineno());
    }
    
    private Node transformXmlLiteral(final XmlLiteral node) {
        final Node pnXML = new Node(30, node.getLineno());
        final List<XmlFragment> frags = node.getFragments();
        final XmlString first = frags.get(0);
        final boolean anon = first.getXml().trim().startsWith("<>");
        pnXML.addChildToBack(this.createName(anon ? "XMLList" : "XML"));
        Node pn = null;
        for (final XmlFragment frag : frags) {
            if (frag instanceof XmlString) {
                final String xml = ((XmlString)frag).getXml();
                this.decompiler.addName(xml);
                if (pn == null) {
                    pn = this.createString(xml);
                }
                else {
                    pn = this.createBinary(21, pn, this.createString(xml));
                }
            }
            else {
                final XmlExpression xexpr = (XmlExpression)frag;
                final boolean isXmlAttr = xexpr.isXmlAttribute();
                this.decompiler.addToken(86);
                Node expr;
                if (xexpr.getExpression() instanceof EmptyExpression) {
                    expr = this.createString("");
                }
                else {
                    expr = this.transform(xexpr.getExpression());
                }
                this.decompiler.addToken(87);
                if (isXmlAttr) {
                    expr = this.createUnary(76, expr);
                    final Node prepend = this.createBinary(21, this.createString("\""), expr);
                    expr = this.createBinary(21, prepend, this.createString("\""));
                }
                else {
                    expr = this.createUnary(77, expr);
                }
                pn = this.createBinary(21, pn, expr);
            }
        }
        pnXML.addChildToBack(pn);
        return pnXML;
    }
    
    private Node transformXmlMemberGet(final XmlMemberGet node) {
        final XmlRef ref = node.getMemberRef();
        final Node pn = this.transform(node.getLeft());
        int flags = ref.isAttributeAccess() ? 2 : 0;
        if (node.getType() == 144) {
            flags |= 0x4;
            this.decompiler.addToken(144);
        }
        else {
            this.decompiler.addToken(109);
        }
        return this.transformXmlRef(pn, ref, flags);
    }
    
    private Node transformXmlRef(final XmlRef node) {
        final int memberTypeFlags = node.isAttributeAccess() ? 2 : 0;
        return this.transformXmlRef(null, node, memberTypeFlags);
    }
    
    private Node transformXmlRef(final Node pn, final XmlRef node, final int memberTypeFlags) {
        if ((memberTypeFlags & 0x2) != 0x0) {
            this.decompiler.addToken(148);
        }
        final Name namespace = node.getNamespace();
        final String ns = (namespace != null) ? namespace.getIdentifier() : null;
        if (ns != null) {
            this.decompiler.addName(ns);
            this.decompiler.addToken(145);
        }
        if (node instanceof XmlPropRef) {
            final String name = ((XmlPropRef)node).getPropName().getIdentifier();
            this.decompiler.addName(name);
            return this.createPropertyGet(pn, ns, name, memberTypeFlags);
        }
        this.decompiler.addToken(84);
        final Node expr = this.transform(((XmlElemRef)node).getExpression());
        this.decompiler.addToken(85);
        return this.createElementGet(pn, ns, expr, memberTypeFlags);
    }
    
    private Node transformDefaultXmlNamepace(final UnaryExpression node) {
        this.decompiler.addToken(117);
        this.decompiler.addName(" xml");
        this.decompiler.addName(" namespace");
        this.decompiler.addToken(91);
        final Node child = this.transform(node.getOperand());
        return this.createUnary(75, child);
    }
    
    private void addSwitchCase(final Node switchBlock, final Node caseExpression, final Node statements) {
        if (switchBlock.getType() != 130) {
            throw Kit.codeBug();
        }
        final Jump switchNode = (Jump)switchBlock.getFirstChild();
        if (switchNode.getType() != 115) {
            throw Kit.codeBug();
        }
        final Node gotoTarget = Node.newTarget();
        if (caseExpression != null) {
            final Jump caseNode = new Jump(116, caseExpression);
            caseNode.target = gotoTarget;
            switchNode.addChildToBack(caseNode);
        }
        else {
            switchNode.setDefault(gotoTarget);
        }
        switchBlock.addChildToBack(gotoTarget);
        switchBlock.addChildToBack(statements);
    }
    
    private void closeSwitch(final Node switchBlock) {
        if (switchBlock.getType() != 130) {
            throw Kit.codeBug();
        }
        final Jump switchNode = (Jump)switchBlock.getFirstChild();
        if (switchNode.getType() != 115) {
            throw Kit.codeBug();
        }
        final Node switchBreakTarget = Node.newTarget();
        switchNode.target = switchBreakTarget;
        Node defaultTarget = switchNode.getDefault();
        if (defaultTarget == null) {
            defaultTarget = switchBreakTarget;
        }
        switchBlock.addChildAfter(this.makeJump(5, defaultTarget), switchNode);
        switchBlock.addChildToBack(switchBreakTarget);
    }
    
    private Node createExprStatementNoReturn(final Node expr, final int lineno) {
        return new Node(134, expr, lineno);
    }
    
    private Node createString(final String string) {
        return Node.newString(string);
    }
    
    private Node createCatch(final String varName, Node catchCond, final Node stmts, final int lineno) {
        if (catchCond == null) {
            catchCond = new Node(129);
        }
        return new Node(125, this.createName(varName), catchCond, stmts, lineno);
    }
    
    private Node initFunction(final FunctionNode fnNode, final int functionIndex, final Node statements, final int functionType) {
        fnNode.setFunctionType(functionType);
        fnNode.addChildToBack(statements);
        final int functionCount = fnNode.getFunctionCount();
        if (functionCount != 0) {
            fnNode.setRequiresActivation();
        }
        if (functionType == 2) {
            final Name name = fnNode.getFunctionName();
            if (name != null && name.length() != 0 && fnNode.getSymbol(name.getIdentifier()) == null) {
                fnNode.putSymbol(new Symbol(110, name.getIdentifier()));
                final Node setFn = new Node(134, new Node(8, Node.newString(49, name.getIdentifier()), new Node(64)));
                statements.addChildrenToFront(setFn);
            }
        }
        final Node lastStmt = statements.getLastChild();
        if (lastStmt == null || lastStmt.getType() != 4) {
            statements.addChildToBack(new Node(4));
        }
        final Node result = Node.newString(110, fnNode.getName());
        result.putIntProp(1, functionIndex);
        return result;
    }
    
    private Scope createLoopNode(final Node loopLabel, final int lineno) {
        final Scope result = this.createScopeNode(133, lineno);
        if (loopLabel != null) {
            ((Jump)loopLabel).setLoop(result);
        }
        return result;
    }
    
    private Node createFor(final Scope loop, final Node init, final Node test, final Node incr, final Node body) {
        if (init.getType() == 154) {
            final Scope let = Scope.splitScope(loop);
            let.setType(154);
            let.addChildrenToBack(init);
            let.addChildToBack(this.createLoop(loop, 2, body, test, new Node(129), incr));
            return let;
        }
        return this.createLoop(loop, 2, body, test, init, incr);
    }
    
    private Node createLoop(final Jump loop, final int loopType, final Node body, Node cond, Node init, Node incr) {
        final Node bodyTarget = Node.newTarget();
        final Node condTarget = Node.newTarget();
        if (loopType == 2 && cond.getType() == 129) {
            cond = new Node(45);
        }
        final Jump IFEQ = new Jump(6, cond);
        IFEQ.target = bodyTarget;
        final Node breakTarget = Node.newTarget();
        loop.addChildToBack(bodyTarget);
        loop.addChildrenToBack(body);
        if (loopType == 1 || loopType == 2) {
            loop.addChildrenToBack(new Node(129, loop.getLineno()));
        }
        loop.addChildToBack(condTarget);
        loop.addChildToBack(IFEQ);
        loop.addChildToBack(breakTarget);
        loop.target = breakTarget;
        Node continueTarget = condTarget;
        if (loopType == 1 || loopType == 2) {
            loop.addChildToFront(this.makeJump(5, condTarget));
            if (loopType == 2) {
                final int initType = init.getType();
                if (initType != 129) {
                    if (initType != 123 && initType != 154) {
                        init = new Node(134, init);
                    }
                    loop.addChildToFront(init);
                }
                final Node incrTarget = Node.newTarget();
                loop.addChildAfter(incrTarget, body);
                if (incr.getType() != 129) {
                    incr = new Node(134, incr);
                    loop.addChildAfter(incr, incrTarget);
                }
                continueTarget = incrTarget;
            }
        }
        loop.setContinue(continueTarget);
        return loop;
    }
    
    private Node createForIn(final int declType, Node loop, final Node lhs, final Node obj, final Node body, final boolean isForEach, final boolean isForOf) {
        int destructuring = -1;
        int destructuringLen = 0;
        int type = lhs.getType();
        Node lvalue;
        if (type == 123 || type == 154) {
            final Node kid = lhs.getLastChild();
            final int kidType = kid.getType();
            if (kidType == 66 || kidType == 67) {
                destructuring = (type = kidType);
                lvalue = kid;
                destructuringLen = 0;
                if (kid instanceof ArrayLiteral) {
                    destructuringLen = ((ArrayLiteral)kid).getDestructuringLength();
                }
            }
            else {
                if (kidType != 39) {
                    this.reportError("msg.bad.for.in.lhs");
                    return null;
                }
                lvalue = Node.newString(39, kid.getString());
            }
        }
        else if (type == 66 || type == 67) {
            destructuring = type;
            lvalue = lhs;
            destructuringLen = 0;
            if (lhs instanceof ArrayLiteral) {
                destructuringLen = ((ArrayLiteral)lhs).getDestructuringLength();
            }
        }
        else {
            lvalue = this.makeReference(lhs);
            if (lvalue == null) {
                this.reportError("msg.bad.for.in.lhs");
                return null;
            }
        }
        final Node localBlock = new Node(142);
        final int initType = isForEach ? 59 : (isForOf ? 61 : ((destructuring != -1) ? 60 : 58));
        final Node init = new Node(initType, obj);
        init.putProp(3, localBlock);
        final Node cond = new Node(62);
        cond.putProp(3, localBlock);
        final Node id = new Node(63);
        id.putProp(3, localBlock);
        final Node newBody = new Node(130);
        Node assign;
        if (destructuring != -1) {
            assign = this.createDestructuringAssignment(declType, lvalue, id);
            if (!isForEach && !isForOf && (destructuring == 67 || destructuringLen != 2)) {
                this.reportError("msg.bad.for.in.destruct");
            }
        }
        else {
            assign = this.simpleAssignment(lvalue, id);
        }
        newBody.addChildToBack(new Node(134, assign));
        newBody.addChildToBack(body);
        loop = this.createLoop((Jump)loop, 1, newBody, cond, null, null);
        loop.addChildToFront(init);
        if (type == 123 || type == 154) {
            loop.addChildToFront(lhs);
        }
        localBlock.addChildToBack(loop);
        return localBlock;
    }
    
    private Node createTryCatchFinally(final Node tryBlock, final Node catchBlocks, final Node finallyBlock, final int lineno) {
        final boolean hasFinally = finallyBlock != null && (finallyBlock.getType() != 130 || finallyBlock.hasChildren());
        if (tryBlock.getType() == 130 && !tryBlock.hasChildren() && !hasFinally) {
            return tryBlock;
        }
        final boolean hasCatch = catchBlocks.hasChildren();
        if (!hasFinally && !hasCatch) {
            return tryBlock;
        }
        final Node handlerBlock = new Node(142);
        final Jump pn = new Jump(82, tryBlock, lineno);
        pn.putProp(3, handlerBlock);
        if (hasCatch) {
            final Node endCatch = Node.newTarget();
            pn.addChildToBack(this.makeJump(5, endCatch));
            final Node catchTarget = Node.newTarget();
            pn.addChildToBack(pn.target = catchTarget);
            final Node catchScopeBlock = new Node(142);
            Node cb = catchBlocks.getFirstChild();
            boolean hasDefault = false;
            for (int scopeIndex = 0; cb != null; cb = cb.getNext(), ++scopeIndex) {
                final int catchLineNo = cb.getLineno();
                final Node name = cb.getFirstChild();
                final Node cond = name.getNext();
                final Node catchStatement = cond.getNext();
                cb.removeChild(name);
                cb.removeChild(cond);
                cb.removeChild(catchStatement);
                catchStatement.addChildToBack(new Node(3));
                catchStatement.addChildToBack(this.makeJump(5, endCatch));
                Node condStmt;
                if (cond.getType() == 129) {
                    condStmt = catchStatement;
                    hasDefault = true;
                }
                else {
                    condStmt = this.createIf(cond, catchStatement, null, catchLineNo);
                }
                final Node catchScope = new Node(57, name, this.createUseLocal(handlerBlock));
                catchScope.putProp(3, catchScopeBlock);
                catchScope.putIntProp(14, scopeIndex);
                catchScopeBlock.addChildToBack(catchScope);
                catchScopeBlock.addChildToBack(this.createWith(this.createUseLocal(catchScopeBlock), condStmt, catchLineNo));
            }
            pn.addChildToBack(catchScopeBlock);
            if (!hasDefault) {
                final Node rethrow = new Node(51);
                rethrow.putProp(3, handlerBlock);
                pn.addChildToBack(rethrow);
            }
            pn.addChildToBack(endCatch);
        }
        if (hasFinally) {
            final Node finallyTarget = Node.newTarget();
            pn.setFinally(finallyTarget);
            pn.addChildToBack(this.makeJump(136, finallyTarget));
            final Node finallyEnd = Node.newTarget();
            pn.addChildToBack(this.makeJump(5, finallyEnd));
            pn.addChildToBack(finallyTarget);
            final Node fBlock = new Node(126, finallyBlock);
            fBlock.putProp(3, handlerBlock);
            pn.addChildToBack(fBlock);
            pn.addChildToBack(finallyEnd);
        }
        handlerBlock.addChildToBack(pn);
        return handlerBlock;
    }
    
    private Node createWith(final Node obj, final Node body, final int lineno) {
        this.setRequiresActivation();
        final Node result = new Node(130, lineno);
        result.addChildToBack(new Node(2, obj));
        final Node bodyNode = new Node(124, body, lineno);
        result.addChildrenToBack(bodyNode);
        result.addChildToBack(new Node(3));
        return result;
    }
    
    private Node createIf(final Node cond, final Node ifTrue, final Node ifFalse, final int lineno) {
        final int condStatus = isAlwaysDefinedBoolean(cond);
        if (condStatus == 1) {
            return ifTrue;
        }
        if (condStatus != -1) {
            final Node result = new Node(130, lineno);
            final Node ifNotTarget = Node.newTarget();
            final Jump IFNE = new Jump(7, cond);
            IFNE.target = ifNotTarget;
            result.addChildToBack(IFNE);
            result.addChildrenToBack(ifTrue);
            if (ifFalse != null) {
                final Node endTarget = Node.newTarget();
                result.addChildToBack(this.makeJump(5, endTarget));
                result.addChildToBack(ifNotTarget);
                result.addChildrenToBack(ifFalse);
                result.addChildToBack(endTarget);
            }
            else {
                result.addChildToBack(ifNotTarget);
            }
            return result;
        }
        if (ifFalse != null) {
            return ifFalse;
        }
        return new Node(130, lineno);
    }
    
    private Node createCondExpr(final Node cond, final Node ifTrue, final Node ifFalse) {
        final int condStatus = isAlwaysDefinedBoolean(cond);
        if (condStatus == 1) {
            return ifTrue;
        }
        if (condStatus == -1) {
            return ifFalse;
        }
        return new Node(103, cond, ifTrue, ifFalse);
    }
    
    private Node createUnary(final int nodeType, final Node child) {
        final int childType = child.getType();
        switch (nodeType) {
            case 31: {
                Node n;
                if (childType == 39) {
                    child.setType(49);
                    final Node left = child;
                    final Node right = Node.newString(child.getString());
                    n = new Node(nodeType, left, right);
                }
                else if (childType == 33 || childType == 36) {
                    final Node left = child.getFirstChild();
                    final Node right = child.getLastChild();
                    child.removeChild(left);
                    child.removeChild(right);
                    n = new Node(nodeType, left, right);
                }
                else if (childType == 68) {
                    final Node ref = child.getFirstChild();
                    child.removeChild(ref);
                    n = new Node(70, ref);
                }
                else {
                    n = new Node(nodeType, new Node(45), child);
                }
                return n;
            }
            case 32: {
                if (childType == 39) {
                    child.setType(138);
                    return child;
                }
                break;
            }
            case 27: {
                if (childType == 40) {
                    final int value = ScriptRuntime.toInt32(child.getDouble());
                    child.setDouble(~value);
                    return child;
                }
                break;
            }
            case 29: {
                if (childType == 40) {
                    child.setDouble(-child.getDouble());
                    return child;
                }
                break;
            }
            case 26: {
                final int status = isAlwaysDefinedBoolean(child);
                if (status == 0) {
                    break;
                }
                int type;
                if (status == 1) {
                    type = 44;
                }
                else {
                    type = 45;
                }
                if (childType == 45 || childType == 44) {
                    child.setType(type);
                    return child;
                }
                return new Node(type);
            }
        }
        return new Node(nodeType, child);
    }
    
    private Node createCallOrNew(final int nodeType, final Node child) {
        int type = 0;
        if (child.getType() == 39) {
            final String name = child.getString();
            if (name.equals("eval")) {
                type = 1;
            }
            else if (name.equals("With")) {
                type = 2;
            }
        }
        else if (child.getType() == 33) {
            final String name = child.getLastChild().getString();
            if (name.equals("eval")) {
                type = 1;
            }
        }
        final Node node = new Node(nodeType, child);
        if (type != 0) {
            this.setRequiresActivation();
            node.putIntProp(10, type);
        }
        return node;
    }
    
    private Node createIncDec(final int nodeType, final boolean post, Node child) {
        child = this.makeReference(child);
        final int childType = child.getType();
        switch (childType) {
            case 33:
            case 36:
            case 39:
            case 68: {
                final Node n = new Node(nodeType, child);
                int incrDecrMask = 0;
                if (nodeType == 108) {
                    incrDecrMask |= 0x1;
                }
                if (post) {
                    incrDecrMask |= 0x2;
                }
                n.putIntProp(13, incrDecrMask);
                return n;
            }
            default: {
                throw Kit.codeBug();
            }
        }
    }
    
    private Node createPropertyGet(final Node target, final String namespace, final String name, int memberTypeFlags) {
        if (namespace != null || memberTypeFlags != 0) {
            final Node elem = Node.newString(name);
            memberTypeFlags |= 0x1;
            return this.createMemberRefGet(target, namespace, elem, memberTypeFlags);
        }
        if (target == null) {
            return this.createName(name);
        }
        this.checkActivationName(name, 33);
        if (ScriptRuntime.isSpecialProperty(name)) {
            final Node ref = new Node(72, target);
            ref.putProp(17, name);
            return new Node(68, ref);
        }
        return new Node(33, target, Node.newString(name));
    }
    
    private Node createElementGet(final Node target, final String namespace, final Node elem, final int memberTypeFlags) {
        if (namespace != null || memberTypeFlags != 0) {
            return this.createMemberRefGet(target, namespace, elem, memberTypeFlags);
        }
        if (target == null) {
            throw Kit.codeBug();
        }
        return new Node(36, target, elem);
    }
    
    private Node createMemberRefGet(final Node target, final String namespace, final Node elem, final int memberTypeFlags) {
        Node nsNode = null;
        if (namespace != null) {
            if (namespace.equals("*")) {
                nsNode = new Node(42);
            }
            else {
                nsNode = this.createName(namespace);
            }
        }
        Node ref;
        if (target == null) {
            if (namespace == null) {
                ref = new Node(80, elem);
            }
            else {
                ref = new Node(81, nsNode, elem);
            }
        }
        else if (namespace == null) {
            ref = new Node(78, target, elem);
        }
        else {
            ref = new Node(79, target, nsNode, elem);
        }
        if (memberTypeFlags != 0) {
            ref.putIntProp(16, memberTypeFlags);
        }
        return new Node(68, ref);
    }
    
    private Node createBinary(final int nodeType, final Node left, final Node right) {
        switch (nodeType) {
            case 21: {
                if (left.type == 41) {
                    String s2;
                    if (right.type == 41) {
                        s2 = right.getString();
                    }
                    else {
                        if (right.type != 40) {
                            break;
                        }
                        s2 = ScriptRuntime.numberToString(right.getDouble(), 10);
                    }
                    final String s3 = left.getString();
                    left.setString(s3.concat(s2));
                    return left;
                }
                if (left.type != 40) {
                    break;
                }
                if (right.type == 40) {
                    left.setDouble(left.getDouble() + right.getDouble());
                    return left;
                }
                if (right.type == 41) {
                    final String s4 = ScriptRuntime.numberToString(left.getDouble(), 10);
                    final String s5 = right.getString();
                    right.setString(s4.concat(s5));
                    return right;
                }
                break;
            }
            case 22: {
                if (left.type == 40) {
                    final double ld = left.getDouble();
                    if (right.type == 40) {
                        left.setDouble(ld - right.getDouble());
                        return left;
                    }
                    if (ld == 0.0) {
                        return new Node(29, right);
                    }
                    break;
                }
                else {
                    if (right.type == 40 && right.getDouble() == 0.0) {
                        return new Node(28, left);
                    }
                    break;
                }
                break;
            }
            case 23: {
                if (left.type == 40) {
                    final double ld = left.getDouble();
                    if (right.type == 40) {
                        left.setDouble(ld * right.getDouble());
                        return left;
                    }
                    if (ld == 1.0) {
                        return new Node(28, right);
                    }
                    break;
                }
                else {
                    if (right.type == 40 && right.getDouble() == 1.0) {
                        return new Node(28, left);
                    }
                    break;
                }
                break;
            }
            case 24: {
                if (right.type != 40) {
                    break;
                }
                final double rd = right.getDouble();
                if (left.type == 40) {
                    left.setDouble(left.getDouble() / rd);
                    return left;
                }
                if (rd == 1.0) {
                    return new Node(28, left);
                }
                break;
            }
            case 106: {
                final int leftStatus = isAlwaysDefinedBoolean(left);
                if (leftStatus == -1) {
                    return left;
                }
                if (leftStatus == 1) {
                    return right;
                }
                break;
            }
            case 105: {
                final int leftStatus = isAlwaysDefinedBoolean(left);
                if (leftStatus == 1) {
                    return left;
                }
                if (leftStatus == -1) {
                    return right;
                }
                break;
            }
        }
        return new Node(nodeType, left, right);
    }
    
    private Node createAssignment(final int assignType, Node left, final Node right) {
        Node ref = this.makeReference(left);
        if (ref == null) {
            if (left.getType() != 66 && left.getType() != 67) {
                this.reportError("msg.bad.assign.left");
                return right;
            }
            if (assignType != 91) {
                this.reportError("msg.bad.destruct.op");
                return right;
            }
            return this.createDestructuringAssignment(-1, left, right);
        }
        else {
            left = ref;
            int assignOp = 0;
            switch (assignType) {
                case 91: {
                    return this.simpleAssignment(left, right);
                }
                case 92: {
                    assignOp = 9;
                    break;
                }
                case 93: {
                    assignOp = 10;
                    break;
                }
                case 94: {
                    assignOp = 11;
                    break;
                }
                case 95: {
                    assignOp = 18;
                    break;
                }
                case 96: {
                    assignOp = 19;
                    break;
                }
                case 97: {
                    assignOp = 20;
                    break;
                }
                case 98: {
                    assignOp = 21;
                    break;
                }
                case 99: {
                    assignOp = 22;
                    break;
                }
                case 100: {
                    assignOp = 23;
                    break;
                }
                case 101: {
                    assignOp = 24;
                    break;
                }
                case 102: {
                    assignOp = 25;
                    break;
                }
                default: {
                    throw Kit.codeBug();
                }
            }
            final int nodeType = left.getType();
            switch (nodeType) {
                case 39: {
                    final Node op = new Node(assignOp, left, right);
                    final Node lvalueLeft = Node.newString(49, left.getString());
                    return new Node(8, lvalueLeft, op);
                }
                case 33:
                case 36: {
                    final Node obj = left.getFirstChild();
                    final Node id = left.getLastChild();
                    final int type = (nodeType == 33) ? 140 : 141;
                    final Node opLeft = new Node(139);
                    final Node op2 = new Node(assignOp, opLeft, right);
                    return new Node(type, obj, id, op2);
                }
                case 68: {
                    ref = left.getFirstChild();
                    this.checkMutableReference(ref);
                    final Node opLeft2 = new Node(139);
                    final Node op3 = new Node(assignOp, opLeft2, right);
                    return new Node(143, ref, op3);
                }
                default: {
                    throw Kit.codeBug();
                }
            }
        }
    }
    
    private Node createUseLocal(final Node localBlock) {
        if (142 != localBlock.getType()) {
            throw Kit.codeBug();
        }
        final Node result = new Node(54);
        result.putProp(3, localBlock);
        return result;
    }
    
    private Jump makeJump(final int type, final Node target) {
        final Jump n = new Jump(type);
        n.target = target;
        return n;
    }
    
    private Node makeReference(final Node node) {
        final int type = node.getType();
        switch (type) {
            case 33:
            case 36:
            case 39:
            case 68: {
                return node;
            }
            case 38: {
                node.setType(71);
                return new Node(68, node);
            }
            default: {
                return null;
            }
        }
    }
    
    private static int isAlwaysDefinedBoolean(final Node node) {
        switch (node.getType()) {
            case 42:
            case 44: {
                return -1;
            }
            case 45: {
                return 1;
            }
            case 40: {
                final double num = node.getDouble();
                if (num == num && num != 0.0) {
                    return 1;
                }
                return -1;
            }
            default: {
                return 0;
            }
        }
    }
    
    boolean isDestructuring(final Node n) {
        return n instanceof DestructuringForm && ((DestructuringForm)n).isDestructuring();
    }
    
    Node decompileFunctionHeader(final FunctionNode fn) {
        Node mexpr = null;
        if (fn.getFunctionName() != null) {
            this.decompiler.addName(fn.getName());
        }
        else if (fn.getMemberExprNode() != null) {
            mexpr = this.transform(fn.getMemberExprNode());
        }
        final boolean isArrow = fn.getFunctionType() == 4;
        final boolean noParen = isArrow && fn.getLp() == -1;
        if (!noParen) {
            this.decompiler.addToken(88);
        }
        final List<AstNode> params = fn.getParams();
        for (int i = 0; i < params.size(); ++i) {
            this.decompile(params.get(i));
            if (i < params.size() - 1) {
                this.decompiler.addToken(90);
            }
        }
        if (!noParen) {
            this.decompiler.addToken(89);
        }
        if (isArrow) {
            this.decompiler.addToken(165);
        }
        if (!fn.isExpressionClosure()) {
            this.decompiler.addEOL(86);
        }
        return mexpr;
    }
    
    void decompile(final AstNode node) {
        switch (node.getType()) {
            case 66: {
                this.decompileArrayLiteral((ArrayLiteral)node);
                break;
            }
            case 67: {
                this.decompileObjectLiteral((ObjectLiteral)node);
                break;
            }
            case 41: {
                this.decompiler.addString(((StringLiteral)node).getValue());
                break;
            }
            case 39: {
                this.decompiler.addName(((Name)node).getIdentifier());
                break;
            }
            case 40: {
                this.decompiler.addNumber(((NumberLiteral)node).getNumber());
                break;
            }
            case 33: {
                this.decompilePropertyGet((PropertyGet)node);
                break;
            }
            case 129: {
                break;
            }
            case 36: {
                this.decompileElementGet((ElementGet)node);
                break;
            }
            case 43: {
                this.decompiler.addToken(node.getType());
                break;
            }
            default: {
                Kit.codeBug("unexpected token: " + Token.typeToName(node.getType()));
                break;
            }
        }
    }
    
    void decompileArrayLiteral(final ArrayLiteral node) {
        this.decompiler.addToken(84);
        final List<AstNode> elems = node.getElements();
        for (int size = elems.size(), i = 0; i < size; ++i) {
            final AstNode elem = elems.get(i);
            this.decompile(elem);
            if (i < size - 1) {
                this.decompiler.addToken(90);
            }
        }
        this.decompiler.addToken(85);
    }
    
    void decompileObjectLiteral(final ObjectLiteral node) {
        this.decompiler.addToken(86);
        final List<ObjectProperty> props = node.getElements();
        for (int size = props.size(), i = 0; i < size; ++i) {
            final ObjectProperty prop = props.get(i);
            final boolean destructuringShorthand = Boolean.TRUE.equals(prop.getProp(26));
            this.decompile(prop.getLeft());
            if (!destructuringShorthand) {
                this.decompiler.addToken(104);
                this.decompile(prop.getRight());
            }
            if (i < size - 1) {
                this.decompiler.addToken(90);
            }
        }
        this.decompiler.addToken(87);
    }
    
    void decompilePropertyGet(final PropertyGet node) {
        this.decompile(node.getTarget());
        this.decompiler.addToken(109);
        this.decompile(node.getProperty());
    }
    
    void decompileElementGet(final ElementGet node) {
        this.decompile(node.getTarget());
        this.decompiler.addToken(84);
        this.decompile(node.getElement());
        this.decompiler.addToken(85);
    }
}
