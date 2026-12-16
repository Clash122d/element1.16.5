// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;

public enum Removal implements StackManipulation
{
    ZERO(StackSize.ZERO, 0) {
        @Override
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return Size.ZERO;
        }
    }, 
    SINGLE(StackSize.SINGLE, 87), 
    DOUBLE(StackSize.DOUBLE, 88);
    
    private final Size size;
    private final int opcode;
    
    private Removal(final StackSize stackSize, final int opcode) {
        this.size = stackSize.toDecreasingSize();
        this.opcode = opcode;
    }
    
    public static StackManipulation of(final TypeDefinition typeDefinition) {
        switch (typeDefinition.getStackSize()) {
            case SINGLE: {
                return Removal.SINGLE;
            }
            case DOUBLE: {
                return Removal.DOUBLE;
            }
            case ZERO: {
                return Removal.ZERO;
            }
            default: {
                throw new AssertionError();
            }
        }
    }
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitInsn(this.opcode);
        return this.size;
    }
}
