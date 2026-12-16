// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

import java.util.HashSet;
import java.time.Instant;
import com.sk89q.worldedit.WorldEdit;
import java.util.Iterator;
import java.util.Set;
import com.sk89q.worldedit.antlr4.runtime.CharStream;
import com.sk89q.worldedit.internal.expression.invoke.ExpressionCompiler;
import com.sk89q.worldedit.antlr4.runtime.tree.ParseTree;
import com.sk89q.worldedit.antlr4.runtime.tree.ParseTreeListener;
import java.util.Collection;
import com.sk89q.worldedit.antlr4.runtime.tree.ParseTreeWalker;
import com.sk89q.worldedit.antlr4.runtime.misc.ParseCancellationException;
import java.util.Objects;
import com.sk89q.worldedit.antlr4.runtime.TokenStream;
import com.sk89q.worldedit.antlr4.runtime.TokenSource;
import com.sk89q.worldedit.antlr4.runtime.CommonTokenStream;
import com.sk89q.worldedit.antlr4.runtime.ANTLRErrorListener;
import com.sk89q.worldedit.antlr.ExpressionLexer;
import com.sk89q.worldedit.antlr4.runtime.CharStreams;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.antlr.ExpressionParser;
import java.util.List;

public class Expression implements Cloneable
{
    private final SlotTable slots;
    private final List<String> providedSlots;
    private final ExpressionParser.AllStatementsContext root;
    private final Functions functions;
    private final CompiledExpression compiledExpression;
    private final String initialExpression;
    
    public static Expression compile(final String expression, final String... variableNames) throws ExpressionException {
        return new Expression(expression, variableNames);
    }
    
    private Expression(final String expression, final String... variableNames) throws ExpressionException {
        this.slots = new SlotTable();
        this.functions = Functions.create();
        this.initialExpression = expression;
        this.slots.putSlot("e", new LocalSlot.Constant(2.718281828459045));
        this.slots.putSlot("pi", new LocalSlot.Constant(3.141592653589793));
        this.slots.putSlot("true", new LocalSlot.Constant(1.0));
        this.slots.putSlot("false", new LocalSlot.Constant(0.0));
        for (final String variableName : variableNames) {
            this.slots.initVariable(variableName).orElseThrow(() -> new ExpressionException(-1, "Tried to overwrite identifier '" + variableName));
        }
        this.providedSlots = (List<String>)ImmutableList.copyOf((Object[])variableNames);
        final CharStream cs = CharStreams.fromString(expression, "<input>");
        final ExpressionLexer lexer = new ExpressionLexer(cs);
        lexer.removeErrorListeners();
        lexer.addErrorListener(new LexerErrorListener());
        final CommonTokenStream tokens = new CommonTokenStream(lexer);
        final ExpressionParser parser = new ExpressionParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(new ParserErrorListener());
        try {
            Objects.requireNonNull(this.root = parser.allStatements(), "Unable to parse root, but no exceptions?");
        }
        catch (final ParseCancellationException e) {
            throw new ParserException(parser.getState(), e);
        }
        ParseTreeWalker.DEFAULT.walk(new ExpressionValidator(this.slots.keySet(), this.functions), this.root);
        this.compiledExpression = new ExpressionCompiler().compileExpression(this.root, this.functions);
    }
    
    private Expression(final String expression, final Set<String> variableNames) throws ExpressionException {
        this.slots = new SlotTable();
        this.functions = Functions.create();
        this.initialExpression = expression;
        this.slots.putSlot("e", new LocalSlot.Constant(2.718281828459045));
        this.slots.putSlot("pi", new LocalSlot.Constant(3.141592653589793));
        this.slots.putSlot("true", new LocalSlot.Constant(1.0));
        this.slots.putSlot("false", new LocalSlot.Constant(0.0));
        for (final String variableName : variableNames) {
            this.slots.initVariable(variableName).orElseThrow(() -> new ExpressionException(-1, "Tried to overwrite identifier '" + variableName));
        }
        this.providedSlots = (List<String>)ImmutableList.copyOf((Collection)variableNames);
        final CharStream cs = CharStreams.fromString(expression, "<input>");
        final ExpressionLexer lexer = new ExpressionLexer(cs);
        lexer.removeErrorListeners();
        lexer.addErrorListener(new LexerErrorListener());
        final CommonTokenStream tokens = new CommonTokenStream(lexer);
        final ExpressionParser parser = new ExpressionParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(new ParserErrorListener());
        try {
            Objects.requireNonNull(this.root = parser.allStatements(), "Unable to parse root, but no exceptions?");
        }
        catch (final ParseCancellationException e) {
            throw new ParserException(parser.getState(), e);
        }
        ParseTreeWalker.DEFAULT.walk(new ExpressionValidator(this.slots.keySet(), this.functions), this.root);
        this.compiledExpression = new ExpressionCompiler().compileExpression(this.root, this.functions);
    }
    
    public double evaluate(final double... values) throws EvaluationException {
        return this.evaluate(values, WorldEdit.getInstance().getConfiguration().calculationTimeout);
    }
    
    public double evaluate(final double[] values, final int timeout) throws EvaluationException {
        for (int i = 0; i < values.length; ++i) {
            final String slotName = this.providedSlots.get(i);
            final LocalSlot.Variable slot = this.slots.getVariable(slotName).orElseThrow(() -> new EvaluationException(-1, "Tried to assign to non-variable " + slotName));
            slot.setValue(values[i]);
        }
        final Instant deadline = Instant.now().plusMillis(timeout);
        final Double result = this.compiledExpression.execute(new ExecutionData(this.slots, this.functions, deadline));
        if (result == null) {
            throw new EvaluationException(-1, "Expression must result in a value");
        }
        return result;
    }
    
    public void optimize() {
    }
    
    @Override
    public String toString() {
        return this.root.toString();
    }
    
    public SlotTable getSlots() {
        return this.slots;
    }
    
    public ExpressionEnvironment getEnvironment() {
        return this.functions.getEnvironment();
    }
    
    public void setEnvironment(final ExpressionEnvironment environment) {
        this.functions.setEnvironment(environment);
    }
    
    public Expression clone() {
        return new Expression(this.initialExpression, new HashSet<String>(this.providedSlots));
    }
}
