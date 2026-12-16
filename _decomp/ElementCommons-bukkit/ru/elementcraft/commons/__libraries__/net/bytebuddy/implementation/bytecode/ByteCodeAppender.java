// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;

public interface ByteCodeAppender
{
    Size apply(final MethodVisitor p0, final Implementation.Context p1, final MethodDescription p2);
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Size
    {
        public static final Size ZERO;
        private final int operandStackSize;
        private final int localVariableSize;
        
        public Size(final int operandStackSize, final int localVariableSize) {
            this.operandStackSize = operandStackSize;
            this.localVariableSize = localVariableSize;
        }
        
        public int getOperandStackSize() {
            return this.operandStackSize;
        }
        
        public int getLocalVariableSize() {
            return this.localVariableSize;
        }
        
        public Size merge(final Size other) {
            return new Size(Math.max(this.operandStackSize, other.operandStackSize), Math.max(this.localVariableSize, other.localVariableSize));
        }
        
        static {
            ZERO = new Size(0, 0);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.operandStackSize == ((Size)o).operandStackSize && this.localVariableSize == ((Size)o).localVariableSize);
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.operandStackSize) * 31 + this.localVariableSize;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Compound implements ByteCodeAppender
    {
        private final List<ByteCodeAppender> byteCodeAppenders;
        
        public Compound(final ByteCodeAppender... byteCodeAppender) {
            this(Arrays.asList(byteCodeAppender));
        }
        
        public Compound(final List<? extends ByteCodeAppender> byteCodeAppenders) {
            this.byteCodeAppenders = new ArrayList<ByteCodeAppender>();
            for (final ByteCodeAppender byteCodeAppender : byteCodeAppenders) {
                if (byteCodeAppender instanceof Compound) {
                    this.byteCodeAppenders.addAll(((Compound)byteCodeAppender).byteCodeAppenders);
                }
                else {
                    this.byteCodeAppenders.add(byteCodeAppender);
                }
            }
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            Size size = new Size(0, instrumentedMethod.getStackSize());
            for (final ByteCodeAppender byteCodeAppender : this.byteCodeAppenders) {
                size = size.merge(byteCodeAppender.apply(methodVisitor, implementationContext, instrumentedMethod));
            }
            return size;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.byteCodeAppenders.equals(((Compound)o).byteCodeAppenders));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.byteCodeAppenders.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Simple implements ByteCodeAppender
    {
        private final StackManipulation stackManipulation;
        
        public Simple(final StackManipulation... stackManipulation) {
            this(Arrays.asList(stackManipulation));
        }
        
        public Simple(final List<? extends StackManipulation> stackManipulations) {
            this.stackManipulation = new StackManipulation.Compound(stackManipulations);
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
            return new Size(this.stackManipulation.apply(methodVisitor, implementationContext).getMaximalSize(), instrumentedMethod.getStackSize());
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((Simple)o).stackManipulation));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.stackManipulation.hashCode();
        }
    }
}
