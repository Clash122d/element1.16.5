// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bytecode.constant;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackSize;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;

public enum LongConstant implements StackManipulation
{
    ZERO(9), 
    ONE(10);
    
    private static final Size SIZE;
    private final int opcode;
    
    private LongConstant(final int opcode) {
        this.opcode = opcode;
    }
    
    public static StackManipulation forValue(final long value) {
        if (value == 0L) {
            return LongConstant.ZERO;
        }
        if (value == 1L) {
            return LongConstant.ONE;
        }
        return new ConstantPool(value);
    }
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitInsn(this.opcode);
        return LongConstant.SIZE;
    }
    
    static {
        SIZE = StackSize.DOUBLE.toIncreasingSize();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ConstantPool extends AbstractBase
    {
        private final long value;
        
        protected ConstantPool(final long value) {
            this.value = value;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitLdcInsn(this.value);
            return LongConstant.SIZE;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((ConstantPool)o).value);
        }
        
        @Override
        public int hashCode() {
            final int n = this.getClass().hashCode() * 31;
            final long value = this.value;
            return n + (int)(value ^ value >>> 32);
        }
    }
}
