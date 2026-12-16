// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.commons;

import com.extendedclip.deluxemenus.libs.asm.ConstantDynamic;
import com.extendedclip.deluxemenus.libs.asm.Label;
import com.extendedclip.deluxemenus.libs.asm.Handle;
import com.extendedclip.deluxemenus.libs.asm.Opcodes;
import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;

public class CodeSizeEvaluator extends MethodVisitor implements Opcodes
{
    private int minSize;
    private int maxSize;
    
    public CodeSizeEvaluator(final MethodVisitor methodVisitor) {
        this(458752, methodVisitor);
    }
    
    protected CodeSizeEvaluator(final int api, final MethodVisitor methodVisitor) {
        super(api, methodVisitor);
    }
    
    public int getMinSize() {
        return this.minSize;
    }
    
    public int getMaxSize() {
        return this.maxSize;
    }
    
    @Override
    public void visitInsn(final int opcode) {
        ++this.minSize;
        ++this.maxSize;
        super.visitInsn(opcode);
    }
    
    @Override
    public void visitIntInsn(final int opcode, final int operand) {
        if (opcode == 17) {
            this.minSize += 3;
            this.maxSize += 3;
        }
        else {
            this.minSize += 2;
            this.maxSize += 2;
        }
        super.visitIntInsn(opcode, operand);
    }
    
    @Override
    public void visitVarInsn(final int opcode, final int var) {
        if (var < 4 && opcode != 169) {
            ++this.minSize;
            ++this.maxSize;
        }
        else if (var >= 256) {
            this.minSize += 4;
            this.maxSize += 4;
        }
        else {
            this.minSize += 2;
            this.maxSize += 2;
        }
        super.visitVarInsn(opcode, var);
    }
    
    @Override
    public void visitTypeInsn(final int opcode, final String type) {
        this.minSize += 3;
        this.maxSize += 3;
        super.visitTypeInsn(opcode, type);
    }
    
    @Override
    public void visitFieldInsn(final int opcode, final String owner, final String name, final String descriptor) {
        this.minSize += 3;
        this.maxSize += 3;
        super.visitFieldInsn(opcode, owner, name, descriptor);
    }
    
    @Override
    public void visitMethodInsn(final int opcodeAndSource, final String owner, final String name, final String descriptor, final boolean isInterface) {
        if (this.api < 327680 && (opcodeAndSource & 0x100) == 0x0) {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            return;
        }
        final int opcode = opcodeAndSource & 0xFFFFFEFF;
        if (opcode == 185) {
            this.minSize += 5;
            this.maxSize += 5;
        }
        else {
            this.minSize += 3;
            this.maxSize += 3;
        }
        super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
    }
    
    @Override
    public void visitInvokeDynamicInsn(final String name, final String descriptor, final Handle bootstrapMethodHandle, final Object... bootstrapMethodArguments) {
        this.minSize += 5;
        this.maxSize += 5;
        super.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
    }
    
    @Override
    public void visitJumpInsn(final int opcode, final Label label) {
        this.minSize += 3;
        if (opcode == 167 || opcode == 168) {
            this.maxSize += 5;
        }
        else {
            this.maxSize += 8;
        }
        super.visitJumpInsn(opcode, label);
    }
    
    @Override
    public void visitLdcInsn(final Object value) {
        if (value instanceof Long || value instanceof Double || (value instanceof ConstantDynamic && ((ConstantDynamic)value).getSize() == 2)) {
            this.minSize += 3;
            this.maxSize += 3;
        }
        else {
            this.minSize += 2;
            this.maxSize += 3;
        }
        super.visitLdcInsn(value);
    }
    
    @Override
    public void visitIincInsn(final int var, final int increment) {
        if (var > 255 || increment > 127 || increment < -128) {
            this.minSize += 6;
            this.maxSize += 6;
        }
        else {
            this.minSize += 3;
            this.maxSize += 3;
        }
        super.visitIincInsn(var, increment);
    }
    
    @Override
    public void visitTableSwitchInsn(final int min, final int max, final Label dflt, final Label... labels) {
        this.minSize += 13 + labels.length * 4;
        this.maxSize += 16 + labels.length * 4;
        super.visitTableSwitchInsn(min, max, dflt, labels);
    }
    
    @Override
    public void visitLookupSwitchInsn(final Label dflt, final int[] keys, final Label[] labels) {
        this.minSize += 9 + keys.length * 8;
        this.maxSize += 12 + keys.length * 8;
        super.visitLookupSwitchInsn(dflt, keys, labels);
    }
    
    @Override
    public void visitMultiANewArrayInsn(final String descriptor, final int numDimensions) {
        this.minSize += 4;
        this.maxSize += 4;
        super.visitMultiANewArrayInsn(descriptor, numDimensions);
    }
}
