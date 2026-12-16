// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression.invoke;

import java.util.function.DoubleBinaryOperator;
import java.util.Objects;
import com.sk89q.worldedit.bukkit.fastutil.objects.ObjectIterator;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ObjectMaps;
import com.sk89q.worldedit.bukkit.fastutil.doubles.Double2ObjectMap;
import javax.annotation.Nullable;
import com.sk89q.worldedit.internal.expression.CompiledExpression;
import com.sk89q.worldedit.antlr4.runtime.ParserRuleContext;
import com.sk89q.worldedit.internal.expression.EvaluationException;
import java.util.function.Supplier;
import com.sk89q.worldedit.internal.expression.ExpressionHelper;
import com.sk89q.worldedit.internal.expression.LocalSlot;
import com.sk89q.worldedit.antlr4.runtime.Token;
import java.lang.invoke.MethodHandles;
import com.sk89q.worldedit.internal.expression.ExecutionData;
import com.google.common.base.Throwables;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;

class ExpressionHandles
{
    static final MethodType COMPILED_EXPRESSION_SIG;
    private static final MethodHandle EVAL_EXCEPTION_CONSTR;
    private static final MethodHandle CALL_EXPRESSION;
    private static final MethodHandle GET_VARIABLE;
    private static final MethodHandle WHILE_FOR_LOOP_IMPL;
    private static final MethodHandle DO_WHILE_LOOP_IMPL;
    private static final MethodHandle SIMPLE_FOR_LOOP_IMPL;
    private static final MethodHandle SWITCH_IMPL;
    static final MethodHandle IS_NULL;
    static final MethodHandle DOUBLE_TO_BOOL;
    static final MethodHandle CALL_BINARY_OP;
    static final MethodHandle NEW_LS_CONSTANT;
    static final MethodHandle NEW_RETURN_EXCEPTION;
    static final MethodHandle RETURN_EXCEPTION_GET_RESULT;
    static final MethodHandle NULL_DOUBLE;
    
