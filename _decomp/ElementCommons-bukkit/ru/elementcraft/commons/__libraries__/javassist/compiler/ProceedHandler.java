// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.javassist.compiler;

import ru.elementcraft.commons.__libraries__.javassist.compiler.ast.ASTList;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.Bytecode;

public interface ProceedHandler
{
    void doit(final JvstCodeGen p0, final Bytecode p1, final ASTList p2) throws CompileError;
    
    void setReturnType(final JvstTypeChecker p0, final ASTList p1) throws CompileError;
}
