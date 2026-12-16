// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;

public enum DoubleConstant implements StackManipulation
{
    ZERO(14), 
    ONE(15);
    
    private static final Size SIZE;
    private final int opcode;
    
    private DoubleConstant(final int opcode) {
        this.opcode = opcode;
    }
    
    public static StackManipulation forValue(final double value) {
        if (value == 0.0) {
            return DoubleConstant.ZERO;
        }
        if (value == 1.0) {
            return DoubleConstant.ONE;
        }
        return new ConstantPool(value);
    }
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitInsn(this.opcode);
        return DoubleConstant.SIZE;
    }
    
    static {
        SIZE = StackSize.DOUBLE.toIncreasingSize();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ConstantPool extends AbstractBase
    {
        private final double value;
        
        protected ConstantPool(final double value) {
            this.value = value;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitLdcInsn(this.value);
            return DoubleConstant.SIZE;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && Double.compare(this.value, ((ConstantPool)o).value) == 0);
        }
        
        @Override
        public int hashCode() {
            final int n = this.getClass().hashCode() * 31;
            final long doubleToLongBits = Double.doubleToLongBits(this.value);
            return n + (int)(doubleToLongBits ^ doubleToLongBits >>> 32);
        }
    }
}
