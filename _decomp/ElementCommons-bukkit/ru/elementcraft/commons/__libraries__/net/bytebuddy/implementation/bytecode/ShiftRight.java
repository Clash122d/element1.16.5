// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;

public enum ShiftRight implements StackManipulation
{
    INTEGER(122, StackSize.SINGLE, (StackManipulation)Unsigned.INTEGER), 
    LONG(123, StackSize.DOUBLE, (StackManipulation)Unsigned.LONG);
    
    private final int opcode;
    private final StackSize stackSize;
    private final StackManipulation unsigned;
    
    private ShiftRight(final int opcode, final StackSize stackSize, final StackManipulation unsigned) {
        this.opcode = opcode;
        this.stackSize = stackSize;
        this.unsigned = unsigned;
    }
    
    public StackManipulation toUnsigned() {
        return this.unsigned;
    }
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitInsn(this.opcode);
        return this.stackSize.toDecreasingSize();
    }
    
    protected enum Unsigned implements StackManipulation
    {
        INTEGER(124, StackSize.SINGLE), 
        LONG(125, StackSize.DOUBLE);
        
        private final int opcode;
        private final StackSize stackSize;
        
        private Unsigned(final int opcode, final StackSize stackSize) {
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
}
