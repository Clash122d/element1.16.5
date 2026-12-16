// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression.invoke;

import com.sk89q.worldedit.antlr4.runtime.tree.ParseTree;
import com.sk89q.worldedit.antlr4.runtime.tree.RuleNode;
import com.sk89q.worldedit.antlr4.runtime.CommonToken;
import com.sk89q.worldedit.internal.expression.EvaluationException;
import java.util.function.Supplier;
import java.util.function.DoubleBinaryOperator;
import com.sk89q.worldedit.internal.expression.ExecutionData;
import com.sk89q.worldedit.internal.expression.LocalSlot;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ObjectMap;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ObjectLinkedOpenHashMap;
import com.sk89q.worldedit.antlr.ExpressionParser;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import com.sk89q.worldedit.antlr4.runtime.tree.ParseTreeVisitor;
import java.util.stream.Stream;
import com.sk89q.worldedit.internal.expression.ExpressionHelper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.util.function.Predicate;
import java.util.Objects;
import com.sk89q.worldedit.antlr4.runtime.tree.TerminalNode;
import com.sk89q.worldedit.antlr4.runtime.Token;
import com.sk89q.worldedit.antlr4.runtime.ParserRuleContext;
import com.sk89q.worldedit.internal.expression.Functions;
import java.lang.invoke.MethodHandle;
import com.sk89q.worldedit.antlr.ExpressionBaseVisitor;

class CompilingVisitor extends ExpressionBaseVisitor<MethodHandle>
{
    private final Functions functions;
    private static final MethodHandle BREAK_STATEMENT;
    private static final MethodHandle CONTINUE_STATEMENT;
    private static final MethodHandle RETURN_STATEMENT_BASE;
    private static final double[] factorials;
    private static final MethodHandle DEFAULT_RESULT;
    
    CompilingVisitor(final Functions functions) {
        this.functions = functions;
    }
    
    private Token extractToken(final ParserRuleContext ctx) {
        final Stream<Object> stream = ctx.children.stream();
        final Class<TerminalNode> obj = TerminalNode.class;
        Objects.requireNonNull(obj);
        final Stream<Object> filter = stream.filter(obj::isInstance);
        final Class<TerminalNode> obj2 = TerminalNode.class;
        Objects.requireNonNull(obj2);
        final List<TerminalNode> children = filter.map((Function<? super Object, ?>)obj2::cast).collect((Collector<? super Object, ?, List<TerminalNode>>)Collectors.toList());
        ExpressionHelper.check(children.size() == 1, ctx, "Expected exactly one token, got " + children.size());
        return children.get(0).getSymbol();
    }
    
    private ExecNode evaluate(final ParserRuleContext ctx) {
        final MethodHandle mh = ctx.accept((ParseTreeVisitor<? extends MethodHandle>)this);
        if (ctx.parent instanceof final ParserRuleContext parserRuleContext) {
            this.checkHandle(mh, parserRuleContext);
        }
        return new ExecNode(ctx, mh);
    }
    
    private void checkHandle(final MethodHandle mh, final ParserRuleContext ctx) {
        ExpressionHelper.check(mh.type().equals((Object)ExpressionHandles.COMPILED_EXPRESSION_SIG), ctx, "Incorrect type returned from handler for " + ctx.getClass());
    }
    
    private MethodHandle evaluateForNamedValue(final ParserRuleContext ctx, final String name) {
        final MethodHandle guard = MethodHandles.guardWithTest(ExpressionHandles.IS_NULL.asType(MethodType.methodType(Boolean.TYPE, Double.class)), MethodHandles.dropArguments(ExpressionHandles.throwEvalException(ctx, "Invalid expression for " + name), 0, (Class<?>[])new Class[] { Double.class }), MethodHandles.identity(Double.class));
        final MethodHandle result = this.evaluate(ctx).handle;
        return MethodHandles.collectArguments(guard, 0, result);
    }
    
    private MethodHandle evaluateForValue(final ParserRuleContext ctx) {
        return this.evaluateForNamedValue(ctx, "a value");
    }
    
