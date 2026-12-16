// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.commons;

import java.util.Collections;
import com.extendedclip.deluxemenus.libs.asm.tree.AbstractInsnNode;
import com.extendedclip.deluxemenus.libs.asm.tree.TryCatchBlockNode;
import java.util.Comparator;
import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;
import com.extendedclip.deluxemenus.libs.asm.tree.MethodNode;

public class TryCatchBlockSorter extends MethodNode
{
    public TryCatchBlockSorter(final MethodVisitor methodVisitor, final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        this(458752, methodVisitor, access, name, descriptor, signature, exceptions);
        if (this.getClass() != TryCatchBlockSorter.class) {
            throw new IllegalStateException();
        }
    }
    
    protected TryCatchBlockSorter(final int api, final MethodVisitor methodVisitor, final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        super(api, access, name, descriptor, signature, exceptions);
        this.mv = methodVisitor;
    }
    
    @Override
    public void visitEnd() {
        Collections.sort(this.tryCatchBlocks, new Comparator<TryCatchBlockNode>() {
            public int compare(final TryCatchBlockNode tryCatchBlockNode1, final TryCatchBlockNode tryCatchBlockNode2) {
                return this.blockLength(tryCatchBlockNode1) - this.blockLength(tryCatchBlockNode2);
            }
            
            private int blockLength(final TryCatchBlockNode tryCatchBlockNode) {
                final int startIndex = TryCatchBlockSorter.this.instructions.indexOf(tryCatchBlockNode.start);
                final int endIndex = TryCatchBlockSorter.this.instructions.indexOf(tryCatchBlockNode.end);
                return endIndex - startIndex;
            }
        });
        for (int i = 0; i < this.tryCatchBlocks.size(); ++i) {
            this.tryCatchBlocks.get(i).updateIndex(i);
        }
        if (this.mv != null) {
            this.accept(this.mv);
        }
    }
}
