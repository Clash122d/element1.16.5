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

public enum FloatConstant implements StackManipulation
{
    ZERO(11), 
    ONE(12), 
    TWO(13);
    
    private static final Size SIZE;
    private final int opcode;
    
    private FloatConstant(final int opcode) {
        this.opcode = opcode;
    }
    
    public static StackManipulation forValue(final float value) {
        if (value == 0.0f) {
            return FloatConstant.ZERO;
        }
        if (value == 1.0f) {
            return FloatConstant.ONE;
        }
        if (value == 2.0f) {
            return FloatConstant.TWO;
        }
        return new ConstantPool(value);
    }
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitInsn(this.opcode);
        return FloatConstant.SIZE;
    }
    
    static {
        SIZE = StackSize.SINGLE.toIncreasingSize();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ConstantPool extends AbstractBase
    {
        private final float value;
        
        protected ConstantPool(final float value) {
            this.value = value;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitLdcInsn(this.value);
            return FloatConstant.SIZE;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && Float.compare(this.value, ((ConstantPool)o).value) == 0);
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + Float.floatToIntBits(this.value);
        }
    }
}
