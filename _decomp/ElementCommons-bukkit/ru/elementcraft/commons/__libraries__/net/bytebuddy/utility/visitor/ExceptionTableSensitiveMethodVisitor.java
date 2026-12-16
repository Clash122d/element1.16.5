// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Handle;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;

public abstract class ExceptionTableSensitiveMethodVisitor extends MethodVisitor
{
    private boolean trigger;
    
    protected ExceptionTableSensitiveMethodVisitor(final int api, final MethodVisitor methodVisitor) {
        super(api, methodVisitor);
        this.trigger = true;
    }
    
    private void considerEndOfExceptionTable() {
        if (this.trigger) {
            this.trigger = false;
            this.onAfterExceptionTable();
        }
    }
    
    protected abstract void onAfterExceptionTable();
    
    @Override
    public final void visitFrame(final int type, final int localVariableLength, final Object[] localVariable, final int stackSize, final Object[] stack) {
        this.considerEndOfExceptionTable();
        this.onVisitFrame(type, localVariableLength, localVariable, stackSize, stack);
    }
    
    protected void onVisitFrame(final int type, final int localVariableLength, final Object[] localVariable, final int stackSize, final Object[] stack) {
        super.visitFrame(type, localVariableLength, localVariable, stackSize, stack);
    }
    
    @Override
    public final void visitLabel(final Label label) {
        this.considerEndOfExceptionTable();
        this.onVisitLabel(label);
    }
    
    protected void onVisitLabel(final Label label) {
        super.visitLabel(label);
    }
    
    @Override
    public final void visitIntInsn(final int opcode, final int operand) {
        this.considerEndOfExceptionTable();
        this.onVisitIntInsn(opcode, operand);
    }
    
    protected void onVisitIntInsn(final int opcode, final int operand) {
        super.visitIntInsn(opcode, operand);
    }
    
    @Override
    public final void visitVarInsn(final int opcode, final int offset) {
        this.considerEndOfExceptionTable();
        this.onVisitVarInsn(opcode, offset);
    }
    
    protected void onVisitVarInsn(final int opcode, final int offset) {
        super.visitVarInsn(opcode, offset);
    }
    
    @Override
    public final void visitTypeInsn(final int opcode, final String type) {
        this.considerEndOfExceptionTable();
        this.onVisitTypeInsn(opcode, type);
    }
    
    protected void onVisitTypeInsn(final int opcode, final String type) {
        super.visitTypeInsn(opcode, type);
    }
    
    @Override
    public final void visitFieldInsn(final int opcode, final String owner, final String name, final String descriptor) {
        this.considerEndOfExceptionTable();
        this.onVisitFieldInsn(opcode, owner, name, descriptor);
    }
    
    protected void onVisitFieldInsn(final int opcode, final String owner, final String name, final String descriptor) {
        super.visitFieldInsn(opcode, owner, name, descriptor);
    }
    
    @Override
    public final void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor) {
        this.considerEndOfExceptionTable();
        this.onVisitMethodInsn(opcode, owner, name, descriptor);
    }
    
    @Deprecated
    protected void onVisitMethodInsn(final int opcode, final String owner, final String name, final String descriptor) {
        super.visitMethodInsn(opcode, owner, name, descriptor);
    }
    
    @Override
    public final void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor, final boolean isInterface) {
        this.considerEndOfExceptionTable();
        this.onVisitMethodInsn(opcode, owner, name, descriptor, isInterface);
    }
    
    protected void onVisitMethodInsn(final int opcode, final String owner, final String name, final String descriptor, final boolean isInterface) {
        super.visitMethodInsn(opcode, owner, name, descriptor, isInterface);
    }
    
    @Override
    public final void visitInvokeDynamicInsn(final String name, final String descriptor, final Handle handle, final Object... argument) {
        this.considerEndOfExceptionTable();
        this.onVisitInvokeDynamicInsn(name, descriptor, handle, argument);
    }
    
    protected void onVisitInvokeDynamicInsn(final String name, final String descriptor, final Handle handle, final Object... argument) {
        super.visitInvokeDynamicInsn(name, descriptor, handle, argument);
    }
    
    @Override
    public final void visitJumpInsn(final int opcode, final Label label) {
        this.considerEndOfExceptionTable();
        this.onVisitJumpInsn(opcode, label);
    }
    
    protected void onVisitJumpInsn(final int opcode, final Label label) {
        super.visitJumpInsn(opcode, label);
    }
    
    @Override
    public final void visitLdcInsn(final Object constant) {
        this.considerEndOfExceptionTable();
        this.onVisitLdcInsn(constant);
    }
    
    protected void onVisitLdcInsn(final Object constant) {
        super.visitLdcInsn(constant);
    }
    
    @Override
    public final void visitIincInsn(final int offset, final int increment) {
        this.considerEndOfExceptionTable();
        this.onVisitIincInsn(offset, increment);
    }
    
    protected void onVisitIincInsn(final int offset, final int increment) {
        super.visitIincInsn(offset, increment);
    }
    
    @Override
    public final void visitTableSwitchInsn(final int minimum, final int maximum, final Label defaultTarget, final Label... label) {
        this.considerEndOfExceptionTable();
        this.onVisitTableSwitchInsn(minimum, maximum, defaultTarget, label);
    }
    
    protected void onVisitTableSwitchInsn(final int minimum, final int maximum, final Label defaultTarget, final Label... label) {
        super.visitTableSwitchInsn(minimum, maximum, defaultTarget, label);
    }
    
    @Override
    public final void visitLookupSwitchInsn(final Label dflt, final int[] key, final Label[] label) {
        this.considerEndOfExceptionTable();
        this.onVisitLookupSwitchInsn(dflt, key, label);
    }
    
    protected void onVisitLookupSwitchInsn(final Label defaultTarget, final int[] key, final Label[] label) {
        super.visitLookupSwitchInsn(defaultTarget, key, label);
    }
    
    @Override
    public final void visitMultiANewArrayInsn(final String descriptor, final int dimensions) {
        this.considerEndOfExceptionTable();
        this.onVisitMultiANewArrayInsn(descriptor, dimensions);
    }
    
    protected void onVisitMultiANewArrayInsn(final String descriptor, final int dimensions) {
        super.visitMultiANewArrayInsn(descriptor, dimensions);
    }
    
    @Override
    public final void visitInsn(final int opcode) {
        this.considerEndOfExceptionTable();
        this.onVisitInsn(opcode);
    }
    
    protected void onVisitInsn(final int opcode) {
        super.visitInsn(opcode);
    }
}