    static MethodHandle boxDoubles(final MethodHandle handle) {
        MethodType type = handle.type();
        type = MethodType.methodType(boxIfPrimitiveDouble(type.returnType()), (List<Class<?>>)type.parameterList().stream().map((Function<? super Object, ?>)ExpressionHandles::boxIfPrimitiveDouble).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        return handle.asType(type);
    }
    
    private static Class<?> boxIfPrimitiveDouble(final Class<?> clazz) {
        return (clazz == Double.TYPE) ? Double.class : clazz;
    }
    
    static MethodHandle unboxDoubles(final MethodHandle handle) {
        MethodType type = handle.type();
        type = MethodType.methodType(unboxIfDouble(type.returnType()), (List<Class<?>>)type.parameterList().stream().map((Function<? super Object, ?>)ExpressionHandles::unboxIfDouble).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        return handle.asType(type);
    }
    
    private static Class<?> unboxIfDouble(final Class<?> clazz) {
        return (clazz == Double.class) ? Double.TYPE : clazz;
    }
    
    static Object safeInvoke(final MethodHandle handle, final Invokable invokable) {
        try {
            return invokable.invoke(handle);
        }
        catch (final Throwable t) {
            Throwables.throwIfUnchecked(t);
            throw new RuntimeException(t);
        }
    }
    
    static Object standardInvoke(final MethodHandle handle, final ExecutionData data) {
        return safeInvoke(handle, h -> h.invoke(data));
    }
    
    static Object constantInvoke(final MethodHandle handle) {
        return standardInvoke(handle, ExecutionData.CONSTANT_EVALUATOR);
    }
    
    static MethodHandle dropData(final MethodHandle handle) {
        return MethodHandles.dropArguments(handle, 0, (Class<?>[])new Class[] { ExecutionData.class });
    }
    
    static MethodHandle dedupData(final MethodHandle doubleData) {
        return MethodHandles.permuteArguments(doubleData, ExpressionHandles.COMPILED_EXPRESSION_SIG, 0, 0);
    }
    
    static LocalSlot.Variable initVariable(final ExecutionData data, final Token nameToken) {
        final String name = nameToken.getText();
        return data.getSlots().initVariable(name).orElseThrow(() -> ExpressionHelper.evalException(nameToken, "Cannot overwrite non-variable '" + name));
    }
    
    private static Supplier<EvaluationException> varNotInitException(final Token nameToken) {
        return () -> ExpressionHelper.evalException(nameToken, "'" + nameToken.getText() + "' is not initialized yet");
    }
    
    static MethodHandle mhGetVariable(final Token nameToken) {
        return MethodHandles.insertArguments(ExpressionHandles.GET_VARIABLE, 1, nameToken);
    }
    
    static LocalSlot.Variable getVariable(final ExecutionData data, final Token nameToken) {
        final String name = nameToken.getText();
        final LocalSlot slot = data.getSlots().getSlot(name).orElseThrow((Supplier<? extends Throwable>)varNotInitException(nameToken));
        if (!(slot instanceof LocalSlot.Variable)) {
            throw ExpressionHelper.evalException(nameToken, "'" + name + "' is not a variable");
        }
        return (LocalSlot.Variable)slot;
    }
    
    static double getSlotValue(final ExecutionData data, final Token nameToken) {
        final String name = nameToken.getText();
        return data.getSlots().getSlotValue(name).orElseThrow((Supplier<? extends Throwable>)varNotInitException(nameToken));
    }
    
    private static MethodHandle evalException(final ParserRuleContext ctx, final String message) {
        return MethodHandles.insertArguments(ExpressionHandles.EVAL_EXCEPTION_CONSTR, 0, ExpressionHelper.getErrorPosition(ctx.start), message);
    }
    
    static MethodHandle throwEvalException(final ParserRuleContext ctx, final String message) {
        return MethodHandles.collectArguments(MethodHandles.throwException(Double.class, EvaluationException.class), 0, evalException(ctx, message));
    }
    
    private static boolean doubleToBool(final double bool) {
        return bool != 0.0;
    }
    
    static double boolToDouble(final boolean bool) {
        return bool ? 1.0 : 0.0;
    }
    
    static MethodHandle call(final CompiledExpression runnable) {
        return ExpressionHandles.CALL_EXPRESSION.bindTo(runnable).asType(ExpressionHandles.COMPILED_EXPRESSION_SIG);
    }
    
    static MethodHandle whileLoop(final MethodHandle condition, final ExecNode body) {
        return MethodHandles.insertArguments(ExpressionHandles.WHILE_FOR_LOOP_IMPL, 1, null, condition, body, null);
    }
    
    static MethodHandle forLoop(final MethodHandle init, final MethodHandle condition, final ExecNode body, final MethodHandle update) {
        return MethodHandles.insertArguments(ExpressionHandles.WHILE_FOR_LOOP_IMPL, 1, init, condition, body, update);
    }
    
    private static Double whileForLoopImpl(final ExecutionData data, @Nullable final MethodHandle init, final MethodHandle condition, final ExecNode body, @Nullable final MethodHandle update) {
        Double result = null;
        int iterations = 0;
        if (init != null) {
            standardInvoke(init, data);
        }
        while (standardInvoke(condition, data)) {
            ExpressionHelper.checkIterations(iterations, body.ctx);
            data.checkDeadline();
            ++iterations;
            try {
                result = (Double)standardInvoke(body.handle, data);
            }
            catch (final BreakException ex) {
                if (!ex.doContinue) {
                    break;
                }
            }
            if (update != null) {
                standardInvoke(update, data);
            }
        }
        return result;
    }
    
    static MethodHandle doWhileLoop(final MethodHandle condition, final ExecNode body) {
        return MethodHandles.insertArguments(ExpressionHandles.DO_WHILE_LOOP_IMPL, 1, condition, body);
    }
    
    private static Double doWhileLoopImpl(final ExecutionData data, final MethodHandle condition, final ExecNode body) {
        Double result = null;
        int iterations = 0;
        do {
            ExpressionHelper.checkIterations(iterations, body.ctx);
            data.checkDeadline();
            ++iterations;
            try {
                result = (Double)standardInvoke(body.handle, data);
            }
            catch (final BreakException ex) {
                if (!ex.doContinue) {
                    break;
                }
                continue;
            }
        } while (standardInvoke(condition, data));
        return result;
    }
    
    static MethodHandle simpleForLoop(final MethodHandle first, final MethodHandle last, final Token counter, final ExecNode body) {
        return MethodHandles.insertArguments(ExpressionHandles.SIMPLE_FOR_LOOP_IMPL, 1, first, last, counter, body);
    }
    
    private static Double simpleForLoopImpl(final ExecutionData data, final MethodHandle getFirst, final MethodHandle getLast, final Token counterToken, final ExecNode body) {
        Double result = null;
        int iterations = 0;
        final double first = (double)standardInvoke(getFirst, data);
        final double last = (double)standardInvoke(getLast, data);
        final LocalSlot.Variable variable = initVariable(data, counterToken);
        for (double i = first; i <= last; ++i) {
            ExpressionHelper.checkIterations(iterations, body.ctx);
            data.checkDeadline();
            ++iterations;
            variable.setValue(i);
            try {
                result = (Double)standardInvoke(body.handle, data);
            }
            catch (final BreakException ex) {
                if (!ex.doContinue) {
                    break;
                }
            }
        }
        return result;
    }
    
    static MethodHandle switchStatement(final Double2ObjectMap<ExecNode> cases, final MethodHandle getValue, @Nullable final ExecNode defaultCase) {
        return MethodHandles.insertArguments(ExpressionHandles.SWITCH_IMPL, 1, cases, getValue, defaultCase);
    }
    
    private static Double switchImpl(final ExecutionData data, final Double2ObjectMap<ExecNode> cases, final MethodHandle getValue, @Nullable final ExecNode defaultCase) {
        final double value = (double)standardInvoke(getValue, data);
        boolean matched = false;
        Double evaluated = null;
        boolean falling = false;
        for (final Double2ObjectMap.Entry<ExecNode> entry : Double2ObjectMaps.fastIterable(cases)) {
            if (falling || entry.getDoubleKey() == value) {
                matched = true;
                try {
                    evaluated = (Double)standardInvoke(entry.getValue().handle, data);
                    falling = true;
                }
                catch (final BreakException brk) {
                    ExpressionHelper.check(!brk.doContinue, entry.getValue().ctx, "Cannot continue in a switch");
                    falling = false;
                    break;
                }
            }
        }
        if ((falling || !matched) && defaultCase != null) {
            try {
                evaluated = (Double)standardInvoke(defaultCase.handle, data);
            }
            catch (final BreakException brk2) {
                ExpressionHelper.check(!brk2.doContinue, defaultCase.ctx, "Cannot continue in a switch");
            }
        }
        return evaluated;
    }
    
    private ExpressionHandles() {
    }
    
    static {
        COMPILED_EXPRESSION_SIG = MethodType.methodType(Double.class, ExecutionData.class);
        NULL_DOUBLE = dropData(MethodHandles.constant(Double.class, null));
        final MethodHandles.Lookup lookup = MethodHandles.lookup();
        try {
            EVAL_EXCEPTION_CONSTR = lookup.findConstructor(EvaluationException.class, MethodType.methodType(Void.TYPE, Integer.TYPE, String.class));
            CALL_EXPRESSION = lookup.findVirtual(CompiledExpression.class, "execute", MethodType.methodType(Double.class, ExecutionData.class));
            GET_VARIABLE = lookup.findStatic(ExpressionHandles.class, "getVariable", MethodType.methodType(LocalSlot.Variable.class, ExecutionData.class, Token.class));
            WHILE_FOR_LOOP_IMPL = lookup.findStatic(ExpressionHandles.class, "whileForLoopImpl", MethodType.methodType(Double.class, ExecutionData.class, MethodHandle.class, MethodHandle.class, ExecNode.class, MethodHandle.class));
            DO_WHILE_LOOP_IMPL = lookup.findStatic(ExpressionHandles.class, "doWhileLoopImpl", MethodType.methodType(Double.class, ExecutionData.class, MethodHandle.class, ExecNode.class));
            SIMPLE_FOR_LOOP_IMPL = lookup.findStatic(ExpressionHandles.class, "simpleForLoopImpl", MethodType.methodType(Double.class, ExecutionData.class, MethodHandle.class, MethodHandle.class, Token.class, ExecNode.class));
            SWITCH_IMPL = lookup.findStatic(ExpressionHandles.class, "switchImpl", MethodType.methodType(Double.class, ExecutionData.class, Double2ObjectMap.class, MethodHandle.class, ExecNode.class));
            IS_NULL = lookup.findStatic(Objects.class, "isNull", MethodType.methodType(Boolean.TYPE, Object.class));
            DOUBLE_TO_BOOL = boxDoubles(lookup.findStatic(ExpressionHandles.class, "doubleToBool", MethodType.methodType(Boolean.TYPE, Double.TYPE)));
            CALL_BINARY_OP = lookup.findVirtual(DoubleBinaryOperator.class, "applyAsDouble", MethodType.methodType(Double.TYPE, Double.TYPE, Double.TYPE)).asType(MethodType.methodType(Double.class, DoubleBinaryOperator.class, Double.TYPE, Double.TYPE));
            NEW_LS_CONSTANT = lookup.findConstructor(LocalSlot.Constant.class, MethodType.methodType(Void.TYPE, Double.TYPE));
            NEW_RETURN_EXCEPTION = lookup.findConstructor(ReturnException.class, MethodType.methodType(Void.TYPE, Double.class));
            RETURN_EXCEPTION_GET_RESULT = lookup.findVirtual(ReturnException.class, "getResult", MethodType.methodType(Double.class));
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }
    
    @FunctionalInterface
    interface Invokable
    {
        Object invoke(final MethodHandle handle) throws Throwable;
    }
}
