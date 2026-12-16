// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types;

import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;

interface BytecodeArrayOps
{
    Type aload(final MethodVisitor method);
    
    void astore(final MethodVisitor method);
    
    Type arraylength(final MethodVisitor method);
    
    Type newarray(final MethodVisitor method);
    
    Type newarray(final MethodVisitor method, final int dims);
}
