// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.utility.visitor;

import com.comphenix.net.bytebuddy.utility.OpenedClassReader;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;
import com.comphenix.net.bytebuddy.jar.asm.Label;

public class LineNumberPrependingMethodVisitor extends ExceptionTableSensitiveMethodVisitor
{
    private final Label startOfMethod;
    private boolean prependLineNumber;
    
    public LineNumberPrependingMethodVisitor(final MethodVisitor methodVisitor) {
        super(OpenedClassReader.ASM_API, methodVisitor);
        this.startOfMethod = new Label();
        this.prependLineNumber = true;
    }
    
    @Override
    protected void onAfterExceptionTable() {
        super.visitLabel(this.startOfMethod);
    }
    
    @Override
    public void visitLineNumber(final int line, Label start) {
        if (this.prependLineNumber) {
            start = this.startOfMethod;
            this.prependLineNumber = false;
        }
        super.visitLineNumber(line, start);
    }
}
