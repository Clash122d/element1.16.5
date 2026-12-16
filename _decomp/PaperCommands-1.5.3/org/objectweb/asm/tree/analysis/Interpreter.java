// 
// Decompiled by Procyon v0.6.0
// 

package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.Type;

public abstract class Interpreter<V extends Value>
{
    protected final int api;
    
    protected Interpreter(final int api) {
        this.api = api;
    }
    
    public abstract V newValue(final Type p0);
    
    public V newParameterValue(final boolean isInstanceMethod, final int local, final Type type) {
        return this.newValue(type);
    }
    
    public V newReturnTypeValue(final Type type) {
        return this.newValue(type);
    }
    
    public V newEmptyValue(final int local) {
        return this.newValue(null);
    }
    
    public V newExceptionValue(final TryCatchBlockNode tryCatchBlockNode, final Frame<V> handlerFrame, final Type exceptionType) {
        return this.newValue(exceptionType);
    }
    
    public abstract V newOperation(final AbstractInsnNode p0) throws AnalyzerException;
    
    public abstract V copyOperation(final AbstractInsnNode p0, final V p1) throws AnalyzerException;
    
    public abstract V unaryOperation(final AbstractInsnNode p0, final V p1) throws AnalyzerException;
    
    public abstract V binaryOperation(final AbstractInsnNode p0, final V p1, final V p2) throws AnalyzerException;
    
    public abstract V ternaryOperation(final AbstractInsnNode p0, final V p1, final V p2, final V p3) throws AnalyzerException;
    
    public abstract V naryOperation(final AbstractInsnNode p0, final List<? extends V> p1) throws AnalyzerException;
    
    public abstract void returnOperation(final AbstractInsnNode p0, final V p1, final V p2) throws AnalyzerException;
    
    public abstract V merge(final V p0, final V p1);
}