    private MethodHandle evaluateBoolean(final ParserRuleContext boolExpression) {
        final MethodHandle value = this.evaluateForNamedValue(boolExpression, "a boolean");
        return MethodHandles.collectArguments(ExpressionHandles.DOUBLE_TO_BOOL, 0, value);
    }
    
    private MethodHandle evaluateConditional(final ParserRuleContext condition, final ParserRuleContext trueBranch, final ParserRuleContext falseBranch) {
        return MethodHandles.guardWithTest(this.evaluateBoolean(condition), (trueBranch == null) ? ExpressionHandles.NULL_DOUBLE : this.evaluate(trueBranch).handle, (falseBranch == null) ? ExpressionHandles.NULL_DOUBLE : this.evaluate(falseBranch).handle);
    }
    
    @Override
    public MethodHandle visitIfStatement(final ExpressionParser.IfStatementContext ctx) {
        return this.evaluateConditional(ctx.condition, ctx.trueBranch, ctx.falseBranch);
    }
    
    @Override
    public MethodHandle visitTernaryExpr(final ExpressionParser.TernaryExprContext ctx) {
        return this.evaluateConditional(ctx.condition, ctx.trueBranch, ctx.falseBranch);
    }
    
    @Override
    public MethodHandle visitWhileStatement(final ExpressionParser.WhileStatementContext ctx) {
        return ExpressionHandles.whileLoop(this.evaluateBoolean(ctx.condition), this.evaluate(ctx.body));
    }
    
    @Override
    public MethodHandle visitDoStatement(final ExpressionParser.DoStatementContext ctx) {
        return ExpressionHandles.doWhileLoop(this.evaluateBoolean(ctx.condition), this.evaluate(ctx.body));
    }
    
    @Override
    public MethodHandle visitForStatement(final ExpressionParser.ForStatementContext ctx) {
        return ExpressionHandles.forLoop(this.evaluate(ctx.init).handle, this.evaluateBoolean(ctx.condition), this.evaluate(ctx.body), this.evaluate(ctx.update).handle);
    }
    
    @Override
    public MethodHandle visitSimpleForStatement(final ExpressionParser.SimpleForStatementContext ctx) {
        return ExpressionHandles.simpleForLoop(this.evaluateForValue(ctx.first), this.evaluateForValue(ctx.last), ctx.counter, this.evaluate(ctx.body));
    }
    
    @Override
    public MethodHandle visitBreakStatement(final ExpressionParser.BreakStatementContext ctx) {
        return CompilingVisitor.BREAK_STATEMENT;
    }
    
    @Override
    public MethodHandle visitContinueStatement(final ExpressionParser.ContinueStatementContext ctx) {
        return CompilingVisitor.CONTINUE_STATEMENT;
    }
    
    @Override
    public MethodHandle visitReturnStatement(final ExpressionParser.ReturnStatementContext ctx) {
        return MethodHandles.filterArguments(CompilingVisitor.RETURN_STATEMENT_BASE, 0, this.evaluate(ctx.value).handle);
    }
    
    @Override
    public MethodHandle visitSwitchStatement(final ExpressionParser.SwitchStatementContext ctx) {
        final Double2ObjectMap<ExecNode> cases = new Double2ObjectLinkedOpenHashMap<ExecNode>(ctx.labels.size());
        ExecNode defaultCase = null;
        for (int i = 0; i < ctx.labels.size(); ++i) {
            final ExpressionParser.SwitchLabelContext label = ctx.labels.get(i);
            final ExpressionParser.StatementsContext body = ctx.bodies.get(i);
            final ExecNode node = this.evaluate(body);
            if (label instanceof final ExpressionParser.CaseContext caseContext) {
                final double key = (double)ExpressionHandles.constantInvoke(this.evaluateForValue(caseContext.constant));
                ExpressionHelper.check(!cases.containsKey(key), body, "Duplicate cases detected.");
                cases.put(key, node);
            }
            else {
                ExpressionHelper.check(defaultCase == null, body, "Duplicate default cases detected.");
                defaultCase = node;
            }
        }
        return ExpressionHandles.switchStatement(cases, this.evaluateForValue(ctx.target), defaultCase);
    }
    
