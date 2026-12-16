// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types;

import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;

interface BytecodeNumericOps
{
    Type neg(final MethodVisitor method, final int programPoint);
    
    Type sub(final MethodVisitor method, final int programPoint);
    
    Type mul(final MethodVisitor method, final int programPoint);
    
    Type div(final MethodVisitor method, final int programPoint);
    
    Type rem(final MethodVisitor method, final int programPoint);
    
    Type cmp(final MethodVisitor method, final boolean isCmpG);
}
