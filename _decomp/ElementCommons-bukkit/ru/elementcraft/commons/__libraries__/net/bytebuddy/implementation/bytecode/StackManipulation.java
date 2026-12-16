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
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;

public interface StackManipulation
{
    boolean isValid();
    
    Size apply(final MethodVisitor p0, final Implementation.Context p1);
    
    public enum Illegal implements StackManipulation
    {
        INSTANCE;
        
        public boolean isValid() {
            return false;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            throw new IllegalStateException("An illegal stack manipulation must not be applied");
        }
    }
    
    public enum Trivial implements StackManipulation
    {
        INSTANCE;
        
        public boolean isValid() {
            return true;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return StackSize.ZERO.toIncreasingSize();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Size
    {
        public static final Size ZERO;
        private final int sizeImpact;
        private final int maximalSize;
        
        public Size(final int sizeImpact, final int maximalSize) {
            this.sizeImpact = sizeImpact;
            this.maximalSize = maximalSize;
        }
        
        public int getSizeImpact() {
            return this.sizeImpact;
        }
        
        public int getMaximalSize() {
            return this.maximalSize;
        }
        
        public Size aggregate(final Size other) {
            return this.aggregate(other.sizeImpact, other.maximalSize);
        }
        
        private Size aggregate(final int sizeChange, final int interimMaximalSize) {
            return new Size(this.sizeImpact + sizeChange, Math.max(this.maximalSize, this.sizeImpact + interimMaximalSize));
        }
        
        static {
            ZERO = new Size(0, 0);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.sizeImpact == ((Size)o).sizeImpact && this.maximalSize == ((Size)o).maximalSize);
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.sizeImpact) * 31 + this.maximalSize;
        }
    }
    
    public abstract static class AbstractBase implements StackManipulation
    {
        public boolean isValid() {
            return true;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Compound implements StackManipulation
    {
        private final List<StackManipulation> stackManipulations;
        
        public Compound(final StackManipulation... stackManipulation) {
            this(Arrays.asList(stackManipulation));
        }
        
        public Compound(final List<? extends StackManipulation> stackManipulations) {
            this.stackManipulations = new ArrayList<StackManipulation>();
            for (final StackManipulation stackManipulation : stackManipulations) {
                if (stackManipulation instanceof Compound) {
                    this.stackManipulations.addAll(((Compound)stackManipulation).stackManipulations);
                }
                else {
                    if (stackManipulation instanceof Trivial) {
                        continue;
                    }
                    this.stackManipulations.add(stackManipulation);
                }
            }
        }
        
        public boolean isValid() {
            for (final StackManipulation stackManipulation : this.stackManipulations) {
                if (!stackManipulation.isValid()) {
                    return false;
                }
            }
            return true;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            Size size = Size.ZERO;
            for (final StackManipulation stackManipulation : this.stackManipulations) {
                size = size.aggregate(stackManipulation.apply(methodVisitor, implementationContext));
            }
            return size;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulations.equals(((Compound)o).stackManipulations));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.stackManipulations.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Simple extends AbstractBase
    {
        private final Dispatcher dispatcher;
        
        public Simple(final Dispatcher dispatcher) {
            this.dispatcher = dispatcher;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return this.dispatcher.apply(methodVisitor, implementationContext);
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.dispatcher.equals(((Simple)o).dispatcher));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.dispatcher.hashCode();
        }
        
        public interface Dispatcher
        {
            Size apply(final MethodVisitor p0, final Implementation.Context p1);
        }
    }
}