    @Override
    public MethodHandle visitExpressionStatement(final ExpressionParser.ExpressionStatementContext ctx) {
        return this.evaluate(ctx.expression()).handle;
    }
    
    @Override
    public MethodHandle visitPostCrementExpr(final ExpressionParser.PostCrementExprContext ctx) {
        final Token target = ctx.target;
        final int opType = ctx.op.getType();
        return ExpressionHandles.call(data -> {
            final LocalSlot.Variable variable = ExpressionHandles.getVariable(data, target);
            final double result;
            final double value = result = variable.getValue();
            double value2;
            if (opType == 26) {
                value2 = value + 1.0;
            }
            else {
                value2 = value - 1.0;
            }
            variable.setValue(value2);
            return Double.valueOf(result);
        });
    }
    
    @Override
    public MethodHandle visitPreCrementExpr(final ExpressionParser.PreCrementExprContext ctx) {
        final Token target = ctx.target;
        final int opType = ctx.op.getType();
        return ExpressionHandles.call(data -> {
            final LocalSlot.Variable variable = ExpressionHandles.getVariable(data, target);
            final double value = variable.getValue();
            double value2;
            if (opType == 26) {
                value2 = value + 1.0;
            }
            else {
                value2 = value - 1.0;
            }
            variable.setValue(value2);
            return Double.valueOf(value2);
        });
    }
    
    @Override
    public MethodHandle visitPlusMinusExpr(final ExpressionParser.PlusMinusExprContext ctx) {
        final MethodHandle value = this.evaluateForValue(ctx.expr);
        switch (ctx.op.getType()) {
            case 1: {
                return value;
            }
            case 2: {
                return ExpressionHandles.call(data -> -(double)ExpressionHandles.standardInvoke(value, data));
            }
            default: {
                throw ExpressionHelper.evalException((ParserRuleContext)ctx, "Invalid text for plus/minus expr: " + ctx.op.getText());
            }
        }
    }
    
    @Override
    public MethodHandle visitNotExpr(final ExpressionParser.NotExprContext ctx) {
        final MethodHandle expr = this.evaluateBoolean(ctx.expr);
        return ExpressionHandles.call(data -> ExpressionHandles.boolToDouble(!(boolean)ExpressionHandles.standardInvoke(expr, data)));
    }
    
    @Override
    public MethodHandle visitComplementExpr(final ExpressionParser.ComplementExprContext ctx) {
        final MethodHandle expr = this.evaluateForValue(ctx.expr);
        return ExpressionHandles.call(data -> Double.valueOf(~(long)(double)ExpressionHandles.standardInvoke(expr, data)));
    }
    
    @Override
    public MethodHandle visitConditionalAndExpr(final ExpressionParser.ConditionalAndExprContext ctx) {
        final MethodHandle left = this.evaluateBoolean(ctx.left);
        final MethodHandle right = this.evaluateForValue(ctx.right);
        return MethodHandles.guardWithTest(left, right, ExpressionHandles.dropData(MethodHandles.constant(Double.class, ExpressionHandles.boolToDouble(false))));
    }
    
    @Override
    public MethodHandle visitConditionalOrExpr(final ExpressionParser.ConditionalOrExprContext ctx) {
        final MethodHandle left = this.evaluateForValue(ctx.left);
        final MethodHandle right = this.evaluateForValue(ctx.right);
        final MethodHandle logic = MethodHandles.guardWithTest(ExpressionHandles.DOUBLE_TO_BOOL, MethodHandles.dropArguments(MethodHandles.identity(Double.class), 1, (Class<?>[])new Class[] { ExecutionData.class }), MethodHandles.dropArguments(right, 0, (Class<?>[])new Class[] { Double.class }));
        final MethodHandle mixed = MethodHandles.collectArguments(logic, 0, left);
        return ExpressionHandles.dedupData(mixed);
    }
    
