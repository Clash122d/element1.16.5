// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types;

import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;

interface BytecodeOps
{
    Type dup(final MethodVisitor method, final int depth);
    
    Type pop(final MethodVisitor method);
    
    Type swap(final MethodVisitor method, final Type other);
    
    Type add(final MethodVisitor method, final int programPoint);
    
    Type load(final MethodVisitor method, final int slot);
    
    void store(final MethodVisitor method, final int slot);
    
    Type ldc(final MethodVisitor method, final Object c);
    
    Type loadUndefined(final MethodVisitor method);
    
    Type loadForcedInitializer(final MethodVisitor method);
    
    Type loadEmpty(final MethodVisitor method);
    
    Type convert(final MethodVisitor method, final Type to);
    
    void _return(final MethodVisitor method);
}
