// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common.function.type4;

import java.util.Stack;

public class ExecutionContext
{
    private final Operators operators;
    private final Stack<Object> stack;
    
    public ExecutionContext(final Operators operatorSet) {
        this.stack = new Stack<Object>();
        this.operators = operatorSet;
    }
    
    public Stack<Object> getStack() {
        return this.stack;
    }
    
    public Operators getOperators() {
        return this.operators;
    }
    
    public Number popNumber() {
        return this.stack.pop();
    }
    
    public int popInt() {
        return this.stack.pop();
    }
    
    public float popReal() {
        return this.stack.pop().floatValue();
    }
}