    private MethodHandle evaluateBinary(final ParserRuleContext left, final ParserRuleContext right, final DoubleBinaryOperator op) {
        final MethodHandle mhLeft = this.evaluateForValue(left);
        final MethodHandle mhRight = this.evaluateForValue(right);
        final MethodHandle doubleData = MethodHandles.filterArguments(ExpressionHandles.CALL_BINARY_OP.bindTo(op), 0, ExpressionHandles.unboxDoubles(mhLeft), ExpressionHandles.unboxDoubles(mhRight));
        return ExpressionHandles.dedupData(doubleData);
    }
    
    private MethodHandle evaluateBinary(final ParserRuleContext left, final ParserRuleContext right, final Supplier<DoubleBinaryOperator> op) {
        return this.evaluateBinary(left, right, op.get());
    }
    
    @Override
    public MethodHandle visitPowerExpr(final ExpressionParser.PowerExprContext ctx) {
        return this.evaluateBinary(ctx.left, ctx.right, Math::pow);
    }
    
    @Override
    public MethodHandle visitMultiplicativeExpr(final ExpressionParser.MultiplicativeExprContext ctx) {
        return this.evaluateBinary(ctx.left, ctx.right, () -> {
            switch (ctx.op.getType()) {
                case 3: {
                    return (l, r) -> l * r;
                }
                case 4: {
                    return (l, r) -> l / r;
                }
                case 5: {
                    return (l, r) -> l % r;
                }
                default: {
                    throw ExpressionHelper.evalException((ParserRuleContext)ctx, "Invalid text for multiplicative expr: " + ctx.op.getText());
                }
            }
        });
    }
    
    @Override
    public MethodHandle visitAddExpr(final ExpressionParser.AddExprContext ctx) {
        return this.evaluateBinary(ctx.left, ctx.right, () -> {
            switch (ctx.op.getType()) {
                case 1: {
                    return Double::sum;
                }
                case 2: {
                    return (l, r) -> l - r;
                }
                default: {
                    throw ExpressionHelper.evalException((ParserRuleContext)ctx, "Invalid text for additive expr: " + ctx.op.getText());
                }
            }
        });
    }
    
    @Override
    public MethodHandle visitShiftExpr(final ExpressionParser.ShiftExprContext ctx) {
        return this.evaluateBinary(ctx.left, ctx.right, () -> {
            switch (ctx.op.getType()) {
                case 7: {
                    return (l, r) -> (double)((long)l << (int)r);
                }
                case 8: {
                    return (l, r) -> (double)((long)l >> (int)r);
                }
                default: {
                    throw ExpressionHelper.evalException((ParserRuleContext)ctx, "Invalid text for shift expr: " + ctx.op.getText());
                }
            }
        });
    }
    
    @Override
    public MethodHandle visitRelationalExpr(final ExpressionParser.RelationalExprContext ctx) {
        return this.evaluateBinary(ctx.left, ctx.right, () -> {
            switch (ctx.op.getType()) {
                case 20: {
                    return (l, r) -> ExpressionHandles.boolToDouble(l < r);
                }
                case 21: {
                    return (l, r) -> ExpressionHandles.boolToDouble(l <= r);
                }
                case 22: {
                    return (l, r) -> ExpressionHandles.boolToDouble(l > r);
                }
                case 23: {
                    return (l, r) -> ExpressionHandles.boolToDouble(l >= r);
                }
                default: {
                    throw ExpressionHelper.evalException((ParserRuleContext)ctx, "Invalid text for relational expr: " + ctx.op.getText());
                }
            }
        });
    }
    
