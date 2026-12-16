// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;

public enum Duplication implements StackManipulation
{
    ZERO(StackSize.ZERO, 0) {
        @Override
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return this.size;
        }
        
        @Override
        public StackManipulation flipOver(final TypeDefinition typeDefinition) {
            throw new IllegalStateException("Cannot flip zero value");
        }
    }, 
    SINGLE(StackSize.SINGLE, 89) {
        @Override
        public StackManipulation flipOver(final TypeDefinition typeDefinition) {
            switch (typeDefinition.getStackSize()) {
                case SINGLE: {
                    return WithFlip.SINGLE_SINGLE;
                }
                case DOUBLE: {
                    return WithFlip.SINGLE_DOUBLE;
                }
                default: {
                    throw new IllegalArgumentException("Cannot flip: " + typeDefinition);
                }
            }
        }
    }, 
    DOUBLE(StackSize.DOUBLE, 92) {
        @Override
        public StackManipulation flipOver(final TypeDefinition typeDefinition) {
            switch (typeDefinition.getStackSize()) {
                case SINGLE: {
                    return WithFlip.DOUBLE_SINGLE;
                }
                case DOUBLE: {
                    return WithFlip.DOUBLE_DOUBLE;
                }
                default: {
                    throw new IllegalArgumentException("Cannot flip: " + typeDefinition);
                }
            }
        }
    };
    
    protected final Size size;
    private final int opcode;
    
    private Duplication(final StackSize stackSize, final int opcode) {
        this.size = stackSize.toIncreasingSize();
        this.opcode = opcode;
    }
    
    public static Duplication of(final TypeDefinition typeDefinition) {
        switch (typeDefinition.getStackSize()) {
            case SINGLE: {
                return Duplication.SINGLE;
            }
            case DOUBLE: {
                return Duplication.DOUBLE;
            }
            case ZERO: {
                return Duplication.ZERO;
            }
            default: {
                throw new AssertionError((Object)("Unexpected type: " + typeDefinition));
            }
        }
    }
    
    public abstract StackManipulation flipOver(final TypeDefinition p0);
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitInsn(this.opcode);
        return this.size;
    }
    
    protected enum WithFlip implements StackManipulation
    {
        SINGLE_SINGLE(90, StackSize.SINGLE), 
        SINGLE_DOUBLE(91, StackSize.SINGLE), 
        DOUBLE_SINGLE(93, StackSize.DOUBLE), 
        DOUBLE_DOUBLE(94, StackSize.DOUBLE);
        
        private final int opcode;
        private final StackSize stackSize;
        
        private WithFlip(final int opcode, final StackSize stackSize) {
            this.opcode = opcode;
            this.stackSize = stackSize;
        }
        
        public boolean isValid() {
            return true;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitInsn(this.opcode);
            return this.stackSize.toIncreasingSize();
        }
    }
}
