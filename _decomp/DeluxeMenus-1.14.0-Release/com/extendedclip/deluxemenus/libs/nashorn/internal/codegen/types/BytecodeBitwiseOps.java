// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types;

import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;

interface BytecodeBitwiseOps
{
    Type shr(final MethodVisitor method);
    
    Type sar(final MethodVisitor method);
    
    Type shl(final MethodVisitor method);
    
    Type and(final MethodVisitor method);
    
    Type or(final MethodVisitor method);
    
    Type xor(final MethodVisitor method);
    
    Type cmp(final MethodVisitor method);
}