    @Override
    public MethodHandle visitEqualityExpr(final ExpressionParser.EqualityExprContext ctx) {
        return this.evaluateBinary(ctx.left, ctx.right, () -> {
            switch (ctx.op.getType()) {
                case 17: {
                    return (l, r) -> ExpressionHandles.boolToDouble(l == r);
                }
                case 18: {
                    return (l, r) -> ExpressionHandles.boolToDouble(l != r);
                }
                case 19: {
                    return (l, r) -> ExpressionHandles.boolToDouble(almostEqual2sComplement(l, r));
                }
                default: {
                    throw ExpressionHelper.evalException((ParserRuleContext)ctx, "Invalid text for equality expr: " + ctx.op.getText());
                }
            }
        });
    }
    
    private static boolean almostEqual2sComplement(final double a, final double b) {
        long aLong = Double.doubleToRawLongBits(a);
        if (aLong < 0L) {
            aLong = Long.MIN_VALUE - aLong;
        }
        long bLong = Double.doubleToRawLongBits(b);
        if (bLong < 0L) {
            bLong = Long.MIN_VALUE - bLong;
        }
        final long longDiff = Math.abs(aLong - bLong);
        return longDiff <= 450359963L;
    }
    
    @Override
    public MethodHandle visitPostfixExpr(final ExpressionParser.PostfixExprContext ctx) {
        final MethodHandle value = this.evaluateForValue(ctx.expr);
        if (ctx.op.getType() == 36) {
            return ExpressionHandles.call(data -> factorial((double)ExpressionHandles.standardInvoke(value, data)));
        }
        throw ExpressionHelper.evalException((ParserRuleContext)ctx, "Invalid text for post-unary expr: " + ctx.op.getText());
    }
    
    private static double factorial(final double x) throws EvaluationException {
        final int n = (int)x;
        if (n < 0) {
            return 0.0;
        }
        if (n >= CompilingVisitor.factorials.length) {
            return Double.POSITIVE_INFINITY;
        }
        return CompilingVisitor.factorials[n];
    }
    
    @Override
    public MethodHandle visitAssignment(final ExpressionParser.AssignmentContext ctx) {
        final int type = this.extractToken(ctx.assignmentOperator()).getType();
        final Token target = ctx.target;
        final MethodHandle getArg = this.evaluateForValue(ctx.expression());
        return ExpressionHandles.call(data -> {
            final double arg = (double)ExpressionHandles.standardInvoke(getArg, data);
            LocalSlot.Variable variable;
            double value = 0.0;
            if (type == 9) {
                variable = ExpressionHandles.initVariable(data, target);
                value = arg;
            }
            else {
                variable = ExpressionHandles.getVariable(data, target);
                final double value2 = variable.getValue();
                switch (type) {
                    case 16: {
                        value = Math.pow(value2, arg);
                        break;
                    }
                    case 13: {
                        value = value2 * arg;
                        break;
                    }
                    case 14: {
                        value = value2 / arg;
                        break;
                    }
                    case 15: {
                        value = value2 % arg;
                        break;
                    }
                    case 11: {
                        value = value2 + arg;
                        break;
                    }
                    case 12: {
                        value = value2 - arg;
                        break;
                    }
                    default: {
                        throw ExpressionHelper.evalException((ParserRuleContext)ctx, "Invalid text for assign expr: " + ctx.assignmentOperator().getText());
                    }
                }
            }
            variable.setValue(value);
            return Double.valueOf(value);
        });
    }
    
    @Override
    public MethodHandle visitFunctionCall(final ExpressionParser.FunctionCallContext ctx) {
        final MethodHandle handle = ExpressionHelper.resolveFunction(this.functions, ctx);
        final String fnName = ctx.name.getText();
        final MethodHandle[] arguments = new MethodHandle[ctx.args.size()];
        for (int i = 0; i < arguments.length; ++i) {
            final ExpressionParser.ExpressionContext arg = ctx.args.get(i);
            MethodHandle transformed = this.getArgument(fnName, handle.type(), i, arg);
            final Class<?> ptype = handle.type().parameterType(i);
            final Class<?> rtype = transformed.type().returnType();
            if (ptype != rtype && ptype.isAssignableFrom(rtype)) {
                transformed = transformed.asType(transformed.type().changeReturnType(ptype));
            }
            arguments[i] = transformed;
        }
        final MethodHandle manyData = MethodHandles.filterArguments(handle, 0, arguments);
        final int[] permutation = new int[arguments.length];
        return MethodHandles.permuteArguments(manyData, ExpressionHandles.COMPILED_EXPRESSION_SIG, permutation);
    }
    
