// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bytecode;

import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;

public enum Subtraction implements StackManipulation
{
    INTEGER(100, StackSize.SINGLE), 
    LONG(101, StackSize.DOUBLE), 
    FLOAT(102, StackSize.SINGLE), 
    DOUBLE(103, StackSize.DOUBLE);
    
    private final int opcode;
    private final StackSize stackSize;
    
    private Subtraction(final int opcode, final StackSize stackSize) {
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
