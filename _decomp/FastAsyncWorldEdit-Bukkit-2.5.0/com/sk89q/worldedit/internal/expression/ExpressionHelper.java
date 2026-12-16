// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

import java.util.List;
import java.util.Optional;
import java.lang.invoke.MethodType;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.lang.invoke.MethodHandle;
import com.sk89q.worldedit.antlr.ExpressionParser;
import com.sk89q.worldedit.antlr4.runtime.Token;
import com.sk89q.worldedit.antlr4.runtime.ParserRuleContext;

public class ExpressionHelper
{
    public static final String WRAPPED_CONSTANT = "<wrapped constant>";
    
    public static void check(final boolean condition, final ParserRuleContext ctx, final String message) {
        if (!condition) {
            throw evalException(ctx, message);
        }
    }
    
    public static int getErrorPosition(final Token token) {
        return token.getCharPositionInLine();
    }
    
    public static EvaluationException evalException(final ParserRuleContext ctx, final String message) {
        return evalException(ctx.start, message);
    }
    
    public static EvaluationException evalException(final Token token, final String message) {
        return new EvaluationException(getErrorPosition(token), message);
    }
    
    public static void checkIterations(final int iterations, final ParserRuleContext ctx) {
        check(iterations <= 256, ctx, "Loop exceeded 256 iterations");
    }
    
    public static MethodHandle resolveFunction(final Functions functions, final ExpressionParser.FunctionCallContext ctx) {
        final String fnName = ctx.name.getText();
        final Set<MethodHandle> matchingFns = functions.getMap().get((Object)fnName);
        check(!matchingFns.isEmpty(), (ParserRuleContext)ctx, "Unknown function '" + fnName);
        for (MethodHandle function : matchingFns) {
            if (function.isVarargsCollector()) {
                final int nParams = function.type().parameterCount();
                final int keptParams = nParams - 1;
                function = function.asCollector(function.type().parameterType(nParams - 1), ctx.args.size() - keptParams);
                function = function.asType(function.type().wrap());
            }
            final MethodType type = function.type();
            if (type.parameterCount() != ctx.args.size()) {
                continue;
            }
            for (int i = 0; i < ctx.args.size(); ++i) {
                final ExpressionParser.ExpressionContext arg = ctx.args.get(i);
                getArgumentHandleName(fnName, type, i, arg);
            }
            return function;
        }
        final String possibleCounts = matchingFns.stream().map(mh -> mh.isVarargsCollector() ? ("" + (mh.type().parameterCount() - 1)) : String.valueOf(mh.type().parameterCount())).collect((Collector<? super Object, ?, String>)Collectors.joining("/"));
        throw evalException((ParserRuleContext)ctx, "Incorrect number of arguments for function '" + fnName + "', expected " + possibleCounts + ", got " + ctx.args.size());
    }
    
    public static String getArgumentHandleName(final String fnName, final MethodType type, final int i, final ParserRuleContext arg) {
        final Class<?> pType = type.parameterType(i);
        final Optional<String> id = tryResolveId(arg);
        if (pType == LocalSlot.Variable.class) {
            check(id.isPresent(), arg, "Function '" + fnName + "' requires a variable in parameter " + i);
            return id.get();
        }
        if (pType == LocalSlot.class) {
            return id.orElse("<wrapped constant>");
        }
        return null;
    }
    
    private static Optional<String> tryResolveId(final ParserRuleContext arg) {
        final Optional<ExpressionParser.WrappedExprContext> wrappedExprContext = tryAs(arg, ExpressionParser.WrappedExprContext.class);
        if (wrappedExprContext.isPresent()) {
            return tryResolveId(wrappedExprContext.get().expression());
        }
        final Token token = arg.start;
        final int tokenType = token.getType();
        final boolean isId = arg.start == arg.stop && tokenType == 49;
        return isId ? Optional.of(token.getText()) : Optional.empty();
    }
    
    private static <T extends ParserRuleContext> Optional<T> tryAs(final ParserRuleContext ctx, final Class<T> rule) {
        if (rule.isInstance(ctx)) {
            return Optional.of(rule.cast(ctx));
        }
        if (ctx.children.size() != 1) {
            return Optional.empty();
        }
        final List<ParserRuleContext> ctxs = ctx.getRuleContexts((Class<? extends ParserRuleContext>)ParserRuleContext.class);
        if (ctxs.size() != 1) {
            return Optional.empty();
        }
        return (Optional<T>)tryAs(ctxs.get(0), (Class<ParserRuleContext>)rule);
    }
    
    private ExpressionHelper() {
    }
}