    private MethodHandle getArgument(final String fnName, final MethodType type, final int i, final ParserRuleContext arg) {
        final String handleName = ExpressionHelper.getArgumentHandleName(fnName, type, i, arg);
        if (handleName == null) {
            return this.evaluateForValue(arg);
        }
        if (handleName.equals("<wrapped constant>")) {
            MethodHandle filter = this.evaluateForValue(arg);
            filter = filter.asType(filter.type().unwrap());
            return MethodHandles.collectArguments(ExpressionHandles.NEW_LS_CONSTANT, 0, filter);
        }
        final CommonToken fake = new CommonToken(arg.start);
        fake.setText(handleName);
        return ExpressionHandles.mhGetVariable(fake);
    }
    
    @Override
    public MethodHandle visitConstantExpression(final ExpressionParser.ConstantExpressionContext ctx) {
        return ExpressionHandles.dropData(MethodHandles.constant(Double.class, Double.parseDouble(ctx.getText())));
    }
    
    @Override
    public MethodHandle visitIdExpr(final ExpressionParser.IdExprContext ctx) {
        final Token source = ctx.source;
        return ExpressionHandles.call(data -> ExpressionHandles.getSlotValue(data, source));
    }
    
    @Override
    protected MethodHandle defaultResult() {
        return CompilingVisitor.DEFAULT_RESULT;
    }
    
    @Override
    public MethodHandle visitChildren(final RuleNode node) {
        MethodHandle result = this.defaultResult();
        for (int n = node.getChildCount(), i = 0; i < n; ++i) {
            final ParseTree c = node.getChild(i);
            if (c instanceof TerminalNode && ((TerminalNode)c).getSymbol().getType() == -1) {
                break;
            }
            final MethodHandle childResult = c.accept((ParseTreeVisitor<? extends MethodHandle>)this);
            if (c instanceof final ParserRuleContext parserRuleContext) {
                this.checkHandle(childResult, parserRuleContext);
            }
            result = this.aggregateHandleResult(result, childResult);
        }
        return result;
    }
    
    @Override
    protected MethodHandle aggregateResult(final MethodHandle aggregate, final MethodHandle nextResult) {
        throw new UnsupportedOperationException();
    }
    
    private MethodHandle aggregateHandleResult(final MethodHandle oldResult, final MethodHandle result) {
        if (oldResult == CompilingVisitor.DEFAULT_RESULT) {
            return result;
        }
        if (result == CompilingVisitor.DEFAULT_RESULT) {
            return oldResult;
        }
        final MethodHandle dummyDouble = MethodHandles.dropArguments(result, 1, (Class<?>[])new Class[] { Double.class });
        final MethodHandle doubledData = MethodHandles.collectArguments(dummyDouble, 1, oldResult);
        return ExpressionHandles.dedupData(doubledData);
    }
    
    static {
        BREAK_STATEMENT = ExpressionHandles.dropData(MethodHandles.throwException(Double.class, BreakException.class).bindTo(BreakException.BREAK));
        CONTINUE_STATEMENT = ExpressionHandles.dropData(MethodHandles.throwException(Double.class, BreakException.class).bindTo(BreakException.CONTINUE));
        RETURN_STATEMENT_BASE = MethodHandles.filterReturnValue(ExpressionHandles.NEW_RETURN_EXCEPTION, MethodHandles.throwException(Double.class, ReturnException.class));
        (factorials = new double[171])[0] = 1.0;
        for (int i = 1; i < CompilingVisitor.factorials.length; ++i) {
            CompilingVisitor.factorials[i] = CompilingVisitor.factorials[i - 1] * i;
        }
        DEFAULT_RESULT = ExpressionHandles.dropData(MethodHandles.constant(Double.class, null));
    }
}
