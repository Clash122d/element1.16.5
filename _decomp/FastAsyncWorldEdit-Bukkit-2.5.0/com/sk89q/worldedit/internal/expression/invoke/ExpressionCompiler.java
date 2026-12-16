// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression.invoke;

import java.lang.invoke.LambdaConversionException;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandles;
import com.sk89q.worldedit.antlr4.runtime.tree.ParseTreeVisitor;
import com.sk89q.worldedit.internal.expression.CompiledExpression;
import com.sk89q.worldedit.internal.expression.Functions;
import com.sk89q.worldedit.antlr.ExpressionParser;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;

public class ExpressionCompiler
{
    private static final String CE_EXECUTE = "execute";
    private static final MethodType HANDLE_TO_CE;
    private static final MethodHandle HANDLE_TO_CE_CONVERTER;
    
    public CompiledExpression compileExpression(final ExpressionParser.AllStatementsContext root, final Functions functions) {
        MethodHandle invokable = root.accept((ParseTreeVisitor<? extends MethodHandle>)new CompilingVisitor(functions));
        final MethodHandle finalInvokable;
        invokable = (finalInvokable = MethodHandles.catchException(invokable, ReturnException.class, ExpressionHandles.RETURN_EXCEPTION_GET_RESULT));
        return (CompiledExpression)ExpressionHandles.safeInvoke(ExpressionCompiler.HANDLE_TO_CE_CONVERTER, h -> h.invoke(finalInvokable));
    }
    
    static {
        HANDLE_TO_CE = MethodType.methodType(CompiledExpression.class, MethodHandle.class);
        final MethodHandle handleInvoker = MethodHandles.invoker(ExpressionHandles.COMPILED_EXPRESSION_SIG);
        try {
            HANDLE_TO_CE_CONVERTER = LambdaMetafactory.metafactory(MethodHandles.lookup(), "execute", ExpressionCompiler.HANDLE_TO_CE, ExpressionHandles.COMPILED_EXPRESSION_SIG, handleInvoker, ExpressionHandles.COMPILED_EXPRESSION_SIG).dynamicInvoker().asType(ExpressionCompiler.HANDLE_TO_CE);
        }
        catch (final LambdaConversionException e) {
            throw new IllegalStateException("Failed to load ExpressionCompiler MetaFactory", e);
        }
    }
}
