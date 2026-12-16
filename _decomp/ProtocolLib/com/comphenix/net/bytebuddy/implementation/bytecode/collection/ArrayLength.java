// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bytecode.collection;

import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;

public enum ArrayLength implements StackManipulation
{
    INSTANCE;
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitInsn(190);
        return Size.ZERO;
    }
}
