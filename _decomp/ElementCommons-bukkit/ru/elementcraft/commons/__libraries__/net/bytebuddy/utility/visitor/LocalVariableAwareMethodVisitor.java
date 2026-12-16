// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;

public class LocalVariableAwareMethodVisitor extends MethodVisitor
{
    private int freeOffset;
    
    public LocalVariableAwareMethodVisitor(final MethodVisitor methodVisitor, final MethodDescription methodDescription) {
        super(OpenedClassReader.ASM_API, methodVisitor);
        this.freeOffset = methodDescription.getStackSize();
    }
    
    @SuppressFBWarnings(value = { "SF_SWITCH_NO_DEFAULT" }, justification = "No action required on default option.")
    @Override
    public void visitVarInsn(final int opcode, final int offset) {
        switch (opcode) {
            case 54:
            case 56:
            case 58: {
                this.freeOffset = Math.max(this.freeOffset, offset + 1);
                break;
            }
            case 55:
            case 57: {
                this.freeOffset = Math.max(this.freeOffset, offset + 2);
                break;
            }
        }
        super.visitVarInsn(opcode, offset);
    }
    
    public int getFreeOffset() {
        return this.freeOffset;
    }
}
