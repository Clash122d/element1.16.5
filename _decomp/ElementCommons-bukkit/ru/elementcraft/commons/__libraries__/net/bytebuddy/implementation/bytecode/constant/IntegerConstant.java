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

public enum IntegerConstant implements StackManipulation
{
    MINUS_ONE(2), 
    ZERO(3), 
    ONE(4), 
    TWO(5), 
    THREE(6), 
    FOUR(7), 
    FIVE(8);
    
    private static final Size SIZE;
    private final int opcode;
    
    private IntegerConstant(final int opcode) {
        this.opcode = opcode;
    }
    
    public static StackManipulation forValue(final boolean value) {
        return value ? IntegerConstant.ONE : IntegerConstant.ZERO;
    }
    
    public static StackManipulation forValue(final int value) {
        switch (value) {
            case -1: {
                return IntegerConstant.MINUS_ONE;
            }
            case 0: {
                return IntegerConstant.ZERO;
            }
            case 1: {
                return IntegerConstant.ONE;
            }
            case 2: {
                return IntegerConstant.TWO;
            }
            case 3: {
                return IntegerConstant.THREE;
            }
            case 4: {
                return IntegerConstant.FOUR;
            }
            case 5: {
                return IntegerConstant.FIVE;
            }
            default: {
                if (value >= -128 && value <= 127) {
                    return new SingleBytePush((byte)value);
                }
                if (value >= -32768 && value <= 32767) {
                    return new TwoBytePush((short)value);
                }
                return new ConstantPool(value);
            }
        }
    }
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitInsn(this.opcode);
        return IntegerConstant.SIZE;
    }
    
    static {
        SIZE = StackSize.SINGLE.toIncreasingSize();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class SingleBytePush extends AbstractBase
    {
        private final byte value;
        
        protected SingleBytePush(final byte value) {
            this.value = value;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitIntInsn(16, this.value);
            return IntegerConstant.SIZE;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((SingleBytePush)o).value);
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.value;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class TwoBytePush extends AbstractBase
    {
        private final short value;
        
        protected TwoBytePush(final short value) {
            this.value = value;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitIntInsn(17, this.value);
            return IntegerConstant.SIZE;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((TwoBytePush)o).value);
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.value;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ConstantPool extends AbstractBase
    {
        private final int value;
        
        protected ConstantPool(final int value) {
            this.value = value;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitLdcInsn(this.value);
            return IntegerConstant.SIZE;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.value == ((ConstantPool)o).value);
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.value;
        }
    }
}
