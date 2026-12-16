// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;

public enum Remainder implements StackManipulation
{
    INTEGER(112, StackSize.SINGLE), 
    LONG(113, StackSize.DOUBLE), 
    FLOAT(114, StackSize.SINGLE), 
    DOUBLE(115, StackSize.DOUBLE);
    
    private final int opcode;
    private final StackSize stackSize;
    
    private Remainder(final int opcode, final StackSize stackSize) {
        this.opcode = opcode;
        this.stackSize = stackSize;
    }
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitInsn(this.opcode);
        return this.stackSize.toDecreasingSize();
    }
}
