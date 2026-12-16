// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;

public enum MethodReturn implements StackManipulation
{
    INTEGER(172, StackSize.SINGLE), 
    DOUBLE(175, StackSize.DOUBLE), 
    FLOAT(174, StackSize.SINGLE), 
    LONG(173, StackSize.DOUBLE), 
    VOID(177, StackSize.ZERO), 
    REFERENCE(176, StackSize.SINGLE);
    
    private final int returnOpcode;
    private final Size size;
    
    private MethodReturn(final int returnOpcode, final StackSize stackSize) {
        this.returnOpcode = returnOpcode;
        this.size = stackSize.toDecreasingSize();
    }
    
    public static StackManipulation of(final TypeDefinition typeDefinition) {
        if (!typeDefinition.isPrimitive()) {
            return MethodReturn.REFERENCE;
        }
        if (typeDefinition.represents(Long.TYPE)) {
            return MethodReturn.LONG;
        }
        if (typeDefinition.represents(Double.TYPE)) {
            return MethodReturn.DOUBLE;
        }
        if (typeDefinition.represents(Float.TYPE)) {
            return MethodReturn.FLOAT;
        }
        if (typeDefinition.represents(Void.TYPE)) {
            return MethodReturn.VOID;
        }
        return MethodReturn.INTEGER;
    }
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitInsn(this.returnOpcode);
        return this.size;
    }
}
